# DCIT 201 Assignment 1 - Java

**Full name:** SARPONG DENTEH

**Student ID:** 22471728
**Public repository:** https://github.com/Sarpong-Denteh/dcit201-assignment1-java-22471728

The code uses pattern matching for `instanceof`, so use JDK 16 or newer (JDK 17 or newer is recommended). Each question is independent and has no package declaration.

## Running the questions

From the corresponding question folder, compile and run its test:

```text
cd q1-encapsulation
javac *.java
java WalletTest
```

```text
cd q2-inheritance
javac *.java
java VehicleTest
```

```text
cd q3-polymorphism
javac *.java
java PayrollTest
```

```text
cd q4-abstraction
javac *.java
java NotificationTest
```

The `.gitignore` excludes generated `.class` files.

## Question 1: Encapsulation

### Actual output

```text
Valid deposit: true
Invalid deposit: false
Wrong-PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Transfer to self: false
Transfer to null: false
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN change with wrong old PIN: false
PIN change with invalid new PIN: false
PIN change: true
Invalid phone caught: true
Invalid PIN caught: true
Ama Mensah (024****567): GHS 6500.00
Kojo Asante (055****543): GHS 300.00
Ama transactions: 4
Kojo transactions: 1
```

### README answer

There is no `setBalance()` because it would allow callers to bypass the wallet's deposit, withdrawal, PIN, balance, and daily-limit rules. There is no `getPin()` because returning a credential would expose private authentication data. If `balance` were public, any code could change it directly, including setting it negative or creating money without a valid transaction.

## Question 2: Inheritance

### Actual output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Legon - Madina | 20 km fare: GHS 26.00
Reg: GT-5678-24 | Capacity: 4 | A/C: Yes | 20 km fare: GHS 50.40
Reg: GW-9012-24 | Capacity: 50 | Company: Intercity Express | 20 km fare: GHS 50.00
Reg: GV-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km fare: GHS 75.00
```

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Attempting to override `getRegistrationNumber()`

`Vehicle.getRegistrationNumber()` is declared `final`. For example, placing this method in `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "replacement";
}
```

The compiler reports:

```text
/tmp/BadTaxi.java:3: error: getRegistrationNumber() in BadTaxi cannot override getRegistrationNumber() in Vehicle
    @Override public String getRegistrationNumber() { return "replacement"; }
                            ^
  overridden method is final
1 error
```

The `final` modifier prohibits subclasses from replacing this method, so the registration number getter stays consistent for every vehicle type.

## Question 3: Polymorphism

### Actual output

```text
ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3000.00
ID: ST002 | Name: Kojo Asante | Role: Hourly | Pay: GHS 3500.00
ID: ST003 | Name: Abena Owusu | Role: Commission | Pay: GHS 2500.00
ID: ST004 | Name: Yaw Boateng | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 10200.00
Default bonus (10%): GHS 300.00
Custom bonus (15%): GHS 450.00
Ama Mensah is on a fixed amount of GHS 3000.00.
Kojo Asante worked 170.0 hours.
Abena Owusu sold GHS 10000.00.
Yaw Boateng is on a fixed amount of GHS 1200.00.
```

### README answer

Compile-time polymorphism is shown by the two overloaded `calculateBonus` methods: the compiler selects one from the argument list. Run-time polymorphism is shown when an `Employee` reference invokes overridden `calculatePay()` or `getRole()` methods. Each object has its own class at runtime, so Java dispatches to that class's implementation even though the array's declared element type is `Employee`. The bonus percentage argument is expressed as a number such as `15.0` for 15 percent.

## Question 4: Abstraction

### Actual output

```text
SMS to 0241234567: "Your class starts at 10." | Cost: GHS 0.05
Email to student@ug.edu.gh: "Your assignment is due soon." | Cost: GHS 0.00
Push to tok_12345678: "A new notice is available." | Cost: GHS 0.00
Failed: invalid recipient for SMS.
Failed: invalid recipient for Email.
Failed: invalid recipient for Push.
SMS to 0207654321: "This SMS has more than 160 cha..." | Cost: GHS 0.10
Total valid notification cost: GHS 0.15
Scheduled SMS to 0241234567 at 2026-12-21 09:00.
Scheduled Email to student@ug.edu.gh at 2026-12-21 09:00.
Scheduled SMS to 0207654321 at 2026-12-21 09:00.
```

### Attempting `new Notification(...)`

`Notification` is abstract, so it cannot be instantiated. For example:

```java
new Notification("0241234567", "Hello");
```

The compiler reports:

```text
/tmp/BadNotification.java:2: error: Notification is abstract; cannot be instantiated
    void test() { new Notification("0241234567", "Hello"); }
                  ^
1 error
```

`Notification` is an abstract class because SMS, email, and push share recipient/message state and a common `send()` implementation, while each channel supplies its own validation, name, and cost. `Schedulable` is an interface because scheduling is an optional capability shared by SMS and email but not push notifications.

## AI use

I used an AI assistant to help draft and review the code and README. I reviewed the generated work and am responsible for understanding, testing, and explaining every line before submission.
