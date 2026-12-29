#include <stdio.h>

int main()
{
    int i;
    int max;
    int arr[4] = {2, 5, 8, 6};
    max = arr[4];
    for (i = 1; i < 5; i++)
    {
        if (arr[i] > max)
        {
            max = arr[i];
        }
    }
    printf("%d", max);
    return 0;
}
