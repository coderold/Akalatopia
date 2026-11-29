# Aklatopia

A Filipino children's book discovery app — my first full-stack mobile project, built in late 2023 with Kotlin, Jetpack Compose, Supabase, and Firebase Realtime Database.

> **This is an archived project.** The backend services have been decommissioned and it is not in a runnable state. The code is preserved as a learning reference.

---

## Wireframe

Designed in Figma before development: [View wireframe](https://www.figma.com/design/0CJkmsrwgna2XCT2OJKaOp/Aklatopia?node-id=0-1&t=eb59FUUmvvLyIqQU-1)

## What it does

- Browse and search a catalog of Filipino children's books fetched from Supabase
- Sign up / log in with email or Google (via Supabase Auth)
- Add books to a favorites list (Firebase Realtime Database)
- Write and read reviews per book (Firebase)
- Rate books with a star rating (Firebase)
- Create named reading lists and add books to them (Firebase)
- Edit your profile, upload a profile picture (Supabase Storage + ImgBB)
- Track reading progress

## Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose |
| Navigation | Compose Navigation |
| Auth + DB (books, users) | Supabase (Auth, Postgrest, Storage) |
| Realtime data (reviews, ratings, favorites, lists) | Firebase Realtime Database |
| Image hosting | ImgBB API |
| Image loading | Coil |
| HTTP | OkHttp |

## Project structure

```
app/src/main/java/com/example/aklatopia/
├── auth/           # Login, SignUp, GetStarted screens + components
├── home/           # Home, Search, Detail screens + BookVM, review/rating components
├── favorites/      # Favorites screen
├── list/           # Reading lists screens + components
├── profile/        # Profile, Progress screens + components
├── navigation/     # NavBar + Navigation host
├── data/           # Data models and ViewModels (User, Book, Review, Ratings, Favorites, Lists)
├── assets/         # Shared composables (cards, headers, dialogs)
├── ui/theme/       # Colors, typography, theme
├── MainActivity.kt
├── SupabaseClient.kt
├── GoogleSignInBtn.kt
├── UploadToImgBB.kt
└── OnlineImage.kt
```

## Setup

The original repo only had the `app/src` source tree — no Gradle files, no manifest. The build scaffolding has since been added. To open this in Android Studio:

1. Clone the repo
2. Copy `local.properties.example` → `local.properties` and fill in your values
3. Copy `google-services.example.json` → `app/google-services.json` and replace with your Firebase project's real file
4. Download the Gradle wrapper jar: `./gradlew wrapper` (or let Android Studio sync do it)
5. Build and run on a device or emulator running Android 8.0+ (API 26)
