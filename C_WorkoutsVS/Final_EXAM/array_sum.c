#include <stdio.h>

int main()
{

    int i;
    int sum = 0;
    int arr[5];
    printf("enter five integers please: \n");
    for (i = 0; i < 5; i++)
    {
        scanf("%d", &arr[i]);
        sum = sum + arr[i];
        printf("sum so far: %d\n", sum);
    }

    for (i = 0; i < 5; i++)
    {
        printf(" i am displayed by loop: %d final sum: %d\n", arr[i], sum);
    }
    return 0;
}