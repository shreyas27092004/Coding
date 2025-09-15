def gcd(n1,n2):
    if n1==0:
        return n2
    elif n2==0:
        return n1
    elif n1>n2:
        return gcd(n1%n2,n2)
    else:
        return gcd(n1,n2%n1)
n1=int(input())
n2=int(input())
print(gcd(n1,n2))
