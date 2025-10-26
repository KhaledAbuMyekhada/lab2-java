package ua.nuos.lab2.model;

// Singleton: простий спільний сервіс-помічник
public class CalcService {
    private static final CalcService INSTANCE = new CalcService();
    private CalcService() {}
    public static CalcService getInstance() { return INSTANCE; }

    // Перевірити, що |x| < R для збіжності
    public boolean inConvergence(double x, double R) {
        return Math.abs(x) < R;
    }
}
