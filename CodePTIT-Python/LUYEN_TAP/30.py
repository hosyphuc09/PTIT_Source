t=int(input())
while t>0:
    t-=1
    s=input()
    dict={}
    for c in s:
        dict[c]=dict.get(c,0)+1
    maxx=max(dict.values())
    for x in dict:
        if dict[x]==maxx:
            print(x)
            break