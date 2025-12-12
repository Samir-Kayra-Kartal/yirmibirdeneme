import java.util.Scanner;

public class Oyun {
    private Deck deste;
    private Player oyuncu;
    private Player kasa;
    private Scanner scanner;

    public Oyun() {
        scanner = new Scanner(System.in);
        System.out.println("Blackjack'e Hoş Geldiniz!");
    }

    public void baslat() {
        deste = new Deck();
        oyuncu = new Player("Oyuncu");
        kasa = new Player("Krupiye");

        // Kartları dağıt
        oyuncu.kartAl(deste.kartCek());
        kasa.kartAl(deste.kartCek());
        oyuncu.kartAl(deste.kartCek());
        kasa.kartAl(deste.kartCek());

        // Başlangıç durumunu göster
        kasa.eliGoster(true); // Krupiye'nin ilk kartı kapalı
        oyuncu.eliGoster(false);

        // Oyuncu Sırası
        oyuncuOyna();

        // Krupiye Sırası
        if (oyuncu.getDeger() <= 21) {
            krupiyeOyna();
        }

        // Sonucu Belirle
        sonucuYazdir();
    }

    private void oyuncuOyna() {
        while (oyuncu.getDeger() < 21) {
            System.out.print("Kart Çek (Ç) veya Dur (D): ");
            String secim = scanner.nextLine().toUpperCase();

            if (secim.equals("Ç")) {
                oyuncu.kartAl(deste.kartCek());
                oyuncu.eliGoster(false);
                if (oyuncu.getDeger() > 21) {
                    System.out.println("Oyuncu Yandı! (" + oyuncu.getDeger() + ")");
                    break;
                }
            } else if (secim.equals("D")) {
                break;
            } else {
                System.out.println("Geçersiz giriş. Lütfen Ç veya D girin.");
            }
        }
    }

    private void krupiyeOyna() {
        System.out.println("\n--- Krupiye Sırası ---");
        kasa.eliGoster(false); // Kapalı kartı aç

        // Kasa 17'nin altına kart çekmeye devam eder
        while (kasa.getDeger() < 17) {
            System.out.println("Kasa Kart İstiyor...");
            kasa.kartAl(deste.kartCek());
            kasa.eliGoster(false);
            if (kasa.getDeger() > 21) {
                System.out.println("Krupiye Yandı! (" + kasa.getDeger() + ")");
                break;
            }
        }
        System.out.println("Krupiye Durdu.");
    }

    private void sonucuYazdir() {
        int oyuncuPuan = oyuncu.getDeger();
        int kasaPuan = kasa.getDeger();

        System.out.println("\n--- SONUÇLAR ---");
        System.out.println("Oyuncu Puanı: " + oyuncuPuan);
        System.out.println("Krupiye Puanı: " + kasaPuan);

        if (oyuncuPuan > 21) {
            System.out.println("OYUNCU YANDI. KRUPİYE KAZANDI.");
        } else if (kasaPuan > 21) {
            System.out.println("KRUPİYE YANDI. OYUNCU KAZANDI!");
        } else if (oyuncuPuan > kasaPuan) {
            System.out.println("OYUNCU KAZANDI!");
        } else if (oyuncuPuan < kasaPuan) {
            System.out.println("KRUPİYE KAZANDI.");
        } else {
            System.out.println("BERABERE");
        }
    }

    public static void main(String[] args) {
        Oyun oyun = new Oyun();
        oyun.baslat();
    }
}