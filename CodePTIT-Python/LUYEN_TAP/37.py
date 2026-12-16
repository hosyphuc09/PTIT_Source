import math
class Point:
    def __init__(self,x,y):
        self.x=x
        self.y=y
    def Canh(self,p1):
        canh=math.sqrt((self.x-p1.x)**2+(self.y-p1.y)**2)
        return canh
t=int(input())
while t>0:
    t-=1
    x1,y1,x2,y2,x3,y3=map(float,input().split())
    p1=Point(x1,y1)
    p2=Point(x2,y2)
    p3=Point(x3,y3)
    ab=p1.Canh(p2)
    ac=p1.Canh(p3)
    bc=p2.Canh(p3)
    if (ab>=ac+bc) or (ac>=bc+ab) or (bc>=ac+ab):
        print("INVALID")
    else:
        chuVi=ab+bc+ac
        print(f"{chuVi:.6f}")