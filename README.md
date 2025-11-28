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

## 📂 Project Structure

The project's key files are organized as follows:

-   `app/src/main/java/com/example/fooddelivery/MainActivity.kt`: The main entry point of the application that hosts the Composable UI.
-   `app/src/main/java/com/example/fooddelivery/ui/screen/ProductDetailsScreen.kt`: The main screen Composable that assembles all the UI components.
-   `app/src/main/java/com/example/fooddelivery/ui/screen/components/`: Contains all the reusable UI components, such as `FlavorSection`, `ProductNutritionSection`, etc.
-   `app/src/main/java/com/example/fooddelivery/data/`: Contains the Kotlin data classes that model the application's state and data.
-   `app/src/main/res/drawable/`: Contains all the image assets used in the application.

## 🚀 How to Build and Run

1.  Clone the repository to your local machine.
2.  Open the project in Android Studio.
3.  Let Gradle sync and download the required dependencies.
4.  Build the project using the "Build" menu or by running the `./gradlew build` command in the terminal.
5.  Run the application on an Android emulator or a physical device.
