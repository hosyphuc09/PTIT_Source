def ngto(n):
    if n<2:
        return False
    for i in range(2,int(n**0.5)+1):
        if n%i==0:
            return False
    return True
n=int(input())
a=list(map(int,input().split()))
b=list(dict.fromkeys(a))
i=0
f=False
while i<len(b):
    c=b[:i+1]
    d=b[i+1:]
    if ngto(sum(c)) and ngto(sum(d)):
        f=True
        print(i)
        break
    else:
        i+=1
if not f:
    print("NOT FOUND")