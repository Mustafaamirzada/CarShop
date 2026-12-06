<div align="center">

# 🚗 CarShop

**A premium Android car-shopping experience — discover, compare, and order your dream car.**

<p>
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android" />
  <img src="https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Min%20SDK-24-34A853?style=for-the-badge&logo=android&logoColor=white" alt="Min SDK 24" />
  <img src="https://img.shields.io/badge/Target%20SDK-36-0F9D58?style=for-the-badge&logo=android&logoColor=white" alt="Target SDK 36" />
  <img src="https://img.shields.io/badge/Build-Gradle%20KTS-02303A?style=for-the-badge&logo=gradle&logoColor=white" alt="Gradle" />
  <img src="https://img.shields.io/badge/Status-Demo%20App-F59E0B?style=for-the-badge" alt="Status" />
</p>

<p>
  <img src="https://img.shields.io/badge/Architecture-MVVM-6C63FF?style=flat-square" alt="MVVM" />
  <img src="https://img.shields.io/badge/UI-100%25%20Compose-2ea44f?style=flat-square" alt="Compose UI" />
  <img src="https://img.shields.io/badge/State-StateFlow-0A66C2?style=flat-square" alt="StateFlow" />
  <img src="https://img.shields.io/badge/Images-Coil-EA4335?style=flat-square" alt="Coil" />
  <img src="https://img.shields.io/badge/Offline-Safe-795548?style=flat-square" alt="Offline Safe" />
</p>

</div>

---

## <img src="https://raw.githubusercontent.com/primer/octicons/main/icons/sparkle-fill-16.svg" width="20" height="20" alt="" /> Overview

**CarShop** is a modern Android app for browsing and shopping luxury cars, built with **Kotlin**, **Jetpack Compose**, and **Material 3**. It delivers a premium dark-luxury UI, smooth animated transitions, and a clean MVVM-style architecture with offline-safe image loading.

> 💡 *Built as a polished demo/showcase app — from landing screen to checkout flow.*

---

## <img src="https://raw.githubusercontent.com/primer/octicons/main/icons/goal-16.svg" width="20" height="20" alt="" /> Use Cases

- 🔍 **Discover cars** — Browse a curated catalog of real car models from brands like Mercedes-Benz, BMW, Lamborghini, Ferrari, Porsche, Audi, Tesla, Bentley, Rolls-Royce, Land Rover, Ford, and Nissan.
- 🏷️ **Explore by brand/category** — Filter the home feed by brand and category (Sports, SUV, Sedan, Electric, Luxury).
- ⚡ **Search quickly** — Find cars by model, brand, or category with live filtering.
- 📋 **View details** — Open a car detail page to see price, specs (power, 0–100 km/h, top speed, seats, transmission), description, and similar cars.
- ❤️ **Save favorites** — Add/remove cars from a wishlist for later.
- 🛒 **Shop with cart** — Add cars to cart, adjust quantities, review totals, and complete a demo checkout flow.
- 👤 **Profile overview** — View a profile summary with saved/order stats and quick settings.

---

## <img src="https://raw.githubusercontent.com/primer/octicons/main/icons/device-mobile-16.svg" width="20" height="20" alt="" /> Screens

| Screen | Description |
|---|---|
| 👋 **Intro** | Animated welcome/landing screen with hero image and CTA to enter the app. |
| 🏠 **Home** | Greeting header, search shortcut, featured auto-scrolling carousel, brand/category chips, and car grid. |
| 🔎 **Search** | Search field, brand filters, popular results, and filtered results with empty state. |
| 🚘 **Car Detail** | Hero image, specs, description, similar cars, and add-to-cart action. |
| 🛍️ **Cart** | Cart items with quantity controls, subtotal/total, and checkout confirmation dialog. |
| 💾 **Saved (Favorites)** | Wishlist grid of favorited cars. |
| 🙍 **Profile** | User card, stats, menu actions (orders/saved/payment/settings/help), notification toggle. |

## <img src="https://raw.githubusercontent.com/primer/octicons/main/icons/image-16.svg" width="20" height="20" alt="" /> Screenshots

A quick visual tour of the main screens (dark luxury Material 3 UI), shown side by side:

<table>
  <tr>
    <td align="center" width="33%">
      <img src="screenshots/home%20screen.jpg" width="240" alt="Home screen" /><br />
      <b>🏠 Home</b><br />
      <sub>Greeting, search shortcut, auto-scrolling featured carousel, brand/category filters, and the full car grid.</sub>
    </td>
    <td align="center" width="33%">
      <img src="screenshots/search%20screen.jpg" width="240" alt="Search screen" /><br />
      <b>🔎 Search</b><br />
      <sub>Live search by model, brand, or category with brand chips, popular picks, and a friendly empty state.</sub>
    </td>
    <td align="center" width="33%">
      <img src="screenshots/cart%20screen.jpg" width="240" alt="Cart screen" /><br />
      <b>🛍️ Cart</b><br />
      <sub>Per-item thumbnails, quantity steppers, live subtotal/total, and a secure checkout confirmation.</sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="33%">
      <img src="screenshots/saved%20screen.jpg" width="240" alt="Saved screen" /><br />
      <b>💾 Saved</b><br />
      <sub>Wishlist grid of hearted cars with instant removal and a shortcut back to exploring.</sub>
    </td>
    <td align="center" width="33%">
      <img src="screenshots/profile%20screen.jpg" width="240" alt="Profile screen" /><br />
      <b>🙍 Profile</b><br />
      <sub>Profile card, order/saved/review stats, quick-access menu, notifications toggle, and sign out.</sub>
    </td>
    <td align="center" width="33%"></td>
  </tr>
</table>

> 📌 **Note:** The Intro (welcome) and Car Detail screens are also part of the app but are not shown above.

---

## <img src="https://raw.githubusercontent.com/primer/octicons/main/icons/stack-16.svg" width="20" height="20" alt="" /> Architecture

The app uses a lightweight **MVVM** approach with unidirectional data flow:

- 🎨 **UI layer (Compose):** Stateless/composable screens render state and emit user events.
- 🧠 **State holder:** `ShopViewModel` owns cart/favorites state (`StateFlow`) and exposes catalog/search helpers.
- 🗃️ **Data layer:** `CarRepository` provides hardcoded catalog data (`Car` model list, brands, categories).
- 🧭 **Navigation:** `Navigation Compose` hosts app destinations in a single main activity with a bottom navigation bar.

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

### 🔄 State & Data Flow

1. `CarRepository` defines the car catalog (real model names/specs + Unsplash image URLs).
2. `ShopViewModel` exposes catalog data and mutable app state (`cart`, `favorites`, derived totals/counts).
3. Compose screens collect `StateFlow` state with `collectAsState()` and call ViewModel actions (`addToCart`, `toggleFavorite`, etc.).
4. UI recomposes automatically when state changes.

---

## <img src="https://raw.githubusercontent.com/primer/octicons/main/icons/tools-16.svg" width="20" height="20" alt="" /> Tech Stack & Skills

| Category | Technologies / Skills |
|---|---|
| 💻 **Language** | Kotlin (2.2.10), Kotlin DSL (Gradle) |
| 🎨 **UI** | Jetpack Compose, Material 3, custom dark theme, responsive layouts |
| 🧭 **Navigation** | Navigation Compose, typed route args, animated transitions (fade/slide/scale) |
| 🧱 **Architecture** | MVVM-style, unidirectional data flow, single-activity main shell |
| ⚙️ **State Management** | `ViewModel`, `StateFlow`, `collectAsState()`, derived state (`cartCount`, `cartTotal`) |
| 🖼️ **Image Loading** | Coil (`SubcomposeAsyncImage`), crossfade, loading placeholder, offline/error fallback |
| ✨ **Animations** | `AnimatedVisibility`, pager transitions, animated icon/badge states, list item animations |
| 🧩 **Components** | Reusable composables (`CarCard`, `NetworkImage`), modular feature packages |
| 🌐 **Networking Awareness** | Internet permission, graceful no-connection image fallback, no-crash offline behavior |
| 🛠️ **Build & Tooling** | Android Gradle Plugin, Gradle Kotlin DSL, Version Catalog (`libs.versions.toml`) |

### 🧠 Skills Demonstrated

- Building a **multi-screen Android app** end-to-end with Jetpack Compose
- Designing a **clean, scalable package structure** (data / ui / feature / navigation / theme)
- Implementing **reactive UI state** with ViewModel + StateFlow
- Creating **reusable UI components** and a consistent Material 3 design system
- Handling **real-world UX concerns**: loading, empty, and offline states
- Applying **navigation patterns** with arguments and polished screen transitions

---

## <img src="https://raw.githubusercontent.com/primer/octicons/main/icons/file-directory-16.svg" width="20" height="20" alt="" /> Project Structure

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

---

## <img src="https://raw.githubusercontent.com/primer/octicons/main/icons/globe-16.svg" width="20" height="20" alt="" /> Offline & Network Behavior

- 🌍 Car images are loaded from Unsplash URLs.
- 🖼️ `NetworkImage` shows a loading placeholder and an `Image unavailable` fallback when loading fails.
- 📦 The app uses hardcoded local catalog data, so browsing/cart/favorites flows continue to work without crashing when the device has no internet access.
- 🔐 Required permissions: `INTERNET`, `ACCESS_NETWORK_STATE`.

---

## <img src="https://raw.githubusercontent.com/primer/octicons/main/icons/rocket-16.svg" width="20" height="20" alt="" /> Getting Started

### ✅ Prerequisites

- Android Studio (recent version with AGP 9.x support)
- JDK 11+
- Android SDK (project targets SDK 36)

### ▶️ Run

1. Clone/open the project in Android Studio.
2. Let Gradle sync complete.
3. Run the `app` configuration on an emulator or Android device (min SDK 24).

### 🧪 Build from CLI

```bash
./gradlew :app:assembleDebug
```

---

## <img src="https://raw.githubusercontent.com/primer/octicons/main/icons/note-16.svg" width="20" height="20" alt="" /> Notes

- 🧾 This is a demo/shopping showcase app: checkout is a local confirmation flow (no real payments or backend).
- 📚 Catalog data is local and hardcoded for reliability and easy demo use.
- 🖼️ Car photos are remote Unsplash images; availability depends on network access, but missing images are handled gracefully.

---

<div align="center">

Made with ❤️ using **Kotlin** + **Jetpack Compose**

</div>
