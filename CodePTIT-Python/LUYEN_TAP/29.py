t=int(input())
while t>0:
    t-=1
    s=input()
    d={}
    for c in s:
        d[c]=d.get(c,0)+1
    a=sorted(d)
    x=[c for c in a if d[c]==1]
    y=[c for c in a if d[c]>1]
    print(''.join(x) if x else "NONE")
    print(''.join(y) if y else "NONE")