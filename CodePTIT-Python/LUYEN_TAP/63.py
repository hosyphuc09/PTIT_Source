t=int(input())
while t>0:
    t-=1
    n=int(input())
    a=list(map(int,input().split()))
    d={}
    for x in a:
        d[x]=d.get(x,0)+1
    a=sorted(d.items(),key=lambda x: (-x[0],x[1]))
    if a[0][1]>(n//2):
        print(a[0][0])
    else:
        print("NO")