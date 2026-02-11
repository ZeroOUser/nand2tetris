import java.util.*;
class HackCoder {
    private Hashtable<String, String> compTable, condTable;
    private void constructCompTable() {
        compTable = new Hashtable<>();
        String[][] keys = {
            {"A", "!A", "-A", "A+1", "A-1", "D+A", "D-A", "A-D", "D&A", "D|A", "0", "1", "-1", "D", "!D", "-D", "D+1", "D-1"},
            {"M", "!M", "-M", "M+1", "M-1", "D+M", "D-M", "M-D", "D&M", "D|M"}
        };
        String[] values = {
            "110000", "110001", "110011", "110111", "110010", "000010", "010011", "000111", "000000", "010101",
            "101010", "111111", "111010", "001100", "001101", "001111", "011111", "001110"
        };
        String a;
        int i, j;
        for (i = 0; i < keys.length; i++) {
            a = String.valueOf(i);
            for (j = 0; j < keys[i].length; j++) {
                compTable.put(keys[i][j], a + values[j]);
            }
        }            
    }
    private void constructCondTable() {
        condTable = new Hashtable<>();
        String[] keys = {"null", "JGT", "JEQ", "JGE", "JLT", "JNE", "JLE", "JMP"};
        String[] values = {"000", "001", "010", "011", "100", "101", "110", "111"};
        for (int i = 0; i < keys.length; i++) {
            condTable.put(keys[i], values[i]);
        }
    }
    private String getBinaryValue(String value) {
        String binary = "";
        int number = Integer.valueOf(value).intValue(), mod, n = 15;
        for (int i = 0; i < n; i++) {
            mod = number & 1;
            binary = String.valueOf(mod) + binary;
            number >>= 1;
        }
        return binary;
    }
    private String getDestCode(String destField) {
        int n = 3;
        String bd = "";
        // TODO: refactor
        String[] d = {"A", "D", "M"}; 
        for (int i = 0; i < n; i++) {
            bd += (destField.indexOf(d[i]) == -1 ? '0' : '1');
        }
        return bd;
    }
    private String getCompCode(String compField) {
        return compTable.get(compField);
    }
    private String getCondCode(String condField) {
        return condTable.get(condField);
    }

    public HackCoder() {
        constructCompTable();
        constructCondTable();
    }
    public String getBinaryCode(Command command) {
        if (command.getType() == "A") return "0" + getBinaryValue(command.getValue());
        return "111" + getCompCode(command.getCompField()) + getDestCode(command.getDestField()) + getCondCode(command.getCondField());
    }
    public static void main(String[] args) {
        HackCoder coder = new HackCoder();
        Command command = new Command("@2");
        System.out.println(coder.getBinaryCode(command));
    }

}
