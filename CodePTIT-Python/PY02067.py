n=int(input())
a=list(map(int,input().split()))
ans=float("inf")
for k in range(max(a)+1):
    s=0
    ok =False
    for x in a:
        b=x//(k+1)+1
        if x//b!=k:
            ok=True
            break
        s+=b
    if not ok :ans=min(ans,s)
print(ans)