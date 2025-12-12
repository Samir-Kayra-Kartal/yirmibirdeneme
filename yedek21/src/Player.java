import java.util.ArrayList;

public class Player {
    private String ad;
    private ArrayList<Kart> el;

    public Player(String ad) {
        this.ad = ad;
        this.el = new ArrayList<>();
    }

    public String getAd() {
        return ad;
    }

    public void kartAl(Kart kart) {
        el.add(kart);
    }

    // Elin toplam değerini hesaplar (As mantığı burada)
    public int getDeger() {
        int deger = 0;
        int asSayisi = 0;

        for (Kart kart : el) {
            deger += kart.getDeger();
            if (kart.isAs()) {
                asSayisi++;
            }
        }

        // Değer 21'i geçerse As'ları 11'den 1'e düşür
        while (deger > 21 && asSayisi > 0) {
            deger -= 10;
            asSayisi--;
        }
        return deger;
    }

    // Elini ekrana yazdırır
    public void eliGoster(boolean ilkKartKapali) {
        System.out.print(ad + " eli (Değer: " + (ilkKartKapali ? "?" : getDeger()) + "): ");

        for (int i = 0; i < el.size(); i++) {
            if (i == 1 && ilkKartKapali) {
                System.out.print("[KAPALI KART]");
            } else {
                System.out.print(el.get(i).toString());
            }
            if (i < el.size() - 1) {
                System.out.print(" - ");
            }
        }
        System.out.println();
    }

    // Elindeki kartları temizler (Yeni Tur için)
    public void eliTemizle() {
        el.clear();
    }
}
