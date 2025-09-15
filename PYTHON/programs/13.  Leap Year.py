y=int(input("Enter the year:"))
if y%4==0:
    if y%100==0:
        if y%400==0:
            print(y," is a leap year")
        else:
            print(y," is not a leap year")
    else:
        print(y,"is a leap year")
else:
    print(y,"is not a leap year")
'''
print("Enter the year")
year=int(input())
if year%4==0 and year%100!=0 or year%400==0:
    print(year," is a Leap year")
else:
    print(year,"is not a Leap year")
'''
