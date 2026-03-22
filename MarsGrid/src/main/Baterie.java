package main;

public class Baterie extends ComponentaRetea{
    private double capacitateMaxima;
    private double energieStocata;


    public Baterie() {}

    public Baterie(String id, double capacitateMaxima) {
        super(id);

        if (capacitateMaxima < 0) {
            throw new IllegalArgumentException("Capacitatea maxima trebuie sa fie pozitiva");
        }

        this.capacitateMaxima = capacitateMaxima;
        this.energieStocata = 0;

    }

    public double getCapacitateMaxima() {
        return capacitateMaxima;
    }

    public double getEnergieStocata() {
        return energieStocata;
    }



    public double incarca(double energieDisponibila) {

        if (getIsStatusOperational() == false) {
            return energieDisponibila;
        }

        double locLiber = capacitateMaxima - energieStocata;
        if (energieDisponibila > locLiber) {
            energieStocata = capacitateMaxima;
            return energieDisponibila - locLiber;
        } else {
            energieStocata += energieDisponibila;
            return 0;
        }

    }

    public double descarca(double energieCeruta) {

        if (getIsStatusOperational() == false) {
            return 0;
        }

        if (energieCeruta > energieStocata) {
            double aux = energieStocata;
            energieStocata = 0;
            return aux;
        } else {
            energieStocata -= energieCeruta;
            return energieCeruta;
        }
    }

//    public String baterieOperationalSauNu() {
//        if (getIsStatusOperational() == true) {
//            return "Operational";
//        } else {
//            return "Defect";
//        }
//    }
}
