#include <stdio.h>

int sum(int a, int b)
{
    return a + b;
}

int main()
{
    int x = 3;
    int y = 4;

    int z = sum(x, y);

    printf("%d", z);

    return 0;
}