# Programming-POE
 Overview
A Java console application for user registration and authentication with comprehensive validation. Supports South African cell phone numbers and enforces strict security requirements for usernames, passwords, and phone numbers.

 Features
Username Validation: Must contain underscore _ and ≤5 characters
Password Complexity: ≥8 chars + uppercase + number + special character
South African Phone Validation: +27xxxxxxxxx format
User Registration with duplicate username prevention
Secure Login with personalized welcome message
100% Test Coverage with JUnit 5
Interactive Menu System

 Security Features
Passwords stored in plain text (production: use bcrypt/Argon2)
Duplicate username prevention
Input validation at multiple layers
Null/empty input handling
