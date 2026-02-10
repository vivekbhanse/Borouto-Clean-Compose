# 🚀 Borouto-Clean-Compose

**Borouto-Clean-Compose** is a sample Android application built with **Kotlin** and **Jetpack Compose**, following **Clean / scalable architecture principles**.  
This project provides a modern, modular structure for building medium-to-large Android apps with clear separation of concerns and Compose-first UI. It can be used as:

✅ A learning reference for clean architecture + Compose  
✅ A starter template for new apps  
✅ A reference for separation of UI / domain / data layers

---

## 📌 Key Features

✔ **Jetpack Compose UI:** Fully built with modern Compose UI  
✔ **Clean Architecture Ready:** Intent to separate presentation, domain, and data layers  
✔ **Modular Structure:** Easy to scale and maintain  
✔ **Kotlin-first Codebase:** Uses coroutines, Flow, ViewModel patterns  
✔ **Navigation Integration:** Compose navigation for screen flows  
✔ **Best Practices:** Designed for testable and maintainable code

---

## 🧠 Tech Stack

- **Language:** Kotlin  
- **UI:** Jetpack Compose  
- **Architecture:** Clean / Scalable Architecture  
- **Navigation:** AndroidX Navigation (Compose)  
- **Dependency Management:** Gradle Kotlin DSL  
- **Minimum SDK:** Android 21+  
- **Tools:** Android Studio Flamingo / Electric Eel

---

## 📁 Project Structure

```plaintext
Borouto-Clean-Compose/
│
├── app/                        # App module
│   ├── src/main/java/...       # Kotlin code
│   │   ├── ui/                 # Compose UI screens
│   │   ├── navigation/         # Navigation graph & routes
│   │   ├── viewmodel/          # ViewModels
│   │   └── MainActivity.kt     # Entry point
│   └── src/main/res/           # Resources (themes, icons)
│
├── build.gradle.kts            # Gradle config
├── settings.gradle.kts
├── gradle/                     # Gradle wrapper files
└── README.md                  # Project docs
