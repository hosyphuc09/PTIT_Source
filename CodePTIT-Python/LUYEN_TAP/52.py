t=int(input())
while t>0:
    t-=1
    s=input()
    if len(s)!=8:
        print("NO")
        continue
    i=0
    while i<len(s)-1 and s[i]>s[i+1]:
        i+=1
    f=False
    for j in range(i,len(s)-1):
        if s[j]>=s[j+1]:
            f=True
            break
    if f:
        print("NO")
    else:
        print("YES")