import java.util.*;
import java.io.*;

public class Parser {
    private LinkedList<String> lines;

    public Parser (String fin) throws InvalidFileFormatException, FileNotFoundException, SecurityException {
        if (fin.indexOf(".vm") == -1) throw new InvalidFileFormatException("accepts only .vm files");
        File file = new File(fin);
        if (!file.exists()) throw new FileNotFoundException("Error: given file doesn't exist.");
        if (!file.canRead()) throw new SecurityException("Error: can't read given file. (permission denied)");
        Scanner fileScanner = new Scanner(new File(fin));
        lines = new LinkedList<>();
        String line;
        while (fileScanner.hasNextLine()) {
            line = fileScanner.nextLine();
            line += "//";
            line = line.substring(0, line.indexOf("//")).trim();
            if (line.length() > 0) lines.add(line);
        }
        fileScanner.close();
    }
    public boolean hasMoreCommands() {
        return !lines.isEmpty();
    }
    public Command nextCommand() throws SyntaxErrorException {
        String line = lines.poll();
        String[] tokens = line.split(" ");
        String cmdType = null, arg1 = null, arg2 = null;
        switch(tokens[0]) {
            case "push" :
            case "pop" :
                cmdType = tokens[0].toUpperCase();
                arg1 = tokens[1];
                arg2 = tokens[2];
                break;
            case "add" :
            case "sub" :
            case "neg" :
            case "gt" :
            case "lt" :
            case "eq" :
            case "and" :
            case "or" :
            case "not" :
                cmdType = "ARITHMETIC";
                arg1 = tokens[0];
                break;
            default: throw new SyntaxErrorException("Syntax error (invalid operation)");
        }
        return new Command(line ,cmdType, arg1, arg2);
    }

}
