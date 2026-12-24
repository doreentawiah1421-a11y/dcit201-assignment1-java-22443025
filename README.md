# dcit201-assignment1-java-22443025

## Question 1: MoMoWallet

The wallet does not have a `setBalance()` method because balance changes must
go through deposit, withdrawal, or transfer methods that validate each
transaction. It also does not have a `getPin()` method because callers should
not be able to read the PIN. Exposing either would weaken encapsulation and
could allow unauthorized changes or reveal a private credential.

If `balance` were public, any code could change it directly, for example by
setting it to a negative value or increasing it without making a deposit. This
would bypass the wallet's rules and make its transaction history unreliable.

Compile and run the demonstration with:

```sh
javac MoMoWallet.java WalletTest.java
java WalletTest
```

## Vehicle inheritance

Class hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

`Vehicle.getRegistrationNumber()` is `final`, so attempting to override it in
`Taxi` produces this compiler error:

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

The compiler prevents the override because `final` declares that subclasses
must use the inherited method unchanged. This keeps access to the registration
number consistent throughout the vehicle hierarchy.

Compile and run the vehicle demonstration with:

```sh
javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java
java VehicleTest
```

## Employee payroll polymorphism

Compile and run the payroll demonstration with Java 16 or later (for pattern
matching with `instanceof`):

```sh
javac Employee.java HourlyEmployee.java CommissionEmployee.java Intern.java Payroll.java PayrollTest.java
java PayrollTest
```

`Payroll.calculateBonus(Employee)` and
`Payroll.calculateBonus(Employee, double)` demonstrate **compile-time
polymorphism**: Java selects the overload based on the arguments at the call
site.

**Run-time polymorphism** is shown by overridden `calculatePay()` and
`getRole()` methods. In particular, `Employee.toString()` calls these methods
rather than reading the base class's salary or role directly. When the loop
visits an `Employee[]`, each element still refers to its actual subclass
object, so Java dispatches those calls to that object's overrides. Thus an
hourly worker prints the hourly role and pay, a commission employee prints
commission pay, and the intern prints the inherited stipend with the intern
role.

## Notifications: abstraction and interfaces

Compile and run the notification demonstration with Java 16 or later (for
pattern matching with `instanceof`):

```sh
javac Notification.java Schedulable.java SmsNotification.java EmailNotification.java PushNotification.java NotificationService.java NotificationTest.java
java NotificationTest
```

Trying to instantiate `Notification` directly in `main`, for example with
`new Notification("0241234567", "Hello")`, gives this compiler error:

```text
Notification is abstract; cannot be instantiated
```

`Notification` is an abstract class because all channels share recipient and
message data and the common `send()` behavior, while each concrete channel
must implement its own channel name, recipient validation, and cost.
`Schedulable` is an interface because scheduling is an optional capability:
SMS and email can implement it, while push notifications do not. An interface
lets the service schedule any notification that supports that capability
without requiring every notification type to be schedulable.