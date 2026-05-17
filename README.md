Project Overview
This project features custom implementations of core data structures (Singly Linked List, Stack, and Queue) and evaluates the performance of foundational algorithms (Insertion Sort, Merge Sort, and Binary Search) using empirical time tracking.

Step-by-Step Analysis
Step 1: Custom Data Structures
What: Built low-level generic structures from scratch using custom Node elements.

Why: To master pointer manipulation, reference chaining, and memory allocation without relying on standard library collections.

How: MyLinkedList manages data sequentially through iterative node traversal. MyStack wraps the list into a Last-In-First-Out (LIFO) structure using push and pop methods. MyQueue tracks both head and tail pointers for efficient First-In-First-Out (FIFO) operations.

Step 2: Algorithmic Implementations
What: Programmed three core processing algorithms.

Why: To compare how different time complexities scale when processing identical data sets.

How: Insertion Sort uses nested loops to sort elements in-place with an average complexity of O(n²). Merge Sort splits arrays recursively and merges them efficiently with a complexity of O(n log n). Binary Search uses a low/high window to divide sorted datasets by half with a complexity of O(log n).

Step 3: Performance Benchmarking
What: Built an automated metrics wrapper to process random integer arrays of varying scales.

Why: To gather real-world execution data that proves theoretical Big-O curves.

How: Wrapped execution logic between two high-precision System.nanoTime() timestamps to compute the exact execution duration by calculating end time minus start time.

Complexity Matrix and Scaling Behavior
MyLinkedList Access and Search: Theoretical complexity is O(n). It scales linearly with the position of the element.

MyStack Push and Pop: Theoretical complexity is O(1). Execution remains near-instantaneous and shows static time regardless of size.

MyQueue Enqueue and Dequeue: Theoretical complexity is O(1). Execution maintains a constant time curve due to direct tail tracking.

Insertion Sort Average and Worst Case: Theoretical complexity is O(n²). The performance graph shows a rapid time spike on large arrays.

Merge Sort All Cases: Theoretical complexity is O(n log n). The execution curve is fast, predictable, and highly stable.

Binary Search Target Lookup: Theoretical complexity is O(log n). Run times demonstrate near-instant execution measured in nanoseconds.

What Happens When You Click Run
When you execute the program, the system passes through four distinct phases:

First, the Compilation phase begins. The compiler verifies syntax and generics, turning your source code into executable bytecode files.

Second, the Memory Allocation phase occurs. The Java Virtual Machine assigns memory where local tracking variables go to Stack Memory, while your custom nodes and arrays are dynamically built inside Heap Memory.

Third, the Algorithmic Processing phase takes place. The CPU executes the logic. During Insertion Sort, CPU cycles spike exponentially due to the nested comparison loops. During Merge Sort, memory utilization increases to hold the recursive array splits.

Fourth, the Console Output phase completes the run. The program subtracts the start time from the end time, converts the duration to a readable millisecond format, and logs the performance results directly to your terminal screen.