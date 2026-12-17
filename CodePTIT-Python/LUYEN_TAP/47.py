def match(pattern,so):
    so=str(so)
    if len(pattern)!=len(so):
        return False
    for i in range(len(so)):
        if pattern[i]!='?' and pattern[i]!=so[i]:
            return False
    return True
t=int(input())
while t>0:
    t-=1
    res=[]
    p1,o,p2,equal,p3=input().split()
    for x in range(10,100):
        if not match(p1,x):
            continue
        for y in range(10,100):
            if not match(p2,y):
                continue
            for k in ['+','-','*','/']:
                if not match(o,k):
                    continue
                if k=='+':
                    c=x+y
                elif k=='-':
                    c=x-y
                elif k=='*':
                    c=x*y
                else:
                    if x%y!=0:
                        continue
                    c=x//y
                if 10<=c<100 and match(p3,c):
                    res.append(f"{x} {k} {y} = {c}")
    if len(res)>0:
        print(min(res))
    else:
        print("WRONG PROBLEM!")