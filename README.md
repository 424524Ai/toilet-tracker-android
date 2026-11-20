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
    

## Planned Features

- Persistent storage for toilet records.
    
- Toilet facilities and accessibility information.
    
- Cleanliness ratings.
    
- Map and location features.
    
- Further UI and navigation improvements.
    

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
    

## Data Storage

The application currently uses an in-memory data store (ToiletMemStore) to manage toilet records.

Selected images are referenced using URI strings. Persistent storage has not yet been implemented, so toilet records are not retained when the application process is terminated.