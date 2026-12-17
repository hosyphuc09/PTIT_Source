t=int(input())
while t>0:
    t-=1
    s=input()
    sum=0
    f=False
    for i in range(len(s)):
        if not s[i].isdigit() or int(s[i])<0 or int(s[i])>4:
            f=True
            break
        sum+=int(s[i])
    if f:
        print("NO")
    else:
        if sum==5:
            print("YES")
        else:
            print("NO")