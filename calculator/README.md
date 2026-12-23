# Calculator

A calculator that reads a whole expression, with parentheses and operator precedence, in a JavaFX window.

<img src="images/calculator.png" width="202" alt="The calculator window">

## How it works

- **`Tokenizer`** reads the expression one character at a time. It builds integers and decimals, and tells a subtraction from a negative sign.
- **`Calculator`** evaluates with two stacks, one for numbers and one for operators. Before pushing an operator, it executes those already on the stack that have equal or higher precedence.
- **`GraphicsCalculator`** draws the window and accepts both mouse clicks and the keyboard.

| Input | Result |
|---|---|
| `1+2*3=` | 7.0 |
| `(1+2)*3=` | 9.0 |
| `10-4-3=` | 3.0 |
| `8*-2=` | -16.0 |
| `((2+3)*4-6)/7=` | 2.0 |

`C` clears the calculator, and `$1` recalls the last result.

## Known limitations

- The sign of a negative number that starts a product is applied twice: `-2*3=` gives 6 instead of -6.
- After `$` has been used, later calculations in the same session can be wrong.

## Run it

The evaluator works on its own:

```bash
javac -encoding UTF-8 -d out src/Calculator.java src/Operator.java src/Tokenizer.java
java -cp out Tokenizer
```

The window needs [JavaFX](https://openjfx.io) (tested with version 21):

```bash
javac --module-path /path/to/javafx/lib --add-modules javafx.controls -encoding UTF-8 -d out src/Calculator.java src/Operator.java src/Tokenizer.java src/GraphicsCalculator.java
java --module-path /path/to/javafx/lib --add-modules javafx.controls -cp out GraphicsCalculator
```

`Controller.java`, `hellofx.fxml` and `Test.java` were only used to check the JavaFX installation.
