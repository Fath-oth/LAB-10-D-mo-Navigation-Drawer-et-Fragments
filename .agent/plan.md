# Project Plan

NavigationDrawerDemo: An Android application showcasing a Navigation Drawer using Java and XML. Features include three fragments (two with custom background colors and one ListFragment) navigated via a side drawer. The app must use Material 3 and support edge-to-edge display.

## Project Brief

# Project Brief: NavigationDrawerDemo

A classic Android application demonstrating the implementation of a Navigation Drawer using the Android Views system and Java. This project follows the "LAB 10" requirements to create a multi-fragment navigation experience with a modern Material Design 3 aesthetic and full edge-to-edge support.

## Features
- **Material 3 Navigation Drawer**: A standard side-navigation menu allowing users to switch between three primary destinations.
- **Fragment Navigation**: Seamless transitions between three distinct screens: `BlankFragment`, `BlankFragment2`, and a specialized `ListFragment`.
- **Dynamic List View**: Implementation of a `ListFragment` to showcase data in a scrollable list format.
- **Edge-to-Edge Layout**: A modern UI implementation that extends the application content behind the status and navigation bars.
- **Vibrant Lab UI**: Custom-colored fragment backgrounds and specific element IDs designed for educational and demonstration purposes.

## High-Level Technical Stack
- **Java**: The primary programming language for application logic.
- **Android Views (XML)**: The layout system for building the User Interface.
- **Material Design 3 (M3)**: Google’s latest design system for consistent and beautiful components (e.g., `NavigationView`, `DrawerLayout`).
- **Navigation Component**: For managing fragment transactions and back-stack handling via a navigation graph.
- **KSP (Kotlin Symbol Processing)**: Used for efficient code generation for any auxiliary libraries (preferred over KAPT).

## Implementation Steps

### Task_1_Project_Setup: Configure the project for Java and XML (Android Views). Add dependencies for Navigation (Fragment and UI) and Material 3. Enable ViewBinding in build.gradle.kts. Create the navigation graph (nav_graph.xml) with destinations for the three fragments.
- **Status:** IN_PROGRESS
- **Updates:** Starting Task 1: Project Setup. Configured for Java/XML. Adding navigation dependencies, enabling ViewBinding, and creating the navigation graph.
- **Acceptance Criteria:**
  - Navigation dependencies added
  - ViewBinding enabled
  - nav_graph.xml created with three destinations

### Task_2_Fragment_Implementation: Create Java classes and XML layouts for BlankFragment, BlankFragment2, and ListFragment. BlankFragment and BlankFragment2 should have distinct background colors. ListFragment should implement a simple list (e.g., using a ListView or RecyclerView).
- **Status:** PENDING
- **Acceptance Criteria:**
  - Three fragment classes and layouts created
  - ListFragment displays a list
  - Custom background colors applied

### Task_3_MainActivity_Drawer: Modify activity_main.xml to include DrawerLayout and NavigationView. Implement MainActivity in Java to set up the NavController and link it with the NavigationView and ActionBar/Toolbar. Implement Edge-to-Edge support.
- **Status:** PENDING
- **Acceptance Criteria:**
  - MainActivity layout includes DrawerLayout
  - Navigation Drawer is functional
  - Edge-to-Edge display implemented

### Task_4_Run_and_Verify: Build and run the application. Verify that all three fragments are accessible via the Navigation Drawer. Check for Material 3 styling, app stability, and alignment with the project requirements.
- **Status:** PENDING
- **Acceptance Criteria:**
  - App builds and runs without crashes
  - Navigation Drawer switches between all fragments correctly
  - Material 3 design guidelines followed
  - App follows Edge-to-Edge requirements

