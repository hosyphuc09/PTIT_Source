from datetime import datetime
class Lich:
    def __init__(self,ma,maN,ngay,gio,nhom):
        self.ma=f"T{ma:03d}"
        self.maN=maN
        self.ngay=ngay
        self.gio=gio
        self.nhom=nhom
        self.Mon=""
    def ThemMon(self,mon):
        self.Mon=mon
    def __str__(self):
        return f"{self.ma} {self.maN} {self.Mon} {self.ngay} {self.gio} {self.nhom}"
n,m=map(int,input().split())
ds1=[]
ds2=[]
for i in range(n):
    ma=input().strip()
    mon=input().strip()
    ds1.append((ma,mon))
dem=0
while m>0:
    m-=1
    dem+=1
    maN,ngay,gio,nhom=input().split()
    ds2.append(Lich(dem,maN,ngay,gio,nhom))
for x in ds1:
    for y in ds2:
        if y.maN==x[0]:
            y.ThemMon(x[1])
ds2.sort(key=lambda x: (datetime.strptime(x.ngay,"%d/%m/%Y"),x.gio,x.maN))
for x in ds2:
    print(x)