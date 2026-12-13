# Interface Segregation Principle (ISP)

## 1. The Rule
No class should be forced to write methods it does not use. Many small, focused interfaces are better than one big interface.

## 2. What Goes Wrong When Broken
If an interface has too many methods, classes implementing it are forced to write empty methods or throw "not supported" errors for actions they cannot perform.

## 3. The Example
- **Before (`ISPViolated`):** One `Worker` interface with `work`, `eat`, and `sleep`. A robot worker is forced to write `eat` and `sleep`, which makes no sense, so it leaves them empty or throws errors.
- **After (`ISPFollowed`):** Split into `Workable`, `Eatable`, and `Sleepable`. Humans implement all three. Robots implement only `Workable`.
- *Note:* The bank account fix in Liskov Substitution uses the same idea of splitting interfaces.

## 4. One Thing to Remember
Keep interfaces small and specific to what clients actually need.
