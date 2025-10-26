package ua.nuos.lab2.model;

// Результат: сума та кількість доданків, що задовольняють умову
public class SeriesResult {
    public final double sum;
    public final int termsCount;

    public SeriesResult(double sum, int termsCount) {
        this.sum = sum;
        this.termsCount = termsCount;
    }
}
