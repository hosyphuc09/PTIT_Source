class ChamCong:
    def __init__(self,ma,ten,gioV,gioR):
        self.ma=ma
        self.ten=ten
        self.gioV=gioV
        self.gioR=gioR
    def TinhGio(self):
        a=self.gioV.split(":")
        b=self.gioR.split(":")
        phutV=int(a[0])*60+int(a[1])
        phutR=int(b[0])*60+int(b[1])
        tg=phutR-phutV-60
        return tg
    def Cham(self):
        if self.TinhGio()>=480:
            return "DU"
        return "THIEU"
    def __str__(self):
        gio=self.TinhGio()//60
        phut=self.TinhGio()%60
        return f"{self.ma} {self.ten} {gio} gio {phut} phut {self.Cham()}"
t=int(input())
ds=[]
while t>0:
    t-=1
    ma=input().strip()
    ten=input().strip()
    gioV=input().strip()
    gioR=input().strip()
    cc=ChamCong(ma,ten,gioV,gioR)
    ds.append(cc)
ds.sort(key=lambda x: -x.TinhGio())
for x in ds:
    print(x)