# Kotlin Tutorials

[![CI](https://github.com/halilozel1903/KotlinTutorials/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/KotlinTutorials/actions/workflows/ci.yml)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin&logoColor=white)](gradle/libs.versions.toml)
[![License: MIT](https://img.shields.io/badge/license-MIT-green)](LICENSE)

![Project image](kotlin2023.jpeg)

45 language lessons and a five-part modern track, from the first `println` to coroutines, Flow and JSON. Every lesson is a small file that runs on its own.

## Requirements

- JDK 21 or newer (Gradle can provision a matching toolchain if one is missing)
- No separate Gradle install — use the wrapper in this repo

## Stack

| Component | Version |
|---|---|
| Kotlin | `2.5.0` |
| Gradle Wrapper | `9.9.4` |
| JVM toolchain | `21` |
| Coroutines | `kotlinx-coroutines-core:1.11.0` |
| Serialization | `kotlinx-serialization-json:1.13.0` |
| Tests | `kotlin("test")` + JUnit 6.1.3 |

Versions are centralized in `gradle/libs.versions.toml`.

## Run

```bash
git clone https://github.com/halilozel1903/KotlinTutorials.git
cd KotlinTutorials
./gradlew -q run --args='list'
./gradlew -q run --args='run data-class'
```

```text
Running lesson: Data Class
Player's Name: Halil Ozel -> Team: Besiktas JK -> Number: 34
Player(number=34, name=Halil Ozel, team=Besiktas JK)
Copied: Player(number=34, name=Halil Ozel, team=Fenerbahce)
Equal: true
Destructured -> 34 / Halil Ozel / Besiktas JK
```

| Task | What it does |
|---|---|
| `run` | Lesson index / single-lesson runner (`LessonsRunner.kt`) |
| `runAllLessons` | Every non-interactive foundation lesson in one pass |
| `build` | Compiles everything and runs the tests |
| `runModern` | Modern track entrypoint (`modern2026/Modern2026Runner.kt`) |

You can also open any lesson file and run its `main()` from the IDE.

## Curriculum

| Track | Focus | Key files | Level | Time |
|---|---|---|---|---|
| Foundations | Variables, types, conversions, operators | `Variables.kt`, `BasicTypes.kt`, `TypeConversion.kt`, `ArithmeticOperators.kt`, `AssignmentOperators.kt` | Beginner | 4-6 hours |
| Input & flow | Console I/O and branching | `InputOutput.kt`, `IfExpression.kt`, `IfElseIfExpression.kt`, `When.kt` | Beginner | 3-4 hours |
| Loops & ranges | Iteration and loop control | `ForLoop.kt`, `WhileLoop.kt`, `DoWhileLoop.kt`, `Range.kt`, `Break.kt`, `Continue.kt`, `InOperator.kt` | Beginner | 4-5 hours |
| Collections | Arrays and maps | `Arrays.kt`, `MapExample.kt` | Beginner | 2-3 hours |
| Functions | Declarations, overloading, recursion, infix, extensions | `Functions.kt`, `MethodOverloading.kt`, `RecursiveFunction.kt`, `InfixFunction.kt`, `ExtensionFunction.kt` | Beginner → Intermediate | 5-7 hours |
| Object-oriented Kotlin | Classes, constructors, inheritance, interfaces | `ClassObjects.kt`, `Constructor.kt`, `Inheritance.kt`, `InterfaceSample.kt`, `VisibilityModifiers.kt`, `AbstractClass.kt` | Intermediate | 6-8 hours |
| Data modeling | Data classes, sealed types, companion objects | `DataClass.kt`, `SealedClass.kt`, `CompanionObject.kt`, `OperatorOverloading.kt` | Intermediate | 4-5 hours |
| Modern Kotlin | Value classes, `Result`, scope functions, state modeling | `modern2026/ValueClassAndTypeSafety2026.kt`, `modern2026/ResultAndScopeFunctions2026.kt`, `modern2026/SealedAndDataObject2026.kt` | Intermediate → Advanced | 4-6 hours |
| Concurrency | Coroutines, structured concurrency, Flow | `modern2026/CoroutinesFlow2026.kt` | Advanced | 3-4 hours |
| Serialization | Type-safe JSON encode / decode | `modern2026/Serialization2026.kt` | Advanced | 2-3 hours |
| Testing | Running the lessons with captured output and typed input | `src/test/kotlin/LessonsTest.kt`, `src/test/kotlin/modern2026/Modern2026SmokeTest.kt` | Intermediate | 2-3 hours |

Total guided time: about **39-54 hours**.

## Learning outcomes

After finishing the full path, you should be able to:

- Write clear, idiomatic Kotlin for everyday development
- Model domain states safely with sealed types and value classes
- Build asynchronous pipelines with coroutines and Flow
- Encode and decode typed JSON payloads
- Run and verify a Kotlin project with Gradle and tests

## Kotlin style used here

This repository is aligned with Kotlin 2.5.0 and the official coding style:

- `readlnOrNull()` instead of the older `readLine()`
- `data object` for singleton sealed states
- `@JvmInline value class` for type-safe wrappers
- `Result` plus scope functions for fallible work
- `tailrec` for stack-safe recursion
- Version catalog (`gradle/libs.versions.toml`) for a single source of truth

## References

- [Kotlin documentation](https://kotlinlang.org/docs/home.html)
- [Coroutines overview](https://kotlinlang.org/docs/coroutines-overview.html)
- [Serialization](https://kotlinlang.org/docs/serialization.html)
- [kotlinx.coroutines](https://github.com/Kotlin/kotlinx.coroutines)
- [kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization)

## Contributing

Issues and pull requests are welcome, from typo fixes to new lessons. Keep each lesson in its own runnable file and run `./gradlew build runAllLessons runModern` before you send a pull request.

## Support

If this repository helps you, you can buy me a cup of coffee.

[![Buy Me A Coffee](https://www.buymeacoffee.com/assets/img/custom_images/orange_img.png)](https://www.buymeacoffee.com/halilozel1903)

## License

This project is released under the [MIT License](LICENSE).
