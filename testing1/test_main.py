"""
pytest test_math_lib.py -v
"""

import pytest
from main import fibonacci, bubble_sort, eratosthenes_sieve


class TestFibonacci:
    def test_fibonacci_negative(self):
        """Тест на отрицательное """
        with pytest.raises(ValueError):
            fibonacci(-1)
        with pytest.raises(ValueError):
            fibonacci(-10)

    def test_fibonacci_non_integer(self):
        """Тест на нецелое n"""
        with pytest.raises(TypeError):
            fibonacci(3.5)
        with pytest.raises(TypeError):
            fibonacci("5")
        with pytest.raises(TypeError):
            fibonacci([10])

    def test_fibonacci_zero(self):
        """Тест граничного значения n = 0"""
        assert fibonacci(0) == []

    def test_fibonacci_one(self):
        """Тест граничного значения n = 1"""
        assert fibonacci(1) == [0]

    def test_fibonacci_two(self):
        """Тест граничного значения n = 2"""
        assert fibonacci(2) == [0, 1]

    def test_fibonacci_typical_cases(self):
        """Тесты типичных случаев"""
        assert fibonacci(5) == [0, 1, 1, 2, 3]
        assert fibonacci(10) == [0, 1, 1, 2, 3, 5, 8, 13, 21, 34]
        assert len(fibonacci(8)) == 8

    def test_fibonacci_large_number(self):
        """Тест на большое n"""
        result = fibonacci(15)
        # Проверяем, что последовательность корректна
        for i in range(2, len(result)):
            assert result[i] == result[i - 1] + result[i - 2]


class TestBubbleSort:
    def test_bubble_sort_non_list(self):
        """Тест на входные данные не типа список"""
        with pytest.raises(TypeError):
            bubble_sort("not a list")
        with pytest.raises(TypeError):
            bubble_sort(123)
        with pytest.raises(TypeError):
            bubble_sort({'key': 'value'})

    def test_bubble_sort_non_numeric_elements(self):
        """Тест на нечисловые элементы в списке"""
        with pytest.raises(TypeError):
            bubble_sort([1, 2, 'three', 4])
        with pytest.raises(TypeError):
            bubble_sort(['a', 'b', 'c'])

    def test_bubble_sort_empty_list(self):
        """Тест граничного значения - пустой список"""
        assert bubble_sort([]) == []

    def test_bubble_sort_single_element(self):
        """Тест граничного значения - один элемент"""
        assert bubble_sort([5]) == [5]
        assert bubble_sort([-3]) == [-3]

    def test_bubble_sort_already_sorted(self):
        """Тест уже отсортированного списка"""
        assert bubble_sort([1, 2, 3, 4, 5]) == [1, 2, 3, 4, 5]
        assert bubble_sort([-5, 0, 10, 15]) == [-5, 0, 10, 15]

    def test_bubble_sort_reverse_sorted(self):
        """Тест обратно отсортированного списка"""
        assert bubble_sort([5, 4, 3, 2, 1]) == [1, 2, 3, 4, 5]
        assert bubble_sort([10, 0, -5]) == [-5, 0, 10]

    def test_bubble_sort_random_unsorted(self):
        """Тест случайного несортированного списка"""
        assert bubble_sort([3, 1, 4, 1, 5, 9, 2, 6, 5]) == [1, 1, 2, 3, 4, 5, 5, 6, 9]
        assert bubble_sort([-2, 5, -8, 0, 12]) == [-8, -2, 0, 5, 12]

    def test_bubble_sort_with_duplicates(self):
        """Тест списка с дубликатами"""
        assert bubble_sort([2, 2, 2, 2]) == [2, 2, 2, 2]
        assert bubble_sort([5, 3, 5, 3, 5]) == [3, 3, 5, 5, 5]

    def test_bubble_sort_does_not_modify_original(self):
        """Тест, что оригинальный список не изменяется"""
        original = [3, 1, 2]
        sorted_list = bubble_sort(original)
        assert original == [3, 1, 2]  # Оригинал не изменился
        assert sorted_list == [1, 2, 3]  # Копия отсортирована


class TestEratosthenesSieve:
    def test_eratosthenes_non_integer(self):
        """Тест на нецелое n"""
        with pytest.raises(TypeError):
            eratosthenes_sieve(10.5)
        with pytest.raises(TypeError):
            eratosthenes_sieve("20")

    def test_eratosthenes_less_than_two(self):
        """Тест граничных значений n < 2"""
        assert eratosthenes_sieve(0) == []
        assert eratosthenes_sieve(1) == []
        assert eratosthenes_sieve(-5) == []  # Отрицательные числа обрабатываются как n < 2

    def test_eratosthenes_n_equals_two(self):
        """Тест граничного значения n = 2"""
        assert eratosthenes_sieve(2) == [2]

    def test_eratosthenes_n_equals_three(self):
        """Тест граничного значения n = 3"""
        assert eratosthenes_sieve(3) == [2, 3]

    def test_eratosthenes_prime_n(self):
        """Тест, когда n - простое число"""
        assert eratosthenes_sieve(13) == [2, 3, 5, 7, 11, 13]
        assert eratosthenes_sieve(19) == [2, 3, 5, 7, 11, 13, 17, 19]

    def test_eratosthenes_composite_n(self):
        """Тест, когда n - составное число"""
        assert eratosthenes_sieve(10) == [2, 3, 5, 7]
        assert eratosthenes_sieve(20) == [2, 3, 5, 7, 11, 13, 17, 19]

    def test_eratosthenes_known_sequences(self):
        """Тест на известные последовательности простых чисел"""
        assert eratosthenes_sieve(30) == [2, 3, 5, 7, 11, 13, 17, 19, 23, 29]
        # Проверяем, что все возвращаемые числа действительно простые
        primes = eratosthenes_sieve(100)
        for prime in primes:
            # Простое число должно делиться только на 1 и само себя
            assert prime > 1
            for i in range(2, int(prime ** 0.5) + 1):
                assert prime % i != 0, f"{prime} не является простым числом"


if __name__ == "__main__":
    # Запуск тестов при прямом выполнении файла
    pytest.main([__file__, "-v"])