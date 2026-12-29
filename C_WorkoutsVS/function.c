#include<stdio.h>
int addfunc(int, int);

int main(){
int a, b;
a = 20;
b = 50;
int result1 = addfunc(a, b);
printf("%d", result1);



}
int addfunc(int p, int q){
    int res = p + q;
    return res;
}