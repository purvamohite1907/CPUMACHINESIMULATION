# CPU Simulator - Complete Guide

A Java-based CPU simulator that emulates how a real computer processor works. This educational project lets you see exactly what happens inside a CPU when it executes instructions.

---

## Table of Contents
1. [What This Project Does](#what-this-project-does)
2. [Quick Start](#quick-start)
3. [Project Architecture](#project-architecture)
4. [How It Works](#how-it-works)
5. [Available Operations](#available-operations)
6. [Instruction Set](#instruction-set)
7. [Step-by-Step Execution Example](#step-by-step-execution-example)
8. [Understanding the Output](#understanding-the-output)
9. [Technical Details](#technical-details)

---

## What This Project Does

This is a **virtual computer** built in Java. It simulates how a real CPU (processor) works inside a computer. You can:

- Enter numbers and see them processed step-by-step
- Watch how registers store values
- See how memory is used
- Understand how calculations happen at the hardware level
- Learn computer architecture concepts

Think of it as a "toy computer" where you can see every single operation happening in slow motion!

---

## Quick Start

### Compile and Run

```bash
# Compile
javac CPUSimulator.java

# Run
java CPUSimulator
```

### Using the Batch Files (Windows)

```bash
# Compile
compile-single.bat

# Run
run-single.bat
```

### Interactive Menu

When you run the program, you'll see:

```
=== CPU Simulator ===

Choose an operation:
1. Add two numbers
2. Subtract two numbers
3. Multiply two numbers
4. Countdown from a number
5. Sum from 1 to N
6. Exit
Enter your choice:
```

---

## Project Architecture

### Main Components

```
┌─────────────────────────────────────────────┐
│              CPUSimulator                   │
│         (Main Program Entry)                │
└─────────────────────────────────────────────┘
                    │
        ┌───────────┴───────────┐
        │                       │
┌───────▼────────┐    ┌────────▼────────┐
│  Instruction   │    │      CPU        │
│   (Commands)   │    │   (The Brain)   │
└────────────────┘    └────────┬────────┘
                               │
              ┌────────────────┼────────────────┐
              │                │                │
      ┌───────▼──────┐  ┌─────▼─────┐  ┌──────▼──────┐
      │ RegisterFile │  │    ALU    │  │   Memory    │
      │ (R0-R7)      │  │(Calculator)│  │ (256 bytes) │
      └──────────────┘  └───────────┘  └─────────────┘
```

### The 6 Classes

#### 1. **CPUSimulator** (Main Program)
- Entry point of the application
- Displays interactive menu
- Takes user input
- Creates and runs programs

#### 2. **CPU** (The Processor)
- The brain that executes instructions
- Has a **Program Counter (PC)** - tracks which instruction to run next
- Controls all other components
- Manages execution flow

#### 3. **RegisterFile** (Fast Storage)
- 8 registers (R0 to R7)
- Each register holds one byte (0-255)
- Super fast access
- Used for calculations

#### 4. **Memory** (Larger Storage)
- 256 memory locations (addresses 0-255)
- Each location holds one byte
- Slower than registers but more space
- Like RAM in a real computer

#### 5. **ALU** (Arithmetic Logic Unit)
- The calculator of the CPU
- Performs: ADD, SUB, AND, OR, XOR
- Sets flags:
  - **Zero Flag**: True if result is 0
  - **Carry Flag**: True if overflow/underflow

#### 6. **Instruction** (Commands)
- Represents a single CPU instruction
- Has an **Opcode** (what to do)
- Has **Operands** (what to work with)

---

## How It Works

### The Execution Cycle

```
┌─────────────────────────────────────────┐
│  1. FETCH                               │
│     Read instruction at PC              │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│  2. DECODE                              │
│     Understand what instruction means   │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│  3. EXECUTE                             │
│     Perform the operation               │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│  4. UPDATE PC                           │
│     Move to next instruction            │
└──────────────┬──────────────────────────┘
               │
               └──────► Repeat until HALT
```

### Complete Flow Diagram

```
User enters: 10 + 20
        ↓
Program creates instructions
        ↓
CPU loads program (PC = 0)
        ↓
┌─────────────────────────────────┐
│ PC=0: LOADI 0 10 0              │ → R0 = 10
│ (Load 10 into R0)               │
├─────────────────────────────────┤
│ PC=1: STORE 0 100 0             │ → Memory[100] = 10
│ (Save R0 to memory)             │
├─────────────────────────────────┤
│ PC=2: LOADI 0 20 0              │ → R0 = 20
│ (Load 20 into R0)               │
├─────────────────────────────────┤
│ PC=3: LOAD 1 100 0              │ → R1 = 10
│ (Load from memory to R1)        │
├─────────────────────────────────┤
│ PC=4: ADD 0 1 0                 │ → R0 = R1 + R0 = 30
│ (Add R1 and R0)                 │
├─────────────────────────────────┤
│ PC=5: HALT                      │ → Stop
└─────────────────────────────────┘
        ↓
Display final state:
R0 = 30 (Answer!)
R1 = 10 (First number)
```

---

## Available Operations

### 1. Add Two Numbers
- Enter two numbers (0-255)
- CPU adds them step-by-step
- Result stored in R0

**Example:**
```
Input: 10 + 20
Output: R0 = 30
```

### 2. Subtract Two Numbers
- Enter two numbers (0-255)
- CPU subtracts second from first
- Result stored in R0

**Example:**
```
Input: 50 - 15
Output: R0 = 35
```

### 3. Multiply Two Numbers
- Enter two numbers (0-50)
- Uses repeated addition algorithm
- Shows loop execution

**Example:**
```
Input: 4 × 3
Process: 4 + 4 + 4 = 12
Output: R0 = 12
```

### 4. Countdown from a Number
- Enter starting number (1-255)
- Counts down to 0
- Demonstrates loops and conditional jumps

**Example:**
```
Input: 5
Process: 5 → 4 → 3 → 2 → 1 → 0
```

### 5. Sum from 1 to N
- Enter N (1-20)
- Calculates 1+2+3+...+N
- Shows accumulator pattern

**Example:**
```
Input: 5
Process: 1+2+3+4+5 = 15
Output: R1 = 15
```

---

## Instruction Set

### Data Movement Instructions

| Instruction | Format | Description | Example |
|-------------|--------|-------------|---------|
| **LOADI** | LOADI Rd, value | Load immediate value into register | `LOADI 0 10 0` → R0 = 10 |
| **LOAD** | LOAD Rd, addr | Load from memory to register | `LOAD 0 100 0` → R0 = Memory[100] |
| **STORE** | STORE Rs, addr | Store register to memory | `STORE 0 100 0` → Memory[100] = R0 |

### Arithmetic Instructions

| Instruction | Format | Description | Example |
|-------------|--------|-------------|---------|
| **ADD** | ADD Rd, Rs1, Rs2 | Add two registers | `ADD 0 1 2` → R0 = R1 + R2 |
| **SUB** | SUB Rd, Rs1, Rs2 | Subtract registers | `SUB 0 1 2` → R0 = R1 - R2 |

### Logic Instructions

| Instruction | Format | Description | Example |
|-------------|--------|-------------|---------|
| **AND** | AND Rd, Rs1, Rs2 | Bitwise AND | `AND 0 1 2` → R0 = R1 & R2 |
| **OR** | OR Rd, Rs1, Rs2 | Bitwise OR | `OR 0 1 2` → R0 = R1 \| R2 |
| **XOR** | XOR Rd, Rs1, Rs2 | Bitwise XOR | `XOR 0 1 2` → R0 = R1 ^ R2 |

### Control Flow Instructions

| Instruction | Format | Description | Example |
|-------------|--------|-------------|---------|
| **JUMP** | JUMP addr | Unconditional jump | `JUMP 5 0 0` → PC = 5 |
| **JZ** | JZ addr | Jump if zero flag set | `JZ 5 0 0` → If zero, PC = 5 |
| **HALT** | HALT | Stop execution | `HALT 0 0 0` → Stop |

---

## Step-by-Step Execution Example

### Example: Adding 10 + 20

#### Initial State
```
PC = 0
R0 = 0, R1 = 0, R2 = 0, ... R7 = 0
Memory[100] = 0
Zero Flag = false
Carry Flag = false
```

#### Instruction 0: LOADI 0 10 0
**What it does:** Load immediate value 10 into R0

**Code execution:**
```java
registers.write(0, (byte)10);  // Write 10 to R0
programCounter++;              // PC = 1
```

**State after:**
```
PC = 1
R0 = 10 ✓
R1 = 0
```

#### Instruction 1: STORE 0 100 0
**What it does:** Store R0's value into Memory[100]

**Code execution:**
```java
byte regValue = registers.read(0);  // Read R0 (gets 10)
memory.write(100, regValue);        // Write to memory[100]
programCounter++;                   // PC = 2
```

**State after:**
```
PC = 2
R0 = 10
Memory[100] = 10 ✓
```

#### Instruction 2: LOADI 0 20 0
**What it does:** Load immediate value 20 into R0

**Code execution:**
```java
registers.write(0, (byte)20);  // OVERWRITES R0!
programCounter++;              // PC = 3
```

**State after:**
```
PC = 3
R0 = 20 ✓ (changed from 10)
Memory[100] = 10
```

#### Instruction 3: LOAD 1 100 0
**What it does:** Load value from Memory[100] into R1

**Code execution:**
```java
byte value = memory.read(100);  // Read memory[100] (gets 10)
registers.write(1, value);      // Write to R1
programCounter++;               // PC = 4
```

**State after:**
```
PC = 4
R0 = 20
R1 = 10 ✓ (retrieved from memory)
```

#### Instruction 4: ADD 0 1 0
**What it does:** R0 = R1 + R0

**Code execution:**
```java
byte a = registers.read(1);     // Read R1 = 10
byte b = registers.read(0);     // Read R0 = 20
byte sum = alu.add(a, b);       // ALU: 10 + 20 = 30
registers.write(0, sum);        // Write 30 to R0
programCounter++;               // PC = 5
```

**ALU calculation:**
```java
int result = (10 & 0xFF) + (20 & 0xFF);  // = 30
zeroFlag = (result == 0);                 // false
carryFlag = (result > 0xFF);              // false
return (byte) result;                     // 30
```

**State after:**
```
PC = 5
R0 = 30 ✓✓✓ (THE ANSWER!)
R1 = 10
Zero Flag = false
Carry Flag = false
```

#### Instruction 5: HALT 0 0 0
**What it does:** Stop execution

**Code execution:**
```java
halted = true;  // Stop the loop
```

**Final state:**
```
Program stopped
R0 = 30 (Result)
R1 = 10 (First number)
```

---

## Understanding the Output

### Sample Output Explained

```
Step 1: Loading 10 into R0
PC=0: LOADI 0 10 0
  → R0=10, R1=0
```

**Breaking it down:**
- `Step 1: Loading 10 into R0` - Human-readable description
- `PC=0` - Program Counter at position 0
- `LOADI 0 10 0` - The instruction being executed
  - `LOADI` - Opcode (Load Immediate)
  - `0` - Destination register (R0)
  - `10` - Value to load
  - `0` - Unused operand
- `→ R0=10, R1=0` - Register values after execution

### Register Display

```
=== CPU State ===
Program Counter: 5
Zero Flag: false
Carry Flag: false
Registers:
  R0: 30 (0x1E)
  R1: 10 (0x0A)
  R2: 0 (0x00)
  ...
```

**Explanation:**
- `R0: 30 (0x1E)` 
  - `30` - Decimal value
  - `0x1E` - Hexadecimal value (1E in hex = 30 in decimal)
- Unused registers show 0

---

## Technical Details

### Memory Layout

```
Address Range: 0-255 (256 bytes total)

┌─────────────────────────────────┐
│ 0-99:   General purpose         │
│ 100:    Used for temp storage   │
│ 101-255: Available              │
└─────────────────────────────────┘
```

### Register File

```
8 Registers (R0-R7)
Each: 1 byte (8 bits)
Range: 0-255 (unsigned)
      -128 to 127 (signed)

┌────┬────┬────┬────┬────┬────┬────┬────┐
│ R0 │ R1 │ R2 │ R3 │ R4 │ R5 │ R6 │ R7 │
└────┴────┴────┴────┴────┴────┴────┴────┘
```

### ALU Flags

**Zero Flag:**
- Set to `true` when result = 0
- Used by JZ (Jump if Zero) instruction

**Carry Flag:**
- Set to `true` when:
  - Addition result > 255 (overflow)
  - Subtraction result < 0 (underflow)

### Instruction Format

```
┌────────┬──────────┬──────────┬──────────┐
│ Opcode │ Operand1 │ Operand2 │ Operand3 │
└────────┴──────────┴──────────┴──────────┘
   What      Where      What       What
  to do     to store    value1     value2
```

**Example:** `ADD 0 1 2`
- Opcode: ADD
- Operand1: 0 (destination = R0)
- Operand2: 1 (source1 = R1)
- Operand3: 2 (source2 = R2)
- Meaning: R0 = R1 + R2

---

## Why Values Appear in Specific Registers

### Question: Why does R0 contain 30?

**Answer:** Because the ADD instruction explicitly wrote it there!

```java
case ADD:
    byte sum = alu.add(R1, R0);  // Calculate 10 + 20 = 30
    registers.write(0, sum);     // Write 30 to R0 ← THIS LINE!
    break;
```

### Question: Why is R1 = 10?

**Answer:** Because the LOAD instruction retrieved it from memory!

```java
case LOAD:
    byte value = memory.read(100);  // Read memory[100] = 10
    registers.write(1, value);      // Write 10 to R1 ← THIS LINE!
    break;
```

### Question: Why are R2-R7 all zero?

**Answer:** They were never used! Registers start at 0 and only change when an instruction writes to them.

---

## Common Patterns

### Pattern 1: Using R0 as Accumulator
```
LOADI R0, 0        // Start at 0
ADD R0, R0, R1     // Accumulate
ADD R0, R0, R2     // Keep adding
// R0 now has the sum
```

### Pattern 2: Temporary Storage in Memory
```
LOADI R0, 10       // Load first value
STORE R0, 100      // Save to memory
LOADI R0, 20       // Load second value (overwrites R0)
LOAD R1, 100       // Get first value back
ADD R0, R1, R0     // Now can add both
```

### Pattern 3: Loop with Counter
```
LOADI R0, 10       // Counter
LOADI R1, 1        // Decrement value
LOOP:
  SUB R0, R0, R1   // Decrement counter
  JZ END           // If zero, exit
  JUMP LOOP        // Repeat
END:
  HALT
```

---

## Educational Value

### What You Learn

1. **Computer Architecture**
   - How CPUs execute instructions
   - Register vs memory access
   - Program counter and control flow

2. **Assembly Language Concepts**
   - Low-level programming
   - Instruction formats
   - Addressing modes

3. **Algorithm Implementation**
   - How high-level operations (like multiplication) are built from simple operations
   - Loop structures at hardware level
   - Conditional execution

4. **Hardware Limitations**
   - Why we need multiple registers
   - Memory vs register trade-offs
   - Overflow and underflow

---

## Limitations

- **8-bit values only** (0-255 range)
- **No floating point** (integers only)
- **Limited memory** (256 bytes)
- **Simple instruction set** (no division, no shift operations)
- **No interrupts or I/O** (simplified model)

These limitations are intentional to keep the simulator simple and educational!

---

## Extending the Project

### Ideas for Enhancement

1. **Add more instructions**
   - MUL (multiply)
   - DIV (divide)
   - SHL/SHR (shift left/right)

2. **Expand memory**
   - Increase to 64KB
   - Add memory-mapped I/O

3. **Add more registers**
   - 16 or 32 registers
   - Special-purpose registers (stack pointer, etc.)

4. **Implement stack**
   - PUSH/POP instructions
   - Function calls

5. **Add debugging features**
   - Breakpoints
   - Step-through execution
   - Memory viewer

---

## Troubleshooting

### Problem: First instruction skipped

**Symptom:** PC starts at 1 instead of 0

**Solution:** Check CPU constructor:
```java
public CPU() {
    programCounter = 0;  // Must be 0, not 1!
}
```

### Problem: Wrong result in addition

**Symptom:** R0 + R1 gives wrong answer

**Solution:** Check instruction order - make sure both values are loaded before ADD

### Problem: Program never stops

**Symptom:** Infinite loop

**Solution:** Check JZ condition and make sure counter reaches zero

---

## Credits

This CPU simulator is an educational project designed to teach computer architecture concepts through hands-on experimentation.

**Key Concepts Demonstrated:**
- Von Neumann architecture
- Fetch-decode-execute cycle
- Register-based computation
- Memory hierarchy
- Assembly language programming

---

## License

Free to use for educational purposes.

---

## Contact & Support

For questions or issues, refer to the code comments or experiment with different operations to understand the behavior!

**Happy Learning! 🚀**
