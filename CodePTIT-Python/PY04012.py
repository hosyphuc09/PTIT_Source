class ChamDiem:
    def __init__(self,ma,ten,lop):
        self.ma=ma
        self.ten=ten
        self.lop=lop
    def DiemCC(self,diem):
        if diem>10:
            self.diemcc=0
        else:
            self.diemcc=10-diem
    def __str__(self):
        if self.diemcc==0:
            return f"{self.ma} {self.ten} {self.lop} {self.diemcc} KDDK"
        else:
            return f"{self.ma} {self.ten} {self.lop} {self.diemcc}"
t=int(input())
k=t
ds=[]
while t>0:
    t-=1
    ma =input().strip()
    ten=input().strip()
    lop=input().strip()
    ds.append(ChamDiem(ma,ten,lop))
while k>0:
    k-=1
    ma1,diem=input().split()
    vang=0
    muon=0
    for i in range(len(diem)):
        if diem[i]=='m':
            muon+=1
        elif diem[i]=='v':
            vang+=2
    sum=muon+vang
    for x in ds:
        if x.ma==ma1:
            x.DiemCC(sum)
for x in ds:
    print(x)