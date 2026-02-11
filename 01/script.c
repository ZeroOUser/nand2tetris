#include <stdio.h>

int main(void) {
    for (int i = 0; i < 8; i++) {
        printf("Or(a=out%d, b=in[%d], out=out%d);\n", i, i + 2, i + 1);
    }
}