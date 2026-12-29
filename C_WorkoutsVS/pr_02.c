
#include <stdio.h>

int square(int x)
{
    return x * x;
}

int main()
{
    int a = square(4);
    printf("%d", a);
    return 0;
}