import { initializeApp } from "firebase/app";
import { getAuth } from "firebase/auth";
import { getFirestore } from "firebase/firestore";
import { getFunctions } from "firebase/functions";
const config = { apiKey: import.meta.env.VITE_FIREBASE_API_KEY, authDomain: import.meta.env.VITE_FIREBASE_AUTH_DOMAIN, projectId: import.meta.env.VITE_FIREBASE_PROJECT_ID, appId: import.meta.env.VITE_FIREBASE_APP_ID };
export const firebaseConfigured = Object.values(config).every(Boolean);
const app = initializeApp(firebaseConfigured ? config : { projectId: "demobank-not-configured" });
export const auth = getAuth(app); export const db = getFirestore(app); export const functions = getFunctions(app);
