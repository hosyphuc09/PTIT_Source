t=int(input())
while t>0:
    t-=1
    s=input()
    dict={}
    for i in range(len(s)):
        if s[i] in dict:
            dict[s[i]]+=1
        else:
            dict[s[i]]=1
    f=False
    a=sorted(dict.items(),key=lambda x: x[0])
    for x in a:
        if x[1]==1:
            f=True
            print(x[0],end='')
    if not f:
        print("NONE")
    else:
        print()
        k=False
    for x in a:
        if x[1]>1:
            k=True
            print(x[0],end='')
    if not k:
        print("NONE")
    else:
        print()