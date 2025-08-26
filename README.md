# Arabic Password Fixer

A simple Android app that converts Arabic (or any Unicode) text into an **ASCII-like** form by taking only the lower byte of each character (`c & 0xFF`).  

This project is a port of the original **C# WinForms** tool to **Android (Kotlin)**, with two UI implementations:
- Jetpack Compose
- Classic XML Layout

---

## ✨ Features
- Input Arabic/Unicode text.
- Convert it into "pseudo-ASCII" (low-byte only).
- Copy or view the converted result.
- Close/exit button (similar to the WinForms version).
- Error handling (with Toasts instead of MessageBox).

---

## 🛠️ Tech Stack
- **Language**: Kotlin
- **UI**: Jetpack Compose & XML Layout examples
- **Android API**: 21+ (Lollipop and above)
- **Build System**: Gradle

---

## 📂 Project Structure
