

# function formatting
# no space before comma
# have space after comma or any punctuation
# parameters name-- descriptive-cosice
# function_name -- to_do_sth, ex: get_total, calculate_sum, play_safe, do_arithmatic..


""" use docstrings to describe the task the function performs"""
"""docstring should be with same indent as function def"""
"""no space in docstring edges"""


""" we can do like this instead, use docstrings to describe the task the function performs
docstring should be with same indent as function def
no space in docstring edges"""



def get_deposit(initial, withdrawn):

    deposit = initial - withdrawn
    return deposit
result = get_deposit(47, 5)
print(result)
result2 = get_deposit(42, 3.5)
print(result2)
result3 = get_deposit((42-3.5), 8.5)
print(result3)
result4 = get_deposit(((42-3.5)-8.5), 3.5)
print(result4)
