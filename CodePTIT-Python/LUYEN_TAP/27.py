t=int(input())
while t>0:
    t-=1
    s=input()
    f=False
    dem=0
    min=-1
    for i in range(len(s)):
        if s[i]=='0':
            f=True
            dem+=1
        else:
            if min<dem:
                min=dem
            dem=0
    if min<dem:
        min=dem
    if f==False:
        print("0")
    else:
        print(min)