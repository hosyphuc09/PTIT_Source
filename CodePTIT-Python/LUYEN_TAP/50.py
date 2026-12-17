t=int(input())
while t>0:
    t-=1
    s=input()
    if len(s)%2==0:
        print("NO")
        continue
    f=False
    for x in s:
        if x.isdigit():
            print("NO")
            f=True
            break
    if f:
        continue
    s=s.lower()
    if s==s[::-1]:
        print("YES")
    else:
        print("NO")