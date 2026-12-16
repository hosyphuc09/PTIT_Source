class Diem:
    def __init__(self,ten,ngaySinh,diem1,diem2,diem3):
        self.ten=ten
        self.ngaySinh=ngaySinh
        self.diem1=diem1
        self.diem2=diem2
        self.diem3=diem3
    def DiemTB(self):
        m=min(self.diem1,self.diem2,self.diem3)
        tong2=(self.diem1+self.diem2+self.diem3)-m
        diemTB=(m*2+tong2)/4
        return diemTB
    def __str__(self):
        return f"{self.ten} {self.ngaySinh} {self.DiemTB():.1f}"
t=int(input())
ds=[]
while t>0:
    t-=1
    ten=input().strip()
    ngaySinh=input().strip()
    diem1=float(input().strip())
    diem2=float(input().strip())
    diem3=float(input().strip())
    diem=Diem(ten,ngaySinh,diem1,diem2,diem3)
    ds.append(diem)
ds.sort(key=lambda x: -x.DiemTB())
for x in ds:
    print(x)