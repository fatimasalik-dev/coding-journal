
#include <stdio.h>

int calculate(int a, int b)
{
    int total;

    total = a + b;

    return total;
}

int main()
{
    int num1 = 8;
    int num2 = 12;

    int answer;

    answer = calculate(num1, num2);

    printf("Answer = %d", answer);

    return 0;
}