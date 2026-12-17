class GV:
    def __init__(self,ma,ten,maX,diemT,diemC):
        self.ma=f"GV{ma:02d}"
        self.ten=ten
        self.maX=maX
        self.diemT=diemT
        self.diemC=diemC
    def Mon(self):
        s=self.maX[0]
        mon=""
        if s=='A':
            mon="TOAN"
        elif s=="B":
            mon="LY"
        else:
            mon="HOA"
        return mon
    def DiemUT(self):
        diem=0
        uu=self.maX[1]
        if uu=='1':
            diem=2.0
        elif uu=='2':
            diem=1.5
        elif uu=='3':
            diem=1.0
        else:
            diem=0
        return diem
    def TongDiem(self):
        tong=self.diemT*2+self.diemC+self.DiemUT()
        return tong
    def XetT(self):
        x=""
        if self.TongDiem()>=18:
            x="TRUNG TUYEN"
        else:
            x="LOAI"
        return x
    def __str__(self):
        return f"{self.ma} {self.ten} {self.Mon()} {self.TongDiem():.1f} {self.XetT()}"
t=int(input())
ds=[]
dem=0
while t>0:
    t-=1
    dem+=1
    ten=input().strip()
    maX=input().strip()
    diemT=float(input())
    diemC=float(input())
    ds.append(GV(dem,ten,maX,diemT,diemC))
ds.sort(key=lambda x:-x.TongDiem())
for x in ds:
    print(x)