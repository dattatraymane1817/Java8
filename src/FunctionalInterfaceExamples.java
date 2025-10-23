import java.util.function.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FunctionalInterfaceExamples {

    // Supplier<T> : supplies a value of type T
    static Supplier<String> stringSupplier = () -> "Hello, world!";

    // Consumer<T> : consumes a value of type T, returns void
    static Consumer<String> stringConsumer = s -> System.out.println("Consumed: " + s);

    // BiConsumer<T, U> : consumes two values
    static BiConsumer<String, Integer> stringIntConsumer =
            (s, i) -> System.out.println("Consumed: " + s + " and number: " + i);

    // Function<T, R> : takes T, returns R
    static Function<String, Integer> stringLengthFunction = s -> s.length();

    // BiFunction<T, U, R> : takes T and U, returns R
    static BiFunction<String, String, String> concatFunction =
            (a, b) -> a + b;

    // Predicate<T> : takes T, returns boolean
    static Predicate<Integer> isEvenPredicate = i -> i % 2 == 0;

    // BiPredicate<T, U> : takes T and U, returns boolean
    static BiPredicate<String, String> startsWithPredicate =
            (s, prefix) -> s.startsWith(prefix);

    // UnaryOperator<T> : a Function<T, T>
    static UnaryOperator<Integer> squareOperator = i -> i * i;

    // BinaryOperator<T> : a BiFunction<T, T, T>
    static BinaryOperator<Integer> sumOperator = (a, b) -> a + b;

    // Additional interfaces from java.util.function (Java 8+)
    // DoubleSupplier, IntSupplier, LongSupplier
    static IntSupplier intSupplier = () -> 42;
    static DoubleSupplier doubleSupplier = () -> Math.PI;

    // IntConsumer, LongConsumer, DoubleConsumer
    static IntConsumer intConsumer = i -> System.out.println("Int consumed: " + i);
    static LongConsumer longConsumer = l -> System.out.println("Long consumed: " + l);
    static DoubleConsumer doubleConsumer = d -> System.out.println("Double consumed: " + d);

    // IntFunction<R>, DoubleFunction<R>, LongFunction<R>
    static IntFunction<String> intToStringFunction = i -> "Number: " + i;
    static DoubleFunction<String> doubleToStringFunction = d -> "Value: " + d;

    // ToIntFunction<T>, ToLongFunction<T>, ToDoubleFunction<T>
    static ToIntFunction<String> stringToIntFunction = s -> Integer.parseInt(s);
    static ToDoubleFunction<String> stringToDoubleFunction = s -> Double.parseDouble(s);

    // IntUnaryOperator, LongUnaryOperator, DoubleUnaryOperator
    static IntUnaryOperator intUnaryOperator = i -> i + 10;

    // IntBinaryOperator, LongBinaryOperator, DoubleBinaryOperator
    static IntBinaryOperator intBinaryOperator = (a, b) -> a * b;

    // ObjIntConsumer<T>, ObjLongConsumer<T>, ObjDoubleConsumer<T>
    static ObjIntConsumer<String> objIntConsumer = (s, i) ->
            System.out.println("String " + s + " with int " + i);

    public static void main(String[] args) {
        // Using Supplier
        System.out.println("Supplier gives: " + stringSupplier.get());

        // Using Consumer
        stringConsumer.accept("Test");

        // Using BiConsumer
        stringIntConsumer.accept("TestStr", 100);

        // Using Function
        System.out.println("Length of ‘Hello’: " + stringLengthFunction.apply("Hello"));

        // Using BiFunction
        System.out.println("Concat result: " + concatFunction.apply("Foo", "Bar"));

        // Using Predicate
        System.out.println("Is 10 even? " + isEvenPredicate.test(10));

        // Using BiPredicate
        System.out.println("Does ‘JavaFun’ start with ‘Java’? " +
                startsWithPredicate.test("JavaFun", "Java"));

        // Using UnaryOperator
        System.out.println("Square of 7: " + squareOperator.apply(7));

        // Using BinaryOperator
        System.out.println("Sum of 7 + 3: " + sumOperator.apply(7, 3));

        // Using IntSupplier
        System.out.println("IntSupplier: " + intSupplier.getAsInt());

        // IntConsumer
        intConsumer.accept(55);

        // IntFunction
        System.out.println(intToStringFunction.apply(123));

        // ToIntFunction
        System.out.println("Parsed int: " + stringToIntFunction.applyAsInt("456"));

        // IntUnaryOperator & IntBinaryOperator
        System.out.println("IntUnaryOperator result: " + intUnaryOperator.applyAsInt(5));
        System.out.println("IntBinaryOperator result: " +
                intBinaryOperator.applyAsInt(4, 6));

        // ObjIntConsumer
        objIntConsumer.accept("MyString", 77);
    }
}
