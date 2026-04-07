num1 = int(input('Введите число: '))

if num1 > 10 and num1 % 2 == 0:
    print('Число больше 10 и четное')
elif num1 > 10 and num1 % 2 != 0:
    print('Число больше 10 и нечетное')
elif num1 < 10 and num1 % 2 == 0:
    print('Число меньше 10 и четное')
else:
    print('Число меньше 10 и нечетное')

# while num1 >= 0:
#     print(num1)
#     num1 -=1assasasa
# while num1 < 5:
#     print(num1)
#     num1 +=1

# while num1 > 0 :
#     num1 -=1
#     if num1 != 3:asdasdasdasd
#         print(num1)
#     else:asdasd
#         break 

str1 = 'HelloHell'

for i in range(len(str1)):
    print(str1[i])

list1 = [1,2,3,4,5,6,7,8,9]


for i in range(len(list1)):
    print(i,' : ',list1[i])
