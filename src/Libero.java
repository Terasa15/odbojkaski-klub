public class Libero extends Odbojkasica {
    private int odbrane;

    public Libero(String ime, int brojDresa, int starost, int visina, double osnovnaPlata) {
        super(ime, brojDresa, starost, visina, osnovnaPlata);
    }

    public int getOdbrane() { return odbrane; }
    public void dodajOdbranu() { odbrane++; }

    @Override public String getPozicija() { return "Libero"; }
    @Override public double getKoeficijentPlate() { return 1.0; }

    @Override
    public double izracunajOcenu() {
        return odbrane * 0.8;
    }
}
