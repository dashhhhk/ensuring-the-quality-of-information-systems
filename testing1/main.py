def fibonacci(n):
    """
    Возвращает список первых n чисел Фибоначчи.

    """
    if not isinstance(n, int):
        raise TypeError("n должно быть целым числом")
    if n < 0:
        raise ValueError("n не может быть отрицательным")
    if n == 0:
        return []
    elif n == 1:
        return [0]
    elif n == 2:
        return [0, 1]
    fib_list = [0, 1]
    for i in range(2, n):
        next_fib = fib_list[i - 1] + fib_list[i - 2]
        fib_list.append(next_fib)

    return fib_list


def bubble_sort(numbers):
    """
    Сортирует список чисел методом пузырька.
    """
    if not isinstance(numbers, list):
        raise TypeError("Входные данные должны быть списком")
    for num in numbers:
        if not isinstance(num, (int, float)):
            raise TypeError("Все элементы списка должны быть числами")
    sorted_list = numbers.copy()
    n = len(sorted_list)
    for i in range(n):
        swapped = False
        for j in range(0, n - i - 1):
            if sorted_list[j] > sorted_list[j + 1]:
                sorted_list[j], sorted_list[j + 1] = sorted_list[j + 1], sorted_list[j]
                swapped = True
        if not swapped:
            break

    return sorted_list


def eratosthenes_sieve(n):
    """
    Находит все простые числа до n с помощью решета Эратосфена.
    """
    if not isinstance(n, int):
        raise TypeError("n должно быть целым числом")
    if n < 2:
        return []
    is_prime = [True] * (n + 1)
    is_prime[0] = is_prime[1] = False
    for i in range(2, int(n ** 0.5) + 1):
        if is_prime[i]:
            for j in range(i * i, n + 1, i):
                is_prime[j] = False
    primes = [i for i in range(2, n + 1) if is_prime[i]]
    return primes