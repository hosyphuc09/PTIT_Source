def Ktra(s):
    a,b,c,d=0,0,0,0
    if not 6<=len(s)<=12:
        return False
    for i in range(len(s)):
        if 'a'<=s[i]<='z':
            a+=1
        elif 'A'<=s[i]<='Z':
            b+=1
        elif '0'<=s[i]<='9':
            c+=1
        elif s[i] in ['$','#','@','!']:
            d+=1

    return a>0 and b>0 and c>0 and d>0
a=input().split(",")
f=False
res=[]
for x in a:
    x=x.strip()
    if Ktra(x):
        f=True
        res.append(x)
if len(res)>0:
    print(','.join(res))
else:
    print("INVALID PASSWORD")    