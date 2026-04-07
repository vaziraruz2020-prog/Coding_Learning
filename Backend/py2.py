pinfl = int(input('Введите свой ПИНФЛ: '))

# print(int(str(pinfl)[0]))
# print(type(int(str(pinfl)[0])))
# print(len(str(pinfl)))

y1 = 1800
y2 = 1900
y3 = 2000

g1 = 'Мужчина' 
g2 = 'Женщина'

if len(str(pinfl)) == 14:
    if int(str(pinfl)[0]) % 2 == 0:
        if int(str(pinfl)[0]) == 2:
            if str(pinfl)[1] + str(pinfl)[2] == '00':
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) == 3 and int(str(pinfl)[2]) >= 2:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) >= 4:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif  str(pinfl)[1] and str(pinfl)[2]:
                dd = str(pinfl)[1] + str(pinfl)[2]
                if int(str(pinfl)[3]) >= 2 :
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif int(str(pinfl)[3]) == 1 and int(str(pinfl)[4]) >= 3:
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] + str(pinfl)[4] == '00':
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] and str(pinfl)[4]:
                    mm = str(pinfl)[3] + str(pinfl)[4]
                    if str(pinfl)[5] and str(pinfl)[6]:
                        yy = str(pinfl)[5] + str(pinfl)[6]
                        y1 = y1 + int(yy)
                        y1 = str(y1)
                        print(f"Ваша дата рождения: {dd}.{mm}.{y1}; Вы {g2}")
        elif int(str(pinfl)[0]) == 4:
            if str(pinfl)[1] + str(pinfl)[2] == '00':
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) == 3 and int(str(pinfl)[2]) >= 2:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) >= 4:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif  str(pinfl)[1] and str(pinfl)[2]:
                dd = str(pinfl)[1] + str(pinfl)[2]
                if int(str(pinfl)[3]) >= 2 :
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif int(str(pinfl)[3]) == 1 and int(str(pinfl)[4]) >= 3:
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] + str(pinfl)[4] == '00':
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] and str(pinfl)[4]:
                    mm = str(pinfl)[3] + str(pinfl)[4]
                    if str(pinfl)[5] and str(pinfl)[6]:
                        yy = str(pinfl)[5] + str(pinfl)[6]
                        y2 = y2 + int(yy)
                        y2 = str(y2)
                        print(f"Ваша дата рождения: {dd}.{mm}.{y2}; Вы {g2}")
        elif int(str(pinfl)[0]) == 6:
            if str(pinfl)[1] + str(pinfl)[2] == '00':
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) == 3 and int(str(pinfl)[2]) >= 2:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) >= 4:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif  str(pinfl)[1] and str(pinfl)[2]:
                dd = str(pinfl)[1] + str(pinfl)[2]
                if int(str(pinfl)[3]) >= 2 :
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif int(str(pinfl)[3]) == 1 and int(str(pinfl)[4]) >= 3:
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] + str(pinfl)[4] == '00':
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] and str(pinfl)[4]:
                    mm = str(pinfl)[3] + str(pinfl)[4]
                    if str(pinfl)[5] and str(pinfl)[6]:
                        yy = str(pinfl)[5] + str(pinfl)[6]
                        y3 = y3 + int(yy)
                        y3 = str(y3)
                        print(f"Ваша дата рождения: {dd}.{mm}.{y3}; Вы {g2}")
    elif int(str(pinfl)[0]) % 2 == 1:
        if int(str(pinfl)[0]) == 1:
            if str(pinfl)[1] + str(pinfl)[2] == '00':
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) == 3 and int(str(pinfl)[2]) >= 2:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) >= 4:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif  str(pinfl)[1] and str(pinfl)[2]:
                dd = str(pinfl)[1] + str(pinfl)[2]
                if int(str(pinfl)[3]) >= 2 :
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif int(str(pinfl)[3]) == 1 and int(str(pinfl)[4]) >= 3:
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] + str(pinfl)[4] == '00':
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] and str(pinfl)[4]:
                    mm = str(pinfl)[3] + str(pinfl)[4]
                    if str(pinfl)[5] and str(pinfl)[6]:
                        yy = str(pinfl)[5] + str(pinfl)[6]
                        y1 = y1 + int(yy)
                        y1 = str(y1)
                        print(f"Ваша дата рождения: {dd}.{mm}.{y1}; Вы {g1}")
        elif int(str(pinfl)[0]) == 3:
            if str(pinfl)[1] + str(pinfl)[2] == '00':
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) == 3 and int(str(pinfl)[2]) >= 2:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) >= 4:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif str(pinfl)[1] and str(pinfl)[2]:
                dd = str(pinfl)[1] + str(pinfl)[2]
                if int(str(pinfl)[3]) >= 2 :
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif int(str(pinfl)[3]) == 1 and int(str(pinfl)[4]) >= 3:
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] + str(pinfl)[4] == '00':
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] and str(pinfl)[4]:
                    mm = str(pinfl)[3] + str(pinfl)[4]
                    if str(pinfl)[5] and str(pinfl)[6]:
                        yy = str(pinfl)[5] + str(pinfl)[6]
                        y2 = y2 + int(yy)
                        y2 = str(y2)
                        print(f"Ваша дата рождения: {dd}.{mm}.{y2}; Вы {g1}")
        elif int(str(pinfl)[0]) == 5:
            if str(pinfl)[1] + str(pinfl)[2] == '00':
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) == 3 and int(str(pinfl)[2]) >= 2:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif int(str(pinfl)[1]) >= 4:
                print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
            elif  str(pinfl)[1] and str(pinfl)[2]:
                dd = str(pinfl)[1] + str(pinfl)[2]
                if int(str(pinfl)[3]) >= 2 :
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif int(str(pinfl)[3]) == 1 and int(str(pinfl)[4]) >= 3:
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] + str(pinfl)[4] == '00':
                    print('ВЫ ВВЕЛИ НЕПРАВИЛЬНЫЙ ПИНФЛ')
                elif str(pinfl)[3] and str(pinfl)[4]:
                    mm = str(pinfl)[3] + str(pinfl)[4]
                    if str(pinfl)[5] and str(pinfl)[6]:
                        yy = str(pinfl)[5] + str(pinfl)[6]
                        y3 = y3 + int(yy)
                        y3 = str(y3)
                        print(f"Ваша дата рождения: {dd}.{mm}.{y3}; Вы {g1}")
    else:
        print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')
else:
    print('ВЫ ВВЕЛИ НЕВЕРНЫЙ ПИНФЛ')



