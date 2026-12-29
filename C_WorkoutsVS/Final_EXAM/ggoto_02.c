#include <stdio.h>

int main()
{

    int n = 1;
label:
    printf("%d\n", n);
    n++;
    if (n <= 6)
        goto label;

    return 0;
}
