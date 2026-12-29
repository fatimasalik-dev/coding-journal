
#include <stdio.h>

int div(int a, int b)
{
    return a / b;
}

int main()
{
    int res;

    res = div(4, 5) + 10;
    printf("%d", res);

    return 0;
}