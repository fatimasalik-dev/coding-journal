

#include <stdio.h>

int func(int n)
{
   n = n+10;
}

int main()
{
    int a = 5;
    a = func(a); // so the arguement changes, but the remaining things does not change

    printf("%d", a);

    return 0;
}