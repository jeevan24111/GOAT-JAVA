# Java Streams --- Day 30.01

## 1. What is a Stream in Java?

A **Stream** is a sequence of elements that lets you process data in a
declarative way. It is commonly used with collections such as `List` and
`Set`.

Streams make operations such as filtering, transforming, sorting, and
collecting data easier to read and combine.

> **Important:** A Java Stream is not a data structure. It does not
> store elements; it processes elements from a source.

## 2. Why use Streams?

Imagine you have a list of employees and need to:

1.  Find employees whose salary is greater than `50,000`.
2.  Extract their names.
3.  Store those names in a new list.

You can do this with loops and conditional statements, but Streams let
you express the steps as a pipeline.

## 3. The three parts of a Stream pipeline

A typical Stream pipeline has:

1.  **Source** --- where the data comes from, such as `list.stream()`.
2.  **Intermediate operation(s)** --- operations that transform or
    filter the stream, such as `filter()` and `map()`.
3.  **Terminal operation** --- finishes the pipeline and produces a
    result or side effect, such as `collect()` or `forEach()`.

**Remember:** A source and a terminal operation are required to execute
a pipeline. Intermediate operations are optional; you can have zero or
more.

``` java
list.stream()                 // Source
    .filter(x -> x > 3)       // Intermediate operation
    .map(x -> x * 2)          // Intermediate operation
    .forEach(System.out::println); // Terminal operation
```

## 4. Important Stream operations

  -----------------------------------------------------------------------
  Operation               Type                    Purpose
  ----------------------- ----------------------- -----------------------
  `stream()`              Source                  Creates a stream from a
                                                  collection

  `filter()`              Intermediate            Keeps elements that
                                                  satisfy a condition

  `map()`                 Intermediate            Converts each element
                                                  into another value

  `sorted()`              Intermediate            Sorts the elements

  `distinct()`            Intermediate            Removes duplicate
                                                  elements

  `limit(n)`              Intermediate            Keeps at most the first
                                                  `n` elements

  `forEach()`             Terminal                Performs an action for
                                                  each element

  `collect()`             Terminal                Collects results, often
                                                  into a list

  `count()`               Terminal                Returns the number of
                                                  elements

  `toList()`              Terminal                Collects elements into
                                                  an unmodifiable list
                                                  (Java 16+)
  -----------------------------------------------------------------------

## 5. Correcting the example

Original code:

``` java
list.stream()
    .map(x -> x > 3)
    .forEach(System.out::println);
```

This compiles, but `map(x -> x > 3)` converts every integer into a
boolean. It prints `false` or `true`; it does **not** keep only the
numbers greater than 3.

Use `filter()` when you want to select elements based on a condition:

``` java
List<Integer> list = new ArrayList<>();
list.addAll(List.of(1, 2, 3, 4, 5, 6));

list.stream()
    .filter(x -> x > 3)
    .forEach(System.out::println);
```

**Output:**

``` text
4
5
6
```

### `filter()` vs `map()`

-   `filter()` decides **which elements stay**.
-   `map()` decides **what each element becomes**.

Example using both:

``` java
list.stream()
    .filter(x -> x > 3)  // Keep values greater than 3
    .map(x -> x * 10)    // Convert each kept value
    .forEach(System.out::println);
```

**Output:**

``` text
40
50
60
```

## 6. Employee example: salary greater than 50,000

Assume an `Employee` class has `getSalary()` and `getName()` methods.

``` java
import java.util.List;

class Employee {
    private final String name;
    private final double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee("Asha", 60000),
            new Employee("Rahul", 45000),
            new Employee("Meera", 75000)
        );

        List<String> highEarners = employees.stream()
            .filter(employee -> employee.getSalary() > 50000)
            .map(Employee::getName)
            .toList();

        System.out.println(highEarners);
    }
}
```

**Output:**

``` text
[Asha, Meera]
```

Pipeline breakdown:

1.  `employees.stream()` --- creates a stream from the employee list.
2.  `filter(...)` --- keeps employees with salary greater than `50,000`.
3.  `map(Employee::getName)` --- converts each employee into their name.
4.  `toList()` --- collects the names into a list.

## 7. Key points to remember

-   Streams were introduced in **Java 8**.
-   A stream pipeline processes data from a source.
-   Intermediate operations are **lazy**: they do not run until a
    terminal operation is invoked.
-   A stream is generally intended to be used only once.
-   `filter()` is for selection; `map()` is for transformation.
-   A stream does not modify the original collection unless your own
    operations explicitly change its elements or external state.
-   Prefer `collect(...)` when targeting older Java versions;
    `Stream.toList()` is available from Java 16.

## Quick revision

``` java
List<Integer> result = List.of(1, 2, 3, 4, 5, 6)
    .stream()
    .filter(n -> n > 3)
    .map(n -> n * 2)
    .toList();

System.out.println(result); // [8, 10, 12]
```

**One-line summary:** `filter()` selects elements, `map()` transforms
elements, and a terminal operation executes the Stream pipeline.
