// push constant 17
@17
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 17
@17
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// eq
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=M-D;
@IF_TRUE.0
D;JEQ
D=0;
@END_IF_TRUE.0
0;JMP
(IF_TRUE.0)
D=-1;
(END_IF_TRUE.0)
@SP
M=M+1;
A=M-1;
M=D;
// push constant 17
@17
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 16
@16
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// eq
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=M-D;
@IF_TRUE.1
D;JEQ
D=0;
@END_IF_TRUE.1
0;JMP
(IF_TRUE.1)
D=-1;
(END_IF_TRUE.1)
@SP
M=M+1;
A=M-1;
M=D;
// push constant 16
@16
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 17
@17
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// eq
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=M-D;
@IF_TRUE.2
D;JEQ
D=0;
@END_IF_TRUE.2
0;JMP
(IF_TRUE.2)
D=-1;
(END_IF_TRUE.2)
@SP
M=M+1;
A=M-1;
M=D;
// push constant 892
@892
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 891
@891
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// lt
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=M-D;
@IF_TRUE.3
D;JLT
D=0;
@END_IF_TRUE.3
0;JMP
(IF_TRUE.3)
D=-1;
(END_IF_TRUE.3)
@SP
M=M+1;
A=M-1;
M=D;
// push constant 891
@891
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 892
@892
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// lt
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=M-D;
@IF_TRUE.4
D;JLT
D=0;
@END_IF_TRUE.4
0;JMP
(IF_TRUE.4)
D=-1;
(END_IF_TRUE.4)
@SP
M=M+1;
A=M-1;
M=D;
// push constant 891
@891
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 891
@891
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// lt
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=M-D;
@IF_TRUE.5
D;JLT
D=0;
@END_IF_TRUE.5
0;JMP
(IF_TRUE.5)
D=-1;
(END_IF_TRUE.5)
@SP
M=M+1;
A=M-1;
M=D;
// push constant 32767
@32767
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 32766
@32766
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// gt
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=M-D;
@IF_TRUE.6
D;JGT
D=0;
@END_IF_TRUE.6
0;JMP
(IF_TRUE.6)
D=-1;
(END_IF_TRUE.6)
@SP
M=M+1;
A=M-1;
M=D;
// push constant 32766
@32766
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 32767
@32767
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// gt
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=M-D;
@IF_TRUE.7
D;JGT
D=0;
@END_IF_TRUE.7
0;JMP
(IF_TRUE.7)
D=-1;
(END_IF_TRUE.7)
@SP
M=M+1;
A=M-1;
M=D;
// push constant 32766
@32766
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 32766
@32766
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// gt
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=M-D;
@IF_TRUE.8
D;JGT
D=0;
@END_IF_TRUE.8
0;JMP
(IF_TRUE.8)
D=-1;
(END_IF_TRUE.8)
@SP
M=M+1;
A=M-1;
M=D;
// push constant 57
@57
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 31
@31
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 53
@53
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// add
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=D+M;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 112
@112
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// sub
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=M-D;
@SP
M=M+1;
A=M-1;
M=D;
// neg
@SP
A=M-1;
M=-M;
// and
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=D&M;
@SP
M=M+1;
A=M-1;
M=D;
// push constant 82
@82
D=A;
@SP
M=M+1;
A=M-1;
M=D;
// or
@SP
AM=M-1;
D=M;
@SP
AM=M-1;
D=D|M;
@SP
M=M+1;
A=M-1;
M=D;
// not
@SP
A=M-1;
M=!M;
// End of program
(END)
@END
0;JMP
