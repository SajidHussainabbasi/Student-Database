# 🎓 Student Database (Serialization)

## 🧩 Description

A simple **Java console application** that allows users to create, view, and save student records using **object serialization**.  
It demonstrates how to store Java objects (students) into a file and retrieve them later through **serialization** and **deserialization**.  
The program automatically loads the previously saved students on startup and lets users add more students easily.

---

## 💡 Concepts Used

- `ObjectOutputStream` and `ObjectInputStream` for serialization and deserialization
- `ArrayList<Student>` for storing multiple Student objects
- `Serializable` interface for making the `Student` class serializable
- File handling with `students.ser` as the serialized data file
- `try-with-resources` for automatic resource management
- Exception handling for corrupted files or class mismatches
- Simple, menu-driven console interface

---

## ⚙️ Features

✅ Create and manage a list of students  
✅ Each student contains a **name**, **ID**, and **grade**  
✅ Serialize all students to a file (`students.ser`)  
✅ Automatically load the last saved students on startup  
✅ Handles corrupted or outdated files gracefully  
✅ Simple, interactive text-based menu system  
✅ Demonstrates Java object serialization in a practical example

---

## 🧑‍💻 Developed By

**Name:** Sajid Hussain  
**Project:** 🎓 Student Database (Serialization)  
**Language:** ☕ Java  
**Date:** 17 October 2025
