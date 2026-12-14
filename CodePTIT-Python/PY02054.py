n,m=map(int,input().split())
a=[list(map(int,input().split())) for _ in range(n)]
b=[[0]*m for _ in range(m)]
if n>m:
    k=n-m
    dem=0
    for i in range(n):
        if (i+1)%2!=0 and dem<k:
            dem+=1
            continue 
        for j in range(m):
            b[i-dem][j]=a[i][j]
    for i in range(m):
        for j in range(m):
            print(b[i][j],end=' ')
        print()
else:
    k=m-n
    for i in range(n):
        dem=0
        for j in range(m):
            if (j+1)%2==0 and dem<k:
                dem+=1
                continue
            b[i][j-dem]=a[i][j]
    for i in range(n):
        for j in range(n):
            print(b[i][j],end=' ')
        print()