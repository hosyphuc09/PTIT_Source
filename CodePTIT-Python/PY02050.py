t=int(input())
while t>0:
    t-=1
    n=int(input())
    a=list(map(int,input().split()))
    b=[]
    for i in range(n):
        dem=1
        for j in range(i-1,-1,-1):
            if a[i]>=a[j]: dem+=1
            else: break
        b.append(dem)
    for x in b:
        print(x,end=" ")