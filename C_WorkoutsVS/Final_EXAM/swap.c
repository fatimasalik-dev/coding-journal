#include <stdio.h>
void swap(int, int);
int main()
{

    int a = 20;
    int b = 30;
    swap(a, b);

    // return 0;
}
void swap(int x, int y) // remember that we use new variables now
{
    int temp;
    temp = x;
    x = y;
    y = temp;
    printf("after swap, a = %d  b =%d", x, y);
}