#include <stdio.h>

void add()
{
    int a = 4;
    int b = 6;
    printf("%d \n", a + b);
}

void sub()
{
    int a = 4;
    int b = 6;
    printf("%d\n", a - b);
}
void mul()
{
    int a = 4;
    int b = 6;
    printf("%d\n", a * b);
}

void div()
{
    int a = 4;
    int b = 6;
    printf("%d\n", a / b);
}
int main()
{
    add();
    sub();
    mul();
    div();

    return 0;
}