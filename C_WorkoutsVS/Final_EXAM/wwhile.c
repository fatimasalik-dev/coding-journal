#include <stdio.h>

int main()
{
    int sum = 1;
    int i = 101;
    while (i < 100)
    {
        i = i + 1;
        sum = sum + i;
    }
    printf("%d", sum);
    return 0;
}
// not summing well