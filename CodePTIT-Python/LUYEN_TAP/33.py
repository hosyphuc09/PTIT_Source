t=int(input())
while t>0:
    t-=1
    a=list(map(float,input().split()))
    b=list(map(float,input().split()))
    p=int(input())
    if len(a)!=len(b):
        print("INVALID")
        continue
    s=0
    for i in range(len(a)):
        s+=(abs(a[i]-b[i])**p)
    sum=s**(1/p)
    print("{:.5f}".format(sum))