def sum_of_digits_recursive(number):
    if number < 10:
        return number
    else:
        return number % 10 + sum_of_digits_recursive(number // 10)

# Example usage:
user_input = int(input("Enter a number: "))
result = sum_of_digits_recursive(user_input)
print("Sum of digits:", result)
