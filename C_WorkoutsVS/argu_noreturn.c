

#include <stdio.h>
void displaySquare(int n)
{
    printf("%d\n", n * n);
}

void displaycube(int m)
{
    printf("%d\n", m * m * m);
}

int main()
{
    displaySquare(5);
    displaycube(4);

    return 0;
}
