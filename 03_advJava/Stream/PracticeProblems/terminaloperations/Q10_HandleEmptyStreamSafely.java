package PracticeProblems.terminaloperations;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

/**
 * Topic: Terminal Operations and Optional
 * Q10. Handle an empty Stream safely (Optional).
 */
public class Q10_HandleEmptyStreamSafely {
    public static void main(String[] args) {
        List<Integer> empty = List.of();

        // max()/min()/findFirst() on an empty stream return an EMPTY Optional, not null.
        // Calling .get() on it throws NoSuchElementException, so unwrap safely:
        Optional<Integer> max = empty.stream().max(Integer::compare);

        System.out.println(max.isPresent());                       // false
        System.out.println(max.orElse(-1));                        // -1 (default always evaluated)
        System.out.println(max.orElseGet(() -> expensiveDefault())); // 0 (supplier runs only if empty)
        max.ifPresent(v -> System.out.println("Max = " + v));       // prints nothing

        // Primitive streams return OptionalInt / OptionalDouble
        OptionalInt min = empty.stream().mapToInt(Integer::intValue).min();
        System.out.println(min.orElse(0));                         // 0

        // sum() and count() never need Optional: they return 0 for an empty stream
        System.out.println(empty.stream().mapToInt(Integer::intValue).sum()); // 0
        System.out.println(empty.stream().count());                // 0

        // reduce() WITH an identity also returns a plain value (the identity)
        System.out.println(empty.stream().reduce(0, Integer::sum)); // 0

        // Creating Optionals yourself
        Optional<String> a = Optional.of("java");        // value must not be null
        Optional<String> b = Optional.ofNullable(null);  // empty if null
        Optional<String> c = Optional.empty();
        System.out.println(a.get() + " " + b.isEmpty() + " " + c.isEmpty()); // java true true

        // When "no value" is a real error, fail with a meaningful exception
        try {
            empty.stream().findFirst().orElseThrow(() -> new IllegalStateException("List is empty"));
        } catch (IllegalStateException ex) {
            System.out.println("Caught: " + ex.getMessage());
        }
    }

    private static int expensiveDefault() {
        return 0;
    }
}
