#include <stdio.h>

int main()
{

    char name[20];
    printf("enter your name please: ");

    gets(name);
    puts(name);

    printf("enter another string using scanf: ");
    char scanfstring[18];
    scanf("%s", &scanfstring);
    printf("%s", scanfstring);
    return 0;
}