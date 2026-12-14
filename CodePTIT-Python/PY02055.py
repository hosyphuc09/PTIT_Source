def ngto(n):
    if n<2: return False
    for i in range(2,int(n**0.5)+1):
        if n%i==0:
            return False
    return True

n,m=map(int,input().split())
a=[list(map(int,input().split())) for _ in range(n)]
min=-1
f=False
for i in range(n):
    for j in range(m):
        if ngto(a[i][j]):
            f=True
            if a[i][j]>min:
                min=a[i][j]
if not f:
    print("NOT FOUND")
else:
    print(min)
    for i in range(n):
        for j in range(m):
            if a[i][j]==min:
                print(f"Vi tri [{i}][{j}]")
