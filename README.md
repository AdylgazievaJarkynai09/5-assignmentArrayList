# Java ArrayList & Collections Practice

A collection of 15 algorithmic problems solved in Java, focusing on `ArrayList`, `Collections`, sorting, filtering, and data manipulation.

## Tasks Overview

| # | Problem | Description | File |
| :- | :--- | :--- | :--- |
| 01 | **Replace Negatives** | Read \(n\) integers into a list, replace negative values with `0`, and print the result. | [`Task01.java`](src/Task01.java) |
| 02 | **Count Words Starting with 'A'** | Read \(n\) words into a list and count how many begin with uppercase `'A'`. | [`Task02.java`](src/Task02.java) |
| 03 | **Merge Two Lists** | Read two integer lists of sizes \(n\) and \(m\), append the second to the first, and print. | [`Task03.java`](src/Task03.java) |
| 04 | **Count & Sum Negatives** | Count negative numbers in a sequence of \(n\) real numbers and print their sum (`%.2f`). | [`Task04.java`](src/Task04.java) |
| 05 | **Cyclic Right Shift** | Shift elements of an integer list one position to the right. | [`Task05.java`](src/Task05.java) |
| 06 | **Reverse Sequence** | Read \(n\) integers and print them in reverse order. | [`Task06.java`](src/Task06.java) |
| 07 | **Remove Duplicates** | Remove duplicate integers from a list while preserving their original order. | [`Task07.java`](src/Task07.java) |
| 08 | **Restore Original Array** | Restore original values after each element was increased by the array's minimum. | [`Task08.java`](src/Task08.java) |
| 09 | **Filter & Reverse Until Zero** | Read integers until `0`, drop negative values, and print remaining numbers in reverse. | [`Task09.java`](src/Task09.java) |
| 10 | **Filter Short Words & Sort** | Remove words shorter than 4 characters and print the rest sorted alphabetically. | [`Task10.java`](src/Task10.java) |
| 11 | **Sort Single Line** | Read a single line of up to \(10^5\) integers and sort them in non-decreasing order. | [`Task11.java`](src/Task11.java) |
| 12 | **Odd Ascending, Even Descending** | Arrange \(n\) integers with odd numbers first (ascending), followed by even (descending). | [`Task12.java`](src/Task12.java) |
| 13 | **Alternating Inward Reorder** | Place the smallest element first, next smallest last, and alternate inward. | [`Task13.java`](src/Task13.java) |
| 14 | **Sort Uppercase Words** | Read \(n\) uppercase words and print them sorted lexicographically one per line. | [`Task14.java`](src/Task14.java) |
| 15 | **Closest Points** | Find two points among \(n \le 10^5\) coordinates with minimum distance and print their 1-based indices. | [`Task15.java`](src/Task15.java) |

---

## Sample Inputs & Outputs

<details>
<summary><b>01. Replace Negatives</b></summary>

**Input**
```text
5
4 -2 7 -9 1
```
**Output**
```text
4 0 7 0 1
```
</details>

<details>
<summary><b>02. Count Words Starting with 'A'</b></summary>

**Input**
```text
4
Apple Banana Apricot Cherry
```
**Output**
```text
2
```
</details>

<details>
<summary><b>03. Merge Two Lists</b></summary>

**Input**
```text
3 2
5 3 8
7 6
```
**Output**
```text
5 3 8 7 6
```
</details>

<details>
<summary><b>04. Count & Sum Negatives</b></summary>

**Input**
```text
5
6 -7.5 2.1 -2.0 0
```
**Output**
```text
2 -9.50
```
</details>

<details>
<summary><b>05. Cyclic Right Shift</b></summary>

**Input**
```text
4
1 2 3 4
```
**Output**
```text
4 1 2 3
```
</details>

<details>
<summary><b>06. Reverse Sequence</b></summary>

**Input**
```text
7
2 4 1 3 5 3 1
```
**Output**
```text
1 3 5 3 1 4 2
```
</details>

<details>
<summary><b>07. Remove Duplicates</b></summary>

**Input**
```text
7
4 2 7 2 4 9 1
```
**Output**
```text
4 2 7 9 1
```
</details>

<details>
<summary><b>08. Restore Original Array</b></summary>

**Input**
```text
7
1 7 -1 -4 2 1 2
```
**Output**
```text
3 9 1 -2 4 3 4
```
</details>

<details>
<summary><b>09. Filter & Reverse Until Zero</b></summary>

**Input**
```text
5 -3 8 -1 12 0
```
**Output**
```text
12 8 5
```
</details>

<details>
<summary><b>10. Filter Short Words & Sort</b></summary>

**Input**
```text
5
cat apple dog banana ant
```
**Output**
```text
apple banana
```
</details>

<details>
<summary><b>11. Sort Single Line</b></summary>

**Input**
```text
4 1 4 8 6 6 5
```
**Output**
```text
1 4 4 5 6 6 8
```
</details>

<details>
<summary><b>12. Odd Ascending, Even Descending</b></summary>

**Input**
```text
7
9 2 3 -6 -5 4 7
```
**Output**
```text
-5 3 7 9 4 2 -6
```
</details>

<details>
<summary><b>13. Alternating Inward Reorder</b></summary>

**Input**
```text
5
1 2 3 4 5
```
**Output**
```text
1 3 5 4 2
```
</details>

<details>
<summary><b>14. Sort Uppercase Words</b></summary>

**Input**
```text
3
AB
A
AA
```
**Output**
```text
A
AA
AB
```
</details>

<details>
<summary><b>15. Closest Points</b></summary>

**Input**
```text
5
10 3 6 2 5
```
**Output**
```text
1
2 4
```
</details>

---

## Project Structure

```text
├── src/
│   ├── Task01.java
│   ├── Task02.java
│   ├── ...
│   └── Task15.java
└── README.md
```

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher

### Compilation & Execution

```bash
# Clone the repository
git clone https://github.com
cd repository-name

# Compile a task
javac src/Task01.java

# Run the compiled class
java -cp src Task01
```

