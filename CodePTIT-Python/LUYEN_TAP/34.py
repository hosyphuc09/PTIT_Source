t=int(input())
while t>0:
    t-=1
    a=list(map(float,input().split()))
    b=list(map(float,input().split()))
    
    if len(a)!=len(b):
        print("INVALID")
        continue
    a=set(a)
    c=a.copy()
    b=set(b)
    giao=0
    for x in b:
        if x in a:
            giao+=1
        else:
            if x not in c:
                c.add(x)
    hop=len(c)
    print("{:.5f}".format(giao/hop))
