#include <stdio.h>
#include <string.h>
#include <math.h>
#include <stdlib.h>

int main() {
long long n;
scanf("%lld",&n);
long long temp=n;
int len=0;
while(temp!=0)
{
    len++;
    temp/=10;
}
long long sq=n*n;
int r=0;
int a=1;
while(len!=0)
{
    int digit=sq%10;
     r=digit*a+r;
     a=a*10;
     sq/=10;
     len--;
}
if(r==n) printf("YES");
else printf("NO");
}
