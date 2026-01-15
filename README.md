# QuoteVault - A Quote Discovery & Collection App

A modern Android application for discovering, saving, and organizing your favorite quotes. Built with Jetpack Compose and Supabase, this app serves as a complete showcase of modern Android development practices.

##  Features

- **User Authentication**: Secure sign-up, login, and password reset functionality using Supabase Auth. User sessions are persisted for a seamless experience.
- **Quote Discovery**: Browse a large collection of quotes, filterable by category and searchable by keyword or author. The home feed supports infinite scrolling with pull-to-refresh.
- **Favorites & Collections**: Save quotes to a personal favorites list or organize them into custom-named collections. All user data is synced with Supabase.
- **Daily Quote**: A "Quote of the Day" is prominently featured on the home screen and can be delivered via a daily local push notification.
- **Advanced Sharing**: Share quotes either as simple text or as beautifully generated, styled image cards that can be saved directly to the device.
- **Personalization**: A settings screen allows users to toggle between Light and Dark mode, adjust font sizes, and choose from multiple accent colors.
- **Home Screen Widget**: A daily-updating widget that displays the current Quote of the Day for quick access.

##  Tech Stack & Architecture

- **Framework**: 100% Kotlin & Jetpack Compose
- **Architecture**: Clean Architecture principles with an MVVM (Model-View-ViewModel) pattern.
- **Dependency Injection**: Dagger Hilt for managing dependencies throughout the app.
- **Backend**: Supabase for Authentication (`auth-kt`) and Database (`postgrest-kt`).
- **Asynchronous Operations**: Kotlin Coroutines & Flow for all background tasks and data streams.
- **Navigation**: Jetpack Navigation for Compose.
- **Background Tasks**: `WorkManager` for scheduling daily notifications.

##  Setup and Installation

To build and run this project locally, you will need:
- Android Studio Hedgehog or newer
- JDK 17
- A free Supabase account

### 1. Clone the Repository
```bash
git clone <your-repo-url>
cd QuoteVault
```

### 2. Configure Supabase
This project requires a Supabase backend to function. After creating a new project on [supabase.com](https://supabase.com), you will need to set up the database schema.

1.  **Run the Schema Script**: In your Supabase project dashboard, navigate to the **SQL Editor**. Copy the entire contents of the `supabase_schema.sql` file (located in the project root) and execute it. This will create all the necessary tables (`quotes`, `profiles`, `collections`, etc.) and their corresponding Row-Level Security policies.
2.  **Seed the Database (Optional but Recommended)**: To populate the app with data, run the `supabase_seed_quotes.sql` script in the SQL Editor. This will add over 100 quotes across 5 categories.

### 3. Configure Local App Credentials

1.  In the root of the Android Studio project, create a file named `local.properties` (you can copy and rename the `local.properties.example` file).
2.  Navigate to **Project Settings > API** in your Supabase dashboard.
3.  Copy the **Project URL** and the **anon (public) key** and add them to your `local.properties` file:

```properties
SUPABASE_URL=your_project_url_here
SUPABASE_ANON_KEY=your_anon_key_here
```

### 4. Build and Run

1.  Open the project in Android Studio.
2.  Allow Gradle to sync.
3.  Run the app on an emulator or a physical device (min SDK 24).

##  Project Structure

The codebase is organized into a clean, scalable structure that separates concerns effectively.

```
app/src/main/java/com/quote/vault/
├── di/              # Hilt Dependency Injection Modules
├── model/           # Kotlin data classes for API and UI models
├── repository/      # Repository implementations for data sources
├── ui/
│   ├── screens/     # All major Composable screens
│   ├── components/  # Smaller, reusable Composable widgets
│   ├── navigation/  # Navigation graphs and routes
│   └── theme/       # App theming and color definitions
├── viewmodel/       # ViewModels for each screen
├── worker/          # WorkManager background tasks
└── MainActivity.kt  # Main app entry point
```

##  License

This project is licensed under the MIT License. See the `LICENSE` file for details.
