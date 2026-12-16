t=int(input())
while t>0:
    t-=1
    n=int(input())
    sum=0
    dem=0
    if n%2!=0:
        for i in range(1,n+1,2):
            dem+=1
            if dem%2!=0:
                sum+=1/i
            else:
                sum-=1/i
    else:
        for i in range(2,n+1,2):
            dem+=1
            if dem%2!=0:
                sum+=1/i
            else:
                sum-=1/i
    print("{:.5f}".format(sum))