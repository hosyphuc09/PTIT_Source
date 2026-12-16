t=int(input())
while t>0:
    t-=1
    s=input()
    tichL=1
    sumC=0
    f=False
    for i in range(len(s)):
        if (i+1)%2==0:
            sumC+=int(s[i])
        else:
            if int(s[i])!=0:
                f=True
                tichL*=int(s[i])
    if sumC==0:
        print("INVALID")
    else:
        print("{:.6f}".format(tichL/sumC))