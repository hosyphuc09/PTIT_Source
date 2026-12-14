t=int(input())
while t>0:
    t-=1
    s=input()
    dict={}
    for i in range(len(s)):
        if s[i] in dict:
            dict[s[i]]+=1
        else:
            dict[s[i]]=1
    dict=sorted(dict.items(),key=lambda x:(-x[1],x[0]))
    print(dict[0][0])