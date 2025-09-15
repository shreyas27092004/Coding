num = int(input("Enter a number: "))
fact = 1
for i in range(2, num + 1):
    fact *= i
print(f"The factorial of {num} is: {fact}")
def factorial(n):
    if n <= 1:
        return 1
    else:
        return n * factorial(n - 1)

num = int(input("Enter a number: "))
print(f"The factorial of {num} is: {factorial(num)}")
