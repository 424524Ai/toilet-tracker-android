//package com.example.toilettracker
//
//val toiletMemStore = ToiletMemStore()
//
//fun main() {
//    println("--- Toilet tracker Console App ---")
//    var input: Int
//    do {
//        input = menu()
//        when (input) {
//            1 -> addToilet()
//            2 -> listToilets()
//            3 -> updateToilet()
//            4 -> deleteToilet()
//            5 -> searchToilet()
//            0 -> println("\nExiting Toilet tracker. Goodbye!")
//            else -> println("\nInvalid option. Please try again.")
//        }
//    } while (input != 0)
//}
//
//fun menu(): Int {
//    println("\n----------------------------------")
//    println(" MAIN MENU")
//    println("----------------------------------")
//    println(" 1. Add Toilet")
//    println(" 2. List All Toilets")
//    println(" 3. Update a Toilet")
//    println(" 4. Delete a Toilet")
//    println(" 5. Search Toilet by ID")
//    println(" 0. Exit")
//    print("\nEnter option: ")
//    return readlnOrNull()?.toIntOrNull() ?: -1
//}
//
//fun addToilet() {
//    println("\n--- Add Toilet ---")
//    print("Enter Toilet Name: ")
//    val name = readlnOrNull()?.trim().orEmpty()
//    print("Enter Description: ")
//    val description = readlnOrNull()?.trim().orEmpty()
//    print("Enter Opening Hours: ")
//    val openingHours = readlnOrNull()?.trim().orEmpty()
//
//    if (name.isNotEmpty()) {
//        val toilet = ToiletModel(name = name, description = description, openingHours = openingHours)
//        toiletMemStore.create(toilet)
//        println("Toilet added successfully with ID: ${toilet.id}")
//    } else {
//        println("Toilet name cannot be empty. Creation cancelled.")
//    }
//}
//
//fun listToilets() {
//    println("\n--- All Toilets ---")
//    val toilets = toiletMemStore.findAll()
//    if (toilets.isEmpty()) {
//        println("No toilets stored yet.")
//    } else {
//        toilets.forEach { println("ID: ${it.id} | Name: ${it.name} | Description: ${it.description} | Opening hours: ${it.openingHours}" ) }
//    }
//}
//
//fun updateToilet() {
//    println("\n--- Update Toilet ---")
//    listToilets()
//    if (toiletMemStore.findAll().isEmpty()) return
//
//    print("\nEnter ID of Toilet to update: ")
//    val id = readlnOrNull()?.toLongOrNull()
//
//    if (id != null && toiletMemStore.findOne(id) != null) {
//        print("Enter New Name: ")
//        val name = readlnOrNull()?.trim().orEmpty()
//        print("Enter New Description: ")
//        val description = readlnOrNull()?.trim().orEmpty()
//        print("Enter New Opening Hours: ")
//        val openingHours = readlnOrNull()?.trim().orEmpty()
//
//        if (name.isNotEmpty()) {
//            val updated = toiletMemStore.update(ToiletModel(id = id, name = name, description = description, openingHours = openingHours))
//            if (updated) println("Toilet updated successfully.")
//        } else {
//            println("Name cannot be empty. Update cancelled.")
//        }
//    } else {
//        println("Toilet with ID $id not found.")
//    }
//}
//
//fun deleteToilet() {
//    println("\n--- Delete Toilet ---")
//    listToilets()
//    if (toiletMemStore.findAll().isEmpty()) return
//
//    print("\nEnter ID of Toilet to delete: ")
//    val id = readlnOrNull()?.toLongOrNull()
//
//    if (id != null) {
//        val deleted = toiletMemStore.delete(id)
//        if (deleted) {
//            println("Toilet with ID $id deleted successfully.")
//        } else {
//            println("Toilet with ID $id not found.")
//        }
//    } else {
//        println("Invalid ID entered.")
//    }
//}
//
//fun searchToilet() {
//    println("\n--- Search Toilet ---")
//    print("Enter ID: ")
//    val id = readlnOrNull()?.toLongOrNull()
//
//    if (id != null) {
//        val toilet = toiletMemStore.findOne(id)
//        if (toilet != null) {
//            println("Found: ID: ${toilet.id} | Name: ${toilet.name} | Description: ${toilet.description} | Opening hours: ${toilet.openingHours}")
//        } else {
//            println("No toilet found with ID $id.")
//        }
//    } else {
//        println("Invalid ID entered.")
//    }
//}