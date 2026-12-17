# Role-Based Access Control (RBAC) & API Security in Express.js

Comprehensive notes covering authorization, role-based access control, input validation, sanitization, mass assignment prevention, and rate limiting in Node.js/Express applications.

---

## 1. Authentication vs. Authorization

Understanding the core distinction between verifying identity and checking permissions:

| Concept | Authentication (`authMiddleware.js`) | Authorization (`authorize.js`) |
| :--- | :--- | :--- |
| **Question** | Who are you? | What can you do? |
| **Action** | Login with email and password | Check the user's role/permissions |
| **Verification** | Verified using [`JWT`] tokens | Enforced using permissions and middleware |

---

## 2. Role-Based Access Control (RBAC)

### A. User Schema Configuration
In [`models/User.js`](models/User.js), add the `role` field using an `enum` to prevent invalid values during Mongoose validation:

```javascript
role: {
  type: String,
  enum: ["USER", "ADMIN"],
  default: "USER",
}
```
> **Security Tip:** Never allow users to choose their own role during public registration. Assign default roles server-side.

### B. Role-Checking Middleware
Create [`middleware/authorize.js`](middleware/authorize.js) to accept a list of permitted roles:

```javascript
module.exports = (...allowedRoles) => {
  return (req, res, next) => {
    if (!req.user) {
      return res.status(401).json({
        message: "Authentication required",
      });
    }

    if (!allowedRoles.includes(req.user.role)) {
      return res.status(403).json({
        message: "You do not have permission",
      });
    }

    next();
  };
};
```

### C. Protecting Routes
In [`routes/userRoutes.js`](routes/userRoutes.js), apply [`authMiddleware`]followed by [`authorize("ADMIN")`]:

```javascript
const express = require("express");
const router = express.Router();

const authMiddleware = require("../middleware/authMiddleware");
const authorize = require("../middleware/authorize");

// Any authenticated user
router.get("/profile", authMiddleware, (req, res) => {
  res.json({ user: req.user });
});

// Admin only route
router.delete(
  "/:id",
  authMiddleware,
  authorize("ADMIN"),
  async (req, res, next) => {
    try {
      const User = require("../models/User");
      const user = await User.findByIdAndDelete(req.params.id);

      if (!user) {
        return res.status(404).json({ message: "User not found" });
      }

      res.json({ message: "User deleted successfully" });
    } catch (error) {
      next(error);
    }
  }
);

module.exports = router;
```

### D. Request Execution Flow
1. Incoming request hits the endpoint.
2. [`authMiddleware`] verifies the [`JWT`] and attaches user details (including [`role`]) to [`req.user`].
3. [`authorize("ADMIN")`] checks if the role is permitted.
4. Controller logic executes (`Delete user handler`).

### E. HTTP Status Codes
- **401 Unauthorized**: Request lacks valid authentication credentials.
- **403 Forbidden**: User is authenticated but lacks permission for the action.
- **404 Not Found**: The requested resource does not exist.

---

## 3. API Validation, Sanitization & Security

### A. Validation vs. Sanitization

| Concept | Purpose | Example |
| :--- | :--- | :--- |
| **Validation** | Checks whether data is acceptable | Email format must be valid |
| **Sanitization** | Normalizes or cleans incoming data | Trim whitespace from a name |

### B. Using [`express-validator`](Languages/javascript/express_rbac_and_security.md:123)
Install package:
```bash
npm install express-validator
```

Create [`validators/userValidators.js`](validators/userValidators.js):
```javascript
const { body } = require("express-validator");

const validateUser = [
  body("name")
    .trim()
    .isLength({ min: 2 })
    .withMessage("Name must contain at least 2 characters"),

  body("email")
    .trim()
    .isEmail()
    .withMessage("Enter a valid email address")
    .normalizeEmail(),

  body("age")
    .optional()
    .isInt({ min: 0, max: 120 })
    .withMessage("Age must be between 0 and 120"),
];

module.exports = { validateUser };
```

### C. Handling Validation Errors
Create [`middleware/validateRequest.js`](middleware/validateRequest.js):
```javascript
const { validationResult } = require("express-validator");

module.exports = (req, res, next) => {
  const errors = validationResult(req);

  if (!errors.isEmpty()) {
    return res.status(400).json({
      message: "Validation failed",
      errors: errors.array(),
    });
  }

  next();
};
```

### D. Preventing Mass Assignment
Instead of blindly saving `User.create(req.body)` (which could allow a malicious user to inject `"role": "ADMIN"`), **allowlist permitted fields**:

```javascript
const { name, email, password } = req.body;

const user = await User.create({
  name,
  email,
  password,
});
```

For updates:
```javascript
const { name, age } = req.body;

const updatedUser = await User.findByIdAndUpdate(
  req.params.id,
  { name, age },
  { new: true, runValidators: true }
);
```

### E. Rate Limiting
Install package:
```bash
npm install express-rate-limit
```

Configure in [`server.js`](server.js):
```javascript
const rateLimit = require("express-rate-limit");

const loginLimiter = rateLimit({
  windowMs: 15 * 60 * 1000,
  limit: 10,
  standardHeaders: "draft-8",
  legacyHeaders: false,
  message: {
    message: "Too many login attempts. Try again later.",
  },
});

app.use("/auth/login", loginLimiter);
```

---

## 4. Five Security Rules to Remember

1. Never trust incoming request data.
2. Never store plaintext passwords.
3. Never expose passwords, password hashes, or secrets in API responses.
4. Never allow users to assign their own admin role.
5. Use HTTPS, secure configuration, and maintained dependencies in production.
