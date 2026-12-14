t=int(input())
while t>0:
    t-=1
    s=input()
    dict={}
    f=False
    for i in range(len(s)):
        if s[i] in dict:
            dict[s[i]]+=1
        else:
            dict[s[i]]=1
    for i in dict:
        if dict[i]==1:
            f=True
            print(i,end="")
    if f==False:
        print("NONE")
    else:
        print()
    for i in dict:
        if dict[i]>1:
            print(i,end="")
    print()