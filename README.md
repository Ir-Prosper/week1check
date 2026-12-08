# Week 1 Check - Scoop Corner (Java)

**Name:** Prosper IRAKOZE  
**Course:** Java Track - Week 1 Individual Check  
**Package:** `ug.scoops`

This project shows what I can do on my own after Week 1: classes, inheritance, streams, and exceptions.

## What I built

### Task 1: Classes and objects - `Flavour.java`
A class with private fields `name` (String) and `price` (BigDecimal).
Constructor throws `IllegalArgumentException` if name is blank or price <= 0.
Only getters, no setters, so a flavour can't be changed after it's made.

**Run:** Right-click `Flavour` > Run  
**Output:**
Vanilla costs 2000

**Why private + no setter?**
Private stops other code changing it by accident. No setter means once a flavour is made, its price can't be secretly changed later.

### Task 2: Inheritance - `Serving.java`, `Cone.java`, `Tub.java`
`Serving` is abstract because it doesn't know its own price. `Cone` is 3000, `Tub` is 7000.
`Tub` extends `Serving` and overrides `price()`.

**Run:** Right-click `ServingMain` > Run  
**Output:**
Cone costs 3000
Tub costs 7000

**Why abstract?** If you tried `new Serving("Bowl")`, Java would stop you because there's no price to give it.
**What if Tub has no price()?** IntelliJ says: "Tub must implement abstract method price()".

### Task 3: Collections and streams - `OrdersMain.java`
Used streams, not loops. Filtered only PAID orders, mapped to total, reduced to sum. Grouped by status to count.

**Run:** Right-click `OrdersMain` > Run  
**Output:**
Paid total: 25000
Orders by status: {NEW=1, PAID=3, CANCELLED=1}


**Why BigDecimal not double?** Double is not exact for money - 0.1 + 0.2 becomes 0.30000000000000004. BigDecimal keeps cents exact.

### Task 4: Exceptions - `Customer.java`, `CustomerMain.java`
`Customer` is a record. Its compact constructor throws `IllegalArgumentException` with message "Customer name must not be blank" if name is blank. Main uses try-catch so program doesn't crash.

**Run:** Right-click `CustomerMain` > Run  
**Output:**
Could not create customer: Customer name must not be blank
Program still running

**Checked or unchecked?** Unchecked. Java doesn't force me to catch it, I choose to.
**Why check in constructor?** If I check later, a bad Customer can already be floating around. If I stop it in the constructor, a bad Customer can never even be born.

## How to run
1. Open in IntelliJ
2. Make sure JDK is set
3. Right-click any Main class > Run

## About Me

**Confidence on my own:**
- Writing a class with private fields and a constructor: With help
- Inheritance, abstract classes and interfaces: With help
- Lists, maps and streams: With help
- Exceptions and validation: With help
