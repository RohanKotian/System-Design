# Strategy Design Pattern

## Overview
The **Strategy Pattern** is a behavioral design pattern that defines a family of algorithms, encapsulates each one, and makes them interchangeable at runtime.

It allows algorithms to vary independently of the clients that use them.

## Key Concepts
- **Strategy Interface:** Defines a common contract for all algorithms.
- **Concrete Strategies:** Implement different variations of the algorithm.
- **Context:** Maintains a reference to a strategy and delegates execution to it.

## Example
A payment system supporting multiple payment methods:
- Credit Card
- UPI
- PayPal

Each payment method implements a common `PaymentStrategy` interface, allowing the payment method to be changed without modifying the context.

## Benefits
- Follows the Open/Closed Principle.
- Promotes composition over inheritance.
- Eliminates complex conditional logic.
- Makes algorithms easy to extend and replace.

## When to Use
Use the Strategy Pattern when multiple interchangeable algorithms or behaviors exist and the choice may vary at runtime.v