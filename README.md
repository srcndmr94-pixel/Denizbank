# DemoBank (Denizbank)

> **Demo-only banking simulator.** This project is not affiliated with DenizBank or any real financial institution. It does not connect to real bank accounts, payment rails, cards, or IBAN infrastructure. All balances and transfers are fictional test data.

## Project
- Android app: Kotlin + Jetpack Compose (planned in `android/`)
- PC app: responsive web client in `web/`
- Backend: Firebase Authentication, Cloud Firestore and callable Cloud Functions
- Transfers: server-authoritative, atomic balance updates with idempotency keys

## Safety model
- Never store real card details, credentials, or real banking information.
- Demo account identifiers are fictional and must not be represented as usable IBANs.
- Clients cannot write balances or transfer records directly.
- Transfer validation and both balance changes happen in one Firestore transaction on the server.
- Configure Firebase App Check and restrictive deployment settings before exposing a deployment.

## Setup
1. Create a Firebase project dedicated to this demo.
2. Enable Email/Password Authentication and Cloud Firestore.
3. Deploy `firestore.rules` and `functions/` using the Firebase CLI.
4. Configure the web app with your Firebase web config in a local `.env` file (see `web/.env.example`).
5. Run the web client from `web/`.

No Firebase credentials are committed to this repository.
