package main;

import java.io.*;
import java.util.*;

public class App {
    private Scanner scanner;
    private GridController controller = new GridController();

    public App(InputStream input) {
        this.scanner = new Scanner(input);
    }

    public void run() {
        boolean running = true;

        while (running && scanner.hasNext()) {
            try {
                // Citim ID-ul comenzii
                int commandId = scanner.nextInt();

                switch (commandId) {
                    case 0: // Adaugare producator
                        comandaAdaugaProducator();
                        break;
                    case 1: // Adaugare consumator
                        comandaAdaugaConsumator();
                        break;
                    case 2: // Adaugare baterie
                        comandaAdaugaBaterie();
                        break;
                    case 3: // Simulare tick
                        comandaSimulareTick();
                        break;
                    case 4: // Setare defectiune
                        comandaSetDefect();
                        break;
                    case 5: // Status retea
                        controller.afiseazaStatusGrid();
                        break;
                    case 6: // Istoric evenimente
                        controller.afiseazaIstoric();
                        break;
                    case 7: // Iesire
                        System.out.println("Simulatorul se inchide.");
                        running = false;
                        break;
                    default:
                        System.out.println("EROARE: Comanda necunoscuta.");
                        break;
                }
            } catch (InputMismatchException e) {
                // Daca introducem text in loc de numar pentru comanda
                scanner.next(); // consumam inputul invalid
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }


    private void comandaAdaugaProducator() {
        String linieArgumente = scanner.nextLine();
        Scanner lineScanner = new Scanner(linieArgumente);
        // Facem sa nu mai blocheze executia la final de rand

        try {
            String tip = lineScanner.next();
            if (!lineScanner.hasNext()) return;
            String id = lineScanner.next();

            if (!lineScanner.hasNext()) {
                System.out.println("EROARE: Format comanda invalid");
                return;

            }
            double putere = lineScanner.nextDouble();
            if (putere <= 0) {
                System.out.println("EROARE: Putere invalida");
                return;
            }

            ProducatorEnergie producator = null;

            switch (tip) {
                case "solar":
                    producator = new PanouSolar(id, putere);
                    break;
                case "turbina":
                    producator = new TurbinaEoliana(id, putere);
                    break;
                case "reactor":
                    producator = new ReactorNuclear(id, putere);
                    break;
                default:
                    System.out.println("EROARE: Tip producator invalid");
                    return;
            }



            controller.addProducator(producator);
            System.out.println("S-a adaugat producatorul " + id + " de tip " + tip);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void comandaAdaugaConsumator() {
        String linieArgumente = scanner.nextLine();
        Scanner lineScanner = new Scanner(linieArgumente);
        // Facem sa nu mai blocheze executia la final de rand

        try {

            String tip = lineScanner.next();

            if (!lineScanner.hasNext()) return;
            String id = lineScanner.next();

            if (!lineScanner.hasNext()) {
                System.out.println("EROARE: Format comanda invalid");
                return;

            }
            double cerere = lineScanner.nextDouble();

            if (cerere <= 0) {
                System.out.println("EROARE: Cerere putere invalida");
                return;
            }

            ConsumatorEnergie consumator = null;

            switch (tip) {
                case "suport_viata":
                    consumator = new SistemSuportViata(id, cerere);
                    break;
                case "laborator":
                    consumator = new LaboratorStiintific(id, cerere);
                    break;
                case "iluminat":
                    consumator = new SistemIluminat(id, cerere);
                    break;
                default:
                    System.out.println("EROARE: Tip consumator invalid");
                    return;
            }



            controller.addConsumator(consumator);
            System.out.println("S-a adaugat consumatorul " + id + " de tip " + tip);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void comandaAdaugaBaterie() {
        String linieArgumente = scanner.nextLine();
        Scanner lineScanner = new Scanner(linieArgumente);
        // Facem sa nu mai blocheze executia la final de rand

        try {


            if (!lineScanner.hasNext()) return;
            String id = lineScanner.next();
            if (!lineScanner.hasNext()) {
                System.out.println("EROARE: Format comanda invalid");
                return;
            }
            double capacitate = lineScanner.nextDouble();

            if (capacitate <= 0) {
                System.out.println("EROARE: Capacitate invalida");
                return;
            }

            Baterie baterie = new Baterie(id, capacitate);
            controller.addBaterie(baterie);
            System.out.println("S-a adaugat bateria " + id + " cu capacitatea " + capacitate);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void comandaSimulareTick() {
        String linieArgumente = scanner.nextLine();
        Scanner lineScanner = new Scanner(linieArgumente);
        // Facem sa nu mai blocheze executia la final de rand

        try {
            if (!lineScanner.hasNext()) {
                System.out.println("EROARE: Format comanda invalid");
                return;
            }
            double factorSoare = lineScanner.nextDouble();
            //  caz limita bonus care nu este verificat de checker
            if (factorSoare < 0) {
                System.out.println("EROARE: Factor soare negativ");
                return;
            }

            if (!lineScanner.hasNext()) {
                System.out.println("EROARE: Format comanda invalid");
                return;
            }
            double factorVant = lineScanner.nextDouble();
            //  caz limita bonus care nu este verificat de checker
            if (factorVant < 0) {
                System.out.println("EROARE: Factor vant negativ");
                return;
            }



            controller.simuleazaTick(factorSoare, factorVant);

        } catch (InputMismatchException e) {
            System.out.println("EROARE: Factori invalizi");
            scanner.next(); // consumam tokenul invalid
        }
    }

    private void comandaSetDefect() {
        try {
            String id = scanner.next();
            String statusStr = scanner.next();

            boolean status;
            if (statusStr.equals("true")) {
                status = true;
            } else if (statusStr.equals("false")) {
                status = false;
            } else {
                System.out.println("EROARE: Status invalid");
                return;
            }

            controller.setDefect(id, status);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        App app = new App(System.in);
        app.run();
    }
}