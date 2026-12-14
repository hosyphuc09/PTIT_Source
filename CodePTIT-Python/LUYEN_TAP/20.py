t=int(input())
while t>0:
    t-=1
    s=input()
    f=False
    for i in range(len(s)):
        if s[i].isdigit()==False:
            f=True
            break
        else:
            if int(s[i])<0 or int(s[i])>4:
                f=True
                break
    if f==True:
        print("NO")
    else:
        print("YES")