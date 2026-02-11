import java.util.*;
import java.io.*;
public class HackParser {
    private File file;
    private Scanner scanner;
    private Hashtable<String, String> symbolTable;
    private Queue<Command> commands;
    private void constructSymbolTable () {
        int initial = 100;
        symbolTable = new Hashtable<String, String>(initial);
        String valueRep;
        for (int i = 0; i < 16; i++) {
            valueRep = String.valueOf(i);
            symbolTable.put("R" + valueRep, valueRep);
        }
        symbolTable.put("SCREEN", "16384");
        symbolTable.put("KBD", "24576");
        symbolTable.put("SP", "0");
        symbolTable.put("LCL", "1");
        symbolTable.put("ARG", "2");
        symbolTable.put("THIS", "3");
        symbolTable.put("THAT", "4");
    }
    private boolean isInteger (String value) {
        if (value == null || value.length() == 0) return false;
        try {
            Integer.parseInt(value);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    private Queue<Command> symbolLessConverting(Queue<String> lines) {
        String instruction;
        Queue<Command> commands = new LinkedList<>();
        int varAssign = 16;
        while (!lines.isEmpty()) {
            instruction = lines.poll();
            if (instruction.startsWith("@")) {
                String symbol = instruction.substring(1);
                if (!isInteger(symbol)) {
                    if (!symbolTable.containsKey(symbol)) {
                        symbolTable.put(symbol, "" + varAssign);
                        varAssign++;
                    }
                    instruction = "@" + symbolTable.get(symbol);    
                }
            }
            commands.add(parse(instruction));
        }
        return commands;
    }
    private Command parse(String instruction) {
        Command command = new Command(instruction);
        int endIdx = instruction.indexOf(";");
        if (endIdx == -1) endIdx = instruction.length();
        if (instruction.startsWith("@")) {
            command.setType("A");
            command.setValue(instruction.substring(1, endIdx));
        } else {
            command.setType("C");
            int i = instruction.indexOf("=");
            if (i != -1)
                command.setDestField(instruction.substring(0, i++));
            else i = 0;
            command.setCompField(instruction.substring(i, endIdx));
            if (endIdx < instruction.length() - 1)
                command.setCondField(instruction.substring(endIdx + 1));
        }
        return command;
    }


    public HackParser(String filename) {
        try {
            file = new File(filename);
            scanner = new Scanner(file);
        } catch (NullPointerException ex) {
            System.out.println("path is invalid.");
            return;
        } catch (FileNotFoundException ex) {
            System.out.println("File doesn't exist.");
            return;
        }

        int i = 0, commentIdx = -1;
        String line;
        Queue<String> lines = new LinkedList<>();
        constructSymbolTable();

        while (scanner.hasNextLine()) {
            line = scanner.nextLine();
            commentIdx = line.indexOf("//");
            if (commentIdx != -1)
                line = line.substring(0, commentIdx);
            line = line.trim();
            if (line.length() == 0) continue;
            if (line.startsWith("(")) {
                line = line.substring(1, line.indexOf(")"));
                symbolTable.put(line, "" + i);
                continue;
            }
            lines.add(line);
            i++;
        }
        scanner.close();
        commands = symbolLessConverting(lines);
    }
    
    
    
    public boolean hasMoreCommands() {
        return !commands.isEmpty();
    }
    public Command getNextCommand() {
        return commands.poll();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("filepath: ");
        String path = scanner.nextLine();
        HackParser parser = new HackParser(path);
        while(parser.hasMoreCommands()) {
            Command command = parser.getNextCommand();
            System.out.println(command);
        }
    }
    
}
