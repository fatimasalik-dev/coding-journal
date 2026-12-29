#include <stdio.h>
#include <string.h>

int main()
{
    char name[30];
    printf("enter your name: ");
    scanf("%s", &name);

    char lastname[30];
    printf("enter your lastname: ");
    scanf("%s", &lastname);

    printf("%d\n", strcmp(name, lastname));

    printf("%s", name);
    return 0;
}