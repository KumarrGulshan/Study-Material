# Liskov Substitution Principle (LSP)

## 1. The Rule
Anywhere the code uses a parent type, I should be able to put in a child type and everything must still work, with no surprises and no crashes. This is the rule developers break the most.

## 2. What Goes Wrong When Broken
If a child class inherits from a parent but throws an exception or fails for methods it cannot support, code that expects the parent type will crash unexpectedly when given the child type.

## 3. The Example
- **Before (`LSPViolated`):** An `Account` interface with `deposit` and `withdraw`. `SavingAccount` and `CurrentAccount` work fine. `FixedTermAccount` also has to implement `withdraw`, but withdrawing is not allowed, so it throws an exception. Swapping it in breaks the client.
- **Wrong Fix (`LSPFollowedWrongly`):** The client checks with `instanceof` and skips fixed-term accounts. This hides the crash but forces the client to know about one special account. Every new restricted account means editing the client again, so it breaks the Open and Closed rule.
- **Right Fix (`LSPFollowed`):** Split the interfaces. `DepositOnlyAccount` has `deposit`. `WithdrawableAccount` extends `DepositOnlyAccount` and adds `withdraw`. `SavingAccount` and `CurrentAccount` implement `WithdrawableAccount`. `FixedTermAccount` implements only `DepositOnlyAccount`, so it never promises a withdraw it cannot do.

## 4. One Thing to Remember
Liskov is more than inheriting methods. A child class must be a safe replacement for its parent anywhere the parent is used.

## Common Mix-Ups
- The L in SOLID stands for Liskov Substitution, not "less scope substitution."
