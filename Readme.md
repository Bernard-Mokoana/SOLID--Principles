# SOLID Principles in Java

This repository contains small Java examples for four of the SOLID object-oriented design principles:

- **S — Single Responsibility Principle**
- **O — Open/Closed Principle**
- **L — Liskov Substitution Principle**
- **D — Dependency Inversion Principle**

Each folder is an independent, console-based example. The classes demonstrate the principle through minimal code and can be compiled and run with the JDK.

## Repository structure

```text
SRP/
  Main.java
OCP/
  Main.java
LSP/
  Main.java
DIP/
  Main.java
```

## Examples

### Single Responsibility Principle (SRP)

The `SRP` example separates a bakery scenario into classes with distinct responsibilities:

- `BreadBaker` handles bread baking.
- `InventoryManager` handles inventory.
- `CustomerService` handles customer service.

Each class has a focused method, and `Main` coordinates the example.

### Open/Closed Principle (OCP)

The `OCP` example represents payments through an abstract `Payment` class.

- `CreditCard` implements payment by credit card.
- `Paypal` implements payment through PayPal.
- `ProcessPayment` accepts a `Payment` object and does not need to know the concrete payment type.

New payment methods can be added by implementing `Payment` instead of changing the payment-processing logic.

### Liskov Substitution Principle (LSP)

The `LSP` example uses an abstract `Shape` class with an `area()` method.

- `Rectangle` calculates area as width multiplied by height.
- `Square` calculates area as the side multiplied by itself.
- `printArea` works with either shape through the `Shape` abstraction.

Because both subclasses preserve the behavior expected from `Shape`, they can be substituted wherever a `Shape` is accepted.

### Dependency Inversion Principle (DIP)

The `DIP` example introduces an `IVersionControl` abstraction:

- `GitVersionControl` provides the Git implementation.
- `DevelopmentTeam` depends on `IVersionControl`, not on a concrete implementation.
- `Main` creates the Git implementation and injects it into `DevelopmentTeam`.

This allows the development team to use another version-control implementation by supplying a class that implements `IVersionControl`.

## Requirements

- Java Development Kit (JDK) 8 or newer
- A terminal or command prompt

## Compile and run

Run each example from the repository root. For example:

```bash
cd SRP
javac *.java
java Main
```

The other examples use the same pattern:

```bash
cd OCP
javac *.java
java Main

cd ../LSP
javac *.java
java Main

cd ../DIP
javac *.java
java Main
```

The repository also includes generated `.class` files alongside the source files in several examples.