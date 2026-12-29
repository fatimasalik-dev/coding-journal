
#include <stdio.h>

int main()
{
    int number = 30;
    switch (number)
    {
    case 10:
        printf("case 10\n");
        // break;
    case 20:
        printf("case 20\n");
        // break;
    case 30:
        printf("case 30\n");
        break;
    default:
        printf("case is not 10, 20 or 30");
    }

    return 0;
}
