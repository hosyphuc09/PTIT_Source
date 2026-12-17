t=int(input())
while t>0:
    t-=1
    s=input()
    s1=s[:2]
    ss=s[::-1]
    s2=ss[:2]
    if s1==s2:
        print("YES")
    else:
        print("NO")