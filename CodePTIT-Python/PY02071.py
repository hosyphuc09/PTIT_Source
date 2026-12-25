def backtrack(n,max_n,a,res):
    if n==0:
        res.append("("+' '.join(map(str,a))+")")
        return
    for i in range(min(n,max_n),0,-1):
        a.append(i)
        backtrack(n-i,i,a,res)
        a.pop()

t=int(input())
while t>0:
    t-=1
    n=int(input())
    res=[]
    backtrack(n,n,[],res)
    print(len(res))
    print(" ".join(res))