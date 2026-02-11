import java.util.*;
import java.io.*;

public class VMTranslator {
    public VMTranslator (String fin) throws Exception {
        Parser parser = new Parser(fin);
        String filename = new File(fin).getName();
        filename = filename.substring(0, filename.indexOf("."));
        String fout = fin.substring(0, fin.indexOf(".")) + ".asm";
        File file = new File(fout);
        if (file.exists()) {
            System.out.println("output file already exists. do you want override it? y/n: ");
            String choice = new Scanner(System.in).next();
            choice = choice.toLowerCase();
            if (choice.compareTo("n") == 0 || choice.compareTo("no") == 0) return;
        }
        PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(fout)), true);
        CodeWriter codeWriter = new CodeWriter(filename);
        while (parser.hasMoreCommands()) {
            Command cmd = parser.nextCommand();
            writer.println("// " + cmd.getOriginalCode() + "\n" + codeWriter.getAsmCode(cmd));
        }
        writer.println("// End of program\n" + codeWriter.getEndCode());
    }
    public static void main (String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java VMTranslator " + " <source-file>");
            System.exit(1);
        }
        try {
            VMTranslator translator = new VMTranslator(args[0].trim());
            System.exit(0);
        } catch(Exception e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
        
    }
}
