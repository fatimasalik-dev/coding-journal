#include <stdio.h>
int a;
int b;
void add()
{

    printf("%d \n", a + b);
}

void sub()
{

    printf("%d\n", a - b);
}
void mul()
{
    printf("%d\n", a * b);
}

void div()
{

    printf("%d\n", a / b);
}
int main()
{
    printf("enter two numbers: ");
    scanf("%d", &a);
    printf("enter two numbers: ");
    scanf("%d", &b);
    add();
    sub();
    mul();
    div();

    return 0;
}