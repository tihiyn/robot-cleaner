package task1_3.core;

public record NonNegativeReal(double val) {
    // предусловие: вещественное число должно быть неотрицательным
    public NonNegativeReal {
        if (val < 0) {
            throw new IllegalArgumentException("Число должно быть больше или равно 0");
        }
    }

    public double toDouble() {
        return val;
    }
}
