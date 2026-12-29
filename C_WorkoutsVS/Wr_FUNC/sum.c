#include <stdio.h>
int sum(int a, int b); // function declaration/ optional before main- mandatory after main
int a, b;

int sum(int a, int b) // fucntion defination
{
    return a + b;
}

int main()
{

    int result;
    result = sum(3, 7);
    printf("%d", result);

    return 0;
}