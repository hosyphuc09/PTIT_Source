n,m=map(int,input().split())
a=[list(map(int,input().split())) for _ in range(n)]
max=-1
min=1000000000
for i in range(n):
    for j in range(m):
        if a[i][j]>max:
            max=a[i][j]
        if a[i][j]<min:
            min=a[i][j]
hieu=max-min
f=False
c=[]
for i in range(n):
    for j in range(m):
        if a[i][j]==hieu:
            f=True
            c.append((i, j))
if not f:
    print("NOT FOUND")
else:
    print(hieu)
    for i,j in c:
        print(f"Vi tri [{i}][{j}]")