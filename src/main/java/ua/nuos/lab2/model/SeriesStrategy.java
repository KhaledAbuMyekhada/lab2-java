package ua.nuos.lab2.model;

// Strategy: інтерфейс для різних рядів (варіантів)
public interface SeriesStrategy {
    // Обчислити суму n доданків при заданому x
    double sumN(double x, int n);

    // Обчислити суму доданків |a_k| > e, повернути суму та кількість
    SeriesResult sumGreaterThanE(double x, double e);

    // Точне значення функції для порівняння
    double exact(double x);

    // Радіус збіжності ряду
    double radius();
}
