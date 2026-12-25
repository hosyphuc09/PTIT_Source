n=input()
while len(n)!=1:
    m=len(n)//2
    s1=n[:m]
    s2=n[m:]
    sum=int(s1)+int(s2)
    print(sum)
    n=str(sum)