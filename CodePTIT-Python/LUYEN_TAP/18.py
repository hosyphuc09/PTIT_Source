t=int(input())
while t>0:
    t-=1
    s1=list(map(str,input().split()))
    s2=list(map(str,input().split()))
    for i in range(len(s2)):
        a=s2[i].lower()
        for j in range(len(s1)):
            b=s1[j].lower()
            if a==b:
                print(s2[i],end=" ")
                break
    print()