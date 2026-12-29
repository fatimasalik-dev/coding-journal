#include<stdio.h>
void test(int x){
    x = x + 5;
}

int main(){
    int a = 10;
    test(a);
    printf("%d", a);
}