t=int(input())
while t>0:
    t-=1
    s=input()
    if len(s)%2==0 and len(s)>=4:
        if s[0]!=s[2]:
            f=False
            num=s[1]
            for i in range(3,len(s),2):
                if s[i]!=num:
                    f=True
                    break
                else:
                    num=s[i]
            if f:
                print("NO")
            else:
                print("YES")
        else:
            print("NO")
    else:
        print("NO")