package ua.nuos.lab2.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ua.nuos.lab2.model.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Front Controller: один сервлет /app/* маршрутизує всі дії
@WebServlet(name = "frontController", urlPatterns = {"/app/*"})
public class FrontController extends HttpServlet {

    private final CalcService calc = CalcService.getInstance();
    private final SeriesStrategy strategy = new Series();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    private void route(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        //   гарантуємо коректне кодування параметрів
        req.setCharacterEncoding("UTF-8");

        String path = req.getPathInfo();
        if (path == null || "/".equals(path)) {
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
            return;
        }
        switch (path) {
            case "/series"   -> handleSeries(req, resp);   // Task 1
            case "/tabulate" -> handleTabulate(req, resp); // Task 2
            default -> {
                req.setAttribute("error", "Unknown path: " + path);
                req.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(req, resp);
            }
        }
    }

    // Task 1: сума n, сума для |a_k|>e1/e2, порівняння з exact
    private void handleSeries(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            double x  = mustParseDouble(req, "x");
            int n     = mustParseInt(req, "n");
            double e1 = mustParseDouble(req, "e1");
            double e2 = mustParseDouble(req, "e2");

            if (n < 1)               throw new IllegalArgumentException("n must be >= 1");
            if (e1 <= 0 || e2 <= 0)  throw new IllegalArgumentException("e1 and e2 must be > 0");

            if (!calc.inConvergence(x, strategy.radius())) {
                req.setAttribute("error", "x is outside convergence interval (-R, R). R = " + strategy.radius());
                req.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(req, resp);
                return;
            }

            double sumN = strategy.sumN(x, n);
            SeriesResult r1 = strategy.sumGreaterThanE(x, e1);
            SeriesResult r2 = strategy.sumGreaterThanE(x, e2);
            double exact = strategy.exact(x);

            req.setAttribute("x", x);
            req.setAttribute("n", n);
            req.setAttribute("e1", e1);
            req.setAttribute("e2", e2);
            req.setAttribute("sumN", sumN);
            req.setAttribute("sumE1", r1.sum);
            req.setAttribute("countE1", r1.termsCount);
            req.setAttribute("sumE2", r2.sum);
            req.setAttribute("countE2", r2.termsCount);
            req.setAttribute("exact", exact);

            req.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(req, resp);
        } catch (Exception ex) {
            req.setAttribute("error", "Processing error: " + ex.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(req, resp);
        }
    }

    // Task 2: табулювання на [a,b] з кроком h
    private void handleTabulate(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            double a = mustParseDouble(req, "a");
            double b = mustParseDouble(req, "b");
            double h = mustParseDouble(req, "h");
            int n    = mustParseInt(req, "n");

            if (h <= 0) throw new IllegalArgumentException("h (step) must be > 0");
            if (b < a) throw new IllegalArgumentException("b must be >= a");
            if (n < 1) throw new IllegalArgumentException("n must be >= 1");

            List<double[]> rows = new ArrayList<>();
            for (double x = a; x <= b + 1e-12; x += h) {
                Double approx = null, exact = null;
                if (calc.inConvergence(x, strategy.radius())) {
                    approx = strategy.sumN(x, n);
                    exact  = strategy.exact(x);
                }
                rows.add(new double[] {
                        x,
                        approx == null ? Double.NaN : approx,
                        exact  == null ? Double.NaN : exact
                });
            }

            req.setAttribute("a", a);
            req.setAttribute("b", b);
            req.setAttribute("h", h);
            req.setAttribute("n", n);
            req.setAttribute("table", rows);

            req.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(req, resp);
        } catch (Exception ex) {
            req.setAttribute("error", "Tabulation error: " + ex.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(req, resp);
        }
    }

    private static double mustParseDouble(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        if (v == null || v.isBlank())
            throw new IllegalArgumentException("Parameter '" + name + "' is required");
        try { return Double.parseDouble(v.trim()); }
        catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Parameter '" + name + "' must be a number");
        }
    }

    private static int mustParseInt(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        if (v == null || v.isBlank())
            throw new IllegalArgumentException("Parameter '" + name + "' is required");
        try { return Integer.parseInt(v.trim()); }
        catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Parameter '" + name + "' must be an integer");
        }
    }
}
