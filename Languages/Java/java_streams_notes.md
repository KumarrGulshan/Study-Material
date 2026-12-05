# Java Streams Notes

Comprehensive notes on Java Streams introduced in [`Java 8`](Languages/Java/java_streams_notes.md:3), covering stream pipelines, lazy evaluation, intermediate operations, terminal operations, advanced collectors, method references, [`Optional`](Languages/Java/java_streams_notes.md:3), [`flatMap()`](Languages/Java/java_streams_notes.md:3), parallel streams, and common gotchas.

---

## 1. Stream Pipeline Basics

A **Stream** is not a data structure; it does not store any data. Instead, it represents a **pipeline** that takes data from a source, processes it through intermediate steps, and finishes with a terminal operation.

### Pipeline Structure
1. **Source**: Where data originates (e.g., [`list.stream()`](Languages/Java/java_streams_notes.md:17)).
2. **Intermediate Operations**: Transform data along the conveyor belt (e.g., [`filter()`](Languages/Java/java_streams_notes.md:21), [`map()`](Languages/Java/java_streams_notes.md:22)). They return another stream.
3. **Terminal Operation**: Ends the pipeline and produces a result (e.g., [`collect()`](Languages/Java/java_streams_notes.md:23), [`forEach()`](Languages/Java/java_streams_notes.md:65)).

### Key Principles
- **Non-mutating**: Streams never change the original data source.
- **Lazy Evaluation**: Nothing in the pipeline executes until the terminal operation is invoked.

### Pipeline Example Code
```java
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamBasicDemo {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5, 2, 9, 1, 8);

        List<Integer> result = nums.stream()
                .filter(n -> n > 3)
                .map(n -> n * 2)
                .collect(Collectors.toList());

        System.out.println(result); // [10, 18, 16]
    }
}
```

---

## 2. Intermediate Operations

Intermediate operations shape and transform the data on the belt without triggering execution.

### [`filter()`](Languages/Java/java_streams_notes.md:62) and [`map()`](Languages/Java/java_streams_notes.md:63)
- **[`filter(Predicate<T> p)`](Languages/Java/java_streams_notes.md:62)**: Acts as a bouncer. Evaluates a [`Predicate`](Languages/Java/java_streams_notes.md:62) (true/false) and keeps only items returning `true`. Changes item count.
- **[`map(Function<T, R> f)`](Languages/Java/java_streams_notes.md:63)**: Acts as a transformer. Takes a [`Function`](Languages/Java/java_streams_notes.md:63) and transforms each item one-to-one. Changes item content/type.

### [`sorted()`](Languages/Java/java_streams_notes.md:66), [`distinct()`](Languages/Java/java_streams_notes.md:67), [`limit()`](Languages/Java/java_streams_notes.md:68), and [`skip()`](Languages/Java/java_streams_notes.md:68)
- **[`sorted()`](Languages/Java/java_streams_notes.md:66)**: Orders items using natural order or a custom [`Comparator`](Languages/Java/java_streams_notes.md:66).
- **[`distinct()`](Languages/Java/java_streams_notes.md:67)**: Removes duplicate elements based on [`equals()`](Languages/Java/java_streams_notes.md:67).
- **[`limit(long maxSize)`](Languages/Java/java_streams_notes.md:68)**: Keeps only the first `N` items.
- **[`skip(long n)`](Languages/Java/java_streams_notes.md:68)**: Skips the first `N` items.

### Intermediate Operations Demo Code
```java
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class IntermediateDemo {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5, 2, 9, 2, 8, 5, 1);

        // Sorted
        List<Integer> sorted = nums.stream().sorted().collect(Collectors.toList());

        // Distinct
        List<Integer> distinct = nums.stream().distinct().collect(Collectors.toList());

        // Top 3 unique values (Interview pattern)
        List<Integer> top3 = nums.stream()
                .distinct()
                .sorted((a, b) -> b - a)
                .limit(3)
                .collect(Collectors.toList());

        System.out.println(top3); // [9, 8, 5]
    }
}
```

---

## 3. Terminal Operations

Terminal operations fire the pipeline, consume the stream, and return a final result.

- **[`collect()`](Languages/Java/java_streams_notes.md:105)**: Gathers results into collections (List, Set, Map).
- **[`forEach()`](Languages/Java/java_streams_notes.md:106)**: Performs an action on each element using a [`Consumer`](Languages/Java/java_streams_notes.md:106).
- **[`count()`](Languages/Java/java_streams_notes.md:107)**: Returns the number of elements matching the stream.
- **[`reduce()`](Languages/Java/java_streams_notes.md:108)**: Boils elements down to a single aggregate value (e.g., sum).
- **[`anyMatch()`](Languages/Java/java_streams_notes.md:109)**, [`allMatch()`](Languages/Java/java_streams_notes.md:109), **[`noneMatch()`](Languages/Java/java_streams_notes.md:109)**: Returns boolean results based on predicate conditions.
- **[`findFirst()`](Languages/Java/java_streams_notes.md:110)**: Returns an [`Optional`](Languages/Java/java_streams_notes.md:110) containing the first element.

### Terminal Demo Code
```java
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class TerminalDemo {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5, 2, 9, 1, 8);

        // count
        long bigCount = nums.stream().filter(n -> n > 3).count();

        // reduce (sum)
        int sum = nums.stream().reduce(0, (a, b) -> a + b);

        // anyMatch
        boolean hasEven = nums.stream().anyMatch(n -> n % 2 == 0);

        // findFirst
        Optional<Integer> first = nums.stream().filter(n -> n > 6).findFirst();
        System.out.println(first.get()); // 9
    }
}
```

---

## 4. Advanced Collectors (`Collectors`)

The [`Collectors`](Languages/Java/java_streams_notes.md:144) utility class provides powerful reduction operations, especially popular in Spring Boot and data processing.

- **[`Collectors.toList()`](Languages/Java/java_streams_notes.md:144)** / **[`Collectors.toSet()`](Languages/Java/java_streams_notes.md:144)**: Collects into lists or sets.
- **[`Collectors.joining()`](Languages/Java/java_streams_notes.md:146)**: Glues strings together with a delimiter.
- **[`Collectors.groupingBy()`](Languages/Java/java_streams_notes.md:148)**: Groups elements into a `Map` based on a classifier function.
- **[`Collectors.toMap()`](Languages/Java/java_streams_notes.md:150)**: Constructs a `Map` by specifying key and value mappers.
- **[`Collectors.counting()`](Languages/Java/java_streams_notes.md:152)** / **[`Collectors.summingInt()`](Languages/Java/java_streams_notes.md:152)**: Downstream collectors for aggregation within groups.

### Collectors Demo Code
```java
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Gulshan", "Ronnie", "Amit", "Sam", "Riya");

        // groupingBy length
        Map<Integer, List<String>> byLength = names.stream()
                .collect(Collectors.groupingBy(String::length));

        // groupingBy with counting
        Map<Integer, Long> countByLength = names.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));

        System.out.println(countByLength);
    }
}
```

---

## 5. Method References, Optional, and `flatMap`

### Method References
Shorthand notation for lambdas that call a single existing method (e.g., [`String::length`](Languages/Java/java_streams_notes.md:185), [`System.out::println`](Languages/Java/java_streams_notes.md:186)).

### [`Optional`](Languages/Java/java_streams_notes.md:189)
A container object which may or may not contain a non-null value, eliminating `NullPointerException` risks. Use [`orElse()`](Languages/Java/java_streams_notes.md:191) to provide fallback defaults.

### [`flatMap()`](Languages/Java/java_streams_notes.md:193)
Combines mapping and flattening. Transforms each element into a stream/collection and flattens them into a single continuous stream.

### Advanced Features Demo Code
```java
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class AdvancedDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Gulshan", "Ronnie", "Amit");

        // Method reference
        names.forEach(System.out::println);

        // Optional fallback
        Optional<String> found = names.stream().filter(n -> n.startsWith("Z")).findFirst();
        System.out.println(found.orElse("No match"));

        // flatMap
        List<List<Integer>> nested = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4));
        List<Integer> flat = nested.stream()
                .flatMap(list -> list.stream())
                .collect(Collectors.toList());
        System.out.println(flat); // [1, 2, 3, 4]
    }
}
```

---

## 6. Parallel Streams and Gotchas

### Parallel Streams
Swap [`stream()`](Languages/Java/java_streams_notes.md:230) for [`parallelStream()`](Languages/Java/java_streams_notes.md:230) to split work across multiple CPU cores automatically. Best for large datasets and heavy computation per item.

### Common Gotchas
1. **Single-use Streams**: A stream cannot be reused after a terminal operation; doing so throws an [`IllegalStateException`](Languages/Java/java_streams_notes.md:235).
2. **Variable Capture**: Lambdas inside streams can only access effectively final local variables.
3. **[`forEach()`](Languages/Java/java_streams_notes.md:237)**: Designed for side effects (like printing); use [`collect()`](Languages/Java/java_streams_notes.md:237) for building results.
