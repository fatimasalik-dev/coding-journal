#include <stdio.h>

int main()
{

    int average, add = 0;

    int i;
    int marks[10];
    for (i = 0; i < 10; i++)
    {
        printf("\nEnter marks ");
        scanf("%d", &marks[i]);
    }

    for (i = 0; i < 10; i++)
    {

        add = add + marks[i];
        average = add / 10;
        printf(" marks: %d\n", marks[i]);
    }
    printf("\n verage marks = %d\n", average);

    return 0;
}