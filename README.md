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

## Planned Features

- Display saved toilet locations on Google Maps.
    
- Retrieve the user's current location when adding a toilet.
    
- Capture photos directly using the device camera.
    
- Toilet facilities and accessibility information.
    
- Cleanliness ratings.
    
- Further UI and navigation improvements, including night mode refinements.
    

## Development Plan

The application is developed in a series of sprints.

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
    

### Sprint 3–4 - CRUD Improvements (Completed)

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
    
### Sprint 7 – JSON Persistence (Completed)

- Added Gson for JSON serialization and deserialization.
    
- Implemented local JSON file storage using Android internal storage.
    
- Added automatic loading of saved toilet records when the app starts.
    
- Added automatic saving after creating, updating, or deleting toilet records.
    
- Restored the last used ID from saved records to prevent duplicate IDs.
    
- Preserved toilet details, opening hours, and image URIs across app restarts.
    
- Successfully tested create, update, delete, image, and ID persistence.

## Technology

- Kotlin
    
- Android Studio
    
- Android SDK
    
- RecyclerView
    
- Material Components
    
- Activity Result API
    
- Timber
    
- Git
    
- GitHub
    
- Gson
## Data Storage

The application uses `ToiletMemStore` to manage toilet records in memory, with JSON persistence implemented using Gson.

Toilet records are automatically saved to a local `toilets.json` file in Android's internal app storage whenever a record is created, updated, or deleted.

When the application starts, previously saved records are loaded from the JSON file. The last used ID is also restored based on the highest existing record ID to prevent duplicate IDs.

Toilet records include names, descriptions, geographic coordinates, opening hours, and image URI references.

Selected images are referenced using URI strings rather than storing the actual image files in JSON. Persistable URI permissions allow the application to access selected images after restarting, provided the original images remain available.

The JSON persistence functionality has been tested successfully across application restarts, including creating, updating, deleting, and restoring toilet records and associated images.