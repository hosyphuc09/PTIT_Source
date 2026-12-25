n=int(input())
a=list(map(int,input().split()))
a.sort(key=lambda x: x,reverse=True)
print(a)