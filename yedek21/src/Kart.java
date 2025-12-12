public class Kart {
    private String ad; // Örn: "Maça As", "Kupa On"
    private int deger;

    public Kart(String ad, int deger) {
        this.ad = ad;
        this.deger = deger;
    }

    public int getDeger() {
        return deger;
    }


    public boolean isAs() {
        return ad.contains("As");
    }

    @Override
    public String toString() {
        return "[" + ad + "] (" + deger + ")";
    }
}
