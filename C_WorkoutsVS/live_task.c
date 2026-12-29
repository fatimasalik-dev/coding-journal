#include <stdio.h>

int main()
{
    int n;
    int j;
    printf("enter any number: ");
    scanf("%d", &n);

    int x[20];
    int i = 0;
    while (n > 0)
    {

        x[i] = n % 10;
        n = n / 10;
        i++;

        for (j = 0; j < i; j++)
        {
            printf("%d", n[j]);
        }
    }

    return 0;
}