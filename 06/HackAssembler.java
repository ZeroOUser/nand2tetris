import java.io.*;
import java.nio.*;
import java.nio.charset.*;
public class HackAssembler {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java HackAssembler <input-file.asm>");
            System.exit(1);
        }
        if (!new File(args[0]).exists()) {
            System.err.println("Error: input file doesn't exist: " + args[0]);
            System.exit(2);
        }
        assemble(args[0]);
    }
    private static void assemble(String inName) {
        int dotIndex = inName.lastIndexOf(".");
        if (dotIndex == -1) dotIndex = inName.length();
        String outName = inName.substring(0, dotIndex) + ".hack";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outName, StandardCharsets.UTF_8));) {
            HackParser parser = new HackParser(inName);
            HackCoder coder = new HackCoder();
            String code;
            while (parser.hasMoreCommands()) {
                code = coder.getBinaryCode(parser.getNextCommand());
                writer.write(code);
                writer.newLine();
            }    
        } catch (IOException e) {
            System.err.println("I/O error while writing to " + outName);
            e.printStackTrace();
            System.exit(3);
        } catch (RuntimeException e) {
            // catch other runtime exceptions from parser/coder and show helpful info
            System.err.println("Error while assembling " + inName + ": " + e.getMessage());
            e.printStackTrace();
            System.exit(4);
        }
           
    }
}
