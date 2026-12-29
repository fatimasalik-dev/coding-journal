
#include<stdio.h>

int sum(int a, int b){
    return a + b;
}

int main(){
    int x;
    x = sum(5, 7);
    printf("%d", x);
    return 0;
}