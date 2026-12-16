class XepHang:
    def __init__(self,quocGia,diem,hieu,banThang):
        self.quocGia=quocGia
        self.diem=diem
        self.hieu=hieu
        self.banThang=banThang
    
    def __str__(self):
        return f"{self.quocGia} {self.diem} {self.hieu} {self.banThang}"
t=int(input())
ds=[]
while t>0:
    t-=1
    quocGia=input().strip()
    diem,hieu,banThang=map(int,input().split())
    xh=XepHang(quocGia,diem,hieu,banThang)
    ds.append(xh)
ds.sort(key=lambda x: (-x.diem,-x.hieu,-x.banThang))
for x in ds:
    print(x)