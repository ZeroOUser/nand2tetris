public class Command {
    public enum Type {
        ARITHMETIC,
        PUSH,
        POP,
        LABEL,
        GOTO,
        IF,
        FUNCTION,
        RETURN,
        CALL
    };
    private String type;
    private String arg1, arg2, original, generatedCode;

    public Command (String original, String type) {
        this.type = type;
        this.original = original;
    }
    public Command (String original, String type, String arg1) {
        this(original, type);
        this.arg1 = arg1;
    }

    public Command (String original, String type, String arg1, String arg2) {
        this(original, type, arg1);
        if (arg1.compareTo("temp") == 0) arg2 = String.valueOf(Integer.parseInt(arg2) + 5);
        this.arg2 = arg2;
    }
    public String getType() {
        return type;
    }
    public String getArg1() {
        return arg1;
    }
    public String getArg2() {
        return arg2;
    }
    public String getOriginalCode () {
        return original;
    }
}
