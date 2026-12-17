n=int(input())
seen=set()
while n!=1 and n not in seen:
    seen.add(n)
    sum=0
    while n>0:
        temp=n%10
        sum+=temp**2
        n//=10
    n=sum
if n==1:
    print("YES")
else:
    print("NO")