public class Srednjakinja extends Odbojkasica {
    public Srednjakinja(String ime, int brojDresa, int starost, int visina, double osnovnaPlata) {
        super(ime, brojDresa, starost, visina, osnovnaPlata);
    }

    @Override public String getPozicija() { return "Srednja blokerka"; }
    @Override public double getKoeficijentPlate() { return 1.2; }

    @Override
    public double izracunajOcenu() {
        return getPoeni() * 1.2 + getBlokovi() * 2.5 + getAsovi();
    }
}
