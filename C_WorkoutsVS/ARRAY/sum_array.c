#include <stdio.h>

int main()
{
    int sum = 0;
    int i;
    int arr[5] = {1, 2, 3, 4, 6};
    for (i = 0; i < 5; i++)
    {
        sum = sum + arr[i];
    }
    printf("Sum = %d", sum);
    return 0;
}