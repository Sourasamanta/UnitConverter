# Unit Converter — Android (Kotlin | Jetpack Compose) {apk file available}

A **production-style Android application** built using **Kotlin** and **Jetpack Compose (Material 3)** that performs accurate **length unit conversions** with safe numeric input handling, deterministic logic, and a modern, state-driven UI.

---

## Overview

This project demonstrates **core Android engineering skills** expected of a modern Android developer, including:

- **Declarative UI development** using Jetpack Compose
- **State-driven rendering** with `remember` and immutable UI updates
- **Pure business logic separation** for unit conversion
- **Material 3 theming and component usage**
- **User-safe input processing** and output formatting

The application focuses on **clarity, correctness, and maintainability**, rather than feature bloat.


## Problem Statement

Many small Android utilities suffer from:
- unsafe numeric parsing leading to crashes
- inconsistent rounding and unreadable output
- UI logic tightly coupled with business logic

This project addresses those issues by:
- isolating conversion logic in a **pure Kotlin function**
- enforcing **input hygiene** before state mutation
- formatting results for **human-readable display**
- using **Compose best practices** for layout and state management

---

## Key Features

- **Real-time unit conversion** with automatic recomposition
- Supports **metric and imperial length units**:
  - Meter, Centimeter, Millimeter, Kilometer, Inch, Foot, Yard, Mile
- **Two-way conversion** via explicit unit-to-unit mapping
- **Unit swap action** for improved UX
- **Safe numeric input pipeline** (prevents invalid decimals and symbols)
- **Deterministic output formatting** (rounded, trimmed, no trailing noise)
- **Material 3 UI** with cards, tonal surfaces, and a modern top app bar
- **Edge-to-edge layout** using `Scaffold` and `enableEdgeToEdge()`

---

## Conversion Model (Business Logic)

The conversion engine follows a predictable and testable model:

```text
ConvertedValue = InputValue × ConversionFactor(FromUnit, ToUnit)
````

* Conversion factors are defined explicitly
* No hidden state or implicit normalization
* Easy to extend or refactor into a base-unit system

---

## Android-Specific Implementation Highlights

* **Compose State Management**

  * `remember { mutableStateOf(...) }` for UI-driven state
  * Stateless composables where possible

* **Input Safety**

  * Sanitized input before parsing (`toDoubleOrNull`)
  * Prevents crashes due to malformed numeric strings

* **UI Architecture**

  * Clear separation between:

    * UI (Compose)
    * Logic (conversion + formatting helpers)

* **Material 3 Theming**

  * Centralized theme definition
  * Consistent use of `colorScheme`, typography, and elevation

---

## Tech Stack

* **Language:** Kotlin
* **UI:** Jetpack Compose
* **Design System:** Material 3
* **Platform:** Android

---

## Installation

### Requirements

* Android Studio (latest stable)
* Android SDK
* Emulator or physical device

### Build & Install

```bash
./gradlew clean assembleDebug
./gradlew installDebug
```

---

## Usage

1. Launch the app.
2. Select the **From** unit.
3. Select the **To** unit.
4. Enter a numeric value.
5. View the converted result instantly.
6. Use **Swap** to reverse units.
7. Use **Reset** to clear all state.

---

## Test Cases / Examples

### Test Case 1 — Meter → Centimeter

**Input**

* From: Meter
* To: Centimeter
* Value: `2.5`

**Return Value:** `100.0`
**Result:** `250 Centimeter`

---

### Test Case 2 — Inch → Centimeter

**Input**

* From: Inch
* To: Centimeter
* Value: `10`

**Return Value:** `2.54`
**Result:** `25.4 Centimeter`

---

### Test Case 3 — Mile → Kilometer

**Input**

* From: Mile
* To: Kilometer
* Value: `3`

**Return Value:** `1.60934`
**Result:** `4.828 Kilometer` (rounded)

---

### Test Case 4 — Invalid Input Handling

**User Input:** `12..3a-4`
**Sanitized Value:** `12.34`
**Outcome:** Conversion proceeds safely without UI crash

---

## Screenshots & Demo

### UX Screenshot
<p align="center">
  <img 
    src="https://github.com/Sourasamanta/ScreenShots/blob/main/UnitConverter/UnitConverterUx.jpeg"
    width="240"
    alt="Unit Converter UX Screenshot"
  />
</p>

### Demo Walkthrough
<p align="center">
  <img 
    src="https://github.com/Sourasamanta/ScreenShots/blob/main/UnitConverter/UnitConverterDemo.gif"
    width="240"
    alt="Unit Converter Demo Walkthrough"
  />
</p>

---

## Limitations

* Conversion logic uses explicit conditional mappings (not yet normalized to a base unit).
* Only **length conversions** are supported in the current version.
* No automated unit or UI tests included yet.
* Extremely large values may require stricter formatting rules.
* Unit selection is not categorized (metric vs imperial).

---

## Roadmap

* Normalize conversions via **base-unit abstraction**
* Add support for **temperature, weight, volume, and speed**
* Introduce **unit and UI tests**
* Improve formatting consistency across all numeric ranges
* Add accessibility improvements (TalkBack, larger text support)

---

## Contributing

Contributions are welcome.
Fork the repository, create a feature branch, and submit a pull request with a clear explanation of changes.

---

## License

This project is licensed under the **MIT License**.
