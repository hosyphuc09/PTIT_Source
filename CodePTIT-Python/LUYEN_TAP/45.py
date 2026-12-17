n=int(input())
a=[list(map(int,input().split())) for _ in range(n)]
f=False
k=False
for i in range(n):
    for j in range(n):
        if i==j and i<n-1:
            if a[i][j]!=a[i+1][j+1]:
                f=True
                break
        else:
            if a[i][j]!=a[j][i]:
                k=True
                break
    if  f or  k:
        break
if  f or  k:
    print("NO")
else:
    print("YES")