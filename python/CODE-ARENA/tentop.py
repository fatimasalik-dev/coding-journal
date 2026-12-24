

# video- ten top most important concepts in python

def greet(name) -> None:
    print(f'Hello, {name}!')

# greet('Fatima')
# greet('FatiJan')

def add(a:float, b:float) -> None:
    return a + b

# print(add(1, 5))

class Car:
    def __init__(self, brand: str, horsepower: int) -> None:
        self.brand = brand
        self.horsepower = horsepower

    def drive(self) -> None:
        print(f'{self.brand} is driving!')

    def get_info(self) -> None:
        print(f'{self.brand} with {self.horsepower} horsepower')


volvo: Car = Car('Volvo', 200)
volvo.drive()
volvo.get_info()
bmw: Car = Car('BMW', 240)
bmw.drive()
