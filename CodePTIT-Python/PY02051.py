n=int(input())
a=[list(map(int,input().split())) for _ in range(n)]
A=[0]*(n)
if n==2:
    A[0]=1
    A[1]=a[0][1]-1
else:
    A[0]=(a[0][1]+a[0][2]-a[1][2])//2
    for i in range(1,n):
        A[i]=a[0][i]-A[0]
print(*A)