# Encrypto — Android Cryptography App

<p align="center">
  <img src="docs/encrypto-screens.jpg" alt="Encrypto Android Screens" width="760" />
</p>

An educational native **Android (Java)** mobile application for encrypting, decrypting, and cryptanalyzing classical ciphers in real time.

---

## Supported Ciphers

1. **Caesar Cipher** (`Activity2_Caesar`, `Caesar_encryption`, `Caesar_Decryption`, `breaking_Casear`)
   - Encrypt and decrypt text with a custom shift key.
   - Brute-force cipher breaking across all possible shifts.
2. **Vigenère Cipher** (`Vigenere`, `Vigenere_Encryption`, `Vigenere_Decryption`)
   - Polyalphabetic encryption and decryption using a keyword.
3. **Substitution Cipher** (`supstitution`, `Supstitution_encryption`, `substitution_breaking`)
   - Monoalphabetic substitution encryption and decryption/breaking workflow.

---

## Tech Stack

- **Language:** Java (Java 8 compatibility)
- **Platform:** Android SDK (`minSdk 27`, `targetSdk 33`)
- **UI:** AndroidX AppCompat, Material Components, ConstraintLayout

---

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/mahmoud-m-anwer/Encrypto-Android.git
   ```
2. Open the project folder in **Android Studio**.
3. Sync Gradle and run the app on an Android emulator or physical device (Android 8.1+ / API 27+).
