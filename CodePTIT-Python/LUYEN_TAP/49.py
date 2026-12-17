t=int(input())
while t>0:
    t-=1
    n,m=map(int,input().split())
    a=list(map(int,input().split()))
    b=list(map(int,input().split()))
    A=set(a)
    B=set(b)
    C=set(a+b)
    count=0
    total=0
    res=[]
    for x in A:
        for y in B:
            if x==y:
                count+=1
                break
    tb=count/len(C)
    print(f"{tb:.5f}")
    