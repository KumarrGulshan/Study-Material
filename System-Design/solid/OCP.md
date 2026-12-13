# Open and Closed Principle (OCP)

## 1. The Rule
A class should be open for extension but closed for modification. To add a feature, write new code (for example a new class) instead of editing code that already works.

## 2. What Goes Wrong When Broken
If your storage class has `if-else` or `switch` statements for SQL, MongoDB, and files, every new storage type requires editing existing working code. This risks breaking existing features.

## 3. The Example
- **Before (`OCPViolated`):** The storage class has separate methods for SQL, MongoDB, and file saving inside one big class [`OCPViolated`](System-Design/solid/ocp/OCPViolated.java). Every new storage type means editing this class again.
- **After (`OCPFollowed`):** Create a [`Persistence`](System-Design/solid/ocp/Persistence.java) interface with one `save` method that takes the cart. [`SQLPersistence`](System-Design/solid/ocp/SQLPersistence.java), [`MongoPersistence`](System-Design/solid/ocp/MongoPersistence.java), and [`FilePersistence`](System-Design/solid/ocp/FilePersistence.java) each implement it. The code that saves depends on the [`Persistence`](System-Design/solid/ocp/Persistence.java) interface, so new storage types are added as new classes only.

## 4. One Thing to Remember
Depend on interfaces or abstract types so you can plug in new behaviors without changing existing code.
