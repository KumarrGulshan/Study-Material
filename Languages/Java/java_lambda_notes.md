# Java Lambda Expression Notes

Comprehensive notes on Java Lambdas introduced in [`Java 8`](Languages/Java/java_lambda_notes.md:3), covering the evolution from anonymous classes, syntax, functional interfaces, built-in interfaces, custom interfaces, and core features.

---

## 1. The "Why" Behind Lambdas (Before Java 8 vs. Java 8)

Before [`Java 8`](Languages/Java/java_lambda_notes.md:9), passing a small block of behavior (like a custom [`Comparator`](Languages/Java/java_lambda_notes.md:12)) required writing an anonymous inner class with multiple lines of boilerplate code:
- Defining the class without a name (`new Comparator<Integer>()`).
- `@Override` annotation.
- Method signature (`public int compare(Integer a, Integer b)`).

[`Java 8`](Languages/Java/java_lambda_notes.md:17) introduced **lambdas** to express the exact same behavior in a single concise line.

### Code Comparison

```java
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LambdaDemo {
    public static void main(String[] args) {
        // Old way: Anonymous class
        Comparator<Integer> old = new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a - b;
            }
        };

        // New way: Lambda expression
        Comparator<Integer> modern = (a, b) -> a - b;

        List<Integer> list1 = Arrays.asList(5, 2, 9, 1);
        List<Integer> list2 = Arrays.asList(5, 2, 9, 1);

        list1.sort(old);
        list2.sort(modern);

        System.out.println("Old way:    " + list1);
        System.out.println("Lambda way: " + list2);
    }
}
```

---

## 2. Lambda Syntax

A lambda expression is essentially an anonymous method with three parts:
1. **Parameters / Inputs**: E.g., `(a, b)` or `n` or `()`.
2. **Arrow Token (`->`)**: Separates inputs from the body.
3. **Body**: The expression or block of code executed. E.g., `a - b`.

---

## 3. Functional Interfaces

A lambda cannot exist in a vacuum; it requires a **Functional Interface**.
- **Definition**: An interface containing **exactly one abstract method**.
- **Annotation**: [`@FunctionalInterface`](Languages/Java/java_lambda_notes.md:65) is optional but recommended. It instructs the compiler to verify that the interface has only one abstract method, preventing accidental additions.

### Built-in Functional Interfaces (`java.util.function`)
[`Java 8`](Languages/Java/java_lambda_notes.md:71) provides common functional interfaces out of the box:

1. **[`Predicate<T>`](Languages/Java/java_lambda_notes.md:73)**: Takes a value, returns `boolean`. Method: [`test(T t)`](Languages/Java/java_lambda_notes.md:74).
2. **[`Function<T, R>`](Languages/Java/java_lambda_notes.md:77)**: Takes a value of type `T`, returns a result of type `R`. Method: [`apply(T t)`](Languages/Java/java_lambda_notes.md:78).
3. **[`Consumer<T>`](Languages/Java/java_lambda_notes.md:81)**: Takes a value, returns nothing (`void`). Method: [`accept(T t)`](Languages/Java/java_lambda_notes.md:82).
4. **[`Supplier<T>`](Languages/Java/java_lambda_notes.md:85)**: Takes no arguments, supplies/returns a value. Method: [`get()`](Languages/Java/java_lambda_notes.md:86).

#### Built-in Interfaces Demo Code
```java
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class BuiltInDemo {
    public static void main(String[] args) {
        // Predicate: takes value, returns boolean
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(4)); // true

        // Function: takes value, returns another value
        Function<String, Integer> length = s -> s.length();
        System.out.println(length.apply("Gulshan")); // 7

        // Consumer: takes value, returns nothing
        Consumer<String> shout = s -> System.out.println(s.toUpperCase());
        shout.accept("hello"); // HELLO

        // Supplier: takes nothing, returns value
        Supplier<Double> randomNum = () -> Math.random();
        System.out.println(randomNum.get());
    }
}
```

---

## 4. Custom Functional Interfaces

You can define your own functional interfaces and assign lambda expressions to them:

```java
@FunctionalInterface
interface Greeter {
    String greet(String name);
}

public class CustomDemo {
    public static void main(String[] args) {
        Greeter hello = name -> "Hello, " + name + "!";
        Greeter bye = name -> "See ya, " + name + ".";

        System.out.println(hello.greet("Gulshan")); // Hello, Gulshan!
        System.out.println(bye.greet("Gulshan"));   // See ya, Gulshan.
    }
}
```

---

## 5. Key Features of Lambdas

1. **Short Syntax**: Reduces verbose anonymous inner class boilerplate.
2. **Type Inference**: Java infers parameter types automatically (e.g., `(a, b)` instead of `(Integer a, Integer b)`).
3. **Variable Capture**: Can access local variables from outside the lambda scope, provided they are **final or effectively final** (never reassigned after initialization).
4. **Behavior Parameterization**: Pass functions/behavior as arguments (the foundation for Java Streams).
5. **Method References**: Shorthand notation (e.g., [`System.out::println`](Languages/Java/java_lambda_notes.md:162)) when a lambda simply calls an existing method.
