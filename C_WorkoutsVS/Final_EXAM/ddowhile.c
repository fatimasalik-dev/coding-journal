#include <stdio.h>
void main()
{
    int sum = 0;
    int i = 101;
    do
    {
        sum = sum + i;
        i = i + 1;
        printf("sum so far is: %i \n", sum);

    }

    while (i < 100);
    // printf("sum so far is: %i \n", sum);
}