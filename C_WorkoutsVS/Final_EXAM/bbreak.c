#include <stdio.h>
void main()
{
    int i;
    for (i = 1; i < 5; i++)
    { //  printf("%d \n", i); if print here- 1 and 2 is output
        if (i == 2)
        {
            break;
        }
        printf("%d \n", i); // it only prints 1 because
        // the print statement is at the end-after break
    }
}