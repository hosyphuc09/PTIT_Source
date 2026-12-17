t=int(input())
while t>0:
    t-=1
    a=list(map(str,input().split()))
    b=list(map(str,input().split()))
    for i in range(len(a)):
        a[i]=a[i].lower()
    for x in b:
        y=x.lower()
        if y in a:
            print(x,end=" ")
    print()