
#include <stdio.h>

void main()
{
    int i;
    for (int i = 1; i < 10; i++)
    {
        if (i == 2)
        {
            break;
        }
        // printf("%d\n", i);
    }

    int a = 2;
    int b = 3;
    printf("%d", (a > b) ? a : b);
}
