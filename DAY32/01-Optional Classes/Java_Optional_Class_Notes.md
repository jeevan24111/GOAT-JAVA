# Java `Optional` Class

> **Topic:** Java Optional API\
> **Purpose:** Represent a value that may or may not be present, while
> making missing values explicit.

------------------------------------------------------------------------

## 1. Why do we need `Optional`?

In Java, a method may return `null` when a value is unavailable. If we
try to use that value without checking it, Java can throw a
`NullPointerException`.

### Example: The null-checking problem

``` java
public class NullExample {
    static String getName() {
        return null;
    }

    public static void main(String[] args) {
        String name = getName();

        if (name != null) {
            System.out.println(name.length());
        } else {
            System.out.println("Name is not available");
        }
    }
}
```

Checking for `null` repeatedly can make code lengthy and difficult to
maintain. This is sometimes called **null-checking hell**.

`Optional<T>` provides a container that either:

-   contains a non-null value of type `T`, or
-   is empty.

Think of an `Optional` as a small box: the box may contain a value, or
it may be empty.

``` java
Optional<String> name = Optional.of("Hello");
Optional<String> emptyName = Optional.empty();
```

**Important:** `Optional` does not eliminate every possible
`NullPointerException`, and it is not intended to replace every use of
`null`. It is commonly used as a method's return type when a result may
be absent.

------------------------------------------------------------------------

## 2. Creating an `Optional`

There are three commonly used static factory methods.

### A. `Optional.of(value)`

Use `of()` when the value is definitely non-null.

``` java
Optional<String> subject = Optional.of("Java");
System.out.println(subject); // Optional[Java]
```

If you pass `null` to `Optional.of()`, it throws a
`NullPointerException`.

``` java
// This throws NullPointerException:
Optional<String> subject = Optional.of(null);
```

### B. `Optional.ofNullable(value)`

Use `ofNullable()` when the value might be `null`.

``` java
String value = null;

Optional<String> result = Optional.ofNullable(value);
System.out.println(result); // Optional.empty
```

If the value is non-null, it creates a populated `Optional`. If it is
`null`, it creates an empty `Optional`.

``` java
String value = "Java";
Optional<String> result = Optional.ofNullable(value);

System.out.println(result); // Optional[Java]
```

### C. `Optional.empty()`

Use `empty()` when there is no value.

``` java
Optional<String> result = Optional.empty();
System.out.println(result); // Optional.empty
```

### Quick comparison

  -------------------------------------------------------------------------------
  Method                         When to use it          If the argument is
                                                         `null`
  ------------------------------ ----------------------- ------------------------
  `Optional.of(value)`           Value is guaranteed to  Throws
                                 be non-null             `NullPointerException`

  `Optional.ofNullable(value)`   Value may be null       Returns
                                                         `Optional.empty()`

  `Optional.empty()`             No value is available   Creates an empty
                                                         Optional
  -------------------------------------------------------------------------------

------------------------------------------------------------------------

## 3. Getting a value from an `Optional`

### A. `get()`

Returns the contained value.

``` java
Optional<String> name = Optional.of("Adithya");
System.out.println(name.get()); // Adithya
```

**Avoid calling `get()Java_Optional_Class_Notes (1).md` blindly.** If the `Optional` is empty, `get()`
throws `NoSuchElementException`.

``` java
Optional<String> name = Optional.empty();

// System.out.println(name.get()); // NoSuchElementException
```

Prefer methods such as `orElse()`, `orElseGet()`, or `orElseThrow()`
when obtaining a value.

### B. `isPresent()`

Checks whether a value exists. It returns `true` if present and `false`
if empty.

``` java
Optional<String> name = Optional.of("Java");

if (name.isPresent()) {
    System.out.println(name.get());
} else {
    System.out.println("No value found");
}
```

This is safe, although `ifPresent()` is often more concise when you only
need to perform an action.

### C. `isEmpty()`

Checks whether the `Optional` has no value. Available since Java 11.

``` java
Optional<String> name = Optional.empty();

if (name.isEmpty()) {
    System.out.println("No value found");
}
```

### D. `ifPresent(action)`

Runs the supplied action only when a value is present.

``` java
Optional<String> name = Optional.of("Java");

name.ifPresent(value -> System.out.println(value));
```

If the `Optional` is empty, the action is not executed.

You can also use a method reference:

``` java
name.ifPresent(System.out::println);
```

### E. `ifPresentOrElse(action, emptyAction)`

Handles both situations:

-   If a value is present, it executes the first action.
-   If the `Optional` is empty, it executes the second action.

Available since Java 9.

``` java
Optional<String> name = Optional.of("Java");
Optional<String> emptyName = Optional.empty();

name.ifPresentOrElse(
    value -> System.out.println("Name: " + value),
    () -> System.out.println("No name found")
);

emptyName.ifPresentOrElse(
    value -> System.out.println("Name: " + value),
    () -> System.out.println("No name found")
);
```

------------------------------------------------------------------------

## 4. Providing default values

Java provides three useful methods for handling an empty `Optional`.

### A. `orElse(defaultValue)`

Returns the contained value if present; otherwise, returns the supplied
default value.

``` java
Optional<String> first = Optional.of("Hello");
Optional<String> second = Optional.empty();

String result1 = first.orElse("Unknown");
String result2 = second.orElse("Unknown");

System.out.println(result1); // Hello
System.out.println(result2); // Unknown
```

**Note:** The argument to `orElse()` is evaluated even when the
`Optional` already contains a value.

### B. `orElseGet(supplier)`

Returns the contained value if present. Otherwise, it calls the supplied
`Supplier` to create a default value.

``` java
Optional<String> name = Optional.empty();

String result = name.orElseGet(() -> "Guest");
System.out.println(result); // Guest
```

The supplier is evaluated only when the `Optional` is empty.

### `orElse()` vs `orElseGet()`

``` java
static String getDefaultName() {
    System.out.println("Creating default name...");
    return "Guest";
}

public static void main(String[] args) {
    Optional<String> name = Optional.of("Adithya");

    String a = name.orElse(getDefaultName());
    String b = name.orElseGet(() -> getDefaultName());
}
```

-   `orElse()` evaluates `getDefaultName()` even though the value is
    present.
-   `orElseGet()` does not call the supplier because the value is
    present.

Use `orElseGet()` when producing the default value is expensive or has
side effects.

### C. `orElseThrow()`

Returns the contained value if present; otherwise, throws an exception.

``` java
Optional<String> name = Optional.empty();

String result = name.orElseThrow(
    () -> new RuntimeException("Name not found")
);
```

If the value is present, no exception is thrown.

The no-argument form `orElseThrow()` throws `NoSuchElementException`
when empty.

------------------------------------------------------------------------

## 5. Transforming and filtering values

These methods are useful when you want to process an Optional without
manually checking it.

### A. `map()`

Transforms the value inside an `Optional` and wraps the transformed
result in another `Optional`.

``` java
Optional<String> name = Optional.of("JAVA");

Optional<String> lowerCaseName =
    name.map(value -> value.toLowerCase());

System.out.println(lowerCaseName); // Optional[java]
```

If the original `Optional` is empty, `map()` returns an empty `Optional`
without running the mapping function.

### B. `filter()`

Keeps the value only if it satisfies a condition. Otherwise, it returns
an empty `Optional`.

``` java
Optional<Integer> age = Optional.of(20);

Optional<Integer> eligibleAge =
    age.filter(value -> value >= 18);

System.out.println(eligibleAge); // Optional[20]
```

If the age is below 18, the result is `Optional.empty`.

``` java
Optional<Integer> age = Optional.of(15);

Optional<Integer> eligibleAge =
    age.filter(value -> value >= 18);

System.out.println(eligibleAge); // Optional.empty
```

### C. `flatMap()`

Use `flatMap()` when the mapping function already returns an `Optional`.

It avoids creating a nested structure such as
`Optional<Optional<String>>`.

``` java
import java.util.Optional;

class User {
    private final String city;

    User(String city) {
        this.city = city;
    }

    Optional<String> getCity() {
        return Optional.ofNullable(city);
    }
}

public class FlatMapExample {
    public static void main(String[] args) {
        Optional<User> user = Optional.of(new User("Hyderabad"));

        Optional<String> city =
            user.flatMap(User::getCity);

        System.out.println(city); // Optional[Hyderabad]
    }
}
```

### `map()` vs `flatMap()`

  -----------------------------------------------------------------------
  Method                  Mapping function        Result
                          returns                 
  ----------------------- ----------------------- -----------------------
  `map()`                 A normal value, such as `Optional<String>`
                          `String`                

  `flatMap()`             An `Optional`, such as  `Optional<String>`
                          `Optional<String>`      
  -----------------------------------------------------------------------

For example:

``` java
Optional<User> user = Optional.of(new User("Hyderabad"));

// map produces Optional<Optional<String>>
Optional<Optional<String>> nested =
    user.map(User::getCity);

// flatMap produces Optional<String>
Optional<String> city =
    user.flatMap(User::getCity);
```

------------------------------------------------------------------------

## 6. Using `Optional` with Streams

A `Stream` processes multiple values. An `Optional` represents zero or
one value.

An `Optional` has a `stream()` method (available since Java 9). It
converts:

-   a populated `Optional` into a stream containing one element;
-   an empty `Optional` into an empty stream.

This makes it easy to remove empty Optionals from a stream.

``` java
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalStreamExample {
    public static void main(String[] args) {
        List<Optional<String>> users = Arrays.asList(
            Optional.of("Hello"),
            Optional.empty(),
            Optional.of("Java")
        );

        users.stream()
             .flatMap(Optional::stream)
             .forEach(System.out::println);
    }
}
```

**Output:**

``` text
Hello
Java
```

### How does it work?

1.  `users.stream()` creates a stream of `Optional<String>` objects.
2.  `Optional::stream` converts each Optional into a stream of zero or
    one values.
3.  `flatMap()` combines those streams into one stream, skipping empty
    ones.
4.  `forEach()` prints the remaining values.

------------------------------------------------------------------------

## 7. Practical example: `Optional` in a User class

A common use case is a method that may not be able to return a value,
such as a user's email address.

``` java
import java.util.Optional;

class User {
    private final String email;

    User(String email) {
        this.email = email;
    }

    public Optional<String> getEmail() {
        return Optional.ofNullable(email);
    }
}

public class UserExample {
    public static void main(String[] args) {
        User user1 = new User("abcd1@gmail.com");
        User user2 = new User(null);

        user1.getEmail().ifPresentOrElse(
            email -> System.out.println("Email: " + email),
            () -> System.out.println("Email not available")
        );

        user2.getEmail().ifPresentOrElse(
            email -> System.out.println("Email: " + email),
            () -> System.out.println("Email not available")
        );
    }
}
```

**Output:**

``` text
Email: abcd1@gmail.com
Email not available
```

The `getEmail()` method always returns an `Optional<String>`. It returns
a populated Optional when an email exists and an empty Optional when the
field is `null`.

**Good practice:** Callers should handle the returned Optional using its
API rather than immediately calling `get()`.

------------------------------------------------------------------------

## 8. Quick revision table

  -----------------------------------------------------------------------
  Method                              Purpose
  ----------------------------------- -----------------------------------
  `of()`                              Creates an Optional from a non-null
                                      value

  `ofNullable()`                      Creates an Optional from a possibly
                                      null value

  `empty()`                           Creates an empty Optional

  `get()`                             Gets the value; throws if empty

  `isPresent()`                       Checks whether a value exists

  `isEmpty()`                         Checks whether no value exists

  `ifPresent()`                       Runs an action when a value exists

  `ifPresentOrElse()`                 Runs one action when present and
                                      another when empty

  `orElse()`                          Returns the value or a default

  `orElseGet()`                       Returns the value or lazily creates
                                      a default

  `orElseThrow()`                     Returns the value or throws an
                                      exception

  `map()`                             Transforms a value

  `flatMap()`                         Transforms to an Optional without
                                      nesting

  `filter()`                          Keeps a value only when a condition
                                      is true

  `stream()`                          Converts an Optional into a stream
                                      of zero or one values
  -----------------------------------------------------------------------

------------------------------------------------------------------------

## 9. Important points to remember

1.  `Optional` is a container for a value that may be missing.
2.  Use `Optional.of()` only when you know the value is non-null.
3.  Use `Optional.ofNullable()` when the value might be null.
4.  Use `Optional.empty()` when no value is available.
5.  Avoid blindly calling `get()`.
6.  Use `ifPresent()` when you only need to perform an action for a
    present value.
7.  Use `orElseGet()` when creating a default value should happen only
    if needed.
8.  Use `map()` for normal transformations and `flatMap()` when the
    transformation already returns an Optional.
9.  `Optional` is especially useful as a return type. Avoid using it
    automatically for every field, parameter, or variable.
10. An Optional reference itself should not be `null`; return
    `Optional.empty()` instead.

### One-line summary

**`Optional` makes the possibility of a missing return value explicit
and provides methods to safely check, transform, filter, and retrieve
that value.**
