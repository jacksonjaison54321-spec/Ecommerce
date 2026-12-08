# E-Commerce Website – Automation Testing Test Cases

## 1. Project Information

- **Project Name:** E-Commerce Website Testing
- **Website URL:** https://teststore.automationtesting.co.uk/
- **Automation Script:** Handsonwebsite.java
- **Testing Type:** Functional Testing
- **Testing Approach:** Automation Testing
- **Programming Language:** Java
- **Automation Tool:** Selenium WebDriver
- **Browser:** Google Chrome

---

## 2. Test Cases – Registration Module

| TC ID | Test Scenario | Test Steps | Expected Result |
|---|---|---|---|
| TC001 | Verify registration page | Open the registration page URL | Registration page should load successfully |
| TC002 | Verify browser window maximization | Open the website and maximize the browser | Browser window should be maximized |
| TC003 | Verify gender selection | Click the gender radio button | Gender option should be selected |
| TC004 | Verify first name field | Enter a valid first name | First name should be entered successfully |
| TC005 | Verify last name field | Enter a valid last name | Last name should be entered successfully |
| TC006 | Verify email field | Enter a valid email address | Email address should be accepted |
| TC007 | Verify password field | Enter a valid password | Password should be entered successfully |
| TC008 | Verify show password functionality | Click the show password button | Password should become visible |
| TC009 | Verify customer opt-in checkbox | Click the opt-in checkbox | Checkbox should be selected |
| TC010 | Verify GDPR consent checkbox | Click the GDPR checkbox | GDPR checkbox should be selected |
| TC011 | Verify newsletter checkbox | Click the newsletter checkbox | Newsletter checkbox should be selected |
| TC012 | Verify registration with valid details | Enter all mandatory valid details and submit | Customer account should be created successfully |
| TC013 | Verify registration with empty fields | Submit registration without entering mandatory details | Required field validation messages should appear |
| TC014 | Verify registration with invalid email | Enter an invalid email address and submit | Email validation message should appear |
| TC015 | Verify registration with existing email | Enter an already registered email and submit | Duplicate account registration should be prevented |
| TC016 | Verify password masking | Enter a password without clicking show password | Password should remain hidden |
| TC017 | Verify gender field selection | Select the available gender option | Selected gender should be retained during registration |

---

## 3. Test Cases – Logout Module

| TC ID | Test Scenario | Test Steps | Expected Result |
|---|---|---|---|
| TC018 | Verify sign-out link | Complete registration and check the account page | Sign-out link should be displayed |
| TC019 | Verify logout functionality | Click the Sign out link | User should be logged out successfully |
| TC020 | Verify redirection after logout | Click Sign out | User should be redirected to the appropriate page |
| TC021 | Verify login navigation after logout | Click the user account or sign-in link | Login page should open successfully |

---

## 4. Test Cases – Login Module

| TC ID | Test Scenario | Test Steps | Expected Result |
|---|---|---|---|
| TC022 | Verify login page navigation | Click the user account link | Login page should open successfully |
| TC023 | Verify login email field | Locate the email input field | Email input field should be displayed |
| TC024 | Verify login with valid credentials | Enter registered email and password and click Sign in | User should log in successfully |
| TC025 | Verify login with invalid email | Enter an unregistered email and valid-format password | Appropriate error message should appear |
| TC026 | Verify login with invalid password | Enter registered email and incorrect password | Login should be rejected |
| TC027 | Verify login with empty fields | Submit the login form without entering credentials | Validation messages should appear |
| TC028 | Verify login with valid email format | Enter a correctly formatted email address | Email should be accepted by the form |

---

## 5. Test Cases – Negative Testing

| TC ID | Test Scenario | Test Steps | Expected Result |
|---|---|---|---|
| TC029 | Verify registration with invalid first name | Enter invalid first name characters | Appropriate validation should appear if restricted |
| TC030 | Verify registration with invalid last name | Enter invalid last name characters | Appropriate validation should appear if restricted |
| TC031 | Verify registration with short password | Enter a password below the minimum length | Password validation message should appear |
| TC032 | Verify registration with missing mandatory details | Leave one required field empty and submit | Required field validation should appear |
| TC033 | Verify registration with invalid email format | Enter an incorrectly formatted email | Registration should not proceed |
| TC034 | Verify registration with duplicate email | Enter an existing registered email | Duplicate email should be rejected |

---

## 6. Test Execution Summary

The following test cases are prepared for manual and automation testing.

| Total Test Cases | Executed | Passed | Failed | Not Executed |
|---|---|---|---|---|
| 34 | 0 | 0 | 0 | 34 |

**Note:** Update the execution summary after actually running the test cases.

---

## 7. Test Execution Status Definitions

- **Pass:** Actual result matches expected result.
- **Fail:** Actual result does not match expected result.
- **Not Executed:** Test case has not been executed.
- **Blocked:** Test execution cannot continue due to an issue.

---

## 8. Tools and Technologies Used

- Java
- Selenium WebDriver
- ChromeDriver
- Google Chrome
- Eclipse IDE

---

## 9. Project Conclusion

This project focuses on automating the user registration and login functionalities of an e-commerce website using Selenium WebDriver with Java.

A total of 34 test cases have been designed to validate registration page functionality, user details, gender selection, password visibility, customer preferences, GDPR consent, newsletter subscription, account creation, logout, and login functionality.

The test cases are prepared to identify functional defects and verify the reliability of the application.

Test execution results and bug reports will be maintained separately after performing the actual testing.
