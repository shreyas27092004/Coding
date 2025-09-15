num1=int(input())
num2=int(input())
small=num2 if num2<num1 else num1
for i in range(small,0,-1):
    if num1%i==0 and num2%i==0:
        print(i,'is a GCD')
        break
