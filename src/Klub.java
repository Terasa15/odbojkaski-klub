import java.util.ArrayList;
import java.util.List;

public class Klub {
    private static final int MAX_IGRACICA = 14;

    private final String naziv;
    private Trener trener;
    private final List<Odbojkasica> igracice = new ArrayList<>();
    private final List<Utakmica> utakmice = new ArrayList<>();

    public Klub(String naziv) {
        if (naziv == null || naziv.trim().isEmpty())
            throw new IllegalArgumentException("Naziv ne sme biti prazan.");
        this.naziv = naziv.trim();
    }

    public String getNaziv() { return naziv; }
    public Trener getTrener() { return trener; }
    public void setTrener(Trener trener) { this.trener = trener; }
    public List<Odbojkasica> getIgracice() { return igracice; }
    public List<Utakmica> getUtakmice() { return utakmice; }

    public void dodajIgracicu(Odbojkasica o) {
        if (o == null) throw new IllegalArgumentException("Igračica je obavezna.");
        if (igracice.size() >= MAX_IGRACICA)
            throw new IllegalStateException("Klub već ima " + MAX_IGRACICA + " igračica.");
        for (Odbojkasica postojeca : igracice)
            if (postojeca.getBrojDresa() == o.getBrojDresa())
                throw new IllegalArgumentException("Broj dresa " + o.getBrojDresa() + " je zauzet.");
        igracice.add(o);
    }

    public Odbojkasica nadjiIgracicu(int brojDresa) {
        for (Odbojkasica o : igracice) if (o.getBrojDresa() == brojDresa) return o;
        throw new IllegalArgumentException("Igračica sa brojem " + brojDresa + " ne postoji.");
    }

    public void otpusti(int brojDresa) {
        igracice.remove(nadjiIgracicu(brojDresa));
    }

    public void odigrajUtakmicu(Utakmica u) {
        for (Odbojkasica o : igracice) o.odigrajUtakmicu();
        utakmice.add(u);
    }

    public Odbojkasica najboljaIgracica() {
        if (igracice.isEmpty()) throw new IllegalStateException("Klub nema igračica.");
        Odbojkasica najbolja = igracice.get(0);
        for (Odbojkasica o : igracice)
            if (o.izracunajOcenu() > najbolja.izracunajOcenu()) najbolja = o;
        return najbolja;
    }

    public double ukupnaMesecnaPlata() {
        double suma = 0;
        for (Odbojkasica o : igracice) suma += o.izracunajPlatu();
        return suma;
    }

    public int brojPobeda() {
        int n = 0;
        for (Utakmica u : utakmice) if (u.isPobeda()) n++;
        return n;
    }

    public int brojPoraza() { return utakmice.size() - brojPobeda(); }
}
