import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Klub klub = new Klub("OK Vojvodina");
        ucitajPocetnePodatke(klub);

        boolean kraj = false;
        while (!kraj) {
            System.out.println("\n=== " + klub.getNaziv() + " ===");
            System.out.println("1. Prikaži igračice");
            System.out.println("2. Dodaj igračicu");
            System.out.println("3. Otpusti igračicu");
            System.out.println("4. Odigraj utakmicu");
            System.out.println("5. Istorija utakmica i bilans");
            System.out.println("6. Najbolja igračica i ukupne plate");
            System.out.println("7. Evidentiraj učinak (poen, as, blok, dizanje, odbrana)");
            System.out.println("0. Izlaz");
            try {
                switch (citajInt("Izbor: ")) {
                    case 1: prikaziIgracice(klub); break;
                    case 2: dodajIgracicu(klub); break;
                    case 3: klub.otpusti(citajInt("Broj dresa: ")); System.out.println("Igračica otpuštena."); break;
                    case 4:
                        Utakmica u = new Utakmica(citaj("Protivnik: "), citajInt("Osvojeni setovi: "), citajInt("Izgubljeni setovi: "));
                        klub.odigrajUtakmicu(u);
                        System.out.println("Rezultat: " + u);
                        break;
                    case 5:
                        klub.getUtakmice().forEach(System.out::println);
                        System.out.println("Pobede: " + klub.brojPobeda() + ", porazi: " + klub.brojPoraza());
                        break;
                    case 6:
                        System.out.println("Najbolja igračica: " + klub.najboljaIgracica());
                        System.out.printf("Ukupna mesečna plata: %.0f EUR%n", klub.ukupnaMesecnaPlata());
                        break;
                    case 7: evidentirajUcinak(klub); break;
                    case 0: kraj = true; break;
                    default: System.out.println("Nepoznata opcija.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Greška: " + e.getMessage());
            }
        }
        System.out.println("Doviđenja!");
    }

    /** Polimorfizam: lista tipa Odbojkasica, a poziva se izracunajOcenu()/izracunajPlatu() konkretne klase. */
    private static void prikaziIgracice(Klub klub) {
        System.out.println(klub.getTrener());
        for (Odbojkasica o : klub.getIgracice()) System.out.println(o);
    }

    private static void dodajIgracicu(Klub klub) {
        System.out.println("Pozicija: 1 = Dizačica, 2 = Smečerka, 3 = Srednja blokerka, 4 = Libero");
        int poz = citajInt("Pozicija: ");
        String ime = citaj("Ime: ");
        int dres = citajInt("Broj dresa: ");
        int starost = citajInt("Starost: ");
        int visina = citajInt("Visina (cm): ");
        double plata = citajDouble("Osnovna plata (EUR): ");
        Odbojkasica o;
        switch (poz) {
            case 1: o = new Dizacica(ime, dres, starost, visina, plata); break;
            case 2: o = new Smecerka(ime, dres, starost, visina, plata); break;
            case 3: o = new Srednjakinja(ime, dres, starost, visina, plata); break;
            case 4: o = new Libero(ime, dres, starost, visina, plata); break;
            default: throw new IllegalArgumentException("Nepoznata pozicija.");
        }
        klub.dodajIgracicu(o);
        System.out.println("Igračica dodata.");
    }

    private static void evidentirajUcinak(Klub klub) {
        Odbojkasica o = klub.nadjiIgracicu(citajInt("Broj dresa: "));
        System.out.println("1 = poen, 2 = as, 3 = blok, 4 = dizanje (dizačica), 5 = odbrana (libero)");
        switch (citajInt("Učinak: ")) {
            case 1: o.dodajPoen(); break;
            case 2: o.dodajAs(); break;
            case 3: o.dodajBlok(); break;
            case 4:
                if (o instanceof Dizacica) ((Dizacica) o).dodajDizanje();
                else throw new IllegalArgumentException("Dizanje važi samo za dizačicu.");
                break;
            case 5:
                if (o instanceof Libero) ((Libero) o).dodajOdbranu();
                else throw new IllegalArgumentException("Odbrana se evidentira samo za libera.");
                break;
            default: throw new IllegalArgumentException("Nepoznat učinak.");
        }
        System.out.println("Evidentirano.");
    }

    private static void ucitajPocetnePodatke(Klub klub) {
        klub.setTrener(new Trener("Jelena Ilić", "Nacionalna licenca A", 12));
        klub.dodajIgracicu(new Dizacica("Ana Jovanović", 7, 26, 180, 2200));
        klub.dodajIgracicu(new Smecerka("Milica Petrović", 10, 24, 186, 2500));
        klub.dodajIgracicu(new Smecerka("Teodora Savić", 12, 22, 184, 2000));
        klub.dodajIgracicu(new Srednjakinja("Sara Marić", 4, 27, 192, 2300));
        klub.dodajIgracicu(new Srednjakinja("Katarina Tomić", 5, 25, 190, 2100));
        klub.dodajIgracicu(new Libero("Nina Perić", 1, 23, 170, 1800));
    }

    private static String citaj(String poruka) {
        System.out.print(poruka);
        return sc.nextLine();
    }

    private static int citajInt(String poruka) {
        try {
            return Integer.parseInt(citaj(poruka).trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unesite ceo broj.");
        }
    }

    private static double citajDouble(String poruka) {
        try {
            return Double.parseDouble(citaj(poruka).trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unesite broj.");
        }
    }
}
