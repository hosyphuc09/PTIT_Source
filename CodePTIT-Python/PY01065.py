def match(pattern,so):
    s=str(so)
    if len(pattern)!=len(s):
        return False
    for i in range(len(pattern)):
        if pattern[i]!='?' and pattern[i]!=s[i]:
            return False
    return True
t=int(input())
while t>0:
    t-=1
    s=input()
    ans=set()
    p1,o,p2,equal,p3=s.split()
    for i in range(10,100):
        if not match(p1,i):
            continue
        for j in range(10,100):
            if not match(p2,j):
                continue
            for k in ['+','-','*','/']:
                if not match(o,k):
                    continue
                if k=='+':
                    c=i+j
                elif k=='-':
                    c=i-j
                elif k=='*':
                    c=i*j
                else:
                    if i%j!=0:
                        continue
                    c=i//j
                if 10<=c<=99 and match(p3,c):
                    ans.add(f"{i} {k} {j} = {c}")
    if len(ans)>0:
        print(min(ans))
    else:
        print("WRONG PROBLEM!")