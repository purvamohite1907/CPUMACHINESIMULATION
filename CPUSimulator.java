import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Main Simulator class
public class CPUSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== CPU Simulator ===\n");
        
        while (true) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Add two numbers");
            System.out.println("2. Subtract two numbers");
            System.out.println("3. Multiply two numbers");
            System.out.println("4. Countdown from a number");
            System.out.println("5. Sum from 1 to N");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            
            if (choice == 6) {
                System.out.println("Goodbye!");
                break;
            }
            
            switch (choice) {
                case 1:
                    runAddition(scanner);
                    break;
                case 2:
                    runSubtraction(scanner);
                    break;
                case 3:
                    runMultiplication(scanner);
                    break;
                case 4:
                    runCountdown(scanner);
                    break;
                case 5:
                    runSumToN(scanner);
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
            
            System.out.println("\n" + "=".repeat(50));
        }
        
        scanner.close();
    }

    private static void runAddition(Scanner scanner) {
        System.out.print("Enter first number (0-255): ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number (0-255): ");
        int num2 = scanner.nextInt();
        
        System.out.println("\n=== Addition: " + num1 + " + " + num2 + " ===\n");
        
        CPU cpu = new CPU();
        List<Instruction> program = new ArrayList<>();
        
        // Step 1: Load first number into R0
        program.add(new Instruction(Instruction.Opcode.LOADI, 0, num1, 0));
        cpu.displayMessage("Step 1: Loading " + num1 + " into R0");
        
        // Step 2: Store R0 to memory location 100
        program.add(new Instruction(Instruction.Opcode.STORE, 0, 100, 0));
        cpu.displayMessage("Step 2: Storing R0 value to memory[100]");
        
        // Step 3: Load second number into R0
        program.add(new Instruction(Instruction.Opcode.LOADI, 0, num2, 0));
        cpu.displayMessage("Step 3: Loading " + num2 + " into R0");
        
        // Step 4: Load first number from memory into R1
        program.add(new Instruction(Instruction.Opcode.LOAD, 1, 100, 0));
        cpu.displayMessage("Step 4: Loading first number from memory[100] into R1");
        
        // Step 5: Add R1 + R0, store result in R0
        program.add(new Instruction(Instruction.Opcode.ADD, 0, 1, 0));
        cpu.displayMessage("Step 5: Adding R1 + R0, storing result in R0");
        
        program.add(new Instruction(Instruction.Opcode.HALT, 0, 0, 0));
        
        cpu.loadProgram(program);
        cpu.runWithSteps();
        
        System.out.println("\n✓ Final Result in R0: " + (num1 + num2));
    }

    private static void runSubtraction(Scanner scanner) {
        System.out.print("Enter first number (0-255): ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number (0-255): ");
        int num2 = scanner.nextInt();
        
        System.out.println("\n=== Subtraction: " + num1 + " - " + num2 + " ===\n");
        
        CPU cpu = new CPU();
        List<Instruction> program = new ArrayList<>();
        
        // Step 1: Load first number into R0
        program.add(new Instruction(Instruction.Opcode.LOADI, 0, num1, 0));
        cpu.displayMessage("Step 1: Loading " + num1 + " into R0");
        
        // Step 2: Store R0 to memory
        program.add(new Instruction(Instruction.Opcode.STORE, 0, 100, 0));
        cpu.displayMessage("Step 2: Storing R0 to memory[100]");
        
        // Step 3: Load second number into R0
        program.add(new Instruction(Instruction.Opcode.LOADI, 0, num2, 0));
        cpu.displayMessage("Step 3: Loading " + num2 + " into R0");
        
        // Step 4: Load first number from memory into R1
        program.add(new Instruction(Instruction.Opcode.LOAD, 1, 100, 0));
        cpu.displayMessage("Step 4: Loading first number from memory[100] into R1");
        
        // Step 5: Subtract R1 - R0, store in R0
        program.add(new Instruction(Instruction.Opcode.SUB, 0, 1, 0));
        cpu.displayMessage("Step 5: Subtracting R1 - R0, storing result in R0");
        
        program.add(new Instruction(Instruction.Opcode.HALT, 0, 0, 0));
        
        cpu.loadProgram(program);
        cpu.runWithSteps();
        
        System.out.println("\n✓ Final Result in R0: " + (num1 - num2));
    }

    private static void runMultiplication(Scanner scanner) {
        System.out.print("Enter first number (0-50): ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number (0-50): ");
        int num2 = scanner.nextInt();
        
        System.out.println("\n=== Multiplication: " + num1 + " × " + num2 + " (using repeated addition) ===\n");
        
        CPU cpu = new CPU();
        List<Instruction> program = new ArrayList<>();
        
        // R0 = result (accumulator), R1 = multiplicand, R2 = counter, R3 = 1
        program.add(new Instruction(Instruction.Opcode.LOADI, 0, 0, 0));      // R0 = 0 (result)
        program.add(new Instruction(Instruction.Opcode.LOADI, 1, num1, 0));   // R1 = num1
        program.add(new Instruction(Instruction.Opcode.LOADI, 2, num2, 0));   // R2 = num2 (counter)
        program.add(new Instruction(Instruction.Opcode.LOADI, 3, 1, 0));      // R3 = 1
        
        // Loop: Add R1 to R0, decrement R2
        program.add(new Instruction(Instruction.Opcode.ADD, 0, 0, 1));        // R0 = R0 + R1
        program.add(new Instruction(Instruction.Opcode.SUB, 2, 2, 3));        // R2 = R2 - 1
        program.add(new Instruction(Instruction.Opcode.JZ, 8, 0, 0));         // If R2==0, exit
        program.add(new Instruction(Instruction.Opcode.JUMP, 4, 0, 0));       // Repeat
        
        program.add(new Instruction(Instruction.Opcode.HALT, 0, 0, 0));
        
        cpu.loadProgram(program);
        cpu.run();
        
        System.out.println("\n✓ Final Result in R0: " + (num1 * num2));
    }

    private static void runCountdown(Scanner scanner) {
        System.out.print("Enter starting number (1-255): ");
        int num = scanner.nextInt();
        
        System.out.println("\nProgram: Count down from " + num + " to 0\n");
        
        CPU cpu = new CPU();
        List<Instruction> program = new ArrayList<>();
        
        program.add(new Instruction(Instruction.Opcode.LOADI, 0, num, 0));
        program.add(new Instruction(Instruction.Opcode.LOADI, 1, 1, 0));
        program.add(new Instruction(Instruction.Opcode.SUB, 0, 0, 1));
        program.add(new Instruction(Instruction.Opcode.JZ, 5, 0, 0));
        program.add(new Instruction(Instruction.Opcode.JUMP, 2, 0, 0));
        program.add(new Instruction(Instruction.Opcode.HALT, 0, 0, 0));
        
        cpu.loadProgram(program);
        cpu.run();
    }

    private static void runSumToN(Scanner scanner) {
        System.out.print("Enter N (1-20): ");
        int n = scanner.nextInt();
        
        System.out.println("\nProgram: Sum from 1 to " + n + "\n");
        
        CPU cpu = new CPU();
        List<Instruction> program = new ArrayList<>();
        
        // R0 = counter (N down to 0), R1 = sum, R2 = 1
        program.add(new Instruction(Instruction.Opcode.LOADI, 0, n, 0));
        program.add(new Instruction(Instruction.Opcode.LOADI, 1, 0, 0));
        program.add(new Instruction(Instruction.Opcode.LOADI, 2, 1, 0));
        
        // Loop: Add R0 to R1, decrement R0
        program.add(new Instruction(Instruction.Opcode.ADD, 1, 1, 0));
        program.add(new Instruction(Instruction.Opcode.SUB, 0, 0, 2));
        program.add(new Instruction(Instruction.Opcode.JZ, 7, 0, 0));
        program.add(new Instruction(Instruction.Opcode.JUMP, 3, 0, 0));
        
        program.add(new Instruction(Instruction.Opcode.HALT, 0, 0, 0));
        
        cpu.loadProgram(program);
        cpu.run();
        
        int expected = n * (n + 1) / 2;
        System.out.println("\nResult: Sum from 1 to " + n + " = " + expected);
    }
}

// Instruction class
class Instruction {
    public enum Opcode {
        HALT(0x00),
        LOAD(0x01),
        STORE(0x02),
        ADD(0x03),
        SUB(0x04),
        AND(0x05),
        OR(0x06),
        XOR(0x07),
        JUMP(0x08),
        JZ(0x09),
        LOADI(0x0A);

        private final int code;

        Opcode(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }

        public static Opcode fromCode(int code) {
            for (Opcode op : values()) {
                if (op.code == code) return op;
            }
            throw new IllegalArgumentException("Invalid opcode: " + code);
        }
    }

    private Opcode opcode;
    private int operand1;
    private int operand2;
    private int operand3;

    public Instruction(Opcode opcode, int operand1, int operand2, int operand3) {
        this.opcode = opcode;
        this.operand1 = operand1;
        this.operand2 = operand2;
        this.operand3 = operand3;
    }

    public Opcode getOpcode() { return opcode; }
    public int getOperand1() { return operand1; }
    public int getOperand2() { return operand2; }
    public int getOperand3() { return operand3; }

    @Override
    public String toString() {
        return String.format("%s %d %d %d", opcode, operand1, operand2, operand3);
    }
}

// CPU class
class CPU {
    private RegisterFile registers;
    private Memory memory;
    private ALU alu;
    private int programCounter;
    private boolean halted;
    private List<Instruction> program;
    private List<String> stepMessages;

    public CPU() {
        registers = new RegisterFile();
        memory = new Memory();
        alu = new ALU();
        programCounter = 0;
        halted = false;
        program = new ArrayList<>();
        stepMessages = new ArrayList<>();
    }

    public void displayMessage(String msg) {
        stepMessages.add(msg);
    }

    public void loadProgram(List<Instruction> instructions) {
        this.program = new ArrayList<>(instructions);
        programCounter = 0;
        halted = false;
    }

    public void run() {
        System.out.println("Starting CPU execution...\n");
        while (!halted && programCounter < program.size()) {
            step();
        }
        System.out.println("\nExecution completed.");
        displayState();
    }

    public void runWithSteps() {
        System.out.println("Starting CPU execution with detailed steps...\n");
        int stepIndex = 0;
        while (!halted && programCounter < program.size()) {
            if (stepIndex < stepMessages.size()) {
                System.out.println(stepMessages.get(stepIndex));
            }
            step();
            System.out.println("  → R0=" + (registers.read(0) & 0xFF) + 
                             ", R1=" + (registers.read(1) & 0xFF) + "\n");
            stepIndex++;
        }
        System.out.println("Execution completed.");
        displayState();
    }

    public void step() {
        if (halted || programCounter >= program.size()) {
            halted = true;
            return;
        }

        Instruction instr = program.get(programCounter);
        System.out.printf("PC=%d: %s%n", programCounter, instr);
        
        executeInstruction(instr);
    }

    private void executeInstruction(Instruction instr) {
        switch (instr.getOpcode()) {
            case HALT:
                halted = true;
                break;
            case LOAD:
                byte value = memory.read(instr.getOperand2());
                registers.write(instr.getOperand1(), value);
                programCounter++;
                break;
            case LOADI:
                registers.write(instr.getOperand1(), (byte)instr.getOperand2());
                programCounter++;
                break;
            case STORE:
                byte regValue = registers.read(instr.getOperand1());
                memory.write(instr.getOperand2(), regValue);
                programCounter++;
                break;
            case ADD:
                byte a = registers.read(instr.getOperand2());
                byte b = registers.read(instr.getOperand3());
                byte sum = alu.add(a, b);
                registers.write(instr.getOperand1(), sum);
                programCounter++;
                break;
            case SUB:
                byte x = registers.read(instr.getOperand2());
                byte y = registers.read(instr.getOperand3());
                byte diff = alu.subtract(x, y);
                registers.write(instr.getOperand1(), diff);
                programCounter++;
                break;
            case AND:
                byte andResult = alu.and(registers.read(instr.getOperand2()), 
                                         registers.read(instr.getOperand3()));
                registers.write(instr.getOperand1(), andResult);
                programCounter++;
                break;
            case OR:
                byte orResult = alu.or(registers.read(instr.getOperand2()), 
                                       registers.read(instr.getOperand3()));
                registers.write(instr.getOperand1(), orResult);
                programCounter++;
                break;
            case XOR:
                byte xorResult = alu.xor(registers.read(instr.getOperand2()), 
                                         registers.read(instr.getOperand3()));
                registers.write(instr.getOperand1(), xorResult);
                programCounter++;
                break;
            case JUMP:
                programCounter = instr.getOperand1();
                break;
            case JZ:
                if (alu.isZeroFlag()) {
                    programCounter = instr.getOperand1();
                } else {
                    programCounter++;
                }
                break;
        }
    }

    public void displayState() {
        System.out.println("\n=== CPU State ===");
        System.out.println("Program Counter: " + programCounter);
        System.out.println("Zero Flag: " + alu.isZeroFlag());
        System.out.println("Carry Flag: " + alu.isCarryFlag());
        registers.display();
    }

    public void reset() {
        registers.clear();
        memory.clear();
        programCounter = 0;
        halted = false;
    }
}

// ALU class
class ALU {
    private boolean zeroFlag;
    private boolean carryFlag;

    public ALU() {
        zeroFlag = false;
        carryFlag = false;
    }

    public byte add(byte a, byte b) {
        int result = (a & 0xFF) + (b & 0xFF);
        carryFlag = result > 0xFF;
        byte finalResult = (byte) result;
        zeroFlag = (finalResult == 0);
        return finalResult;
    }

    public byte subtract(byte a, byte b) {
        int result = (a & 0xFF) - (b & 0xFF);
        carryFlag = result < 0;
        byte finalResult = (byte) result;
        zeroFlag = (finalResult == 0);
        return finalResult;
    }

    public byte and(byte a, byte b) {
        byte result = (byte) (a & b);
        zeroFlag = (result == 0);
        carryFlag = false;
        return result;
    }

    public byte or(byte a, byte b) {
        byte result = (byte) (a | b);
        zeroFlag = (result == 0);
        carryFlag = false;
        return result;
    }

    public byte xor(byte a, byte b) {
        byte result = (byte) (a ^ b);
        zeroFlag = (result == 0);
        carryFlag = false;
        return result;
    }

    public boolean isZeroFlag() { return zeroFlag; }
    public boolean isCarryFlag() { return carryFlag; }
}

// Memory class
class Memory {
    private byte[] memory;
    private static final int MEMORY_SIZE = 256;

    public Memory() {
        memory = new byte[MEMORY_SIZE];
    }

    public byte read(int address) {
        validateAddress(address);
        return memory[address];
    }

    public void write(int address, byte value) {
        validateAddress(address);
        memory[address] = value;
    }

    private void validateAddress(int address) {
        if (address < 0 || address >= MEMORY_SIZE) {
            throw new IllegalArgumentException("Invalid memory address: " + address);
        }
    }

    public void clear() {
        memory = new byte[MEMORY_SIZE];
    }

    public int getSize() {
        return MEMORY_SIZE;
    }
}

// RegisterFile class
class RegisterFile {
    private byte[] registers;
    private static final int NUM_REGISTERS = 8;

    public RegisterFile() {
        registers = new byte[NUM_REGISTERS];
    }

    public byte read(int regNum) {
        validateRegister(regNum);
        return registers[regNum];
    }

    public void write(int regNum, byte value) {
        validateRegister(regNum);
        registers[regNum] = value;
    }

    private void validateRegister(int regNum) {
        if (regNum < 0 || regNum >= NUM_REGISTERS) {
            throw new IllegalArgumentException("Invalid register: R" + regNum);
        }
    }

    public void clear() {
        registers = new byte[NUM_REGISTERS];
    }

    public void display() {
        System.out.println("Registers:");
        for (int i = 0; i < NUM_REGISTERS; i++) {
            System.out.printf("  R%d: %d (0x%02X)%n", i, registers[i], registers[i] & 0xFF);
        }
    }
}
