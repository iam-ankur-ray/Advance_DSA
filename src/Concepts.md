# Brackets
- [] brackets will include both DSA1.numbers in range i.e., [1,5] will have 5 values. Formula b - a + 1;
- () brackets will exclude both DSA1.numbers in range i.e., [1,5] will have 3 values. Formula b - a - 1;
- To find out the factorial in sqrt of n iterations check if i is divisible by N and count answer +2 and if i == N/i count +1;



# Big O notation Order
![img.png](img.png)

# How to approach a problem
- Read question & constraint carefully
- Come up with idea or logic
- Double-check the correctness of logic
- Create mental pseudocode and rough idea of loops.
- Work out the time complexity based on pseudocode.
- Check whether time complexity is feasible.
- Rethink the idea/logic if time complexity is not feasible.
- Code finally once confident enough about feasibility.

## Binary search:
- 1 target = 1 loop: If you need both first & last index, run two separate while (l <= r) loops.
- Answer-space template:
    - Define tight [low, high] (e.g., [max(A), sum(A)] for Painter's Partition; [1, A[n-1] - A[0]] for Aggressive Cows).
    - Use while (l <= r) with ans = mid inside the feasible branch, then push r = mid - 1 (if minimizing) or l = mid + 1 (if maximizing).
    - Isolate feasibility in a separate boolean canDo(mid) helper—never mix greedy counting into the binary search loop.
    - Use long for mid * mid or sums.