t=int(input())
while t>0:
    t-=1
    s=input()
    s1=s[::-1]
    s2=s1[:3]
    if s2=="866":
        print("YES")
    else:
        print("NO")