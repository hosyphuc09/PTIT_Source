t=int(input())
while t>0:
    t-=1
    s,k=input().split()
    k=int(k)%26
    res=""
    for c in s:
        if 'a'<=c<='z':
            m=chr((ord(c)-ord('a')+k)%26+ord('a'))
        else:
            m=chr((ord(c)-ord('A')+k)%26+ord('A'))
        res+=m
    print(res)