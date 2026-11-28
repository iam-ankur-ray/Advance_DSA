# DSA Quick Revision (Java)

A fast refresher for the topics in this folder. For each problem: identify the input limits, state the invariant/pattern, handle boundaries, then justify time and space.

## 1. Complexity

- One pass: `O(n)`; nested independent passes: multiply; sequential passes: add, then keep the dominant term.
- Halving/doubling each step: `O(log n)`. Sorting: usually `O(n log n)`.
- Auxiliary space excludes input/output; recursion uses stack space. Recursive depth `d` costs `O(d)` stack.
- Check constraints before choosing an algorithm; avoid `O(n^2)` for large `n`.

## 2. Arrays and 2D arrays

- Index range: `0..n-1`; empty array has no valid index. Guard `n == 0`, single-element cases, and bounds before access.
- Reverse in place: two pointers, swap, move inward: `O(n)` time, `O(1)` extra space.
- Matrix traversal: rows `0..R-1`, columns `0..C-1`. For rectangular matrices, use `a.length` and `a[0].length` separately; check for empty rows.
- **Next permutation:** find rightmost ascent `i` where `a[i] < a[i+1]`; if found, swap with rightmost `j` where `a[j] > a[i]`; reverse suffix `i+1..end`. If no ascent, reverse whole array. `O(n)`.
- **First missing positive:** place each value `x` in slot `x-1` while `1 <= x <= n` and the slot differs; scan for first `a[i] != i+1`, else answer `n+1`. `O(n)` time, `O(1)` extra space.

## 3. Prefix sums, sliding window, Kadane, rainwater

- Prefix convention: `pref[0]=0`, `pref[i+1]=pref[i]+a[i]`; inclusive range sum `[l,r] = pref[r+1]-pref[l]`. Build `O(n)`, query `O(1)`.
- 2D prefix inclusion-exclusion: `P[r+1][c+1]=a[r][c]+P[r][c+1]+P[r+1][c]-P[r][c]`; rectangle `[r1..r2][c1..c2]` = `P[r2+1][c2+1]-P[r1][c2+1]-P[r2+1][c1]+P[r1][c1]`.
- **Sliding window:** expand right, update state; while invalid, shrink left; update answer only when valid. Variable-size sum windows generally require nonnegative values; with negatives, use prefix sums/hash map or another pattern.
- **Kadane (maximum non-empty subarray):** `cur = max(x, cur+x)`, `best = max(best,cur)` for each `x`; initialize both to first element so all-negative arrays work. `O(n)`.
- **Trapping rainwater:** `water[i]=max(0,min(maxLeft[i],maxRight[i])-h[i])`; prefix/suffix maxima solution `O(n)` time, `O(n)` space. Two-pointer version uses `O(1)` extra space; process the side with smaller current boundary.

## 4. Sorting and comparators

- Merge sort: divide, recursively sort, merge; `O(n log n)` time, `O(n)` extra space, stable when equal items are taken from the left half first.
- Quicksort: partition around pivot, recurse on partitions; average `O(n log n)`, worst `O(n^2)`; in-place partition typically uses `O(log n)` average recursion stack.
- Counting sort: for bounded integer range `k`, count frequencies then emit; `O(n+k)` time and `O(k)` space. Poor choice when range is huge vs. `n`.
- Java: `Arrays.sort(a)` for primitive arrays; `Arrays.sort(items, comparator)` for object arrays; `Collections.sort(list)` / `list.sort(comparator)` for lists. Comparator: `Comparator.comparingInt(x -> x.key)`; descending: `.reversed()`. Prefer `Integer.compare(a,b)` over `a-b` to avoid overflow.

## 5. Hashing

- Use `HashMap<K,V>` for key-to-value/count/index and `HashSet<T>` for membership/uniqueness. Expected `O(1)` lookup/update; worst case can be `O(n)`.
- Frequency: `map.put(x, map.getOrDefault(x,0)+1)`; test membership with `containsKey` / `contains`.
- Prefix-sum subarray sum `k`: start `freq[0]=1`; for each running sum `s`, add `freq[s-k]` to answer, then increment `freq[s]`. Use `long` when sums/counts can exceed `int`.
- Decide what the key represents (value, complement, prefix, or state) and whether to store count, first index, or last index.

## 6. Bit manipulation

- Bit `i` mask: `1 << i` (use `1L << i` for wider values). Test: `(x & mask) != 0`; set: `x | mask`; clear: `x & ~mask`; toggle: `x ^ mask`.
- Odd/even: `(x & 1) != 0`; remove lowest set bit: `x & (x-1)`; isolate lowest set bit: `x & -x`; power of two (positive): `(x & (x-1)) == 0`.
- XOR: `x^x=0`, `x^0=x`, order-independent. Useful for one unpaired value when all others occur exactly twice.
- Java `int` is signed 32-bit; mind sign bit, shift distance, and overflow. Use `>>>` for zero-fill right shift; `>>` sign-extends.

## 7. Modular arithmetic

For modulus `m > 0`: normalize possibly negative values with `((x % m) + m) % m`.

- `(a+b)%m = ((a%m)+(b%m))%m`; similarly for subtraction and multiplication. For large products, use `long` or safe modular multiplication.
- Division modulo `m` means multiply by modular inverse; inverse exists only when `gcd(a,m)=1`. For prime `m`, inverse of nonzero `a` is `a^(m-2) mod m`.
- Fast exponentiation: square base and halve exponent each step; `O(log e)`. Use `long` for products before reducing.

## 8. Recursion

- Define base case(s), make progress toward them, combine smaller answers. Every recursive path must terminate.
- Trace a small input; track parameters, return values, and call stack. Recursion tree often reveals repeated work; memoize repeated states.
- Recursion costs stack proportional to maximum depth; beware missing base cases and Java stack limits.

## Java quick picks

`Arrays` (array utilities), `ArrayList` (dynamic list), `HashMap` / `HashSet` (hashing), `ArrayDeque` (stack/queue), `PriorityQueue` (heap). Use `long` for potentially large sums/products. For frequency over a small known range, an `int[]` is simpler and faster than a map.

## 20-second solve checklist

1. What are the constraints and required time/space?
2. Is the data sorted, bounded, nonnegative, or repeated?
3. Which invariant fits: two pointers, prefix, window, hash, greedy scan, divide-and-conquer, bits, or recursion?
4. Check empty/small inputs, duplicates, negatives, overflow, and boundary indices.
5. Dry-run one normal case and one edge case; state complexity.
