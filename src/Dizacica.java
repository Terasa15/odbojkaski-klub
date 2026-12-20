public class Dizacica extends Odbojkasica {
    private int uspesnaDizanja;

    public Dizacica(String ime, int brojDresa, int starost, int visina, double osnovnaPlata) {
        super(ime, brojDresa, starost, visina, osnovnaPlata);
    }

    public int getUspesnaDizanja() { return uspesnaDizanja; }
    public void dodajDizanje() { uspesnaDizanja++; }

    @Override public String getPozicija() { return "Dizačica"; }
    @Override public double getKoeficijentPlate() { return 1.3; }

    @Override
    public double izracunajOcenu() {
        return uspesnaDizanja * 0.3 + getPoeni() + getAsovi() * 2.0;
    }
}
