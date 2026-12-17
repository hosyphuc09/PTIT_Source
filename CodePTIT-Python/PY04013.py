class LuongMua:
    def __init__(self,ma,ten,start,finish,luongMua):
        self.ma=f"T{ma:02d}"
        self.ten=ten
        self.start=start
        self.finish=finish
        self.luongMua=luongMua
        self.TongPhut=self.ThoiGianMua()
    def ThoiGianMua(self):
        a=self.start.split(":")
        b=self.finish.split(":")
        phutV=int(a[0])*60+int(a[1])
        phutR=int(b[0])*60+int(b[1])
        tgM=phutR-phutV
        self.TongPhut=tgM
        return tgM
    def ThemTG(self,phut):
        self.TongPhut+=phut
    def LuongMTB(self):
        tb=self.luongMua*60/self.TongPhut
        return tb
    def ThemLM(self,lm):
        self.luongMua+=lm
    def __str__(self):
        return f"{self.ma} {self.ten} {self.LuongMTB():.2f}"
    
t=int(input())
ds=[]
dem=0
while t>0:
    t-=1
    ten=input().strip()
    start=input().strip()
    finish=input().strip()
    luongMua=int(input())
    a=start.split(":")
    b=finish.split(":")
    phut=int(b[0])*60+int(b[1])-(int(a[0])*60+int(a[1]))
    lm=None
    for x in ds:
        if x.ten==ten:
            lm=x
            break
    if lm is None:
        dem+=1
        ds.append(LuongMua(dem,ten,start,finish,luongMua))
    else:
        lm.ThemTG(phut)
        lm.ThemLM(luongMua)
for x in ds:
    print(x)