import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {
    private ArrayList<Kart> kartlar;

    public Deck() {
        kartlar = new ArrayList<>();
        String[] r = {"As", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Vale", "Kız", "Papaz"};
        int[] v = {11, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10};
        String[] s = {"Kupa", "Maça", "Karo", "Sinek"};

        // 52 Kartı oluştur
        for (String suit : s) {
            for (int i = 0; i < r.length; i++) {
                kartlar.add(new Kart(suit + " " + r[i], v[i]));
            }
        }

        karistir();
    }

    public void karistir() {
        Collections.shuffle(kartlar, new Random());
    }

    public Kart kartCek() {
        if (kartlar.isEmpty()) {
            System.out.println("Deste bitti. Oyun bitti.");
            return null;
        }
        return kartlar.remove(0);
    }
}


