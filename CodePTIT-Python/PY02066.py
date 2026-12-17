import sys
a=list(map(int,sys.stdin.read().split()))
n=a[0]
b=a[1:]
res=[]
for i in range(1,b[-1]+1):
    if i not in b:
        res.append(i)
if len(res)==0:
    print("Excellent!")
else:
    for x in res:
        print(x)    