public class CodeWriter {
    private int i = 0;
    private String filename;
    private Command cmd;

    public CodeWriter(String filename) {
        this.filename = filename;
    }


    // private String getSegmentInstructions(String segment, String i) {
    //     String code;
    //     if (segment == "local") segment = "lcl";
    //     else if (segment == "argument") segment = "arg";
    //     switch (segment) {
    //         case "constant" : code = "@" + i + "\n";
    //         break;
    //         case "lcl" :
    //         case "arg" :
    //         case "this" :
    //         case "that" :
    //             code = "@" + i + "\nD=A;\n@" + segment.toUpperCase() + "\nA=D+M;\n";
    //             break;
    //         case "temp" :
    //             code = "@R" + i + "\n";
    //             break;
    //         case "pointer" :
    //             code = "@" + (i == 0 ? "THIS" : "THAT") + "\n";
    //             break;
    //         case "static" :
    //             code = "@" + filename + "." + i + "\n";
    //             break;
    //     }
    //     return code;
    // }


    // FIXME: apply DRY principles
    // TODO: make UndefinedOperationException for default

    private String stackPush () {
        return "@SP\nM=M+1;\nA=M-1;";
    }
    private String stackPop() {
        return "@SP\nAM=M-1;";
    }
    private String getPushCode(String segment, String i) throws SyntaxErrorException {
        String code = "";
        if (segment.compareTo("local") == 0) segment = "lcl";
        else if (segment.compareTo("argument") == 0) segment = "arg";
        switch (segment) {
            case "constant": code = "@" + i + "\n";break;
            case "lcl" :
            case "arg" :
            case "this" :
            case "that" :
                code = "@" + i + "\nD=A;\n@" + segment.toUpperCase() + "\nA=D+M;\n";
                break;
            case "temp" :
                code = "@R" + i + "\n";
                break;
            case "pointer" :
                code = "@" + (i.compareTo("0") == 0 ? "THIS" : "THAT") + "\n";
                break;
            case "static" :
                code = "@" + filename + "." + i + "\n";
                break;
            default: throw new SyntaxErrorException("Syntax error (invalid segment)");
        }
        if (segment.compareTo("constant") == 0) code += "D=A;\n";
        else code += "D=M;\n";
        code += "@SP\nM=M+1;\nA=M-1;\nM=D;";
        return code;
    }
    private String getPopCode (String segment, String i) throws SyntaxErrorException {
        String code = "", loc = "";
        if (segment.compareTo("local") == 0) segment = "lcl";
        else if (segment.compareTo("argument") == 0) segment = "arg";
        switch (segment) {
            case "lcl" :
            case "arg" :
            case "this" :
            case "that" :
                code = "@" + i + "\nD=A;\n@" + segment.toUpperCase() + "\n" + "D=D+M;\n@tmp\nM=D;\n";
                loc = "@tmp\nA=M;";
                break;
            case "temp" :
                loc = "@R" + i;
                break;
            case "pointer" :
                loc = "@" + (i.compareTo("0") == 0 ? "THIS" : "THAT");
                break;
            case "static" :
                loc = "@" + filename + "." + i;
                break;
            default: throw new SyntaxErrorException("Syntax error (invalid segment)");
        }

        code += "@SP\nAM=M-1;\nD=M;\n" + loc + "\nM=D;";
        return code;
    }
    private String getArithmeticCode(String op) throws SyntaxErrorException {
        if (op.compareTo("neg") == 0 || op.compareTo("not") == 0) {
            return "@SP\nA=M-1;\n" + (op.compareTo("neg") == 0 ? "M=-M;" : "M=!M;");
        }
        String code = stackPop() + "\nD=M;\n" + stackPop() + "\n";
        switch (op) {
            case "add": code += "D=D+M;\n"; break;
            case "sub": code += "D=M-D;\n"; break;
            case "eq":
            case "gt": 
            case "lt":
                code += "D=M-D;\n@IF_TRUE." + i + "\nD;J" + op.toUpperCase() + "\nD=0;\n@END_IF_TRUE." + i + "\n0;JMP\n(IF_TRUE." + i + ")\nD=-1;\n(END_IF_TRUE." + i + ")\n";
                i++;
                break;
            case "and": code += "D=D&M;\n"; break;
            case "or": code += "D=D|M;\n"; break;
            default: throw new SyntaxErrorException("Syntax error (invalid operation)");
            
        }
        code += stackPush() + "\nM=D;";
        return code;
    }
    public String getAsmCode(Command cmd) throws SyntaxErrorException {
        String code = "";
        switch (cmd.getType()) {
            case "PUSH": code = getPushCode(cmd.getArg1(), cmd.getArg2()); break;
            case "POP": code = getPopCode(cmd.getArg1(), cmd.getArg2()); break;
            case "ARITHMETIC": code = getArithmeticCode(cmd.getArg1()); break;
            default: throw new SyntaxErrorException("syntax error (unknown operation)");
        }
        return code;
    }
    public String getEndCode() {
        return "(END)\n@END\n0;JMP";
    }
}