class TG:
    def __init__(self,ma,ten,gioV,gioR):
        self.ma=ma
        self.ten=ten
        self.gioV=gioV
        self.gioR=gioR
    def Tgchoi(self):
        a=self.gioV.split(":")
        b=self.gioR.split(":")
        phutV=int(a[0])*60+int(a[1])
        phutR=int(b[0])*60+int(b[1])
        phutC=phutR-phutV
        return phutC
    def __str__(self):
        gio=self.Tgchoi()//60
        phut=self.Tgchoi()%60
        return f"{self.ma} {self.ten} {gio} gio {phut} phut"
t=int(input())
ds=[]
while t>0:
    t-=1
    ma=input().strip()
    ten=input().strip()
    gioV=input().strip()
    gioR=input().strip()
    ds.append(TG(ma,ten,gioV,gioR))
ds.sort(key=lambda x: -x.Tgchoi())
for x in ds:
    print(x)