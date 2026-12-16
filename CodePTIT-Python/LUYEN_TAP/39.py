import json
with open("flights.json","r") as f:
    data=json.load(f)
ds={}
for x in data["flights"]:
    nam=x["year"]
    khach=int(x["passengers"])
    if nam not in ds:
        ds[nam]=[]
    ds[nam].append(khach)
with open("input.txt","r") as f:
    t=int(f.readline())
    while t>0:
        t-=1
        nam,phep=f.readline().split()
        if nam not in ds:
            print("Invalid")
            continue
        a=ds[nam]
        if phep=="min":
            print(min(a))
        elif phep=="max":
            print(max(a))
        elif phep=="sum":
            print(sum(a))
        elif phep=="avg":
            print(f"{sum(a)/len(a):.5f}")