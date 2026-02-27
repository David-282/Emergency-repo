# import re
#
number= int (4500000)
def adding_coma (number):
    print(f"{number:,}")

adding_coma(number)

input_2 = 67
def adding_zeros (number):
    print(f"{number:.2f}")

adding_zeros(input_2)

input_3 = int (5600)
def adding_plus (number):
    print(f"+{number}")

adding_plus(input_3)

input_4 = int (-430000)
def adding_comma_to_negative_number(number):
    print(f"{number:,}")

adding_comma_to_negative_number(input_4)

input_5 =45.6789
def rounding_up (number):
    print(f"{number:.2f}")

rounding_up(input_5)

input_6 = 9999.999
def round_up (numbers):
    print(f"{numbers:.2f}")

round_up(input_6)


input_7 = 100000
def adding_k_to_thousand (number):
    data = number //1000
    if data >1 and data <999:
        print(f"{data}k")


adding_k_to_thousand(input_7)

input_8 = 2500000
def adding_m_to_millon (number):
    print(f"{number/1000000:,}M")

adding_m_to_millon(input_8)
# print(word.title())
import re as file

word ="abc123xyz"
pattern = r'\d+'
print(file.sub(pattern,"-",word))
print(file.split(r'\d+',word))
print(file.search(r"\d+","abc123xyz777").group())
print(file.findall(r"\d+","abc123xyz777"))
patternn = r'.a-z'
print(file.sub(patternn,"-",word))


# search() finds the first match, findall() finds all the match, group () accesses matched text
# meta character: . ^ $ * + ?
# quantifiers: talk  about how quantity, how often
