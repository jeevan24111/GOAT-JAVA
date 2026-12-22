# Java Lesson: Parallel Streams, Spliterator & Primitive Optional Classes

## Lesson overview

This lesson covers three connected Java topics:

1. **Parallel Streams** — process parts of a data source concurrently.
2. **Spliterator** — traverse a data source and split it into parts.
3. **Primitive Optional classes** — represent possibly missing `int`, `long`, and `double` values.

---

# Part 1 — Parallel Streams

## 1. Sequential Stream recap

A normal stream processes elements through a pipeline. For example:

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

numbers.stream()
       .map(n -> n * 2)
       .forEach(System.out::println);
```

Output:

```text
2
4
6
8
10
```

A sequential stream processes the pipeline in one sequence. It does not divide the work across multiple stream worker threads.

## 2. What is a Parallel Stream?

A parallel stream can divide a data source into smaller tasks and process those tasks concurrently using multiple threads.

A simplified workflow:

1. **Split** the source into smaller portions.
2. **Process** portions concurrently.
3. **Combine** partial results when the terminal operation requires a combined result.

The actual number of tasks and threads is managed by Java; it is not necessarily equal to the number of chunks in a diagram.

### Create a parallel stream

From a Collection:

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

numbers.parallelStream()
       .map(n -> n * 2)
       .forEach(System.out::println);
```

A possible output order is:

```text
6
2
10
4
8
```

The values are the same, but `forEach()` on a parallel stream does not guarantee encounter order.

If encounter order matters:

```java
numbers.parallelStream()
       .map(n -> n * 2)
       .forEachOrdered(System.out::println);
```

Output:

```text
2
4
6
8
10
```

Preserving order can reduce some of the performance benefits of parallel execution.

## 3. ForkJoinPool: fork and join

Parallel stream execution commonly uses the Fork/Join framework.

- **Fork:** break a large task into smaller tasks.
- **Join:** wait for and combine the results of subtasks.

Think of ForkJoinPool as a manager coordinating worker tasks. A parallel stream normally manages this for you; you do not create each worker thread yourself.

## 4. Real-world example: total salaries

```java
List<Integer> salaries =
    Arrays.asList(20000, 30000, 40000, 50000, 60000);

int total = salaries.parallelStream()
                    .mapToInt(s -> s)
                    .sum();

System.out.println(total);
```

Output:

```text
200000
```

The stream can calculate partial sums and combine them.

For a tiny list, a sequential stream may be faster because parallel execution has coordination overhead.

## 5. When parallel streams may help

Consider parallel streams when:

- The data set is large enough to justify the overhead.
- The operation is CPU-intensive.
- Each element can be processed independently.
- The data source can be split efficiently.
- The application has suitable CPU resources available.

Examples include independent mathematical calculations and large data transformations.

## 6. When to avoid or be careful with parallel streams

### Small data sets

For a few elements, task coordination may cost more than the work itself.

### Stateful or dependent operations

If processing one element depends on another element's result or on shared mutable state, parallel execution may be difficult to reason about.

### Shared mutable data

Dangerous example:

```java
List<Integer> result = new ArrayList<>();

numbers.parallelStream()
       .forEach(n -> result.add(n)); // unsafe shared mutation
```

Multiple threads may modify the same non-thread-safe ArrayList at the same time. This can cause race conditions or incorrect results.

Prefer a stream operation that produces a result:

```java
List<Integer> result =
    numbers.parallelStream()
           .map(n -> n * 2)
           .toList();
```

`Stream.toList()` was added in Java 16. For Java 8–15, use:

```java
List<Integer> result =
    numbers.parallelStream()
           .map(n -> n * 2)
           .collect(Collectors.toList());
```

**Rule of thumb:** large data plus independent work may benefit from parallel streams. Always measure performance with a representative workload; parallel streams are not automatically faster.

---

# Part 2 — Spliterator

## 7. What is Spliterator?

`Spliterator` is an interface used to traverse elements of a source and, when possible, split the remaining elements into parts.

The name combines:

- **Split**
- **Iterator**

A normal Iterator traverses elements. A Spliterator can traverse and also divide a source, which makes it useful to stream implementations, including parallel streams.

Main responsibilities:

1. Traverse elements.
2. Decompose a source into parts.
3. Describe characteristics of the source.

## 8. Iterator vs Spliterator

| Iterator | Spliterator |
|---|---|
| Traverses elements | Traverses elements |
| Does not provide a splitting operation | Provides `trySplit()` |
| Uses `hasNext()` and `next()` | Uses methods such as `tryAdvance()` |
| No source characteristics API | Provides `characteristics()` |

A Spliterator is not a thread. The parallel stream framework coordinates tasks and threads; Spliterator provides traversal and splitting support.

## 9. Important Spliterator methods

### A. `tryAdvance()`

Processes at most one remaining element and advances the Spliterator.

```java
List<Integer> numbers = Arrays.asList(10, 20, 30);

Spliterator<Integer> sp = numbers.spliterator();

sp.tryAdvance(System.out::println);
```

Output:

```text
10
```

It returns `true` if an element was processed, otherwise `false`.

### B. `forEachRemaining()`

Processes all remaining elements.

```java
sp.forEachRemaining(System.out::println);
```

Output:

```text
20
30
```

The first element was already consumed by `tryAdvance()`.

### C. `trySplit()`

Attempts to split the remaining elements into two Spliterators.

```java
List<Integer> numbers =
    Arrays.asList(1, 2, 3, 4, 5, 6);

Spliterator<Integer> sp1 = numbers.spliterator();
Spliterator<Integer> sp2 = sp1.trySplit();

if (sp2 != null) {
    System.out.println("First split:");
    sp2.forEachRemaining(System.out::println);
}

System.out.println("Remaining part:");
sp1.forEachRemaining(System.out::println);
```

For this ArrayList example, a typical split gives the first portion to `sp2` and leaves the rest in `sp1`. The exact splitting strategy depends on the source and implementation.

`trySplit()` can return `null` when the source cannot be split further.

### D. `estimateSize()`

Returns an estimate of how many elements remain.

```java
Spliterator<Integer> sp = numbers.spliterator();

System.out.println(sp.estimateSize());
```

For a six-element list before traversal, the result is:

```text
6
```

### E. `characteristics()`

Returns a bit set describing properties of the source or traversal.

Common characteristics:

| Characteristic | Meaning |
|---|---|
| `ORDERED` | Elements have a defined encounter order |
| `DISTINCT` | Elements are distinct |
| `SORTED` | Elements have a defined sort order |
| `SIZED` | Exact size is known |
| `NONNULL` | Elements are guaranteed non-null |
| `IMMUTABLE` | Source cannot be structurally modified during traversal |
| `CONCURRENT` | Source supports concurrent modification under its documented rules |

Not every Spliterator has every characteristic.

## 10. How Spliterator helps parallel streams

A parallel stream needs to divide its source into tasks. Spliterators provide the splitting mechanism through `trySplit()`.

Conceptual example:

```text
Original source: [1, 2, 3, 4, 5, 6, 7, 8]

                 split
              /        \
         [1,2,3,4]   [5,6,7,8]

           split        split
          /    \       /    \
        [1,2] [3,4] [5,6] [7,8]
```

The stream framework can schedule these tasks for execution. This is a conceptual diagram, not a promise about exact task sizes or thread assignments.

---

# Part 3 — Primitive Optional Classes

## 11. Why primitive Optional classes exist

The generic Optional class can hold many reference types:

```java
Optional<String> name = Optional.of("Aditya");
Optional<Integer> age = Optional.of(22);
```

`Optional<Integer>` contains an `Integer` wrapper object, rather than storing a primitive `int` directly.

Java provides specialized Optional classes for primitive numeric values:

- `OptionalInt`
- `OptionalLong`
- `OptionalDouble`

These avoid representing the contained primitive as its wrapper type.

## 12. OptionalInt

`OptionalInt` represents an optional primitive `int`.

Create a present value:

```java
OptionalInt number = OptionalInt.of(100);

int result = number.getAsInt();
System.out.println(result);
```

Output:

```text
100
```

Create an empty value:

```java
OptionalInt number = OptionalInt.empty();

System.out.println(number.isPresent());
```

Output:

```text
false
```

Provide a default value:

```java
int result = number.orElse(0);
System.out.println(result);
```

Output:

```text
0
```

Calling `getAsInt()` on an empty OptionalInt throws `NoSuchElementException`. Check presence or use a fallback first.

## 13. OptionalDouble

Represents an optional primitive `double`.

```java
OptionalDouble price = OptionalDouble.of(99.50);

double value = price.getAsDouble();

System.out.println(value);
```

Output:

```text
99.5
```

## 14. OptionalLong

Represents an optional primitive `long`.

```java
OptionalLong population =
    OptionalLong.of(1000000L);

long value = population.getAsLong();

System.out.println(value);
```

Output:

```text
1000000
```

## 15. Comparison

| Class | Represents | Value retrieval |
|---|---|---|
| `Optional<T>` | Optional reference value | `get()` |
| `OptionalInt` | Optional `int` | `getAsInt()` |
| `OptionalLong` | Optional `long` | `getAsLong()` |
| `OptionalDouble` | Optional `double` | `getAsDouble()` |

---

# Part 4 — Primitive Streams and Optional

## 16. Java primitive stream types

Java provides specialized streams for primitive numeric values:

| Stream type | Processes |
|---|---|
| `IntStream` | `int` values |
| `LongStream` | `long` values |
| `DoubleStream` | `double` values |

Example:

```java
IntStream numbers = IntStream.of(10, 20, 30, 40);
```

### `max()` returns OptionalInt

```java
OptionalInt max =
    IntStream.of(10, 20, 30, 40).max();

System.out.println(max.orElse(0));
```

Output:

```text
40
```

Why OptionalInt? An empty stream has no maximum value.

### `average()` returns OptionalDouble

```java
OptionalDouble average =
    IntStream.of(10, 20, 30, 40).average();

System.out.println(average.orElse(0.0));
```

Output:

```text
25.0
```

Why OptionalDouble? An average can be fractional, and an empty stream has no average.

### `sum()` returns a primitive int

```java
int sum = IntStream.of(10, 20, 30, 40).sum();

System.out.println(sum);
```

Output:

```text
100
```

The sum of an empty IntStream is defined as zero, so `sum()` does not need to return an OptionalInt.

## 17. Real-world example: maximum product price

```java
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        List<Integer> prices =
            Arrays.asList(100, 200, 300, 400, 500);

        OptionalInt maximum =
            prices.parallelStream()
                  .mapToInt(price -> price)
                  .max();

        int result = maximum.orElse(0);

        System.out.println("Maximum price: " + result);
    }
}
```

Output:

```text
Maximum price: 500
```

Understand the pipeline:

1. `parallelStream()` creates a parallel stream.
2. `mapToInt()` converts the stream into an `IntStream`.
3. `max()` calculates the maximum and returns an `OptionalInt`.
4. `orElse(0)` provides a fallback if the stream is empty.

---

# Part 5 — Interview revision

## 18. Quick revision table

| Concept | Remember |
|---|---|
| `stream()` | Creates a sequential stream |
| `parallelStream()` | Creates a parallel stream from a Collection |
| Fork | Divide a task |
| Join | Combine/wait for subtasks |
| ForkJoinPool | Coordinates fork/join tasks |
| Spliterator | Traverses and can split a source |
| `tryAdvance()` | Processes at most one element |
| `forEachRemaining()` | Processes all remaining elements |
| `trySplit()` | Attempts to split remaining elements |
| `estimateSize()` | Estimates remaining size |
| `characteristics()` | Describes source properties |
| `IntStream` | Primitive int stream |
| `LongStream` | Primitive long stream |
| `DoubleStream` | Primitive double stream |
| `OptionalInt` | Optional int value |
| `OptionalLong` | Optional long value |
| `OptionalDouble` | Optional double value |

## 19. Common mistakes

1. Assuming parallel streams are always faster.
2. Assuming `forEach()` on a parallel stream preserves encounter order.
3. Thinking Spliterator is a thread.
4. Modifying a shared, non-thread-safe ArrayList inside a parallel `forEach()`.
5. Calling `getAsInt()`, `getAsLong()`, or `getAsDouble()` on an empty Optional without checking or providing a fallback.
6. Confusing `Optional<Integer>` with `OptionalInt`.
7. Assuming every Spliterator can split into equal-sized portions.

## 20. Interview questions

**Q1. What is a parallel stream?**  
A stream that can divide work into tasks processed concurrently by multiple threads.

**Q2. What is ForkJoinPool?**  
A framework that coordinates tasks by splitting larger tasks and joining their results.

**Q3. What is Spliterator?**  
An interface for traversing a source and potentially splitting it into parts.

**Q4. Difference between Iterator and Spliterator?**  
Both support traversal, but Spliterator additionally supports splitting and source characteristics.

**Q5. What does `trySplit()` do?**  
It attempts to split the remaining elements into another Spliterator.

**Q6. Why should shared mutable state be avoided in parallel streams?**  
Multiple threads may access and modify the same object concurrently, causing race conditions.

**Q7. Why does `IntStream.max()` return OptionalInt?**  
Because an empty stream has no maximum value.

**Q8. Difference between Optional<Integer> and OptionalInt?**  
Optional<Integer> holds an Integer reference; OptionalInt is specialized for a primitive int.

---

# Part 6 — Practice checklist

- [ ] Explain sequential vs parallel streams.
- [ ] Write a program using `parallelStream()`.
- [ ] Explain Fork and Join.
- [ ] Create a Spliterator from an ArrayList.
- [ ] Demonstrate `tryAdvance()` and `forEachRemaining()`.
- [ ] Demonstrate `trySplit()`.
- [ ] Explain common Spliterator characteristics.
- [ ] Create an OptionalInt using `of()` and `empty()`.
- [ ] Use `orElse()` with OptionalInt.
- [ ] Find maximum and average using IntStream.
- [ ] Explain why shared mutable state is risky in parallel streams.

## Final memory trick

**Parallel Stream** = divide and process work concurrently.  
**Spliterator** = traverse and split the source.  
**Primitive Optional** = represent a possibly missing primitive numeric value.

---

*End of Java lesson notes.*
