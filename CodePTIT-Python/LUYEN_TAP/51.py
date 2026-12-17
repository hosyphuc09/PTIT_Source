n=int(input())
so3=0
so5=0
while(n>0):
    temp=n%10
    if temp==3:
        so3+=1
    elif temp==5:
        so5+=1
    n//=10
sum=so3+so5
if sum==3 or sum==5:
    print("YES")
else:
    print("NO")