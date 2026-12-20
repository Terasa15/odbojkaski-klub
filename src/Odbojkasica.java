/** Apstraktna klasa - roditelj hijerarhije (Dizacica, Smecerka, Srednjakinja, Libero). */
public abstract class Odbojkasica implements Ocenjivo {
    private String ime;
    private int brojDresa;
    private int starost;
    private int visina;
    private double osnovnaPlata;
    private int poeni;
    private int asovi;
    private int blokovi;
    private int odigraneUtakmice;

    public Odbojkasica(String ime, int brojDresa, int starost, int visina, double osnovnaPlata) {
        setIme(ime);
        setBrojDresa(brojDresa);
        setStarost(starost);
        setVisina(visina);
        setOsnovnaPlata(osnovnaPlata);
    }

    public String getIme() { return ime; }
    public int getBrojDresa() { return brojDresa; }
    public int getStarost() { return starost; }
    public int getVisina() { return visina; }
    public double getOsnovnaPlata() { return osnovnaPlata; }
    public int getPoeni() { return poeni; }
    public int getAsovi() { return asovi; }
    public int getBlokovi() { return blokovi; }
    public int getOdigraneUtakmice() { return odigraneUtakmice; }

    public void setIme(String ime) {
        if (ime == null || ime.trim().length() < 2)
            throw new IllegalArgumentException("Ime mora imati bar 2 karaktera.");
        this.ime = ime.trim();
    }

    public void setBrojDresa(int brojDresa) {
        if (brojDresa < 1 || brojDresa > 99)
            throw new IllegalArgumentException("Broj dresa mora biti između 1 i 99.");
        this.brojDresa = brojDresa;
    }

    public void setStarost(int starost) {
        if (starost < 14 || starost > 45)
            throw new IllegalArgumentException("Starost mora biti između 14 i 45.");
        this.starost = starost;
    }

    public void setVisina(int visina) {
        if (visina < 150 || visina > 220)
            throw new IllegalArgumentException("Visina mora biti između 150 i 220 cm.");
        this.visina = visina;
    }

    public void setOsnovnaPlata(double osnovnaPlata) {
        if (osnovnaPlata <= 0)
            throw new IllegalArgumentException("Plata mora biti veća od 0.");
        this.osnovnaPlata = osnovnaPlata;
    }

    public void dodajPoen() { poeni++; }
    public void dodajAs() { asovi++; }
    public void dodajBlok() { blokovi++; }
    public void odigrajUtakmicu() { odigraneUtakmice++; }

    public abstract String getPozicija();

    /** Koeficijent plate zavisi od pozicije. */
    public abstract double getKoeficijentPlate();

    public double izracunajPlatu() {
        return osnovnaPlata * getKoeficijentPlate();
    }

    @Override
    public String toString() {
        return String.format("#%d %s (%s), %d god, %d cm | utakmica: %d, poena: %d, asova: %d, blokova: %d | ocena: %.1f | plata: %.0f EUR",
                brojDresa, ime, getPozicija(), starost, visina, odigraneUtakmice, poeni, asovi, blokovi,
                izracunajOcenu(), izracunajPlatu());
    }
}
