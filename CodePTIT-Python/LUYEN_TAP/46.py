import math
t=int(input())
while t>0:
    t-=1
    a=list(map(int,input().split()))
    b=list(map(int,input().split()))
    if len(a)!=len(b):
        print("INVALID")
        continue
    s=0
    sum=0
    for i in range(len(a)):
        s+=(b[i]-a[i])**2
        sum+=b[i]*a[i]
    s=math.sqrt(s)
    print(f"{s:.2f} {sum}")