import java.util.*;
class Command {
    private String type;
    private String instruction;
    private String comp = "null", dest = "null", cond = "null";
    private String value;
    public Command(String instruction) {
        this.instruction = instruction;
        int endIdx = instruction.indexOf(";");
        if (endIdx == -1) endIdx = instruction.length();
        if (instruction.startsWith("@")) {
            type = "A";
            value = instruction.substring(1, endIdx);
        } else {
            type = "C";
            int i = instruction.indexOf("=");
            if (i != -1)
                dest = instruction.substring(0, i++);
            else i = 0;
            comp = instruction.substring(i, endIdx);
            if (endIdx < instruction.length() - 1)
                cond = instruction.substring(endIdx + 1);
        }
        
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }
    public void setCompField(String comp) {
        this.comp = comp;
    }
    public void setDestField(String dest) {
        this.dest = dest;
    }
    public void setCondField(String cond) {
        this.cond = cond;
    }
    public void setValue(String value) {
        this.value = value;
    }


    public String getType() {
        return type;
    }
    public String getInstruction() {
        return instruction;
    }
    public String getCompField() {
        return comp;
    }
    public String getDestField() {
        return dest;
    }
    public String getCondField() {
        return cond;
    }
    public String getValue() {
        return value;
    }
    public String toString() {
        String output;
        output = "Instruction: " + instruction + "\nType: " + type;
        if (type == "A") output += ("\nvalue: " + value);
        else output += ("\ncomp: " + (comp == null ? "NULL" : comp) + ", dest: " + (dest == null ? "NULL" : dest) + ", cond: " +  (cond == null ? "NULL" : cond));
        return output;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while(true) {
            String line = scanner.nextLine();
            System.out.println(new Command(line));
        }
    }
}
