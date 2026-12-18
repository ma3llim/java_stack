# Java Stream API – Practice by Topic

Every question from the Stream API roadmap, arranged **by topic**. Each question has its own file, and the
question number in this README matches the `Qxx_` prefix of the file name.

```
Stream/
├── StreamExample.java            # quick notes: filter, map, reduce, sorted, distinct, limit, skip...
├── ColllectorsMethods.java       # quick notes: toList, toMap, groupingBy, joining
└── PracticeProblems/
    ├── model/Employee.java       # shared Employee class (id, name, department, salary, age)
    ├── fundamentals/             # 1. Stream fundamentals (intermediate operations)   – 12 questions
    ├── terminaloperations/       # 2. Terminal operations and Optional                – 10 questions
    ├── collectors/               # 3. Collectors                                      – 10 questions
    ├── strings/                  # 4. String problems                                 – 10 questions
    ├── arrays/                   # 5. Array and number problems                       – 10 questions
    └── customobjects/            # 6. Custom objects (Employee)                       – 15 questions
```

**How to run:** open any file in VS Code and click **Run** above `main`. From a terminal, run this in the `Stream` folder:

```bash
javac -d out $(find PracticeProblems -name "*.java")
java -cp out PracticeProblems.fundamentals.Q01_FindAllEvenNumbers
```

---

## 1. Stream Fundamentals (intermediate operations)

| Topic | Methods |
|---|---|
| Stream creation | `list.stream()`, `Stream.of()`, `Arrays.stream()`, `IntStream.range()` |
| Filter / transform | `filter()`, `map()`, `flatMap()` |
| Distinct elements | `distinct()` |
| Sorting | `sorted()`, `sorted(Comparator)` |
| Limiting | `limit()`, `skip()` |
| Peeking | `peek()` (debugging only) |
| Stream conversion | `boxed()`, `mapToInt()`, `mapToObj()` |

| # | Question | Solution | Key idea |
|---|---|---|---|
| 1 | Find all even numbers | [Q01_FindAllEvenNumbers](PracticeProblems/fundamentals/Q01_FindAllEvenNumbers.java) | `filter(x -> x % 2 == 0)` |
| 2 | Find all odd numbers | [Q02_FindAllOddNumbers](PracticeProblems/fundamentals/Q02_FindAllOddNumbers.java) | `filter(x -> x % 2 != 0)` |
| 3 | Square every number | [Q03_SquareEveryNumber](PracticeProblems/fundamentals/Q03_SquareEveryNumber.java) | `map(x -> x * x)` |
| 4 | Find numbers greater than 10 | [Q04_FindNumbersGreaterThanTen](PracticeProblems/fundamentals/Q04_FindNumbersGreaterThanTen.java) | `filter` + `boxed().collect()` / `toArray()` |
| 5 | Remove duplicate elements | [Q05_RemoveDuplicateElements](PracticeProblems/fundamentals/Q05_RemoveDuplicateElements.java) | `distinct()` |
| 6 | Sort numbers in ascending order | [Q06_SortNumbersAscending](PracticeProblems/fundamentals/Q06_SortNumbersAscending.java) | `boxed().sorted((a, b) -> a - b)` (or just `sorted()`) |
| 7 | Sort numbers in descending order | [Q07_SortNumbersDescending](PracticeProblems/fundamentals/Q07_SortNumbersDescending.java) | `boxed().sorted((a, b) -> b - a)` (or `Comparator.reverseOrder()`) |
| 8 | Find the first element | [Q08_FindFirstElement](PracticeProblems/fundamentals/Q08_FindFirstElement.java) | `findFirst().orElse(-1)` |
| 9 | Find the first three elements | [Q09_FindFirstThreeElements](PracticeProblems/fundamentals/Q09_FindFirstThreeElements.java) | `limit(3)` |
| 10 | Skip the first two elements | [Q10_SkipFirstTwoElements](PracticeProblems/fundamentals/Q10_SkipFirstTwoElements.java) | `skip(2)` |
| 11 | Find the sum of squares of even numbers | [Q11_SumOfSquaresOfEvenNumbers](PracticeProblems/fundamentals/Q11_SumOfSquaresOfEvenNumbers.java) | `filter` → `map` → `reduce` / `sum()` |
| 12 | Find unique words from a list | [Q12_FindUniqueWords](PracticeProblems/fundamentals/Q12_FindUniqueWords.java) | `distinct()` on Strings |

---

## 2. Terminal Operations and Optional

| Method | Purpose | Method | Purpose |
|---|---|---|---|
| `forEach()` | Iterate elements | `anyMatch()` | Does any element match? |
| `count()` | Count elements | `allMatch()` | Do all elements match? |
| `min()` / `max()` | Smallest / largest | `noneMatch()` | Does no element match? |
| `findFirst()` | First element (ordered) | `reduce()` | Aggregate into one value |
| `findAny()` | Any element (fast in parallel) | `toArray()` | Convert into an array |

**Optional:** `Optional.of()`, `Optional.ofNullable()`, `Optional.empty()`, `orElse()`, `orElseGet()`, `orElseThrow()`, `ifPresent()`

| # | Question | Solution | Key idea |
|---|---|---|---|
| 1 | Find maximum number | [Q01_FindMaximumNumber](PracticeProblems/terminaloperations/Q01_FindMaximumNumber.java) | `IntStream.max()` → `OptionalInt` |
| 2 | Find minimum number | [Q02_FindMinimumNumber](PracticeProblems/terminaloperations/Q02_FindMinimumNumber.java) | `IntStream.min()` |
| 3 | Calculate the sum | [Q03_CalculateSum](PracticeProblems/terminaloperations/Q03_CalculateSum.java) | `reduce(0, Integer::sum)` or `sum()` |
| 4 | Calculate the product | [Q04_CalculateProduct](PracticeProblems/terminaloperations/Q04_CalculateProduct.java) | `reduce(1, (a, b) -> a * b)` (identity is **1**) |
| 5 | Count even numbers | [Q05_CountEvenNumbers](PracticeProblems/terminaloperations/Q05_CountEvenNumbers.java) | `filter().count()` |
| 6 | Check whether all numbers are positive | [Q06_CheckAllNumbersPositive](PracticeProblems/terminaloperations/Q06_CheckAllNumbersPositive.java) | `allMatch(x -> x > 0)` |
| 7 | Check whether any number is divisible by 5 | [Q07_CheckAnyDivisibleByFive](PracticeProblems/terminaloperations/Q07_CheckAnyDivisibleByFive.java) | `anyMatch(x -> x % 5 == 0)` |
| 8 | Find the first number greater than 50 | [Q08_FindFirstNumberGreaterThanFifty](PracticeProblems/terminaloperations/Q08_FindFirstNumberGreaterThanFifty.java) | `filter().findFirst()` |
| 9 | Find the maximum number using `reduce()` | [Q09_FindMaxUsingReduce](PracticeProblems/terminaloperations/Q09_FindMaxUsingReduce.java) | identity must be `Integer.MIN_VALUE`, not `0` |
| 10 | Handle an empty Stream safely | [Q10_HandleEmptyStreamSafely](PracticeProblems/terminaloperations/Q10_HandleEmptyStreamSafely.java) | every `Optional` method in one file |

---

## 3. Collectors (high priority)

| Method | Purpose | Method | Purpose |
|---|---|---|---|
| `toList()` / `toSet()` | Collect into List / Set | `counting()` | Count each group |
| `toMap()` | Collect into Map | `mapping()` | Transform each group's elements |
| `joining()` | Join Strings | `summingInt()` / `averagingInt()` | Sum / average per group |
| `groupingBy()` | Group by a key | `summarizingInt()` | count, sum, min, max, average together |
| `partitioningBy()` | Split into `true` / `false` groups | `maxBy()` / `minBy()` | Max / min per group (`Optional`) |

> Practise these three the most: **`groupingBy()`**, **`partitioningBy()`**, **`toMap()`**.

| # | Question | Solution | Key idea |
|---|---|---|---|
| 1 | Convert List into Set | [Q01_ConvertListToSet](PracticeProblems/collectors/Q01_ConvertListToSet.java) | `Collectors.toSet()` |
| 2 | Convert List into Map | [Q02_ConvertListToMap](PracticeProblems/collectors/Q02_ConvertListToMap.java) | `toMap(k, v, mergeFn)`: needs a merge function when keys repeat |
| 3 | Convert List of Strings into a comma-separated String | [Q03_JoinStringsWithComma](PracticeProblems/collectors/Q03_JoinStringsWithComma.java) | `joining(", ")` |
| 4 | Group employees by department | [Q04_GroupEmployeesByDepartment](PracticeProblems/collectors/Q04_GroupEmployeesByDepartment.java) | `groupingBy(Employee::getDepartment)` |
| 5 | Count employees in each department | [Q05_CountEmployeesByDepartment](PracticeProblems/collectors/Q05_CountEmployeesByDepartment.java) | `groupingBy(..., counting())` |
| 6 | Find average employee salary by department | [Q06_AverageSalaryByDepartment](PracticeProblems/collectors/Q06_AverageSalaryByDepartment.java) | `groupingBy(..., averagingDouble())` |
| 7 | Find the highest salary in each department | [Q07_HighestSalaryByDepartment](PracticeProblems/collectors/Q07_HighestSalaryByDepartment.java) | `maxBy()` + `collectingAndThen()` |
| 8 | Partition numbers into even and odd | [Q08_PartitionEvenOdd](PracticeProblems/collectors/Q08_PartitionEvenOdd.java) | `partitioningBy(n -> n % 2 == 0)` |
| 9 | Group words based on their length | [Q09_GroupWordsByLength](PracticeProblems/collectors/Q09_GroupWordsByLength.java) | `groupingBy(String::length)` |
| 10 | Find duplicate elements using frequency counting | [Q10_FindDuplicatesByFrequency](PracticeProblems/collectors/Q10_FindDuplicatesByFrequency.java) | `groupingBy(identity, counting())` → filter count > 1 |

---

## 4. String Problems

Pattern for most of these: `str.chars().mapToObj(c -> (char) c)` gives a `Stream<Character>`, and then you group, count or filter it.

| # | Question | Solution | Key idea |
|---|---|---|---|
| 1 | Reverse a String using Stream API | [Q01_ReverseString](PracticeProblems/strings/Q01_ReverseString.java) | `IntStream.range` read backwards + `joining()` |
| 2 | Count characters in a String | [Q02_CountCharacters](PracticeProblems/strings/Q02_CountCharacters.java) | `chars().count()` |
| 3 | Find duplicate characters | [Q03_FindDuplicateCharacters](PracticeProblems/strings/Q03_FindDuplicateCharacters.java) | frequency map → count > 1 |
| 4 | Find unique characters | [Q04_FindUniqueCharacters](PracticeProblems/strings/Q04_FindUniqueCharacters.java) | frequency map → count == 1 |
| 5 | Find the first non-repeated character | [Q05_FirstNonRepeatedCharacter](PracticeProblems/strings/Q05_FirstNonRepeatedCharacter.java) | **`LinkedHashMap::new`** keeps the order |
| 6 | Find the first repeated character | [Q06_FirstRepeatedCharacter](PracticeProblems/strings/Q06_FirstRepeatedCharacter.java) | `LinkedHashMap`, or `filter(c -> !seen.add(c))` |
| 7 | Count the frequency of each character | [Q07_CharacterFrequency](PracticeProblems/strings/Q07_CharacterFrequency.java) | `groupingBy(identity(), LinkedHashMap::new, counting())` |
| 8 | Find the highest-frequency character | [Q08_HighestFrequencyCharacter](PracticeProblems/strings/Q08_HighestFrequencyCharacter.java) | frequency map → `max(Comparator.comparing(Map.Entry::getValue))` |
| 9 | Sort characters alphabetically | [Q09_SortCharactersAlphabetically](PracticeProblems/strings/Q09_SortCharactersAlphabetically.java) | `chars().sorted()` |
| 10 | Find words starting with a particular character | [Q10_WordsStartingWithCharacter](PracticeProblems/strings/Q10_WordsStartingWithCharacter.java) | `split` → `filter(startsWith)` |

---

## 5. Array and Number Problems

| # | Question | Solution | Key idea |
|---|---|---|---|
| 1 | Find the largest element | [Q01_FindLargestElement](PracticeProblems/arrays/Q01_FindLargestElement.java) | `max()` |
| 2 | Find the second largest element | [Q02_FindSecondLargestElement](PracticeProblems/arrays/Q02_FindSecondLargestElement.java) | `distinct` → sort desc → `skip(1)` → `findFirst` |
| 3 | Find the second smallest element | [Q03_FindSecondSmallestElement](PracticeProblems/arrays/Q03_FindSecondSmallestElement.java) | `distinct` → `sorted` → `skip(1)` |
| 4 | Find the sum of all elements | [Q04_SumOfAllElements](PracticeProblems/arrays/Q04_SumOfAllElements.java) | `reduce(0, ...)` / `sum()` |
| 5 | Find duplicate numbers | [Q05_FindDuplicateNumbers](PracticeProblems/arrays/Q05_FindDuplicateNumbers.java) | frequency map, or `Set.add()` trick |
| 6 | Find missing numbers (expected range) | [Q06_FindMissingNumbers](PracticeProblems/arrays/Q06_FindMissingNumbers.java) | `IntStream.rangeClosed(start, end)` minus the set |
| 7 | Find common elements between two arrays | [Q07_CommonElementsOfTwoArrays](PracticeProblems/arrays/Q07_CommonElementsOfTwoArrays.java) | put one array in a `Set`, then `filter(set::contains)` |
| 8 | Find numbers occurring more than once | [Q08_NumbersOccurringMoreThanOnce](PracticeProblems/arrays/Q08_NumbersOccurringMoreThanOnce.java) | number → count map, filtered |
| 9 | Find the top three largest numbers | [Q09_TopThreeLargestNumbers](PracticeProblems/arrays/Q09_TopThreeLargestNumbers.java) | sort desc → `limit(3)` |
| 10 | Separate positive and negative numbers | [Q10_SeparatePositiveNegative](PracticeProblems/arrays/Q10_SeparatePositiveNegative.java) | `partitioningBy(n -> n >= 0)` |

---

## 6. Custom Objects (Employee)

All of these use [model/Employee.java](PracticeProblems/model/Employee.java). Comparator tools you need:
`Comparator.comparing()`, `comparingInt()`, `comparingDouble()`, `thenComparing()`, `reversed()`, `Map.Entry.comparingByValue()`.

| # | Question | Solution | Key idea |
|---|---|---|---|
| 1 | Find the employee with the highest salary | [Q01_HighestSalaryEmployee](PracticeProblems/customobjects/Q01_HighestSalaryEmployee.java) | `max(comparingDouble(Employee::getSalary))` |
| 2 | Find the employee with the second-highest salary | [Q02_SecondHighestSalaryEmployee](PracticeProblems/customobjects/Q02_SecondHighestSalaryEmployee.java) | sort `reversed()` → `skip(1)` → `findFirst` |
| 3 | Sort employees by salary | [Q03_SortEmployeesBySalary](PracticeProblems/customobjects/Q03_SortEmployeesBySalary.java) | `sorted(comparingDouble(...))`, `.reversed()` |
| 4 | Sort employees by age | [Q04_SortEmployeesByAge](PracticeProblems/customobjects/Q04_SortEmployeesByAge.java) | `sorted(comparingInt(Employee::getAge))` |
| 5 | Find employees earning more than 50,000 | [Q05_EmployeesEarningAbove50000](PracticeProblems/customobjects/Q05_EmployeesEarningAbove50000.java) | `filter(e -> e.getSalary() > 50000)` |
| 6 | Group employees by department | [Q06_GroupEmployeesByDepartment](PracticeProblems/customobjects/Q06_GroupEmployeesByDepartment.java) | `groupingBy(Employee::getDepartment)` |
| 7 | Calculate average salary by department | [Q07_AverageSalaryByDepartment](PracticeProblems/customobjects/Q07_AverageSalaryByDepartment.java) | `groupingBy(..., averagingDouble())` |
| 8 | Find the highest-paid employee in each department | [Q08_HighestPaidEmployeeByDepartment](PracticeProblems/customobjects/Q08_HighestPaidEmployeeByDepartment.java) | `groupingBy(..., maxBy())` |
| 9 | Count employees in each department | [Q09_CountEmployeesByDepartment](PracticeProblems/customobjects/Q09_CountEmployeesByDepartment.java) | `groupingBy(..., counting())` |
| 10 | Find the youngest employee | [Q10_YoungestEmployee](PracticeProblems/customobjects/Q10_YoungestEmployee.java) | `min(comparingInt(Employee::getAge))` |
| 11 | Find the oldest employee in each department | [Q11_OldestEmployeeByDepartment](PracticeProblems/customobjects/Q11_OldestEmployeeByDepartment.java) | `groupingBy(..., maxBy(comparing(getAge)))` |
| 12 | Get a List of employee names | [Q12_ListOfEmployeeNames](PracticeProblems/customobjects/Q12_ListOfEmployeeNames.java) | `map(Employee::getName)` |
| 13 | Convert employee List into a Map using employee ID | [Q13_EmployeeListToMapById](PracticeProblems/customobjects/Q13_EmployeeListToMapById.java) | `toMap(Employee::getEmployeeId, e -> e)` |
| 14 | Find duplicate employee names | [Q14_DuplicateEmployeeNames](PracticeProblems/customobjects/Q14_DuplicateEmployeeNames.java) | `groupingBy(getName, counting())` → count > 1 |
| 15 | Sort employees by salary and then by name | [Q15_SortBySalaryThenName](PracticeProblems/customobjects/Q15_SortBySalaryThenName.java) | `comparingDouble(...).thenComparing(Employee::getName)` |

---

## Top 10 Interview Questions (with answers)

These are the conceptual questions asked most often, covering the advanced topics: lazy evaluation,
short-circuiting, `map` vs `flatMap`, `reduce` vs `collect`, primitive streams, functional interfaces,
parallel streams, the stream lifecycle and collectors.

### 1. What is a Stream? How is it different from a Collection?
A **Collection** *stores* data. A **Stream** *processes* data from a source (collection, array, I/O) in a
pipeline: **source → zero or more intermediate operations → one terminal operation**.
- A stream does not store elements, and it never modifies its source.
- It is **lazy**: nothing runs until a terminal operation is called.
- It can be traversed **only once**.
- It supports internal iteration and can run in parallel easily.

### 2. Intermediate vs terminal operations? What is lazy evaluation?
| Intermediate | Terminal |
|---|---|
| Return a new `Stream` | Return a result (`List`, `long`, `Optional`...) or `void` |
| Lazy: only *describe* the work | Eager: *trigger* the whole pipeline |
| `filter`, `map`, `flatMap`, `distinct`, `sorted`, `limit`, `skip`, `peek` | `collect`, `forEach`, `reduce`, `count`, `min`, `max`, `findFirst`, `anyMatch`... |

```java
Stream<Integer> s = List.of(1, 2, 3).stream()
        .filter(n -> { System.out.println("filter " + n); return n > 1; });
// Nothing printed yet: there is no terminal operation
s.toList();   // now "filter 1", "filter 2", "filter 3" are printed
```
Elements also flow through the pipeline **one at a time** (filter 1 → map 1 → filter 2 → map 2...), not
stage by stage.

### 3. What is short-circuiting?
An operation that can finish **without processing every element**.
- Intermediate: `limit(n)`
- Terminal: `findFirst()`, `findAny()`, `anyMatch()`, `allMatch()`, `noneMatch()`

```java
Stream.iterate(1, n -> n + 1)        // infinite stream
      .filter(n -> n % 7 == 0)
      .findFirst();                  // returns 7 and stops; works only because of short-circuiting
```

### 4. `map()` vs `flatMap()`?
- `map()`: **one-to-one**. Each element becomes exactly one new element. `Stream<T>` → `Stream<R>`.
- `flatMap()`: **one-to-many + flatten**. Each element becomes a *stream*, and all of them are merged into one.

```java
List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3, 4));
nested.stream().map(List::size).toList();             // [2, 2]
nested.stream().flatMap(List::stream).toList();       // [1, 2, 3, 4]

List.of("hello world", "java stream").stream()
    .flatMap(line -> Arrays.stream(line.split(" ")))  // [hello, world, java, stream]
    .toList();
```

### 5. `reduce()` vs `collect()`?
- `reduce()`: **immutable reduction**. It combines elements into a *single value* (sum, max, product).
  It creates a new value at each step.
- `collect()`: **mutable reduction**. It accumulates into a *container* (`List`, `Map`, `StringBuilder`).
  It is far more efficient for building collections or strings.

```java
int sum      = nums.stream().reduce(0, Integer::sum);            // single value
List<Integer> evens = nums.stream().filter(n -> n % 2 == 0)
                          .collect(Collectors.toList());         // container
```
Rule: **one value → `reduce`, a collection/map/string → `collect`.**
`reduce(identity, op)` returns `T`. `reduce(op)` with no identity returns `Optional<T>`, because the stream may be empty.

### 6. Why can't a Stream be reused?
A stream is a one-time pipeline over its source. When a terminal operation runs, the stream is **consumed**
and closed. Using it again throws `IllegalStateException: stream has already been operated upon or closed`.

```java
Stream<String> s = names.stream();
s.forEach(System.out::println);
s.count();   // IllegalStateException
```
Fix: create a new stream each time (`names.stream()`), or keep a `Supplier<Stream<String>>`.

### 7. Explain `groupingBy()`, `partitioningBy()` and `toMap()`. Any pitfalls?
- `groupingBy(classifier)` → `Map<K, List<T>>` with **any number of keys**. A downstream collector changes
  the value: `groupingBy(Employee::getDepartment, Collectors.counting())`.
- `partitioningBy(predicate)` → `Map<Boolean, List<T>>`, always with **exactly two keys** (`true`, `false`),
  even if one list is empty.
- `toMap(keyFn, valueFn)` → **throws `IllegalStateException` on duplicate keys** unless you pass a merge
  function: `toMap(k, v, (a, b) -> a)`. It also throws a `NullPointerException` if a value is `null`.
- Order: `groupingBy`/`toMap` use a `HashMap` by default, so the order is not guaranteed. Pass `LinkedHashMap::new`
  or `TreeMap::new` when order matters, for example for "first non-repeated character".

### 8. Why do primitive streams (`IntStream`, `LongStream`, `DoubleStream`) exist?
To avoid **boxing/unboxing** overhead (`int` ↔ `Integer`). They also offer extra methods: `sum()`,
`average()`, `summaryStatistics()`, `range()` / `rangeClosed()`.
- Object → primitive: `mapToInt()`, `mapToLong()`, `mapToDouble()`
- Primitive → object: `boxed()` or `mapToObj()`
- `max()`/`min()`/`average()` return `OptionalInt` / `OptionalDouble`. `sum()` returns `0` for an empty stream.

### 9. Which functional interfaces do streams use? What are method references?
| Interface | Method | Used by |
|---|---|---|
| `Predicate<T>` | `boolean test(T)` | `filter`, `anyMatch`, `allMatch`, `partitioningBy` |
| `Function<T, R>` | `R apply(T)` | `map`, `flatMap`, `groupingBy`, `toMap` |
| `Consumer<T>` | `void accept(T)` | `forEach`, `peek`, `ifPresent` |
| `Supplier<T>` | `T get()` | `generate`, `orElseGet`, `collect` |
| `BinaryOperator<T>` | `T apply(T, T)` | `reduce`, merge function of `toMap` |
| `Comparator<T>` | `int compare(T, T)` | `sorted`, `min`, `max`, `maxBy` |

A **method reference** is a short form of a lambda that only calls one method:
`String::toUpperCase` (instance method of an arbitrary object), `System.out::println` (method of a particular
object), `Integer::parseInt` (static method), `ArrayList::new` (constructor).

### 10. When should you use parallel streams?
`list.parallelStream()` or `stream.parallel()` splits the work across the common **ForkJoinPool**.

**Use it when:** the data set is **large**, each element needs **CPU-heavy** work, the source splits
easily (`ArrayList`, arrays, `IntStream.range`), and the operations are **stateless and independent**.

**Avoid it when:** the data set is small (thread overhead is larger than the gain), the work is I/O or blocking, the source
is a `LinkedList` or `Stream.iterate`, the order matters (`forEach` order is lost, so use `forEachOrdered`), or the lambdas
modify shared state:
```java
List<Integer> result = new ArrayList<>();
nums.parallelStream().forEach(result::add);   // race condition: wrong size or exceptions
nums.parallelStream().toList();               // correct
```

---

### Bonus: quick answers to common follow-ups
- **`findFirst()` vs `findAny()`**: `findFirst` respects encounter order. `findAny` may return any element and is faster in parallel streams.
- **`orElse()` vs `orElseGet()`**: `orElse(x)` *always* evaluates `x`. `orElseGet(supplier)` runs the supplier only when the Optional is empty. See [Q10_HandleEmptyStreamSafely](PracticeProblems/terminaloperations/Q10_HandleEmptyStreamSafely.java).
- **`peek()`**: an intermediate operation meant for debugging. Because of laziness, it does nothing without a terminal operation.
- **`Collectors.toList()` vs `Stream.toList()` (Java 16+)**: `stream.toList()` returns an **unmodifiable** list. `Collectors.toList()` returns a modifiable `ArrayList` (this is not guaranteed by the spec).
- **`sorted((a, b) -> a - b)`**: can overflow for large or negative values. Prefer `Integer::compare` / `Comparator.naturalOrder()`.
- **Custom collector**: `Collector.of(supplier, accumulator, combiner, finisher)`. This is how `toList`, `joining` and the others are built:
  ```java
  Collector<String, StringBuilder, String> concat =
      Collector.of(StringBuilder::new, StringBuilder::append, StringBuilder::append, StringBuilder::toString);
  ```
