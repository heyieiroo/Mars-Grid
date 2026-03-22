package main;

public abstract class ProducatorEnergie extends ComponentaRetea {

    public ProducatorEnergie() {
    }

    public ProducatorEnergie(String id) {
        super(id);
    }

    public ProducatorEnergie(String id, boolean statusOperational) {
        super(id, statusOperational);
    }



    public abstract double calculeazaProductie(double factorExtern);
//    public abstract double calculeazaProductie();
    public abstract double getPutereMaxima();
}
