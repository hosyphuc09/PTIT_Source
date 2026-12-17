def ngTo(n):
    if n<2:
        return False
    for i in range(2,int(n**0.5)+1):
        if n%i==0:
            return False
    return True
n=int(input())
tich=1
for i in range(1,n+1):
    tich*=i
print(tich)
if ngTo(n):
    print("YES")
else:
    print("NO")
res=[]
for i in range(1,int(n**0.5)+1):
    if n%i==0:
        res.append(i)
        if i!=n//i:
            res.append(n//i)
res.sort()
print(','.join(map(str,res)))