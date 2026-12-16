import math
t=int(input())
while t>0:
    t-=1
    a=list(map(float,input().split()))
    b=list(map(float,input().split()))
    if len(a)!=len(b):
        print("INVALID")
        continue
    s=0
    for i in range(len(a)):
        s+=abs(a[i]-b[i])
    print("{:.5f}".format(s))