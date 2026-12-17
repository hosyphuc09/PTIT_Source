import json
with open("flights.json","r") as f:
    data=json.load(f)
flights=data["flights"]
with open("input.txt") as f:
    t=int(f.readline())
    while t>0:
        t-=1
        nam,thang=f.readline().split()
        sum=0
        k=False
        for x in flights:
            if x["year"]==nam and x["month"]==thang:
                k=True
                sum+=int(x["passengers"])
        if k:
            print(sum)
        else:
            print("Invalid")