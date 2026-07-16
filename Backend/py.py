a = input("Enter the first number, that smaller than 10^10: ")

if a >= 10**10:
  print("variable has to be smaller than 10^10!!!")
else:
  a = a

b = input("Enter the second number, that smaller than 10^10: ")

if b >= 10**10:
  print("variable has to be smaller than 10^10!!!")
else:
  b = b

c = a + b
print(c)