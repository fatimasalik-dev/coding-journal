
#include <stdio.h>

int main()
{
    int age;
    printf("enter your age please: ");
    scanf("%d", &age);

    if (age < 18)
    {
        printf("you are still young to work. ");
    }
    else if (age >= 18 && age <= 65)
    {
        printf("you are eligible to work.");
    }
    else
    {
        printf("its better for you not to worry about working; just enjoy life! ");
    }

    return 0;
}