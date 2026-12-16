
import json
from decimal import Decimal, ROUND_HALF_UP

with open("tips.json", "r") as f:
    data = json.load(f)

tips = data["tips"]

with open("input.txt", "r") as f:
    t = int(f.readline())

    while t > 0:
        t -= 1
        thu, nguoi = f.readline().split()

        total = Decimal("0")
        count = 0

        for x in tips:
            if x["day"] == thu and x["size"] == nguoi:
                total += Decimal(x["total_bill"])
                count += 1

        if count == 0:
            print("Invalid")
        else:
            avg = total / count
            avg = avg.quantize(
                Decimal("0.0001"),
                rounding=ROUND_HALF_UP
            )
            print(avg)
