# Credential Manager + Passkeys Sample

This sample demonstrates a modern sign-in and sign-up flow using the Android Credential Manager API,
with passkeys (WebAuthn/FIDO2). It shows how a single UI can support:
- Sign in with a passkey
- Create a passkey
- Fallback to password (legacy)

Status: the module is scaffolded with a Compose demo screen; the actual Credential Manager
integration will be added next alongside simple mock networking to obtain WebAuthn
challenges/responses.

What you'll learn:
- How to structure sign-in and sign-up intents with Credential Manager
- Handling success, cancellation, and unavailable-credential cases
- Designing a fallback UX that gracefully degrades to passwords

Where it appears in the catalog:
- Category: Privacy Credential Manager
- Sample: "Credential Manager • Passkeys"

Requirements:
- Android Studio (latest)
- A device or emulator that supports the Credential Manager API

Next steps (to be implemented):
- Add androidx.credentials dependencies via the version catalog
- Implement getCredential (assertion) and createCredential (registration)
- Add a small local mock backend or static JSON for challenges