#include <stdio.h>

int main()
{

    int i;
    int arr[5];
    int max;

    printf("enter five integers please: \n");
    for (i = 0; i < 5; i++)
    {

        scanf("%d", &arr[i]);
        if (arr[i] > max)
        {
            max = arr[i];
        }
    }

    for (i = 0; i < 5; i++)
    {
        printf("max: %d\n", max);
    }
    return 0;
}