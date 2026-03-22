package main;

public abstract class ConsumatorEnergie extends ComponentaRetea {
    private double cerereEnergie;
    private int prioritate;
    private boolean esteAlimentat;

    public ConsumatorEnergie (String id, double cerereEnergie, int prioritate) {
        super(id);
        this.cerereEnergie = cerereEnergie;
        this.prioritate = prioritate;
        this.esteAlimentat = true;
    }


    public double getCerereCurenta() {
        if (esteAlimentat) {
            return cerereEnergie;
        }
        return 0;
    }


    public double getCerereEnergie() {
        return cerereEnergie;
    }

    public int getPrioritate() {
        return prioritate;
    }

    public boolean getEsteAlimentat() {
        return esteAlimentat;
    }

    public void cupleazaLaRetea() {
        esteAlimentat = true;
    }

    public void decupleazaDeLaRetea() {
        esteAlimentat = false;
    }

    public String alimentatSauNu() {
        if (esteAlimentat) {
            return "Alimentat";
        } else {
            return "Decuplat";
        }
    }

}
