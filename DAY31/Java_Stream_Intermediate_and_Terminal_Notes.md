# Java Stream API --- Intermediate and Terminal Operations

> **Topic:** Java Stream API\
> **Focus:** Intermediate operations, terminal operations, examples,
> differences, and revision notes.

------------------------------------------------------------------------

# Part 1: Understanding Java Streams

A Java Stream is a sequence of elements that can be processed using
operations such as filtering, transforming, sorting, and collecting.

A stream pipeline generally has three parts:

1.  **Source (Start):** Where the data comes from, such as a List or an
    array.
2.  **Intermediate operations:** Transform or filter the stream. They
    return another stream and are generally lazy.
3.  **Terminal operation (End):** Produces a result or performs an
    action. It triggers the pipeline.

### General structure

``` java
source.stream()
      .intermediateOperation()
      .intermediateOperation()
      .terminalOperation();
```

Example:

``` java
List<Integer> numbers = List.of(12, 211, 2, 4, 6, 8);

numbers.stream()
       .filter(n -> n > 5)
       .forEach(System.out::println);
```

**Output:**

``` text
12
211
6
8
```

`filter()` selects values greater than 5. `forEach()` prints the
selected values and executes the pipeline.

**Important:** A stream is generally consumed after a terminal
operation. Create a new stream from the source if you want to process
the data again.

------------------------------------------------------------------------

# Part 2: Intermediate Operations

Intermediate operations return another stream. They are lazy: they do
not normally process elements until a terminal operation is invoked.

The ten methods covered here are:

1.  `filter()`
2.  `map()`
3.  `mapToInt()`
4.  `mapToDouble()`
5.  `flatMap()`
6.  `sorted()`
7.  `limit()`
8.  `skip()`
9.  `distinct()`
10. `peek()`

## 1. `filter()` --- Select elements

Selects elements that satisfy a condition. The condition is provided as
a Predicate and returns `true` or `false`.

``` java
List<Integer> numbers = List.of(12, 211, 2, 4, 6, 8);

numbers.stream()
       .filter(n -> n > 5)
       .forEach(System.out::println);
```

**Output:**

``` text
12
211
6
8
```

Another example: collect values greater than 20.

``` java
List<Integer> result = numbers.stream()
    .filter(n -> n > 20)
    .toList();

System.out.println(result); // [211]
```

**Remember:** `filter()` selects; it does not modify the selected
values.

## 2. `map()` --- Transform elements

Transforms each element into another value using a Function.

``` java
List<Integer> numbers = List.of(1, 2, 3, 4);

List<Integer> result = numbers.stream()
    .map(n -> n * 2)
    .toList();

System.out.println(result); // [2, 4, 6, 8]
```

It can also change the element type:

``` java
List<String> names = List.of("java", "python", "c");

List<Integer> lengths = names.stream()
    .map(String::length)
    .toList();

System.out.println(lengths); // [4, 6, 1]
```

**Remember:** `map()` transforms every element individually.

## 3. `mapToInt()` --- Convert to `IntStream`

Converts stream elements into primitive `int` values. It returns an
`IntStream`, which provides numeric operations such as `sum()`,
`average()`, `min()`, and `max()`.

``` java
List<String> names = List.of("Java", "Python", "C");

int totalLength = names.stream()
    .mapToInt(String::length)
    .sum();

System.out.println(totalLength); // 12
```

Another example:

``` java
List<Integer> numbers = List.of(10, 20, 30);

int sum = numbers.stream()
    .mapToInt(Integer::intValue)
    .sum();

System.out.println(sum); // 60
```

**Why use it?**

-   It gives access to primitive numeric stream operations.
-   It avoids keeping numeric results boxed as `Integer` in the
    resulting stream.
-   It is useful for calculations such as sum and average.

## 4. `mapToDouble()` --- Convert to `DoubleStream`

Converts each element into a primitive `double` and returns a
`DoubleStream`.

``` java
List<Integer> numbers = List.of(10, 20, 30, 40);

double average = numbers.stream()
    .mapToDouble(Integer::doubleValue)
    .average()
    .orElse(0.0);

System.out.println(average); // 25.0
```

Another example:

``` java
List<String> prices = List.of("10.5", "20.5", "30.0");

double total = prices.stream()
    .mapToDouble(Double::parseDouble)
    .sum();

System.out.println(total); // 61.0
```

## 5. `flatMap()` --- Flatten nested data

Use `flatMap()` when each element represents another stream or
collection and you want one combined stream.

Consider a list containing multiple lists:

``` java
List<List<Integer>> numbers = List.of(
    List.of(1, 2, 3),
    List.of(6, 7, 8)
);
```

Using `flatMap()`:

``` java
numbers.stream()
       .flatMap(list -> list.stream())
       .forEach(System.out::println);
```

**Output:**

``` text
1
2
3
6
7
8
```

Conceptually:

``` text
Before:
[[1, 2, 3], [6, 7, 8]]

After flatMap():
[1, 2, 3, 6, 7, 8]
```

You can combine it with other operations:

``` java
List<Integer> result = numbers.stream()
    .flatMap(List::stream)
    .filter(n -> n > 2)
    .map(n -> n * 2)
    .toList();

System.out.println(result); // [6, 12, 14, 16]
```

**Remember:** `map()` transforms each element; `flatMap()` transforms
and flattens nested streams.

## 6. `sorted()` --- Sort elements

Sorts elements in their natural order by default.

``` java
List<Integer> numbers = List.of(12, 211, 2, 4, 6, 8);

List<Integer> result = numbers.stream()
    .sorted()
    .toList();

System.out.println(result); // [2, 4, 6, 8, 12, 211]
```

Descending order:

``` java
List<Integer> descending = numbers.stream()
    .sorted(Comparator.reverseOrder())
    .toList();

System.out.println(descending); // [211, 12, 8, 6, 4, 2]
```

Sorting strings:

``` java
List<String> names = List.of("Ravi", "Anu", "Kiran");

names.stream()
     .sorted()
     .forEach(System.out::println);
```

**Remember:** `sorted()` sorts the elements in the stream.

## 7. `limit(n)` --- Take the first N elements

Restricts the stream to at most the first `n` elements.

``` java
List<Integer> numbers = List.of(10, 20, 30, 40, 50);

numbers.stream()
       .limit(3)
       .forEach(System.out::println);
```

**Output:**

``` text
10
20
30
```

Example with an infinite stream:

``` java
Stream.iterate(1, n -> n + 1)
      .limit(5)
      .forEach(System.out::println);
```

**Output:**

``` text
1
2
3
4
5
```

**Remember:** `limit(5)` takes at most five elements.

## 8. `skip(n)` --- Skip the first N elements

Skips the first `n` elements and returns the remaining elements.

``` java
List<Integer> numbers = List.of(10, 20, 30, 40, 50);

numbers.stream()
       .skip(2)
       .forEach(System.out::println);
```

**Output:**

``` text
30
40
50
```

### Combining `limit()` and `skip()`

``` java
Stream.iterate(1, n -> n + 1)
      .skip(12)
      .limit(5)
      .forEach(System.out::println);
```

**Output:**

``` text
13
14
15
16
17
```

The first 12 values are skipped, and the next 5 are taken.

## 9. `distinct()` --- Remove duplicates

Returns distinct elements according to their equality.

``` java
List<Integer> numbers = List.of(1, 2, 2, 3, 3, 4, 4);

List<Integer> result = numbers.stream()
    .distinct()
    .toList();

System.out.println(result); // [1, 2, 3, 4]
```

For an ordered stream, the first occurrence of each distinct value is
retained in encounter order.

## 10. `peek()` --- Inspect elements

Allows you to perform an action as elements pass through the pipeline.
It is mainly useful for debugging.

``` java
List<Integer> numbers = List.of(1, 2, 3, 4);

List<Integer> result = numbers.stream()
    .peek(n -> System.out.println("Before map: " + n))
    .map(n -> n * 2)
    .peek(n -> System.out.println("After map: " + n))
    .toList();

System.out.println(result);
```

Possible output:

``` text
Before map: 1
After map: 2
Before map: 2
After map: 4
Before map: 3
After map: 6
Before map: 4
After map: 8
[2, 4, 6, 8]
```

**Important:** `peek()` is not a replacement for `forEach()`. It is an
intermediate operation, so it needs a terminal operation to trigger
processing. Avoid relying on `peek()` for essential side effects.

------------------------------------------------------------------------

## Intermediate methods --- Quick revision

  Method            Main purpose
  ----------------- -----------------------------------
  `filter()`        Select elements using a condition
  `map()`           Transform elements
  `mapToInt()`      Convert to `IntStream`
  `mapToDouble()`   Convert to `DoubleStream`
  `flatMap()`       Flatten nested streams
  `sorted()`        Sort elements
  `limit()`         Take the first N elements
  `skip()`          Skip the first N elements
  `distinct()`      Remove duplicates
  `peek()`          Inspect elements for debugging

------------------------------------------------------------------------

# Part 3: Terminal Operations

Terminal operations finish a stream pipeline. They produce a result or
perform an action, and trigger the processing of the stream.

The categories covered here are:

1.  Collecting results
2.  Reducing
3.  Aggregating
4.  Searching
5.  Matching
6.  Iteration

## 1. Collecting results

### A. `toList()`

Collects stream elements into an unmodifiable List.

``` java
List<Integer> numbers = List.of(11, 23, 1, 2, 5, 2, 3, 90);

List<Integer> result = numbers.stream()
    .filter(n -> n > 5)
    .toList();

System.out.println(result); // [11, 23, 90]
```

**Important:** The list returned by `Stream.toList()` is unmodifiable.
Attempting to add or remove elements throws
`UnsupportedOperationException`.

Available since Java 16.

### B. `collect()`

Collects stream elements into a result such as a List, Set, or Map using
a Collector.

Import:

``` java
import java.util.stream.Collectors;
```

**Collect into a List:**

``` java
List<Integer> list = numbers.stream()
    .filter(n -> n > 2)
    .collect(Collectors.toList());

System.out.println(list);
```

**Collect into a Set:**

``` java
Set<Integer> set = numbers.stream()
    .filter(n -> n > 2)
    .collect(Collectors.toSet());

System.out.println(set);
```

**Collect into a Map:**

``` java
List<String> names = List.of("Anu", "Ravi", "Kiran");

Map<String, Integer> nameLengths = names.stream()
    .collect(Collectors.toMap(
        name -> name,
        String::length
    ));

System.out.println(nameLengths);
```

### `toList()` vs `collect(Collectors.toList())`

  -----------------------------------------------------------------------
  `toList()`                          `collect(Collectors.toList())`
  ----------------------------------- -----------------------------------
  Available since Java 16             Available since Java 8

  Returns an unmodifiable List        Does not guarantee a particular
                                      List implementation or mutability

  Shorter syntax                      Uses the Collector API
  -----------------------------------------------------------------------

If you specifically need a mutable `ArrayList`, use:

``` java
List<Integer> mutableList = numbers.stream()
    .filter(n -> n > 2)
    .collect(Collectors.toCollection(ArrayList::new));

mutableList.add(100);
```

------------------------------------------------------------------------

## 2. Reducing --- `reduce()`

Combines stream elements into a single result.

### Example: Calculate sum

``` java
List<Integer> numbers = List.of(10, 20, 30, 40);

int sum = numbers.stream()
    .reduce(0, (a, b) -> a + b);

System.out.println(sum); // 100
```

How it works:

``` text
Initial value = 0

0 + 10 = 10
10 + 20 = 30
30 + 30 = 60
60 + 40 = 100
```

### Example: Find product

``` java
int product = numbers.stream()
    .reduce(1, (a, b) -> a * b);

System.out.println(product); // 240000
```

### Example: Find maximum using reduce

``` java
int maximum = numbers.stream()
    .reduce(Integer.MIN_VALUE, (a, b) -> a > b ? a : b);

System.out.println(maximum); // 40
```

**Remember:** `reduce()` combines many elements into one result.

------------------------------------------------------------------------

## 3. Aggregating operations

These operations calculate common statistics.

### A. `sum()`

Calculates the sum of numeric elements in an `IntStream`, `LongStream`,
or `DoubleStream`.

``` java
int sum = numbers.stream()
    .mapToInt(Integer::intValue)
    .sum();

System.out.println(sum);
```

### B. `max()`

Finds the maximum element.

``` java
OptionalInt maximum = numbers.stream()
    .mapToInt(Integer::intValue)
    .max();

System.out.println(maximum); // OptionalInt[40]
```

### C. `min()`

Finds the minimum element.

``` java
OptionalInt minimum = numbers.stream()
    .mapToInt(Integer::intValue)
    .min();

System.out.println(minimum); // OptionalInt[10]
```

### D. `average()`

Calculates the average of numeric elements.

``` java
OptionalDouble average = numbers.stream()
    .mapToInt(Integer::intValue)
    .average();

System.out.println(average); // OptionalDouble[25.0]
```

### E. `count()`

Counts the number of elements and returns a `long`.

``` java
long count = numbers.stream()
    .filter(n -> n > 15)
    .count();

System.out.println(count); // 3
```

### Numeric operations --- Return types

  Operation     On `IntStream`     On `DoubleStream`
  ------------- ------------------ -------------------
  `sum()`       `int`              `double`
  `max()`       `OptionalInt`      `OptionalDouble`
  `min()`       `OptionalInt`      `OptionalDouble`
  `average()`   `OptionalDouble`   `OptionalDouble`
  `count()`     `long`             `long`

**Why do `max()`, `min()`, and `average()` return Optional types?**

Because the stream might be empty. For an empty stream, there is no
maximum, minimum, or average value.

------------------------------------------------------------------------

## 4. Searching operations

### A. `findFirst()`

Returns the first element of the stream as an Optional.

``` java
List<Integer> numbers = List.of(11, 23, 1, 2, 5, 90);

Optional<Integer> result = numbers.stream()
    .filter(n -> n > 10)
    .findFirst();

System.out.println(result); // Optional[11]
```

### B. `findAny()`

Returns any element of the stream as an Optional.

``` java
Optional<Integer> result = numbers.stream()
    .filter(n -> n > 10)
    .findAny();

System.out.println(result);
```

For a sequential stream, it often returns the first matching element,
but that is not guaranteed by `findAny()`. It is particularly useful
when working with parallel streams.

------------------------------------------------------------------------

## 5. Matching operations

These operations check whether elements satisfy a condition. They return
a boolean.

### A. `anyMatch()`

Returns `true` if at least one element satisfies the condition.

``` java
boolean result = numbers.stream()
    .anyMatch(n -> n > 50);

System.out.println(result); // true
```

### B. `allMatch()`

Returns `true` only if every element satisfies the condition.

``` java
boolean result = numbers.stream()
    .allMatch(n -> n > 0);

System.out.println(result); // true
```

### C. `noneMatch()`

Returns `true` if no elements satisfy the condition.

``` java
boolean result = numbers.stream()
    .noneMatch(n -> n < 0);

System.out.println(result); // true
```

### Easy way to remember

  Method          Meaning
  --------------- ----------------------------
  `anyMatch()`    At least one should match
  `allMatch()`    Every element should match
  `noneMatch()`   No element should match

**Important:** For an empty stream, `anyMatch()` returns `false`, while
`allMatch()` and `noneMatch()` return `true`.

------------------------------------------------------------------------

## 6. Iteration operations

### A. `forEach()`

Performs an action for every element.

``` java
List<Integer> numbers = List.of(10, 20, 30);

numbers.stream()
       .forEach(System.out::println);
```

### B. `forEachOrdered()`

Performs an action for every element while maintaining encounter order.

``` java
numbers.parallelStream()
       .forEachOrdered(System.out::println);
```

### Difference between `forEach()` and `forEachOrdered()`

  -----------------------------------------------------------------------
  `forEach()`                         `forEachOrdered()`
  ----------------------------------- -----------------------------------
  Performs an action on each element  Performs an action on each element

  Does not guarantee encounter order  Maintains encounter order
  for parallel streams                

  May allow more flexible parallel    May reduce parallel execution
  execution                           flexibility
  -----------------------------------------------------------------------

For a sequential stream, both normally process elements in encounter
order.

------------------------------------------------------------------------

# Part 4: Complete Practical Program

This program combines several intermediate and terminal operations.

``` java
import java.util.*;
import java.util.stream.Collectors;

public class StreamPractice {
    public static void main(String[] args) {

        List<Integer> numbers =
            new ArrayList<>(List.of(11, 23, 1, 2, 5, 2, 3, 90));

        // 1. Filter and map
        numbers.stream()
            .filter(n -> n > 5)
            .map(n -> n * 2)
            .forEach(System.out::println);

        // 2. Collect into a List
        List<Integer> list = numbers.stream()
            .filter(n -> n > 2)
            .collect(Collectors.toList());

        System.out.println("List: " + list);

        // 3. Collect into a Set
        Set<Integer> set = numbers.stream()
            .filter(n -> n > 2)
            .collect(Collectors.toSet());

        System.out.println("Set: " + set);

        // 4. Reduce
        int sum = numbers.stream()
            .reduce(0, (a, b) -> a + b);

        System.out.println("Sum using reduce: " + sum);

        // 5. Count
        long count = numbers.stream()
            .filter(n -> n > 2)
            .count();

        System.out.println("Count: " + count);

        // 6. Find first
        Optional<Integer> first = numbers.stream()
            .filter(n -> n > 10)
            .findFirst();

        System.out.println("First: " + first);

        // 7. Matching
        boolean any = numbers.stream()
            .anyMatch(n -> n % 2 == 0);

        System.out.println("Any even number: " + any);

        // 8. Sum using IntStream
        int total = numbers.stream()
            .mapToInt(Integer::intValue)
            .sum();

        System.out.println("Sum: " + total);

        // 9. Average
        OptionalDouble average = numbers.stream()
            .mapToDouble(Integer::doubleValue)
            .average();

        System.out.println("Average: " + average);

        // 10. Maximum and minimum
        OptionalInt maximum = numbers.stream()
            .mapToInt(Integer::intValue)
            .max();

        OptionalInt minimum = numbers.stream()
            .mapToInt(Integer::intValue)
            .min();

        System.out.println("Maximum: " + maximum);
        System.out.println("Minimum: " + minimum);
    }
}
```

------------------------------------------------------------------------

# Part 5: Complete Revision Tables

## Intermediate vs Terminal operations

  -----------------------------------------------------------------------
  Feature                 Intermediate            Terminal
  ----------------------- ----------------------- -----------------------
  Purpose                 Transform or filter     Produce a result or
                          data                    perform an action

  Return                  Usually another Stream  Non-stream result or no
                                                  result

  Execution               Lazy                    Triggers pipeline
                                                  execution

  Examples                `filter()`, `map()`,    `collect()`, `count()`,
                          `sorted()`              `forEach()`
  -----------------------------------------------------------------------

## Intermediate operations

    No. Method            Purpose
  ----- ----------------- -----------------------------------
      1 `filter()`        Select elements using a condition
      2 `map()`           Transform elements
      3 `mapToInt()`      Convert to IntStream
      4 `mapToDouble()`   Convert to DoubleStream
      5 `flatMap()`       Flatten nested streams
      6 `sorted()`        Sort elements
      7 `limit()`         Take first N elements
      8 `skip()`          Skip first N elements
      9 `distinct()`      Remove duplicates
     10 `peek()`          Inspect elements for debugging

## Terminal operations

  -----------------------------------------------------------------------
  Category                Methods                 Purpose
  ----------------------- ----------------------- -----------------------
  Collecting              `toList()`, `collect()` Store results

  Reducing                `reduce()`              Combine elements

  Aggregating             `sum()`, `max()`,       Calculate results
                          `min()`, `average()`,   
                          `count()`               

  Searching               `findFirst()`,          Find elements
                          `findAny()`             

  Matching                `anyMatch()`,           Check conditions
                          `allMatch()`,           
                          `noneMatch()`           

  Iteration               `forEach()`,            Process elements
                          `forEachOrdered()`      
  -----------------------------------------------------------------------

------------------------------------------------------------------------

# Part 6: Important Exam and Interview Points

1.  Intermediate operations are lazy.
2.  Terminal operations trigger stream processing.
3.  A stream cannot normally be reused after a terminal operation.
4.  `filter()` uses a Predicate.
5.  `map()` uses a Function.
6.  `flatMap()` flattens nested streams.
7.  `mapToInt()` returns `IntStream`.
8.  `mapToDouble()` returns `DoubleStream`.
9.  `limit()` restricts the number of elements.
10. `skip()` ignores the first specified number of elements.
11. `distinct()` uses equality to identify duplicates.
12. `peek()` is mainly used for debugging.
13. `findFirst()` and `findAny()` return Optional values.
14. `count()` returns `long`.
15. `average()` returns `OptionalDouble`.
16. `max()` and `min()` on primitive streams return Optional primitive
    types.
17. `forEachOrdered()` maintains encounter order, including for parallel
    streams.
18. `Stream.toList()` returns an unmodifiable List.

------------------------------------------------------------------------

# Part 7: Practice Questions

Try answering these without looking at the examples.

### Beginner

1.  What are the three parts of a Stream pipeline?
2.  What is the difference between `filter()` and `map()`?
3.  What is the difference between `limit()` and `skip()`?
4.  What does `distinct()` do?
5.  What is the return type of `count()`?

### Intermediate

6.  What is the difference between `map()` and `flatMap()`?
7.  Why do we use `mapToInt()`?
8.  What is the difference between `toList()` and `collect()`?
9.  What is the difference between `findFirst()` and `findAny()`?
10. What is the difference between `anyMatch()`, `allMatch()`, and
    `noneMatch()`?

### Coding practice

**1.** Given a list of integers, print only even numbers.

**2.** Given a list of integers, multiply every element by 5 and collect
the result into a List.

**3.** Given a nested list, flatten it into one list.

**4.** Find the maximum and minimum numbers in a list.

**5.** Calculate the average of all numbers greater than 10.

**6.** Remove duplicate elements and sort the remaining elements in
descending order.

**7.** Find the first number greater than 50.

**8.** Check whether all numbers in a list are positive.

------------------------------------------------------------------------

## Final one-line summary

**Intermediate operations transform the stream; terminal operations
produce the final result or perform an action.**
