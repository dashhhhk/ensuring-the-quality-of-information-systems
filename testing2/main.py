import math
from cmath import exp
from math import sin, log, fabs

class testivse:
    def task1(self, x: float, y: float, z: float):
        try:

            a = 2 * sin(x) + (fabs(y) ** (1 / 2)) / (1 + log(x))
            b = log(1 + x) + (fabs(y) ** (1 / 2)) * fabs(z) + y + z

            return a, b
        except (ValueError, ZeroDivisionError, OverflowError) as e:
            raise ValueError() from e

    def task2(self, x):
        a = -3
        if x >= 0 and x + a >= 0:
            f = (x ** (1 / 2)) / ((x + a) ** (1 / 2)) + (1 / 2) * x
        else:
            return float('nan')
        return f

    def task3(self, H: float):
        if H > 0:
            g = 9.8
            t = math.sqrt(2 * H / g)
        else:
            raise ValueError()
        return t



    def task4_is_happy(self, number):
        try:
            ticket_str = str(number).zfill(6)
            first_half = [int(char) for char in ticket_str[:3]]
            second_half = [int(char) for char in ticket_str[3:]]

            if sum(first_half) == sum(second_half):
                return True
            else:
                return False
        except (TypeError, ValueError) as e:
            raise ValueError() from e


    def task5(self, number, base):
        count = ''
        letters = ["A", "B", "C", "D", "E", "F"]
        try:

            if (base < 2 or base > 16):
                raise ValueError()

            while number != 0:
                if 0 <= number % base <= 9:
                    count = str(number % base) + count
                else:
                    count = letters[(number % base) % 10] + count

                number //= base
            return count
        except ValueError as e:
            raise
