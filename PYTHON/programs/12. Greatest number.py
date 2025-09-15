print("Enter num1:")
num1=int(input())
print("Enter num2:")
num2=int(input())
print("Enter num3:")
num3=int(input())
if num1>num2:
    if num1>num3:
        print(num1," is the greatest")
    else:
        (num3," is the greatest")
elif num2>num1 and num2>num3:
    print(num2," is the greatest")
elif num1==num2 and num2==num3:
    print("The numbers are equal")
else:
    print(num3," is the greatest")
        
