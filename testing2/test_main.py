import pytest
import math
from cmath import exp, sqrt
from math import sin, log, fabs
from main import testivse
import unittest


class TestTestivse:
    EPSILON = 1e-6

    @pytest.mark.function
    @pytest.mark.negative
    def test_task5_negative(self):
        with pytest.raises(ValueError):
            testivse.task5(10, 1)

    @pytest.mark.function
    def test_task1_positive(self):
        result_a, result_b = testivse.task1(1, 2, 3)
        assert isinstance(result_a, float)
        assert isinstance(result_b, float)
        assert result_a > 0
        assert result_b > 0

    @pytest.mark.function
    @pytest.mark.negative
    def test_task1_negative(self):
       with pytest.raises(ValueError):
           testivse.task1(-1, -2, -3)

    @pytest.mark.parametrize(
        "x, expected",
        [

            (1, float('nan')),
            (2, float('nan')),
            (4, 4), # 2/1 + 2 = 4
            (9, 3 / math.sqrt(6) + 9 / 2),
        ]
    )
    def test_task2_parametrized(self, x, expected):
        result = testivse.task2(x)
        if math.isnan(expected):
            assert math.isnan(result)
        else:
            assert abs(result - expected) < self.EPSILON




    @pytest.mark.parametrize(
        "H, expected",
        [
            (10, math.sqrt(2 * 10 / 9.8)),
            (0, 0),
            (-5, 0)
        ]
    )
    def test_task3_parametrized(self, H, expected):
        assert abs(testivse.task3(H) - expected) < self.EPSILON


    @pytest.mark.parametrize(
        "number, expected",
        [
            (123006, True),
            (111111, True),
            (123456, False),
            (0, True),
            (1, False)
        ]
    )
    def test_task4_is_happy(self, number, expected):
        assert testivse.task4_is_happy(number) == expected

    @pytest.mark.negative
    def test_task4_is_happy_invalid_input(self):
        with pytest.raises(ValueError):
            testivse.task4_is_happy("abc")


    @pytest.mark.parametrize(
        "number, base, expected",
        [
            (10, 2, "1010"),
            (42, 16, "2A"),
            (1234, 10, "1234")
        ]
    )
    def test_task5_parametrized(self, number, base, expected):
        assert testivse.task5(number, base) == expected
