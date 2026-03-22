package main;

public abstract class ComponentaRetea {
    String id;
    boolean statusOperational;

    public ComponentaRetea() {
        this.id = "0";
        this.statusOperational = true;
    }

    public ComponentaRetea(String id) {
        this.id = id;
        this.statusOperational = true;
    }

    public ComponentaRetea(String id, boolean statusOperational) {
        this.id = id;
        this.statusOperational = statusOperational;
    }

    public String getId() {
        return id;
    }

    public boolean getIsStatusOperational() {
        return statusOperational;
    }

    public String operationalSauNu() {
        if (getIsStatusOperational()) {
            return "Operational";
        } else {
            return "Defect";
        }
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setStatusOperational(boolean statusOperational) {
        this.statusOperational = statusOperational;
    }


}
