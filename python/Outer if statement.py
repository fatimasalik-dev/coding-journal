# Outer if statement
if condition_A:
    # Code block for condition_A (runs if condition_A is True)
    print("Condition A is True")

    # Nested if statement (runs only if condition_A is True)
    if condition_B:
        # Code block for condition_B (runs if both A and B are True)
        print("Condition B is True as well")
    else:
        # Code block for the nested else (runs if A is True, but B is False)
        print("Condition B is False")

# Outer else statement (optional)
else:
    # Code block for the outer else (runs if condition_A is False)
    print("Condition A is False")