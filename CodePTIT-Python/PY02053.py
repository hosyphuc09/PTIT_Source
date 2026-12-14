n=int(input())
a=[list(map(int,input().split())) for _ in range(n)]
k=int(input())
sumT=0
sumD=0
for i in range(n):
    f=False
    for j in range(n):
        if j==n-i-1:
            f=True
            continue
        if f:
            sumT+=a[i][j]
        else:
            sumD+=a[i][j]
hieu=abs(sumT-sumD)
if hieu<=k:
    print("YES")
else:
    print("NO")
print(hieu)