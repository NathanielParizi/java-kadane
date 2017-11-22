# Kadane’s algorithm in Java

Find the maximum sum of a nonempty contiguous subarray and return its start index and exclusive end index. For `[-2, 1, -3, 4, -1, 2, 1, -5, 4]`, the winning range is `[3, 7)`, containing `[4, -1, 2, 1]` with sum 6.

At each index, a subarray ending there must either start there or extend the best subarray ending at the previous index. Restart if the previous sum is negative, since carrying it forward would lower the new sum. Otherwise extend. Compare the resulting sum with the best seen anywhere.

Initialization uses the first element, so an all-negative input returns its largest element. When sums tie, the method keeps the earliest ending range, then the earliest start for that end. An empty input throws IllegalArgumentException. Sums use long to accommodate totals beyond the int range.

## Big O complexity

For n elements, the single pass takes **O(n) time**. Running sums and range boundaries use **O(1) auxiliary space**. Returning indices also keeps output space at **O(1)**.

## Run

```sh
javac Kadane.java
java Kadane
```

Expected output

```text
Sum 6, indices [3, 7)
```
