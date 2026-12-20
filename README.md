# Low-Level Design: SOLID and Design Patterns in Java

Each design pattern has its own folder with **runnable Java code** and a **theory note** (`*Theory.md`) that explains when and why to use it.

## How to run

```bash
javac -d out $(find src -name "*.java")
java -cp out DesignPattern.Creational.Singleton.SingletonDemo
```

Or open in IntelliJ (mark `src` as the sources root) and run any `*Demo` class.

## Contents

### SOLID principles: `src/SOLID/`
An order placement system refactored so that each class has one job (`OrderProcessor`, `OrderRepository`, `OrderPrinter`) and payments are pluggable through the `PaymentMethod` interface (`CreditCardPayment`, `PayPalPayment`).

### Creational patterns: how objects are created

| Pattern | Folder | Run | Example used |
|---|---|---|---|
| Singleton | `Creational/Singleton` | `SingletonDemo` | Eager, lazy, synchronized, double-checked locking, Bill Pugh, and how to break a singleton |
| Factory | `Creational/Factory` | `FactoryPatternDemo` | Email / SMS / push notifications |
| Factory Method | `Creational/FactoryMethod` | `FactoryMethodDemo` | PDF and Word documents |
| Abstract Factory | `Creational/AbstractFactory` | `AbstractFactoryDemo` | Classic vs luxury cars and bikes |
| Builder | `Creational/Builder` | `BuilderPatternDemo` | Building a `Computer` with optional parts |
| Prototype | `Creational/Prototype` | `PrototypePatternDemo` | Cloning shapes |
| Object Pool | `Creational/ObjectPool` | `ObjectPoolDemo` | Reusing expensive objects |

### Structural patterns: how objects are composed

| Pattern | Folder | Run | Example used |
|---|---|---|---|
| Decorator | `Structural/Decorator` | `PizzaDemo` | Adding toppings to a pizza |
| Proxy | `Structural/Proxy` | `ProxyDesignPattern` | Access control in front of an employee DAO |

### Behavioural patterns: how objects talk to each other

| Pattern | Folder | Run | Example used |
|---|---|---|---|
| Strategy | `Behavioural/Strategy` | `StrategyPatternDemo` | Vehicles with interchangeable drive strategies |
| Observer | `Behavioural/Observer` | `NotifyMeDemo` | Email / SMS alerts when a product is back in stock |
| Chain of Responsibility | `Behavioural/ChainOfResponsibility` | `Demo` | Info → debug → error log processors |

## Suggested order
SOLID → Singleton → Factory → Strategy → Observer → Decorator → Builder → the rest.
