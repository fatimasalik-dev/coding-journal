// #include <stdio.h>
// int main()
// {
//     int i = 1, j = 1; // initializing a local variable
//     for (i = 1; i <= 3; i++)
//     {
//         for (j = 1; j <= 3; j++)
//         {
//             if (i == 2 && j == 2)
//             {
//                 continue;
//                 // will continue loop of j only     when it was supposed to print 2 2, it did not, and moved to the next one
//             }
//             printf("%d %d\n", i, j);
//         }
//     } // end of for loop
//     return 0;
// }

#include <stdio.h>
int main()
{
    int i = 1; // initializing a local variable
    for (i = 1; i <= 6; i++)
    {
        if (i == 2)
        {
            continue;
            // will continue loop after 2.    when it was supposed to print  2, it did not,
            // and moved to the next one
        }
        printf("%d\n", i);
    }
    // end of for loop
    return 0;
}