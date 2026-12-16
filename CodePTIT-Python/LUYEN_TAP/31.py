import math
t=int(input())
while t>0:
    t-=1
    a=list(map(float,input().split()))
    b=list(map(float,input().split()))
    if len(a)!=len(b):
        print("INVALID")
        continue
    sum=0
    for i in range(len(a)):
        sum+=(b[i]-a[i])**2
    d=math.sqrt(sum)
    print("{:.5f}".format(d))