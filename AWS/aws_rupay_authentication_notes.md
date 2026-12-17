# AWS Account Authentication & RuPay Card Troubleshooting Notes

## Overview
Issues when attempting to verify or authenticate an Amazon Web Services (AWS) account using a RuPay card during billing setup or account verification.

---

## 1. Common Reasons for RuPay Card Rejection on AWS

### A. International Transactions Disabled
* **Cause:** AWS processes charges internationally. Many RuPay debit cards have international online transactions turned off by default.
* **Solution:** Open your bank app or internet banking portal and enable:
  * International usage
  * Online transactions
  * E-commerce transactions

### B. Card Acceptance & Network Restrictions
* **Cause:** AWS primarily accepts major international credit and debit card networks such as Visa, Mastercard, and American Express. Some domestic-only RuPay cards are not supported for international recurring billing.
* **Solution:** Switch to an accepted network card (Visa/Mastercard) if RuPay fails.

### C. Insufficient Balance for Verification Charge
* **Cause:** AWS performs a small temporary authorization charge (typically ₹1 to ₹150) to verify account validity and currency conversion.
* **Solution:** Ensure sufficient balance is maintained in the account.

### D. Bank-Level Transaction Blocking
* **Cause:** Banks may flag or block foreign transactions or recurring subscription mandates without prior authorization.
* **Solution:** Contact bank support and explicitly verify: *"Is my RuPay card enabled for international online transactions and recurring payments?"*

---

## 2. Actionable Steps
1. Enable international transactions in your bank app.
2. Try an alternative card (Visa or Mastercard).
3. Use a family member's card (with permission).
4. Contact AWS Billing Support if the card meets all criteria but is still rejected.
5. Capture exact error messages or screenshots to diagnose specific gateway rejection codes.

---

## 3. AWS CLI & Service Management Commands
To check and verify AWS account access and services once authentication succeeds, use the following CLI commands:

### Verify AWS Identity / Authentication
```bash
aws sts get-caller-identity
```

### Check Billing and Account Status
```bash
aws support describe-cases
```

### List Active AWS Services & Regions
```bash
aws ec2 describe-regions --all-regions
```

### Test AWS S3 Service Connection
```bash
aws s3 ls
```
