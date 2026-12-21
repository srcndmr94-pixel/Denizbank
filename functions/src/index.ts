import { initializeApp } from "firebase-admin/app";
import { FieldValue, getFirestore } from "firebase-admin/firestore";
import { HttpsError, onCall } from "firebase-functions/v2/https";
initializeApp();
const db = getFirestore();
const normalizeAccount = (value: unknown): string => {
  if (typeof value !== "string") throw new HttpsError("invalid-argument", "Alıcı demo hesap kodu gerekli.");
  const code = value.trim().toUpperCase();
  if (!/^DB-[A-Z0-9]{8}$/.test(code)) throw new HttpsError("invalid-argument", "Geçersiz demo hesap kodu.");
  return code;
};
export const transferDemoFunds = onCall({ enforceAppCheck: true }, async (request) => {
  if (!request.auth) throw new HttpsError("unauthenticated", "Giriş yapmalısınız.");
  const senderUid = request.auth.uid;
  const receiverCode = normalizeAccount(request.data?.receiverAccountCode);
  const amount = Number(request.data?.amount);
  const note = typeof request.data?.note === "string" ? request.data.note.trim().slice(0, 120) : "";
  const requestId = typeof request.data?.requestId === "string" ? request.data.requestId : "";
  if (!Number.isSafeInteger(amount) || amount <= 0 || amount > 100_000_000) throw new HttpsError("invalid-argument", "Tutar 1-1.000.000 TL arasında tam kuruş olmalıdır.");
  if (!/^[A-Za-z0-9_-]{16,80}$/.test(requestId)) throw new HttpsError("invalid-argument", "Geçersiz işlem anahtarı.");
  const senderRef = db.collection("accounts").doc(senderUid);
  const receiverQuery = db.collection("accounts").where("demoAccountCode", "==", receiverCode).limit(1);
  const idempotencyRef = db.collection("transferRequests").doc(requestId);
  return db.runTransaction(async (tx) => {
    const prior = await tx.get(idempotencyRef);
    if (prior.exists) { const d = prior.data()!; if (d.senderUid !== senderUid) throw new HttpsError("already-exists", "İşlem anahtarı kullanılmış."); return { transferId: d.transferId, repeated: true }; }
    const senderSnap = await tx.get(senderRef);
    const receiverQuerySnap = await tx.get(receiverQuery);
    if (!senderSnap.exists || receiverQuerySnap.empty) throw new HttpsError("not-found", "Hesap bulunamadı.");
    const receiverDoc = receiverQuerySnap.docs[0]; const receiver = receiverDoc.data(); const sender = senderSnap.data()!;
    if (receiver.ownerUid === senderUid) throw new HttpsError("failed-precondition", "Kendi hesabınıza transfer yapamazsınız.");
    if (typeof sender.balanceKurus !== "number" || typeof receiver.balanceKurus !== "number") throw new HttpsError("failed-precondition", "Bakiye doğrulanamadı.");
    if (sender.balanceKurus < amount) throw new HttpsError("failed-precondition", "Yetersiz demo bakiye.");
    const transferRef = db.collection("transfers").doc();
    tx.update(senderRef, { balanceKurus: sender.balanceKurus - amount, updatedAt: FieldValue.serverTimestamp() });
    tx.update(receiverDoc.ref, { balanceKurus: receiver.balanceKurus + amount, updatedAt: FieldValue.serverTimestamp() });
    tx.create(transferRef, { senderUid, receiverUid: receiver.ownerUid, senderAccountCode: sender.demoAccountCode, receiverAccountCode: receiverCode, amountKurus: amount, note, status: "completed", createdAt: FieldValue.serverTimestamp() });
    tx.create(idempotencyRef, { senderUid, transferId: transferRef.id, createdAt: FieldValue.serverTimestamp() });
    return { transferId: transferRef.id, repeated: false };
  });
});
