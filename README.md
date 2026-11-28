# Toilet Tracker

Toilet Tracker is an Android application developed for my Mobile App Development assignment.

The aim of the app is to help users find and record public toilets. Users can add toilet locations, view their details, edit existing records, and remove records that are no longer needed.

The project is developed incrementally using GitHub Issues, sprint branches, commits, and pull requests.

## Features

- Add, view, edit, and delete toilet records.
- Store toilet names, descriptions, coordinates, and opening hours.
- Display toilet records in a RecyclerView using card-style layouts.
- Search toilets by name using a SearchView with real-time filtering.
- Select opening and closing times using NumberPickers with 30-minute intervals.
- Select photos from the device using an image picker.
- Preview selected photos before saving.
- Display saved photos in the toilet list and restore them when editing.
- Validate required fields and geographic coordinates.
- Display confirmation dialogs before deleting records.
- Persist toilet records locally using JSON and Gson.
- Automatically save changes when toilet records are added, edited, or deleted.
- Restore saved toilet records and associated image URIs when the app restarts.
- Custom application icon with Toilet Tracker branding.
- Custom splash screen using the AndroidX SplashScreen API.
- Support light and dark themes based on the device's system settings.
- Implement the MVP (Model-View-Presenter) design pattern across three main application screens.

### Google Maps Integration

- Integrated Google Maps using the Google Maps SDK for Android.
- Added an interactive map for selecting toilet locations.
- Users can tap the map to select a location or move the selected marker.
- Selected coordinates are returned to the Add/Edit screen using the Activity Result API.
- The map opens at the saved coordinates when editing an existing toilet.
- All saved toilets are displayed as blue markers on the map.
- Tapping a saved toilet marker displays its name and description.
- Added a My Location button to move the map camera to the device's current location.
- Implemented location permission requests for precise and approximate location.
- Used FusedLocationProviderClient to retrieve the device's current location.
- Added location service checks and error messages when location information is unavailable.
- Supported map zooming and panning.
- Retained coordinate validation to prevent saving invalid locations.

## Application Architecture

The application follows the Model-View-Presenter (MVP) design pattern across three main application screens to improve separation of concerns, code organisation, and maintainability.

- **Model:** Manages toilet data, validation, CRUD operations, and JSON persistence.
    
- **View:** Displays the user interface, handles Android UI components, and delegates user actions to the Presenter.
    
- **Presenter:** Handles application logic, processes user actions, interacts with the data store, and updates the View.
    

The MVP design pattern has been implemented in the following screens:

|Screen|View|Presenter|
|---|---|---|
|Main Screen|MainView|MainPresenter|
|Toilet List|ToiletListView|ToiletListPresenter|
|Add/Edit Toilet|AddEditView|AddEditPresenter|

The project is organised into separate packages:

- `main` - Application data initialisation and shared data access.
    
- `models` - Data models, CRUD operations, and JSON persistence.
    
- `views.main` - Main screen View and Presenter.
    
- `views.toiletlist` - Toilet list View, Presenter, adapter, and listener.
    
- `views.addedit` - Add/Edit screen View and Presenter.
    
- `views.map` - Google Maps location selection activity.
## Planned Features

- Cloud-based data persistence.

## Development Progress

The application is developed incrementally through a series of sprints.

### Sprint 1 - Data Foundation (Completed)

- Created the ToiletModel data class.
- Implemented in-memory storage and basic CRUD operations.
- Added opening hours to toilet records.
- Created a console application to test CRUD functionality.
- Tested the basic data operations.


### Sprint 2 - Toilet Management (Completed)

- Created the main application screens.
- Implemented Add/Edit functionality for toilet records.
- Added RecyclerView to display saved toilets.
- Connected the UI to the in-memory data store.


### Sprints 3 & 4 - CRUD Improvements (Completed)

- Added click functionality to edit existing toilets.
- Implemented long-press deletion with a confirmation dialog.
- Added Timber logging for CRUD operations.
- Tested the updated interactions.


### Sprint 5 - Search, Time Picker and UI Improvements (Completed)

- Added SearchView for real-time filtering by toilet name.
- Implemented NumberPickers for opening and closing times.
- Supported 30-minute time intervals.
- Saved and restored opening hours when editing.
- Improved the user interface with MaterialCardView layouts.
- Tested search, time selection, and CRUD functionality.

### Sprint 6 - Image Picker and Photo Display (Completed)

- Added an ImageView and image selection button to the Add/Edit screen.
- Implemented image selection using ActivityResultContracts.OpenDocument.
- Added image previews and URI handling.
- Updated ToiletModel and ToiletMemStore to support image URIs.
- Restored existing photos when editing toilet records.
- Displayed saved photos in the RecyclerView.
- Added model-level validation for names and coordinates.
- Tested image selection, editing, saving, and validation.

### Sprint 7 - JSON Persistence (Completed)

- Added Gson for JSON serialization and deserialization.
- Implemented local JSON file storage using Android internal storage.
- Added automatic loading of saved toilet records when the app starts.
- Added automatic saving after creating, updating, or deleting toilet records.
- Restored the last used ID from saved records to prevent duplicate IDs.
- Preserved toilet details, opening hours, and image URIs across app restarts.
- Successfully tested data persistence across create, update, and delete operations, including image URIs and record IDs.

### Sprint 8 - Google Maps Integration and Current Location (Completed)

- Integrated Google Maps using the Google Maps SDK for Android.
- Created GoogleMapPickerActivity with an interactive map.
- Connected the Select Location on Map button in the Add/Edit screen to Google Maps.
- Implemented map-based coordinate selection using map taps.
- Used the Activity Result API to return selected coordinates to the Add/Edit screen.
- Added automatic map positioning and a selected marker when editing existing toilets.
- Displayed all saved toilets as markers with names and descriptions.
- Implemented marker information windows for viewing toilet details.
- Added a My Location button to move the map camera to the device's current location without automatically selecting it.
- Implemented runtime location permission handling for fine and coarse location access.
- Used FusedLocationProviderClient and getCurrentLocation() to request the device's current location.
- Added checks for disabled location services and helpful Toast messages for location errors.
- Implemented cancellation of pending location requests when the Activity is destroyed.
- Removed the previous OpenStreetMap implementation and its unused dependencies.
- Retained coordinate validation and existing JSON persistence.
- Successfully tested map loading, coordinate selection, saved toilet markers, location permissions, current location, editing, and existing CRUD functionality.

### Sprint 9 - Splash Screen Integration (Completed)

- Created a custom application icon with Toilet Tracker branding.
- Used generative AI to create the original SVG icon assets.
- Generated adaptive and legacy launcher icons using Android Studio's Image Asset Studio.
- Added the AndroidX SplashScreen dependency.
- Created a dedicated splash screen theme with a custom background colour and logo.
- Configured AndroidManifest.xml to use the splash screen theme during application startup.
- Integrated installSplashScreen() into MainActivity.
- Implemented automatic transition to the main application theme.
- Successfully tested the application icon, splash screen, theme transition, and existing functionality on a physical Android device.

### Sprint 10 - MVP Design Pattern (Completed)

- Refactored MainActivity into MainView and MainPresenter.
- Refactored ToiletListActivity into ToiletListView and ToiletListPresenter.
- Refactored AddEditActivity into AddEditView and AddEditPresenter.
- Separated user interface responsibilities, application logic, and data management.
- Moved toilet filtering, CRUD operations, form validation, and editing state management into the relevant Presenters.
- Reorganised the application into dedicated main, models, and views packages.
- Updated package references, imports, and AndroidManifest.xml.
- Preserved existing CRUD functionality, search, image selection, opening hours, Google Maps integration, and JSON persistence.
- Verified existing light and dark theme support based on system settings.
- Successfully completed regression testing on a physical Android device after the MVP refactoring and package restructuring.

## Technology

- Kotlin
- Android Studio
- Gson
- Google Maps SDK for Android
- Google Play services Location
## Data Storage

The application uses `ToiletMemStore` to manage toilet records in memory, with JSON persistence implemented using Gson.

Toilet records are automatically saved to a local `toilets.json` file in Android's internal app storage whenever a record is created, updated, or deleted.

When the application starts, previously saved records are loaded from the JSON file. The last used ID is also restored based on the highest existing record ID to prevent duplicate IDs.

Toilet records include names, descriptions, geographic coordinates, opening hours, and image URI references.

Selected images are referenced using URI strings rather than storing the actual image files in JSON. Persistable URI permissions allow the application to access selected images after restarting, provided the original images remain available.

The JSON persistence functionality has been tested successfully across application restarts, including creating, updating, deleting, and restoring toilet records and associated images.


## AI Usage

### Application Icon

- Claude was used to create the original SVG assets for the Toilet Tracker application icon.
- The generated SVG assets were reviewed and selected manually.
- Android Studio's Image Asset Studio was used to configure and generate adaptive and legacy launcher icons.
- The original AI-generated SVG files are stored in `assets/branding/`.
- The application icon and splash screen were tested on a physical Android device.