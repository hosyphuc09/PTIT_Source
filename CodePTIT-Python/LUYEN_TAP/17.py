MAX=10**18
hamming=[1]
i=j=k=0
while True:
    a=hamming[i]*2
    b=hamming[j]*3
    c=hamming[k]*5
    m=min(a,b,c)
    if m>MAX:
        break
    hamming.append(m)
    if m==a:
        i+=1
    if m==b:
        j+=1
    if m==c:
        k+=1
pos={x: idx+1 for idx,x in enumerate(hamming)}
t=int(input())
while t>0:
    t-=1
    n=int(input())
    if n in pos:
        print(pos[n])
    else:
        print("Not in sequence")