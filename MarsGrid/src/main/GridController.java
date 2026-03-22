package main;

import java.util.*;

public class GridController {
    private List<ProducatorEnergie> producatori;
    private List<ConsumatorEnergie> consumatori;
    private List<Baterie> baterii;

    private List<String> istoricEvenimente;
    private boolean esteInBlackout;
    private int tickCurent;

    public GridController() {
        this.producatori = new ArrayList<>();
        this.consumatori = new ArrayList<>();
        this.baterii = new ArrayList<>();
        this.istoricEvenimente = new ArrayList<>();
        this.esteInBlackout = false;
        this.tickCurent = 0;
    }

    //  Metode de Adaugare

    public void addProducator(ProducatorEnergie p) throws Exception {
        if (esteInBlackout) {
            throw new Exception("EROARE: Reteaua este in BLACKOUT. Simulare oprita.");
        }
        if (existaId(p.getId())) {
            throw new Exception("EROARE: Exista deja o componenta cu id-ul " + p.getId());
        }
        producatori.add(p);
    }

    public void addConsumator(ConsumatorEnergie c) throws Exception {
        if (esteInBlackout) {
            throw new Exception("EROARE: Reteaua este in BLACKOUT. Simulare oprita.");
        }
        if (existaId(c.getId())) {
            throw new Exception("EROARE: Exista deja o componenta cu id-ul " + c.getId());
        }
        consumatori.add(c);
    }

    public void addBaterie(Baterie b) throws Exception {
        if (esteInBlackout) {
            throw new Exception("EROARE: Reteaua este in BLACKOUT. Simulare oprita.");
        }
        if (existaId(b.getId())) {
            throw new Exception("EROARE: Exista deja o componenta cu id-ul " + b.getId());
        }
        baterii.add(b);
    }

    public void simuleazaTick(double factorSoare, double factorVant) {
        // Scenariu 4: Verificam Blackout existent
        if (esteInBlackout) {
            System.out.println("EROARE: Reteaua este in BLACKOUT. Simulare oprita.");
            return;
        }

        tickCurent++;

        for (ConsumatorEnergie c : consumatori) {
            c.cupleazaLaRetea();
        }

        double productieTotala = 0;
        for (ProducatorEnergie p : producatori) {
            if (p.statusOperational) {
                if (p instanceof PanouSolar) {
                    productieTotala += p.calculeazaProductie(factorSoare);
                } else if (p instanceof TurbinaEoliana) {
                    productieTotala += p.calculeazaProductie(factorVant);
                } else {
                    productieTotala += p.calculeazaProductie(0); // Reactorul ignora factorul
                }
            }
        }

        if (consumatori.isEmpty() && producatori.isEmpty()) {
            System.out.println("EROARE: Gridul este gol, adauga producatori si/sau consumatori.");
            return;
        }

        double cerereTotala = 0;
        for (ConsumatorEnergie c : consumatori) {
            if (c.statusOperational) {
                cerereTotala += c.getCerereCurenta();
            }
        }

        double delta = productieTotala - cerereTotala;
        List<String> decuplatiLog = new ArrayList<>();

        if (delta >= 0) {
            // Scenariu 1 Surplus (delta > 0)
            for (Baterie b : baterii) {
                if (b.statusOperational)
                    delta = b.incarca(delta);
            }
        } else {
            // Scenariu 2 Deficit (delta < 0)
            double deficit = -delta; // Lucram cu valoare pozitiva


            for (Baterie b : baterii) {
                if (b.statusOperational) {
                    double energieData = b.descarca(deficit);
                    deficit -= energieData;
                }
            }

            // Scenariu 3 Triage
            if (deficit > 0) {
                deficit = Triage(deficit, decuplatiLog);
            }

            // Scenariu 4 Blackout
            if (deficit > 0) {
                esteInBlackout = true;
                istoricEvenimente.add("Tick " + tickCurent + ": BLACKOUT! SIMULARE OPRITA.");
                System.out.println("BLACKOUT! SIMULARE OPRITA.");
                return;
            }
        }

        double energieStocataTotal = 0;
        for(Baterie b : baterii) energieStocataTotal += b.getEnergieStocata();


        double cerereFinala = 0;
        for(ConsumatorEnergie c : consumatori) cerereFinala += c.getCerereCurenta();

        System.out.printf("TICK: Productie %.2f, Cerere %.2f. Baterii: %.2f MW. Decuplati: %s%n",
                productieTotala, cerereTotala, energieStocataTotal, decuplatiLog.toString());
    }

    private double Triage(double deficit, List<String> decuplatiLog) {
        List<ConsumatorEnergie> sortati = new ArrayList<>(consumatori);
        sortati.sort((c1, c2) -> Integer.compare(c2.getPrioritate(), c1.getPrioritate()));

        for (ConsumatorEnergie c : sortati) {
            if (deficit <= 0) break; // deficit rezolvat

            if (c.getPrioritate() == 1) continue; // nu decuplam prioritate 1

            double consumScutit = c.getCerereCurenta();

            c.decupleazaDeLaRetea();
            deficit -= consumScutit;

            decuplatiLog.add(c.getId());
            istoricEvenimente.add("Tick " + tickCurent + ": Deficit - Decuplat " + c.getId());
        }
        return deficit;
    }


    public void setDefect(String id, boolean status) throws Exception {
        ComponentaRetea c = cautaComponenta(id);
        if (c == null) throw new Exception("EROARE: Nu exista componenta cu id-ul " + id);

        c.setStatusOperational(status);

        if (!status) {
            System.out.println("Componenta " + id + " este acum defecta.");
        } else {
            System.out.println("Componenta " + id + " este acum operationala.");
        }
    }

    public void afiseazaStatusGrid() {
        if (producatori.isEmpty() && consumatori.isEmpty() && baterii.isEmpty()) {
            System.out.println("Reteaua este goala.");
            return;
        }

        if (esteInBlackout) {
            System.out.println("Stare Retea: BLACKOUT");
        } else {
            System.out.println("Stare Retea: STABILA");
        }

        // afisare detaliata
        for(ProducatorEnergie p : producatori)
            System.out.printf("Producator %s (%s) - PutereBaza: %.2f - Status: %s%n", p.getId(), p.getClass().getSimpleName(), p.getPutereMaxima(), p.operationalSauNu());
        for(ConsumatorEnergie c : consumatori)
            System.out.printf("Consumator %s (%s) - Cerere: %.2f - Prioritate: %d - Status: %s%n", c.getId(), c.getClass().getSimpleName(), c.getCerereEnergie() , c.getPrioritate(), c.alimentatSauNu());
        for(Baterie b : baterii)
            System.out.printf("Baterie %s - Stocare: %.2f/%.2f - Status: %s%n", b.getId(), b.getEnergieStocata(), b.getCapacitateMaxima(), b.operationalSauNu());
    }

    public void afiseazaIstoric() {
        if (istoricEvenimente.isEmpty()) {
            System.out.println("Istoric evenimente gol.");
        } else {
            for (String eveniment : istoricEvenimente) {
                System.out.println(eveniment);
            }
        }
    }


    // Validare ID unic in toate listele
    private boolean existaId(String id) {
        for(ProducatorEnergie p : producatori) {
            if(p.getId().equals(id)) return true;
        }
        for(ConsumatorEnergie c : consumatori) {
            if(c.getId().equals(id)) return true;
        }
        for(Baterie b : baterii) {
            if(b.getId().equals(id)) return true;
        }
        return false;
    }

    private ComponentaRetea cautaComponenta(String id) {
        for(ProducatorEnergie p : producatori) {
            if(p.getId().equals(id)) return p;
        }
        for(ConsumatorEnergie c : consumatori) {
            if(c.getId().equals(id)) return c;
        }
        for(Baterie b : baterii) {
            if(b.getId().equals(id)) return b;
        }
        return null;
    }
}