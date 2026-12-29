#include <stdio.h>

int main()
{

    int i;
    int arr[5];
    int min = arr[0];

    printf("enter five integers please: \n");
    for (i = 0; i < 5; i++)
    {

        scanf("%d", &arr[i]);
        if (arr[i] < min)
        {
            min = arr[i];
        }
    }

    for (i = 0; i < 5; i++)
    {
        printf("min: %d\n", min);
    }
    return 0;
}