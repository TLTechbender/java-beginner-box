# Java Calculator

A Basic ass calculator application built with Java Swing, featuring a clean UI inspired by iOS calculator design.

## Features

- **Basic Arithmetic Operations**: Addition, subtraction, multiplication, and division
- **Additional Functions**:
  - Percentage calculation (%)
  - Sign toggle (+/-)
  - Decimal point support
  - Clear/Reset (AC)
- **Clean Interface**: Color-coded buttons for easy identification
  - Orange: Operators (÷, ×, -, +, =)
  - Light gray: Functions (AC, +/-, %)
  - Dark gray: Numbers (0-9, .)

## Prerequisites

- Java Development Kit (JDK) 17 or higher
- A Java IDE (IntelliJ IDEA, Eclipse, VS Code) or command line and a Display utility to run GUI commands

## Installation

1. Clone the repository:

```bash
git clone simple-calculator
cd calculator
```

2. Compile the application:

```bash
javac Calculator.java
```

3. Run the application:

```bash
java Calculator
```

## Usage

### Basic Operations

1. Enter the first number using the number buttons
2. Press an operator (+, -, ×, ÷)
3. Enter the second number
4. Press = to see the result

### Functions

- **AC**: Clear all and reset calculator
- **+/-**: Toggle between positive and negative
- **%**: Convert current number to percentage (divide by 100)
- **.**: Add decimal point (only one per number)
