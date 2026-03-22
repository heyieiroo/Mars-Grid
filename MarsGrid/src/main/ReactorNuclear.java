package main;

public class ReactorNuclear extends ProducatorEnergie{
    private double putereMaxima;

    public ReactorNuclear(String id, double putereMaxima) {
        super(id);
        this.putereMaxima = putereMaxima;

    }
    public double calculeazaProductie(double factorExtern) {  // factorExtern este ignorat
        if (getIsStatusOperational() == false) {
            return 0;
        }
        return putereMaxima;
    }
    public double calculeazaProductie() {
        if (getIsStatusOperational() == false) {
            return 0;
        }
        return putereMaxima;
    }

    public double getPutereMaxima() {
        return putereMaxima;
    }

    public void setPutereMaxima(double putereMaxima) {
        this.putereMaxima = putereMaxima;
    }
}
