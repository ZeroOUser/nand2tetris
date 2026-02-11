// This file is part of www.nand2tetris.org
// and the book "The Elements of Computing Systems"
// by Nisan and Schocken, MIT Press.
// File name: projects/04/Fill.asm

// Runs an infinite loop that listens to the keyboard input.
// When a key is pressed (any key), the program blackens the screen,
// i.e. writes "black" in every pixel;
// the screen should remain fully black as long as the key is pressed. 
// When no key is pressed, the program clears the screen, i.e. writes
// "white" in every pixel;
// the screen should remain fully clear as long as no key is pressed.

// Put your code here.
(FILL)
@8192
D=A;
@n
M=D;
@i
M=0;
@KBD
D=M;
@WHITE
D;JEQ
@R0
M=-1;
@ENDWHITE
0;JMP
(WHITE)
@R0
M=0;
(ENDWHITE)
(FILLLOOP)
@i
D=M;
@n
D=M-D;
@ENDFILLLOOP
D;JLE
@i
D=M;
M=M+1;
@SCREEN
D=A+D;
@tmp
M=D;
@R0
D=M;
@tmp
A=M;
M=D;

@FILLLOOP
0;JMP
(ENDFILLLOOP)
@FILL
0;JMP

(END)
@END
0;JMP
