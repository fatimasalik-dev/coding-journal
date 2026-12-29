

#include <stdio.h>

int main()
{
    char operation;
    int n1, n2;
    int total;
    printf("enter the arithmatic opearator: ");
    scanf("%c", &operation);

    printf("enter two numbers: ");
    scanf("%d %d", (&n1, &n2));

    switch (operation)
    {
    case '+':
        printf("%d", (n1 + n2));
        break;
    case '-':
        printf("%d", (n1 - n2));
        break;
    case '*':
        printf("%d", (n1 * n2));
        break;
    case '/':
        printf("%d", (n1 / n2));
        break;
    default:
        printf("enter the operator only");

        // return 0;
    }
}
// it does not do the operation properly
