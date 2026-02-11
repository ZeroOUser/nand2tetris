#include <stdio.h>

int main(void) {
   for (int i = 1; i < 9; i++) {
      printf("RAM8(in=in, load=load%d, address=address[0..2], out=ramOut%d);\n", i, i);
   }
}
