# My First Project with Kotlin

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen)](https://img.shields.io/badge/build-passing-brightgreen)
[![License](https://img.shields.io/badge/license-MIT-blue)](https://img.shields.io/badge/license-MIT-blue)

A comprehensive Kotlin learning project from Hyperskill that teaches fundamental programming concepts through building a practical shop accounting tool.

## 📋 Project Overview

This project simulates being the owner of a small corner shop. You'll build a simple accounting tool that calculates net income by tracking earnings from various products and subtracting expenses. Through this hands-on project, you'll learn essential Kotlin programming concepts and best practices.

### 🎯 Learning Objectives

- Kotlin syntax and basic programming constructs
- Input/output operations with Scanner
- Basic arithmetic operations and calculations
- Program structure and organization
- Exception handling and error management
- Object-oriented programming with classes and constructors
- Function parameters with default arguments

## 🏗️ Project Structure

```
├── My First Project with Kotlin/     # Main project stages
│   ├── Print the prices/           # Stage 1: Display product earnings
│   ├── Measuring total income/     # Stage 2: Calculate total income
│   └── Calculate net income/       # Stage 3: Final accounting tool
├── Topics/                         # Kotlin concept lessons
│   ├── Constructors/               # Learn about class constructors
│   ├── Default arguments/          # Function parameters with defaults
│   └── Taming exceptions/          # Exception handling in Kotlin
├── task/                           # Final project implementation
│   └── src/first_project/Main.kt   # Complete accounting tool
├── util/                           # Utility functions
├── build.gradle                    # Gradle build configuration
└── settings.gradle                 # Gradle settings
```

## 🚀 Features

The final accounting tool provides:

- **Product Earnings Display**: Shows earnings for each product category
- **Total Income Calculation**: Automatically sums all product earnings
- **Expense Tracking**: Records staff and other operational expenses
- **Net Income Calculation**: Computes profit after expenses
- **Interactive Input**: User-friendly console interface

### Sample Output

```
Earned amount:
Bubblegum: $202
Toffee: $118
Ice cream: $2250
Milk chocolate: $1680
Doughnut: $1075
Pancake: $80

Income: $5405
Staff expenses: 2000
Other expenses: 205
Net income: $3200
```

## 🛠️ Setup and Installation

### Prerequisites

- Java 8 or higher
- Gradle (wrapper included)

### Building the Project

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd "My First Project with Kotlin"
   ```

2. Build the project:
   ```bash
   ./gradlew build
   ```

3. Run the main application:
   ```bash
   ./gradlew run
   ```

### Running Tests

```bash
./gradlew test
```

## 📚 Topics Covered

### Constructors
- Creating and using class constructors
- Primary and secondary constructors
- Constructor parameters and initialization

### Default Arguments
- Function parameters with default values
- Flexible function calls
- Parameter overloading alternatives

### Exception Handling
- Try-catch blocks in Kotlin
- Handling runtime exceptions
- Safe type conversions
- Error recovery strategies

## 🤝 Contributing

We welcome contributions! Please see our [CONTRIBUTING.md](CONTRIBUTING.md) for details on:

- Development setup
- Code style guidelines
- Testing requirements
- Pull request process

## 📖 Code of Conduct

Please review our [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md) for expected behavior and community guidelines.

## 🔒 Security

For security-related issues, please see our [SECURITY.md](SECURITY.md).

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👤 Author

Mateusz Piotrowski

---

*This project is part of the Hyperskill Kotlin learning track. Complete all stages to earn your certificate and demonstrate your Kotlin programming skills!*
