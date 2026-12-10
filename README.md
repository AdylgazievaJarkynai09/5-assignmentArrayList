Java ArrayList & Collections Practice



A structured collection of 15 algorithmic and data-processing tasks implemented in Java. The repository focuses on practical usage of the Java Collections Framework (ArrayList, LinkedHashSet), custom comparators, in-place transformations, and efficient I/O handling for larger constraints.

Table of Contents

• Repository Structure
• Topics & Concepts
• Problem Set
	• Part I. Basic List Operations
	• Part II. Filtering & Transformations
	• Part III. Sorting & Algorithmic Problems
• How to Build and Run

Repository Structure

Показать код
Скачать диаграмму в формате SVG

Topics & Concepts

• Collections API: ArrayList, LinkedHashSet, Collections.sort(), Collections.reverse(), Collections.rotate().
• Custom Ordering: Implementing Comparator logic for multi-criteria sorting (parity + direction) and coordinate pair sorting.
• Complexity & Constraints: Handling inputs up to 10⁵ elements in \(O(n \log n)\) time without integer overflow (long).
• Standard & Fast I/O: Scanner for simple interactive inputs; BufferedReader + StringTokenizer for high-throughput inputs.

Problem Set


Part I. Basic List Operations


01. Replace Negatives

Read n (1 ≤ n ≤ 100) integers into a list, replace all negative numbers with 0, and print the updated sequence.
• Complexity: O(n) time, O(n) space
• Example: 4 -2 7 -9 1 → 4 0 7 0 1

02. Count Words Starting with 'A'

Read n (1 ≤ n ≤ 100) words into a list and count how many begin with the uppercase character 'A'.
• Complexity: O(n) time, O(n) space
• Example: Apple Banana Apricot Cherry → 2

03. Merge Two Lists

Read two sizes n, m (1 ≤ n, m ≤ 50) followed by two lists of integers, append the second list to the first (addAll), and print the combined result.
• Complexity: O(n + m) time, O(n + m) space
• Example: [5, 3, 8] + [7, 6] → 5 3 8 7 6

04. Count and Sum Negatives

Process n (n ≤ 100) real numbers, counting negative values and computing their sum formatted to two decimal places (%.2f).
• Complexity: O(n) time, O(1) auxiliary space
• Example: 6 -7.5 2.1 -2.0 0 → 2 -9.50

05. Cyclic Right Shift

Cyclically shift the elements of an integer list of size n (n ≤ 100) one position to the right so the last element becomes the first.
• Complexity: O(n) time, O(n) space
• Example: 1 2 3 4 → 4 1 2 3

Part II. Filtering & Transformations


06. Reverse Sequence

Read n (0 < n < 100) integers and output them in reverse order separated by spaces.
• Complexity: O(n) time, O(n) space
• Example: 2 4 1 3 5 3 1 → 1 3 5 3 1 4 2

07. Remove Duplicates

Remove duplicate integers from a dynamically sized list of n elements while preserving the order of first appearance.
• Complexity: O(n) average time using LinkedHashSet
• Example: 4 2 7 2 4 9 1 → 4 2 7 9 1

08. Restore Original Array

Given n (n ≤ 100) integers where each value was previously incremented by the original array's minimum element, reconstruct the original array.
• Key Idea: Since \(\min(\text{modified}) = 2 \cdot \min(\text{original})\), subtract \(\min(\text{modified}) / 2\) from every element.
• Example: 1 7 -1 -4 2 1 2 → 3 9 1 -2 4 3 4

09. Filter and Reverse Until Zero

Read integers from standard input until 0 is encountered (excluding 0), discard all negative values, and print the remaining positive integers in reverse order.
• Complexity: O(n) time, O(n) space
• Example: 5 -3 8 -1 12 0 → 12 8 5

10. Filter Short Words and Sort

Read n words, remove all words with length < 4, and print the remaining words sorted alphabetically.
• Complexity: \(O(n \log n)\) time
• Example: cat apple dog banana ant → apple banana

Part III. Sorting & Algorithmic Problems


11. Sort Single Line of Integers

Read a single line containing up to 10⁵ integers and sort them in non-decreasing order.
• Complexity: \(O(n \log n)\) time
• Example: 4 1 4 8 6 6 5 → 1 4 4 5 6 6 8

12. Odd Ascending, Even Descending

Arrange n (1 ≤ n ≤ 1000) integers so all odd numbers appear first in ascending order, followed by all even numbers in descending order.
• Complexity: \(O(n \log n)\) time
• Example: 9 2 3 -6 -5 4 7 → -5 3 7 9 4 2 -6

13. Alternating Inward Reorder

Reorder n (1 ≤ n ≤ 30000) integers by placing the smallest element at index 0, the next smallest at index n - 1, and alternating inward toward the center.
• Complexity: \(O(n \log n)\) time, O(n) space
• Example: 1 2 3 4 5 → 1 3 5 4 2

14. Sort Uppercase Words

Read n (1 ≤ n ≤ 100) uppercase strings (up to 100 characters each), sort them lexicographically, and print one word per line.
• Complexity: \(O(n \log n)\) comparisons
• Example: AB, A, AA → A, AA, AB

15. Closest Points on a Number Line

Given n (2 ≤ n ≤ 10⁵) distinct integer coordinates (\(\vert{}x_i\vert{} \le 10^9\)), find a pair with the minimum absolute distance \(\vert{}x_i - x_j\vert{}\) and output the distance along with their 1-based original indices.
• Complexity: \(O(n \log n)\) time using long pairs [coordinate, index]
• Example: 10 3 6 2 5 → Distance: 1, Indices: 2 4

How to Build and Run


Requirements

• Java Development Kit (JDK): Version 8 or higher (JDK 17+ recommended)

Steps

1. Clone the repository:bash
git clone https://github.com/<username>/<repository-name>.git
cd <repository-name>
Используйте код с осторожностью.
2. Compile a solution:bash
javac src/Task15.java
Используйте код с осторожностью.
3. Run the program:bash
java -cp src Task15
Используйте код с осторожностью.
