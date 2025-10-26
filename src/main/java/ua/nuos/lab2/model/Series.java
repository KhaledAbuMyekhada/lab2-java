package ua.nuos.lab2.model;

// Варіант 1 (фіксовано): f(x) = 1/sqrt(1 - x^2), R = 1
// Коефіцієнт a_k = Π_{j=1..k} ((2j-1)/(2j)); член = a_k * x^(2k)
// Ітеративна реалізація без зайвих pow/петлі всередині кожного k.
public class Series implements SeriesStrategy {

    @Override
    public double sumN(double x, int n) {
        double s = 0.0;
        double coeff = 1.0; // a0
        double x2 = x * x;  // x^2
        double x2k = 1.0;   // x^(2k)
        for (int k = 0; k < n; k++) {
            if (k > 0) {
                coeff *= (2.0 * k - 1.0) / (2.0 * k); // a_k з a_{k-1}
                x2k   *= x2;                           // x^(2k) з x^(2k-2)
            }
            s += coeff * x2k;
        }
        return s;
    }

    @Override
    public SeriesResult sumGreaterThanE(double x, double e) {
        double s = 0.0;
        double coeff = 1.0; // a0
        double x2 = x * x;
        double x2k = 1.0;
        int k = 0, used = 0;

        while (true) {
            double t = coeff * x2k;
            if (Math.abs(t) > e) {
                s += t;
                used++;
                k++;
                coeff *= (2.0 * k - 1.0) / (2.0 * k);
                x2k   *= x2;
            } else break;
        }
        return new SeriesResult(s, used);
    }

    @Override
    public double exact(double x) {
        return 1.0 / Math.sqrt(1.0 - x * x);
    }

    @Override
    public double radius() {
        return 1.0;
    }
}
