# Web Service Contacts

An Android Studio Jetpack Compose app for COMP3074 Web Service Lab 1. It loads contacts from JSONPlaceholder, navigates to a full user record, and opens the device dialer when the phone number is tapped.

## Open and run

1. Open this folder in Android Studio and allow Gradle sync to finish.
2. Select an Android emulator or connected device with internet access.
3. Run the `app` configuration.

The app requests contacts from `https://jsonplaceholder.typicode.com/users` and requests the selected record from `/users/{id}`. The manifest includes `INTERNET`; no call permission is used because the phone action is `ACTION_DIAL`.

## Project structure

- `model/User.kt`: user and nested JSON models
- `network/`: Retrofit API and configuration
- `ui/`: Compose list, details, loading/error states, and navigation
