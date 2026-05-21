# Online Voting System - Java

## Project Description
This is a simple Online Voting System developed using Java and basic Object-Oriented Programming (OOP) concepts.

The program allows users to:
- Cast votes
- Prevent duplicate voting using voter IDs
- Display voting results
- Declare the winner

This project is suitable for beginners learning Java OOP concepts.

---

## Features
- Two candidates: Alice and Bob
- Unique voter ID validation
- Vote counting system
- Winner declaration
- Menu-driven program

---

## Technologies Used
- Java
- OOP Concepts
- Scanner Class

---

## Classes Used

### 1. Candidate Class
Stores:
- Candidate name
- Total votes

Methods:
- `addVote()` → increases vote count

---

### 2. VotingSystem Class
Handles:
- Voting process
- Duplicate voter checking
- Result display

Methods:
- `alreadyVoted()`
- `vote()`
- `showResults()`

---

### 3. Solution Class
Contains:
- `main()` method
- Menu-driven execution

---

## How to Run

### Step 1: Compile
```bash
javac Solution.java
