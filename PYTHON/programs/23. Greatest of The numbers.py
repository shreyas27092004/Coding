a=int(input("enter number1:"))
b=int(input("enter number2:"))
c=int(input("enter number3:"))
if(a>b)and(a>c):
      print(a,end=" is greater")
elif(b>a)and(b>c):
      print(b,end=" is greater")
elif(c>a)and(c>b):
      print(c,end=" is greater")
else:
      print("all are equal")
