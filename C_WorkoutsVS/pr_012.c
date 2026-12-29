#include <stdio.h>

int square(int x)
{
    return x * x;
}

int main()
{
    int result;

    result = square(2) + square(3);

    printf("%d", result);

    return 0;
}