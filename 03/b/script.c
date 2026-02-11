#include <stdio.h>

int main(void) {
   int limit_addr = 12;
   char *internal_chip = "512";
   printf("DMux8Way(in=load, sel=address[%d..%d], a=load1, b=load2, c=load3, d=load4, e=load5, f=load6, g=load7, h=load8);\n", limit_addr - 3, limit_addr - 1);
   for (int i = 1; i < 9; i++) {
      printf("RAM%s(in=in, load=load%d, address=address[%d..%d], out=ramOut%d);\n", internal_chip, i, 0, limit_addr - 4, i);
   }
   printf("Mux8Way16(a=ramOut1, b=ramOut2, c=ramOut3, d=ramOut4, e=ramOut5, f=ramOut6, g=ramOut7, h=ramOut8, sel=address[%d..%d], out=out);\n", limit_addr - 3, limit_addr - 1);
}
