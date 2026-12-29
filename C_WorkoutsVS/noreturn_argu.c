#include <stdio.h>

int getNumber()
{
    return 50;
}

int combine()
{
    return 'A' \ 'B';
}

int main()
{
    int x;
    x = getNumber();
    printf("%d\n", x);

    int y;
    y = combine();
    printf("%c\n", y);
    return 0;
}
