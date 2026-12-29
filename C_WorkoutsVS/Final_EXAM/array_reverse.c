#include <stdio.h>

int main()
{

    int i;
    int arr[5];
    printf("enter five integers please: \n");
    for (i = 0; i < 5; i++)
    {
        scanf("%d", &arr[i]);
    }

    printf("I am displayed: %d\n", arr[0]);

    for (i = 4; i > 0; i--)
    {
        printf(" i am displayed by loop: %d\n", arr[i]);
    }
    return 0;
}