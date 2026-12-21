# Java Lambdas --- Day 29

A slightly expanded, beginner-friendly revision guide to lambda
expressions, functional interfaces, primitive functional interfaces,
method references, and function composition.

## 1. Lambda expressions and functional interfaces

A **lambda expression** is a short way to write the implementation of a
method belonging to a functional interface. It helps reduce boilerplate
code, especially when passing behavior to methods.

A **functional interface** is an interface that contains exactly **one
abstract method**. It can still contain multiple `default` and `static`
methods. The `@FunctionalInterface` annotation is optional, but useful
because the compiler checks that the interface follows this rule.

``` java
@FunctionalInterface
interface Calculator {
    int add(int a, int b);
}

public class Main {
    public static void main(String[] args) {
        Calculator c = (a, b) -> a + b;
        System.out.println(c.add(5, 10)); // 15
    }
}
```

Here, `(a, b) -> a + b` provides the implementation of the `add()`
method. The compiler understands the parameter and return types from the
`Calculator` interface.

### Common lambda shapes

``` java
() -> System.out.println("Hello"); // no parameters, no result
() -> 10;                           // no parameters, returns a value
x -> System.out.println(x);         // one parameter, no result
x -> x * x;                         // one parameter, returns a value
(a, b) -> System.out.println(a+b);  // multiple parameters, no result
(a, b) -> a + b;                    // multiple parameters, returns a value
```

A lambda can also use a **block body** when it needs multiple
statements. If the block returns a value, use `return`.

``` java
Function<Integer, Integer> square = x -> {
    int result = x * x;
    return result;
};
```

**Remember:** A lambda can be assigned to a functional-interface
reference. It is not a standalone method declaration.

## 2. Four common functional interfaces

Java provides many ready-made functional interfaces in the
`java.util.function` package. These four are especially important.

  Interface          Input → output   Main method   Typical use
  ------------------ ---------------- ------------- ----------------------
  `Function<T, R>`   `T → R`          `apply()`     Convert a value
  `Predicate<T>`     `T → boolean`    `test()`      Check a condition
  `Consumer<T>`      `T → void`       `accept()`    Use or print a value
  `Supplier<T>`      `() → T`         `get()`       Provide a value

``` java
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        Function<Integer, Integer> square = x -> x * x;
        System.out.println(square.apply(5)); // 25

        Predicate<Integer> isEven = x -> x % 2 == 0;
        System.out.println(isEven.test(5)); // false

        Consumer<Integer> print = x -> System.out.println(x);
        print.accept(5); // prints 5

        Supplier<Integer> value = () -> 2;
        System.out.println(value.get()); // 2
    }
}
```

### How to remember them

-   **Function:** takes a value and transforms it into another value.
-   **Predicate:** takes a value and answers a yes/no question (`true`
    or `false`).
-   **Consumer:** takes a value and performs an action; it does not
    return a result.
-   **Supplier:** takes no input and supplies a result.

The letters `T` and `R` represent generic types: `T` is the input type
and `R` is the result type.

## 3. Primitive functional interfaces

Generic interfaces such as `Function<Integer, Integer>` use wrapper
classes. When primitive values such as `int` are used with wrapper
types, Java may perform:

-   **Autoboxing:** primitive value → wrapper object, such as `int` →
    `Integer`.
-   **Unboxing:** wrapper object → primitive value, such as `Integer` →
    `int`.

These conversions can create extra overhead in code that processes many
numbers. Java provides primitive-specialized functional interfaces for
`int`, `long`, and `double` to avoid boxing for the primitive values
handled by those interfaces.

### Main primitive families

  ------------------------------------------------------------------------------------
  Purpose           `int`                `long`                `double`
  ----------------- -------------------- --------------------- -----------------------
  Primitive input → `IntFunction<R>`     `LongFunction<R>`     `DoubleFunction<R>`
  object result                                                

  Object input →    `ToIntFunction<T>`   `ToLongFunction<T>`   `ToDoubleFunction<T>`
  primitive result                                             

  Primitive input → `IntPredicate`       `LongPredicate`       `DoublePredicate`
  boolean                                                      

  Primitive input → `IntConsumer`        `LongConsumer`        `DoubleConsumer`
  no result                                                    

  No input →        `IntSupplier`        `LongSupplier`        `DoubleSupplier`
  primitive result                                             

  Primitive → same  `IntUnaryOperator`   `LongUnaryOperator`   `DoubleUnaryOperator`
  primitive                                                    
  ------------------------------------------------------------------------------------

### Examples of the primitive families

``` java
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        // int input -> object result (Integer in this example)
        IntFunction<Integer> triple = x -> x * 3;
        System.out.println(triple.apply(5)); // 15

        // object input -> int result
        ToIntFunction<String> length = s -> s.length();
        System.out.println(length.applyAsInt("Java")); // 4

        // int input -> boolean result
        IntPredicate positive = x -> x > 0;
        System.out.println(positive.test(10)); // true

        // int input -> no result
        IntConsumer show = x -> System.out.println(x);
        show.accept(56); // prints 56

        // no input -> int result
        IntSupplier number = () -> 23;
        System.out.println(number.getAsInt()); // 23

        // int input -> int result
        IntUnaryOperator multiplyByThree = x -> x * 3;
        System.out.println(multiplyByThree.applyAsInt(5)); // 15
    }
}
```

**Notice the method names:** primitive interfaces often use methods such
as `getAsInt()` and `applyAsInt()` rather than the generic `get()` or
`apply()`.

### Primitive binary operators

A unary operator accepts one value and returns a value of the same type.
A binary operator accepts **two values of the same primitive type** and
returns that same type.

``` java
IntUnaryOperator doubleIt = x -> x * 2;
System.out.println(doubleIt.applyAsInt(5)); // 10

IntBinaryOperator multiply = (x, y) -> x * y;
System.out.println(multiply.applyAsInt(2, 7)); // 14

LongBinaryOperator add = (x, y) -> x + y;
System.out.println(add.applyAsLong(10L, 20L)); // 30

DoubleBinaryOperator sum = (x, y) -> x + y;
System.out.println(sum.applyAsDouble(2.5, 3.5)); // 6.0
```

### Object + primitive consumers

These interfaces accept an object and a primitive value, then perform an
action without returning anything.

``` java
ObjIntConsumer<String> showPair =
    (text, number) -> System.out.println(text + number);

showPair.accept("Hello ", 5); // Hello 5
```

There are also `ObjLongConsumer<T>` and `ObjDoubleConsumer<T>`.

**Important:** Primitive-specialized interfaces reduce boxing only for
the primitive inputs or outputs they are designed to handle. They do not
mean that every use of a wrapper type disappears.

## 4. Method references

A **method reference** is a compact alternative to a lambda when the
lambda simply calls an existing method with the supplied arguments.

For example:

``` java
List<Integer> numbers = List.of(1, 2, 2, 3, 4);

// Lambda form
numbers.forEach(x -> System.out.println(x));

// Method-reference form
numbers.forEach(System.out::println);
```

Both forms pass each list element to `System.out.println()`.

### Common method-reference forms

``` java
System.out::println       // instance method on a particular object
String::toUpperCase       // instance method on an object of this type
Math::abs                 // static method
ArrayList::new            // constructor reference
```

A method reference must match the parameter and return types expected by
the functional interface.

**Important correction:** Method references are not limited to built-in
methods. You can reference your own methods too, as long as the method
is compatible with the target functional interface.

## 5. Function composition: `andThen()` and `compose()`

**Function composition** means combining two functions so that the
output of one function becomes the input of another.

Suppose:

-   `f(x) = x + 3`
-   `g(x) = x * 3`

There are two common ways to combine them:

  Method           Execution order     Mathematical form
  ---------------- ------------------- -------------------
  `f.andThen(g)`   Run `f`, then `g`   `g(f(x))`
  `f.compose(g)`   Run `g`, then `f`   `f(g(x))`

### `andThen()`

The function on the left runs first. Its result is passed to the
function inside `andThen()`.

``` java
Function<Integer, Integer> add = x -> x + 3;
Function<Integer, Integer> multiply = x -> x * 3;

System.out.println(add.andThen(multiply).apply(5));
// First: 5 + 3 = 8
// Next:  8 * 3 = 24
// Output: 24
```

### `compose()`

The function passed to `compose()` runs first. Its result is passed to
the function on the left.

``` java
Function<Integer, Integer> subtract = x -> x - 4;
Function<Integer, Integer> multiplyByFive = x -> x * 5;

System.out.println(subtract.compose(multiplyByFive).apply(6));
// First:  6 * 5 = 30
// Next:   30 - 4 = 26
// Output: 26
```

**Easy memory trick:** - `andThen`: current function first, supplied
function next. - `compose`: supplied function first, current function
next.

## 6. Function pipelining

**Pipelining** means chaining multiple operations so that each operation
receives the result of the previous one. With `Function`, you can build
this chain using `andThen()`.

``` java
Function<Integer, Integer> pipeline =
    ((Function<Integer, Integer>) x -> x + 4)
        .andThen(x -> x + 56)
        .andThen(x -> 4 + x * x);

System.out.println(pipeline.apply(5));
```

Step-by-step:

1.  Start with `5`.
2.  First function: `5 + 4 = 9`.
3.  Second function: `9 + 56 = 65`.
4.  Third function: `4 + (65 * 65) = 4229`.

**Output:** `4229`

The cast on the first lambda tells Java which functional-interface type
to use. Declaring the first function separately can make the chain
easier to read.

## 7. Method references with composition

Method references can also be combined using `andThen()` or `compose()`.

``` java
Function<String, String> toUpper = String::toUpperCase;
Function<String, Integer> getLength = String::length;

Function<String, Integer> upperCaseLength =
    toUpper.andThen(getLength);

System.out.println(upperCaseLength.apply("helloooo")); // 8
```

Execution:

1.  `"helloooo"` is passed to `toUpper`.
2.  `String::toUpperCase` produces `"HELLOOOO"`.
3.  That result is passed to `String::length`.
4.  The final result is `8`.

## 8. Corrections and useful notes from the original code

1.  **Calculator method mismatch:** The interface declared
    `additon(int, int, Calculator)`, while the class implemented
    `additon(int, int)`. An implementing class must use the same method
    signature. The example in this guide uses a simple two-argument
    `add()` method.

2.  **Printing a supplier:** `System.out.println(k1)` prints the
    supplier object reference, not the supplied number. Use
    `k1.getAsInt()` for an `IntSupplier`.

3.  **Using `Math::abs`:** `forEach(Math::abs)` is not suitable for
    printing absolute values because `forEach` expects an action that
    returns no result. Transform first, then print:

    ``` java
    numbers.stream()
        .map(Math::abs)
        .forEach(System.out::println);
    ```

4.  **Method references:** They work with compatible user-defined
    methods as well as built-in methods.

5.  **Unused import:** Remove
    `import java.util.stream.Gatherer.Integrator;` from the
    function-composition example if it is not used.

## Quick revision

  Concept                Remember
  ---------------------- ---------------------------------------------
  Functional interface   Exactly one abstract method
  `Function`             Input → result; `apply()`
  `Predicate`            Input → boolean; `test()`
  `Consumer`             Input → no result; `accept()`
  `Supplier`             No input → result; `get()`
  Primitive interfaces   Specialized for `int`, `long`, and `double`
  Method reference       Short form for a compatible method call
  `andThen()`            Current function first
  `compose()`            Supplied function first
  Pipelining             Chain operations together

**One-line summary:** Lambdas let you pass behavior concisely,
functional interfaces define the shape of that behavior, method
references shorten compatible method calls, and composition lets you
combine functions into a pipeline.
