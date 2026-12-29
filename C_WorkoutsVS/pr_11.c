#include <stdio.h>

int add(int a, int b)
{
    return a + b;
}

int main()
{
    int x;

    x = add(2, 3);

    x = x + 10;

    printf("%d", x);

    return 0;
}