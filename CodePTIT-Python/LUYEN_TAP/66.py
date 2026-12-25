t=int(input())
res=[]
while t>0:
    t-=1
    s=input()
    so=""
    f=False
    for i in range(len(s)):
        if s[i].isdigit():
            so+=s[i]
        else:
            if so!="":
                res.append(int(so))
                so=""
    if so!="":
        res.append(int(so))
res.sort()
for x in res:
    print(x)