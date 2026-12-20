public class Utakmica {
    private final String protivnik;
    private final int osvojeniSetovi;
    private final int izgubljeniSetovi;

    /** Odbojkaška utakmica se igra do 3 dobijena seta. */
    public Utakmica(String protivnik, int osvojeniSetovi, int izgubljeniSetovi) {
        if (protivnik == null || protivnik.trim().isEmpty())
            throw new IllegalArgumentException("Protivnik ne sme biti prazan.");
        boolean pobeda = osvojeniSetovi == 3 && izgubljeniSetovi >= 0 && izgubljeniSetovi <= 2;
        boolean poraz = izgubljeniSetovi == 3 && osvojeniSetovi >= 0 && osvojeniSetovi <= 2;
        if (!pobeda && !poraz)
            throw new IllegalArgumentException("Neispravan rezultat: jedan tim mora imati 3 seta, drugi 0-2.");
        this.protivnik = protivnik.trim();
        this.osvojeniSetovi = osvojeniSetovi;
        this.izgubljeniSetovi = izgubljeniSetovi;
    }

    public String getProtivnik() { return protivnik; }
    public int getOsvojeniSetovi() { return osvojeniSetovi; }
    public int getIzgubljeniSetovi() { return izgubljeniSetovi; }
    public boolean isPobeda() { return osvojeniSetovi == 3; }

    @Override
    public String toString() {
        return "vs " + protivnik + " " + osvojeniSetovi + ":" + izgubljeniSetovi
                + (isPobeda() ? " (POBEDA)" : " (PORAZ)");
    }
}
