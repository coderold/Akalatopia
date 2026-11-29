# Aklatopia

A Filipino children's book discovery app — my first full-stack mobile project, built in late 2023 with Kotlin, Jetpack Compose, Supabase, and Firebase Realtime Database.

> **This is an archived project.** The backend services have been decommissioned and it is not in a runnable state. The code is preserved as a learning reference.

---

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
2. Copy `local.properties.example` → `local.properties` and fill in your values (see table below)
3. Copy `google-services.example.json` → `app/google-services.json` and replace with your Firebase project's real file
4. Download the Gradle wrapper jar: `./gradlew wrapper` (or let Android Studio sync do it)
5. Build and run on a device or emulator running Android 8.0+ (API 26)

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

## Configuration

The following values must be provided via `BuildConfig` (defined in `local.properties` and wired through `build.gradle`):

| BuildConfig key | Description |
|---|---|
| `SUPABASE_URL` | Your Supabase project URL |
| `SUPABASE_ANON_KEY` | Your Supabase anon/public key |
| `GOOGLE_WEB_CLIENT_ID` | OAuth 2.0 Web Client ID from Google Cloud Console |
| `IMGBB_API_KEY` | ImgBB API key for profile picture uploads |
| `SUPABASE_DEFAULT_AVATAR_URL` | Default avatar URL from your Supabase storage bucket |

`google-services.json` (from Firebase Console) also needs to be placed in the `app/` directory for Firebase to initialise.
