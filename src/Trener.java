public class Trener {
    private String ime;
    private String licenca;
    private int staz;

    public Trener(String ime, String licenca, int staz) {
        setIme(ime);
        setLicenca(licenca);
        setStaz(staz);
    }

    public String getIme() { return ime; }
    public String getLicenca() { return licenca; }
    public int getStaz() { return staz; }

    public void setIme(String ime) {
        if (ime == null || ime.trim().length() < 2)
            throw new IllegalArgumentException("Ime trenera mora imati bar 2 karaktera.");
        this.ime = ime.trim();
    }

    public void setLicenca(String licenca) {
        if (licenca == null || licenca.trim().isEmpty())
            throw new IllegalArgumentException("Licenca je obavezna.");
        this.licenca = licenca.trim();
    }

    public void setStaz(int staz) {
        if (staz < 0 || staz > 50)
            throw new IllegalArgumentException("Staž mora biti između 0 i 50.");
        this.staz = staz;
    }

    @Override
    public String toString() {
        return "Trener " + ime + " (licenca " + licenca + ", staž " + staz + " god)";
    }
}
