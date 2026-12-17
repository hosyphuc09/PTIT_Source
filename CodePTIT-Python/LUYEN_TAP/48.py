t=int(input())
while t>0:
    t-=1
    s=input()
    f=False
    for i in range(len(s)):
        if s[i]!='0' and s[i]!='1' and s[i]!='2' and s[i]!='3' and s[i]!='4':
            f=True
            break
    if f:
        print("NO")
    else:
        print("YES")