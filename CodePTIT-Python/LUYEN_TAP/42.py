t=int(input())
a=list(map(int,input().split()))
m=int(input())
f=False
res=[]
for i in range(len(a)):
    if int(a[i])==m:
        res.append(str(i))
if len(res)>0:
    print(', '.join(res))
else:
    print("-1")