public class Smecerka extends Odbojkasica {
    public Smecerka(String ime, int brojDresa, int starost, int visina, double osnovnaPlata) {
        super(ime, brojDresa, starost, visina, osnovnaPlata);
    }

    @Override public String getPozicija() { return "Smečerka"; }
    @Override public double getKoeficijentPlate() { return 1.5; }

    @Override
    public double izracunajOcenu() {
        return getPoeni() * 1.5 + getAsovi() * 2.0 + getBlokovi();
    }
}
