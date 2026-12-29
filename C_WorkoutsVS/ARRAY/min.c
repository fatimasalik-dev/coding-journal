#include <stdio.h>

int main()
{
    int i;
    int min;
    int arr[4] = {2, -3, 8, 6};
    min = arr[4];
    for (i = 1; i < 5; i++)
    {
        if (arr[i] < min)
        {
            min = arr[i];
        }
    }
    printf("%d", min);
    return 0;
}
