#include <stdio.h>

unsigned long long factorial(int n)
{
    if (n < 0)
    {
        return 0;
    }
    unsigned long long fact = 1;
    for (int i = 1; i <= n; i++)
    {
        fact *= i;
    }
    return fact;
}

int main()
{
    int num;
    printf("Enter a non-negative integer: ");

    if (scanf("%d", &num) != 1)
    {
        printf("Invalid, enter only an integer. \n");
        return 1;
    }
    if (num < 0)
    {
        printf("nagative numbers do not have factorial. \n");
    }
    else
    {
        unsigned long long result = factorial(num);
        printf("Factorial of %d = %11u\n", num, result);
    }
    return 0;
}
