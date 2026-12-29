#include <stdio.h>

int main()
{
    int arr[5];
    int i;
    printf("enter a number: ");

    for (i = 0; i < 5; i++)

    {
        scanf("%d", &arr[i]);
    }
    printf("your inputs are stored in array as: ");
    for (i = 0; i < 5; i++)
    {
        printf("%d\n", arr[i]);
    }
    return 0;
}