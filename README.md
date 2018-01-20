# Builder in Kotlin

**Pattern type:** Creational (GoF).

Construct an immutable request description from a path and optional headers.

## Design tradeoff

Named construction steps clarify optional settings. Building requires a defensive copy.

## Big O complexity

For h headers, build uses O(h) expected time and O(h) space.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc BuilderExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar BuilderExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
{Accept=text/plain}
```
