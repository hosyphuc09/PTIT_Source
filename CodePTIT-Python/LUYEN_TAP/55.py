import json
with open("flights.json","r") as f:
    data=json.load(f)
flights=data["flights"]
with open("input.txt","r") as f:
    t=int(f.readline())
    while t>0:
        t-=1
        nam1,nam2=f.readline().split()
        sum=0
        k=False
        for x in flights:
            if int(nam1)<=int(x["year"])<int(nam2):
                k=True
                sum+=int(x["passengers"])
        if k:
            print(sum)
        else:
            print("Invalid")