# 🧮 Marwan Calculator

A robust, user-friendly Java console calculator with input validation and error handling.

## 📋 Table of Contents
- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Usage](#usage)
- [Code Structure](#code-structure)
- [Error Handling](#error-handling)
- [Example Run](#example-run)
- [Future Improvements](#future-improvements)
- [Author](#author)

## ✨ Features

- **Basic Arithmetic Operations**
  - Addition (+)
  - Subtraction (-)
  - Multiplication (*)
  - Division (/)

- **Input Validation**
  - Handles invalid number inputs gracefully
  - Validates operation characters (only +, -, *, / allowed)
  - Prevents division by zero with custom error message

- **User-Friendly Interface**
  - Clear prompts and error messages
  - Continuous calculation mode
  - Easy exit option (press -1)

## 💻 Requirements

- Java 8 or higher
- Calculator class with the following static methods:
  - `add(double a, double b)`
  - `sub(double a, double b)`
  - `multiply(double a, double b)`
  - `division(double a, double b)`

## 🔧 Installation

1. **Clone or download the project files**

2. **Ensure you have the Calculator class** in the same directory:
   ```bash
   Calculator/
   ├── Main.java
   └── Calculator.java