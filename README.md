# Food Delivery App

This is a single-screen Android application built to showcase a product details page for a food item, specifically a burger. The app is built entirely with modern Android development tools, using Kotlin and Jetpack Compose.

## 📸 Features

The app displays a detailed view of a food product with the following components:

-   **Product Preview:** A visually appealing section at the top with the product image and navigation buttons.
-   **Product Highlights:** Shows key attributes of the product, like "Premium Burger".
-   **Flavor Section:** Displays selectable flavor options/add-ons (e.g., bacon, cheese, onion) with interactive images.
-   **Product Description:** A brief write-up about the product.
-   **Nutritional Information:** Lists key nutritional facts like calories, fat, protein, and carbs.
-   **Order Action Bar:** An interactive component to adjust the quantity of the item and a button to add the product to an order.

## 🛠️ Technology Stack

-   **Language:** [Kotlin](https://kotlinlang.org/)
-   **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
-   **Architecture:** The app follows a simple UI-centric architecture with state management handled at the Composable level. Data for the UI is currently hardcoded within the `data` package.

## 📂 In-Depth Project Structure

Here is a detailed breakdown of the project structure to help you navigate the codebase and make changes efficiently.

### High-Level Overview

```
app
├── src
│   ├── main
│   │   ├── java/com/example/fooddelivery
│   │   │   ├── MainActivity.kt         # App entry point
│   │   │   ├── data/                   # Data models (Kotlin data classes)
│   │   │   └── ui/
│   │   │       ├── screen/             # Main screen and its components
│   │   │       └── theme/              # Jetpack Compose theme files
│   │   └── res/
│   │       ├── drawable/               # Image assets and icons
│   │       └── values/                 # Legacy resources (strings, colors)
```

### Key Components and Where to Edit

#### 1. Application Entry Point
*   **File:** `app/src/main/java/com/example/fooddelivery/MainActivity.kt`
*   **Purpose:** This is the single `Activity` in the app. It sets up the Jetpack Compose UI by calling the `ProductDetailsScreen` composable.
*   **Where to Edit:**
    *   **App-level configuration:** If you need to apply something to the entire app, this is the place.
    *   **Data Initialization:** Currently, all the data for the UI is hardcoded and initialized here. To change the burger's name, price, description, or nutritional facts, you need to modify the state objects (`productPreviewState`, `productDescriptionState`, etc.) created in this file.

#### 2. UI Layer (`ui` package)
The `ui` package contains all Jetpack Compose elements.

*   **Theme:**
    *   **Directory:** `app/src/main/java/com/example/fooddelivery/ui/theme/`
    *   **Purpose:** Defines the visual appearance of the app.
    *   **Where to Edit:**
        *   `Color.kt`: Modify or add new colors to the app's palette.
        *   `Theme.kt`: The main theme file. You can adjust the overall color scheme here.
        *   `Typography.kt`: Define different text styles (like `h1`, `body1`, etc.).

*   **Screens and Components:**
    *   **File:** `app/src/main/java/com/example/fooddelivery/ui/screen/ProductDetailsScreen.kt`
    *   **Purpose:** This is the main screen of the application. It assembles all the smaller, reusable UI parts into a single, scrollable column.
    *   **Where to Edit:**
        *   To change the overall layout of the screen (e.g., reorder the description and nutrition sections), modify the `Column` layout within this file.

    *   **Directory:** `app/src/main/java/com/example/fooddelivery/ui/screen/components/`
    *   **Purpose:** This directory contains the individual, modular pieces of the UI. Each component is a self-contained composable.
    *   **Where to Edit (by component):**
        *   `ProductPreviewSection.kt`: Change the top section with the large product image.
        *   `ProductHighlights.kt`: Modify the "Premium Burger" chip.
        *   `FlavorSection.kt`: Adjust the UI for the flavor options (bacon, cheese, onion).
        *   `ProductDescriptionSection.kt`: Edit the styling of the product description text.
        *   `ProductNutritionSection.kt`: Change how the nutritional information is displayed.
        *   `OrderActionBar.kt`: Modify the quantity stepper (`+`/`-` buttons) and the "Add to Order" button.

#### 3. Data Layer (`data` package)

*   **Directory:** `app/src/main/java/com/example/fooddelivery/data/`
*   **Purpose:** This package contains the Kotlin `data class` definitions that act as models for the UI state. These classes define the structure of the data displayed on the screen.
*   **Where to Edit:**
    *   If you need to add a new piece of information to a section (e.g., add a "sodium" field to the nutrition info), you would first add the property to the corresponding data class (`ProductNutritionData.kt`) and then update the UI component to display it.
    *   **Note:** As mentioned, the actual data is created in `MainActivity.kt`. A future improvement would be to move data sourcing to a `ViewModel` and a repository pattern.

#### 4. Resources (`res` directory)

*   **Directory:** `app/src/main/res/drawable/`
*   **Purpose:** Contains all static visual assets.
*   **Where to Edit:**
    *   To change the product image, replace `img_burger.png`.
    *   To change the flavor icons, replace `img_bacon.png`, `img_cheese.png`, etc.
    *   Icons like the plus, minus, and close buttons are vector drawables (`.xml` files) and can also be modified here.

## 🚀 How to Build and Run

1.  Clone the repository to your local machine.
2.  Open the project in Android Studio.
3.  Let Gradle sync and download the required dependencies.
4.  Build the project using the "Build" menu or by running the `./gradlew build` command in the terminal.
5.  Run the application on an Android emulator or a physical device.
