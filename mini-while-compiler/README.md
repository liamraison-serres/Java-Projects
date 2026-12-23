# Mini-while compiler

The code generator of a compiler for *mini-while*, a small imperative language with integers, booleans, conditions, loops and recursive procedures. It turns a program into instructions for a stack machine called XVM.

## Example

<table>
<tr><th>Source (<code>fact.wil</code>)</th><th>Generated code for <code>fact</code></th></tr>
<tr><td>

```c
int fact(int x) {
  int r = 1;

  while (0 < x) {
    r = x * r;
    x = x - 1;
  }
  return r;
}
```

</td><td>

```text
__fact:
	PUSH 0
	PUSH 1
	WFR  2
l1:
	PUSH 0
	RFR  -1
	LT
	GTZ  l2
	RFR  -1
	RFR  2
	MUL
	WFR  2
	RFR  -1
	PUSH 1
	SUB
	WFR  -1
	GTO  l1
l2:
	RFR  2
	PXR
	RET
	RET
```

</td></tr>
</table>

## How it works

Each construct of the language is a class with a `codegen` method, which emits its own instructions and calls `codegen` on its parts.

- **Expressions** (`EBinOp`, `EUniOp`, `EVar`, `ECall`…) leave their value on top of the stack.
- **Instructions** (`IIf`, `IWhile`, `IAssign`, `IReturn`…) use fresh labels and jumps for control flow.
- **Procedures** (`ProgramCodeGen`): arguments sit below the frame, at negative offsets, and local variables above it.
- **`CodeGen`** stores the instructions, the labels and the position of each variable.

## What is mine and what was provided

This project was built on a skeleton supplied with the course. The parser, the type checker and the XVM library were provided, along with the class structure and the test programs. My work is the code generation.

Records (`ENew`, `EGet`, `RecordsInfo`) were an optional extension and are not implemented in this version.

## Run it

The three libraries supplied with the course (`mjava.jar`, `xvmlib.jar` and `antlr-runtime-4.7.jar`) are not redistributed here. With them in a `lib/` folder:

```bash
javac -proc:none -encoding UTF-8 -cp "lib/*" -d out src/*.java
java -cp "out:lib/*" TestProgramCodeGen
```

This prints the code generated for `example.wil`. On Windows, replace `:` with `;`.
