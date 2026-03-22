# Assignment 1: Recursion
**Student:** Khanzere Suleimen
**Group:** IT-2504

---

## Work Process Summary
In this assignment, I implemented 10 tasks using recursion in Java. My goal was to solve mathematical and string-based problems without using any loops (for or while). I focused on defining a base case to stop the execution and a recursive step to break down each problem.

---

## Tasks Implementation

### Task 1: Print Digits of a Number
* **Description:** Uses / 10 to move through digits and % 10 to print them. The recursion ensures they print in the correct order.
* **Screen:** ![Task 1 Screen](screens/TASK1.png)

### Task 2: Average of Elements
* **Description:** Recursively sums all elements by moving through indices and then divides the total by the array size.
* **Screen:** ![Task 2 Screen](screens/TASK2.png)

### Task 3: Prime Number Check
* **Description:**  Tests if n is divisible by a counter (starting at 2). If no divisors are found before reaching root n, it's prime.
* **Screen:** ![Task 3 Screen](screens/TASK3_1.png)
* ![Task 3 Screen](screens/TASK3_2.png)

### Task 4: Factorial
* **Description:** Multiplies n by (n-1)! until it reaches 1.
* **Screen:** ![Task 4 Screen](screens/TASK4.png)

### Task 5: Fibonacci Number
* **Description:** Returns the sum of the two previous Fibonacci numbers: F(n) = F(n-1) + F(n-2).
* **Screen:** ![Task 5 Screen](screens/TASK5_1.png)
* ![Task 5 Screen](screens/TASK5_2.png)

### Task 6: Power Function
* **Description:** Computes a^n by multiplying a by a^n-1 until the exponent is 0.
* **Screen:** ![Task 6 Screen](screens/TASK6.png)

### Task 7: Reverse Output
* **Description:** Swaps the first and last elements, then recursively shrinks the boundaries toward the center.
* **Screen:** ![Task 7 Screen](screens/TASK7.png)

### Task 8: Check Digits in String
* **Description:** Checks if the first character is a digit, then repeats for the rest of the string. Returns "no" if any non-digit is found.
* **Screen:** ![Task 8 Screen](screens/TASK8_1.png)
* ![Task 8 Screen](screens/TASK8_2.png)

### Task 9: Count Characters in a String
* **Description:** Adds 1 for the current character and calls the function for the remaining substring until it's empty.
* **Screen:** ![Task 9 Screen](screens/TASK9_1.png)
* ![Task 9 Screen](screens/TASK9_2.png)

### Task 10: Greatest Common Divisor (GCD)
* **Description:** Uses the formula gcd(a, b) = gcd(b, a (mod b) until b becomes 0.
* **Screen:** ![Task 10 Screen](screens/TASK10_1.png)
* ![Task 10 Screen](screens/TASK10_2.png)