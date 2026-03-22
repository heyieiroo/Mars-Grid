package main;

public class TurbinaEoliana extends ProducatorEnergie{
    private double putereMaxima;

    public TurbinaEoliana(String id, double putereMaxima) {
        super(id);
        this.putereMaxima = putereMaxima;

    }

    public double getPutereMaxima() {
        return putereMaxima;
    }

    public void setPutereMaxima(double putereMaxima) {
        this.putereMaxima = putereMaxima;
    }

    public double calculeazaProductie(double factorExtern) {
        if (getIsStatusOperational() == false) {
            return 0;
        }
        return putereMaxima * factorExtern;
    }
}
