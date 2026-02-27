
def is_perfect_square (userinput ):
    rows_list = []
    column_list = []


    # print(rows_list)
    # print(column_list)
    for item in range(0 ,len(userinput)):
        column = 0
        row = 0
        for index in range (0 ,len(userinput)):
            column += userinput[index] [item]
            row +=  userinput[item] [index]
        column_list.append(column)
        rows_list.append(row)

    print(rows_list)
    print(column_list)

    for count in range (0 ,len(rows_list)):
        if rows_list[count] == column_list[count]:
            return True
    return False

numbers = [
           [5 ,4 ,1],
           [2 ,6 ,2],
           [3 ,0 ,7]
]

print(is_perfect_square(numbers))
