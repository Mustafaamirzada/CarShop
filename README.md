# CarShop

CarShop is a modern Android app for browsing and shopping luxury cars, built with **Kotlin**, **Jetpack Compose**, and **Material 3**. It showcases a premium dark UI, smooth screen transitions, and a simple MVVM-style architecture with offline-safe image loading.

## Use Cases

- **Discover cars** — Browse a curated catalog of real car models from brands like Mercedes-Benz, BMW, Lamborghini, Ferrari, Porsche, Audi, Tesla, Bentley, Rolls-Royce, Land Rover, Ford, and Nissan.
- **Explore by brand/category** — Filter the home feed by brand and category (Sports, SUV, Sedan, Electric, Luxury).
- **Search quickly** — Find cars by model, brand, or category with live filtering.
- **View details** — Open a car detail page to see price, specs (power, 0–100 km/h, top speed, seats, transmission), description, and similar cars.
- **Save favorites** — Add/remove cars from a wishlist for later.
- **Shop with cart** — Add cars to cart, adjust quantities, review totals, and complete a demo checkout flow.
- **Profile overview** — View a profile summary with saved/order stats and quick settings.

## Screens

| Screen | Description |
|---|---|
| **Intro** | Animated welcome/landing screen with hero image and CTA to enter the app. |
| **Home** | Greeting header, search shortcut, featured auto-scrolling carousel, brand/category chips, and car grid. |
| **Search** | Search field, brand filters, popular results, and filtered results with empty state. |
| **Car Detail** | Hero image, specs, description, similar cars, and add-to-cart action. |
| **Cart** | Cart items with quantity controls, subtotal/total, and checkout confirmation dialog. |
| **Saved (Favorites)** | Wishlist grid of favorited cars. |
| **Profile** | User card, stats, menu actions (orders/saved/payment/settings/help), notification toggle. |

## Screenshots

A quick visual tour of the main screens (dark luxury Material 3 UI), shown side by side:

<table>
  <tr>
    <td align="center" width="33%">
      <img src="screenshots/home%20screen.jpg" width="240" alt="Home screen" /><br />
      <b>Home</b><br />
      <sub>Greeting, search shortcut, auto-scrolling featured carousel, brand/category filters, and the full car grid.</sub>
    </td>
    <td align="center" width="33%">
      <img src="screenshots/search%20screen.jpg" width="240" alt="Search screen" /><br />
      <b>Search</b><br />
      <sub>Live search by model, brand, or category with brand chips, popular picks, and a friendly empty state.</sub>
    </td>
    <td align="center" width="33%">
      <img src="screenshots/cart%20screen.jpg" width="240" alt="Cart screen" /><br />
      <b>Cart</b><br />
      <sub>Per-item thumbnails, quantity steppers, live subtotal/total, and a secure checkout confirmation.</sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="33%">
      <img src="screenshots/saved%20screen.jpg" width="240" alt="Saved screen" /><br />
      <b>Saved (Favorites)</b><br />
      <sub>Wishlist grid of hearted cars with instant removal and a shortcut back to exploring.</sub>
    </td>
    <td align="center" width="33%">
      <img src="screenshots/profile%20screen.jpg" width="240" alt="Profile screen" /><br />
      <b>Profile</b><br />
      <sub>Profile card, order/saved/review stats, quick-access menu, notifications toggle, and sign out.</sub>
    </td>
    <td align="center" width="33%"></td>
  </tr>
</table>

> Note: The Intro (welcome) and Car Detail screens are also part of the app but are not shown above.

## Architecture

The app uses a lightweight **MVVM** approach with unidirectional data flow:

- **UI layer (Compose):** Stateless/composable screens render state and emit user events.
- **State holder:** `ShopViewModel` owns cart/favorites state (`StateFlow`) and exposes catalog/search helpers.
- **Data layer:** `CarRepository` provides hardcoded catalog data (`Car` model list, brands, categories).
- **Navigation:** `Navigation Compose` hosts app destinations in a single main activity with a bottom navigation bar.

```mermaid
flowchart TD
    A[IntroActivity\nLanding / Welcome] -->|Get Started| B[MainActivity]

    subgraph MainActivity
        C[CarShopApp + Scaffold\nBottom Navigation]
        D[CarShopNavHost\nNavigation Compose]
        VM[ShopViewModel\ncart/favorites StateFlow]
        C --> D
        VM --> D
    end

    D --> H[HomeScreen]
    D --> S[SearchScreen]
    D --> K[CartScreen]
    D --> F[FavoritesScreen]
    D --> P[ProfileScreen]
    D --> X[DetailScreen\ncarId argument]

    H -->|open car| X
    S -->|open car| X
    F -->|open car| X
    X -->|similar car| X

    VM <--> R[CarRepository\nHardcoded car catalog]
    R --> M[Car model]
```

### State & Data Flow

1. `CarRepository` defines the car catalog (real model names/specs + Unsplash image URLs).
2. `ShopViewModel` exposes catalog data and mutable app state (`cart`, `favorites`, derived totals/counts).
3. Compose screens collect `StateFlow` state with `collectAsState()` and call ViewModel actions (`addToCart`, `toggleFavorite`, etc.).
4. UI recomposes automatically when state changes.

## Project Structure

```text
app/src/main/java/com/example/carshop/
├── IntroActivity.kt                 # Launcher activity (welcome screen)
├── MainActivity.kt                  # Main activity + bottom navigation scaffold
├── ShopViewModel.kt                 # Shared app state (cart, favorites, search)
├── data/
│   ├── Car.kt                       # Car model + price formatting helper
│   └── CarRepository.kt             # Hardcoded car catalog data
└── ui/
    ├── components/
    │   ├── CarCard.kt               # Reusable car card UI
    │   └── NetworkImage.kt          # Coil image loader with offline-safe fallback
    ├── navigation/
    │   ├── Routes.kt                # Route constants
    │   └── CarShopNavHost.kt        # NavHost + transitions
    ├── feature/
    │   ├── intro/IntroScreen.kt
    │   ├── home/HomeScreen.kt
    │   ├── search/SearchScreen.kt
    │   ├── cart/CartScreen.kt
    │   ├── favorites/FavoritesScreen.kt
    │   ├── profile/ProfileScreen.kt
    │   └── detail/DetailScreen.kt
    └── theme/
        ├── Color.kt                 # App color palette
        ├── Theme.kt                 # Material 3 dark theme
        └── Type.kt                  # Typography
```

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose, Material 3
- **Navigation:** Navigation Compose
- **Architecture:** MVVM-style (ViewModel + StateFlow)
- **Images:** Coil (`AsyncImage`/`SubcomposeAsyncImage`) with crossfade, loading, and error fallback
- **Async/State:** Kotlin Coroutines + `StateFlow`
- **Build:** Gradle Kotlin DSL, AGP

## Offline & Network Behavior

- Car images are loaded from Unsplash URLs.
- `NetworkImage` shows a loading placeholder and an `Image unavailable` fallback when loading fails.
- The app uses hardcoded local catalog data, so browsing/cart/favorites flows continue to work without crashing when the device has no internet access.
- Required permissions: `INTERNET`, `ACCESS_NETWORK_STATE`.

## Getting Started

### Prerequisites

- Android Studio (recent version with AGP 9.x support)
- JDK 11+
- Android SDK (project targets SDK 36)

### Run

1. Clone/open the project in Android Studio.
2. Let Gradle sync complete.
3. Run the `app` configuration on an emulator or Android device (min SDK 24).

### Build from CLI

```bash
./gradlew :app:assembleDebug
```

## Notes

- This is a demo/shopping showcase app: checkout is a local confirmation flow (no real payments or backend).
- Catalog data is local and hardcoded for reliability and easy demo use.
- Car photos are remote Unsplash images; availability depends on network access, but missing images are handled gracefully.
