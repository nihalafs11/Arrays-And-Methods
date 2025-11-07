# Arrays and Methods Assignment

## Problem 1: Number Frequency Counter

### Objective
Practice using arrays to track and count occurrences of numbers. Learn how to use array indices to represent data and array values to store counts.

### Description
Write a program that reads numbers from the user and tracks how many times each number (0–50) appears using an array.

The program should:
- Use an array to keep track of how many times each number (0–50) appears
- The array index represents the number
- The value stored at that index represents how many times that number was entered
- Continue reading numbers until the user enters -1 (to stop)
- Ignore any numbers that are less than 0 or greater than 50 (except -1)
- After input ends, print out each number that was entered, along with how many times it appeared

### Expected Output (example)
```
Enter numbers between 0 and 50 (enter -1 to stop):
3 4 3 2 3 4 2 50 50 4 -1

Frequency of numbers entered:
2 occurred 2 time(s)
3 occurred 3 time(s)
4 occurred 3 time(s)
50 occurred 2 time(s)
```

### Requirements

1. **Array Declaration:**
   - Create an array of size 51 (to hold indices 0-50)
   - Initialize all values to 0

2. **Input Loop:**
   - Use a loop to read numbers until -1 is entered
   - Use the entered number as the index: `count[num]++`
   - Ignore numbers outside the range 0-50 (except -1)

3. **Output:**
   - Print "Frequency of numbers entered:"
   - Only print numbers that were entered (count > 0)
   - Format: `{number} occurred {count} time(s)`

### Example Calculations

**Example 1:**
- **Input:** `3 4 3 2 3 4 2 50 50 4 -1`
- **Output:**
  ```
  2 occurred 2 time(s)
  3 occurred 3 time(s)
  4 occurred 3 time(s)
  50 occurred 2 time(s)
  ```

**Example 2:**
- **Input:** `0 1 0 1 0 1 0 -1`
- **Output:**
  ```
  0 occurred 4 time(s)
  1 occurred 3 time(s)
  ```

**Example 3:**
- **Input:** `25 25 25 -1`
- **Output:**
  ```
  25 occurred 3 time(s)
  ```

### Key Concepts
- Array indexing: using the number itself as the array index
- Array initialization: setting all values to 0
- Input validation: ignoring invalid numbers
- Conditional output: only printing numbers that were entered

---

## Problem 2: Histogram of Value Ranges (Using Methods)

### Objective
Write a program that reads integers between 1 and 100 (inclusive) from the user, counts how many values fall into each 10-number range, and then prints a histogram showing the results using methods.

### Description
You will structure your program into two methods (besides main), as described below.

The program should:
- Read integers between 1 and 100 (inclusive) from the user
- Use `computeFrequencies()` to count how many values fall into each 10-number range (1–10, 11–20, …, 91–100)
- The `computeFrequencies()` method should return the updated counts array
- Use `printHistogram()` to loop through the returned array and print a histogram showing the results with asterisks (*)
- Ignore values outside the range 1–100 (except -1 to stop)

### Expected Output (example)
```
Enter numbers between 1 and 100 (enter -1 to stop):
5 8 12 15 15 22 35 37 37 50 58 61 72 72 72 85 93 99 -1

  1 - 10: **
 11 - 20: ***
 21 - 30: *
 31 - 40: ***
 41 - 50: *
 51 - 60: *
 61 - 70: *
 71 - 80: ***
 81 - 90: *
 91 -100: **
```

### Requirements

1. **main Method:**
   - Create an array to store counts for each range (1–10, 11–20, …, 91–100)
   - There are 10 ranges, so array size should be 10
   - Read integer values from the user in a loop until -1 is entered
   - Pass the array and each number to `computeFrequencies()`
   - Capture the returned array from `computeFrequencies()`
   - After the loop, call `printHistogram()` with the returned array to display the results

2. **computeFrequencies() Method:**
   - For each valid number (1–100), figure out which range it belongs to
   - Increment the appropriate element in the array
   - Ignore values outside the range 1–100 (except -1)
   - **Returns the updated counts array**

3. **printHistogram() Method:**
   - Parameter: `int[] counts` (the array returned from `computeFrequencies()`)
   - Loops through the array to print the histogram
   - Prints a histogram showing how many numbers fell into each range
   - Print one * (asterisk) for each number counted
   - Format each range as shown in the example
   - Print all 10 ranges, even if some have 0 counts

### Example Calculations

**Example 1:**
- **Input:** `5 8 12 15 15 22 35 37 37 50 58 61 72 72 72 85 93 99 -1`
- **Output:**
  ```
    1 - 10: **
   11 - 20: ***
   21 - 30: *
   31 - 40: ***
   41 - 50: *
   51 - 60: *
   61 - 70: *
   71 - 80: ***
   81 - 90: *
   91 -100: **
  ```

**Example 2:**
- **Input:** `1 10 11 20 21 30 -1`
- **Output:**
  ```
    1 - 10: **
   11 - 20: **
   21 - 30: **
   31 - 40: 
   41 - 50: 
   51 - 60: 
   61 - 70: 
   71 - 80: 
   81 - 90: 
   91 -100: 
  ```

