#include <stdio.h>

int main()
{

    int i;
    int arr[5];
    printf("enter five integers please: \n");
    for (i = 1; i <= 5; i++)
    {
        scanf("%d", &arr[i]);
    }

    for (i = 1; i <= 5; i++)
    {
        printf("I am displayed: %d\n", arr[i]);
    }
    return 0;
}