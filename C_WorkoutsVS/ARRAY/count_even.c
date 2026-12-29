#include <stdio.h>

int main()
{
    int i;
    int count = 0;
    int arr[4] = {2, -3, 80, 6};
    for (i = 1; i < 5; i++)
    {
        if (arr[i] % 2 == 0)
        {
            count++;
        }
    }
    printf("%d", count);
    return 0;
}
