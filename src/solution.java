import java.util.Random;
import java.util.Scanner;

public class solution {

    public static void main(String[] args) {

        String cumleString = "taş kağıt makas oyununa hoşgeldiniz.";
        System.out.println(cumleString.toUpperCase());
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] secenekler = { "taş", "kağıt", "makas" };
        int kullaniciskor = 0;
        int robotskor = 0;

        while (kullaniciskor < 5 && robotskor < 5) {

            System.out.println("Lütfen belirtilen seçeneklerden seçim yapınız. ==>  (taş/kağıt/makas)");

            String user = scanner.nextLine().toLowerCase();

            if (!user.equals("taş") && !user.equals("kağıt") && !user.equals("makas")) {
                System.out.println("Geçersiz Giriş.");
                continue;
            }

            String robot = secenekler[random.nextInt(3)];
            System.out.println("Robot seçimi: " + robot);

            if (user.equals(robot)) {
                System.out.println("Berabere");
            } else if (user.equals("taş") && robot.equals("makas") 
                    || user.equals("kağıt") && robot.equals("taş")
                    || user.equals("makas") && robot.equals("kağıt")) {

                System.out.println("Kazandınız...");
                kullaniciskor++;
            } else {
                System.out.println("Robot kazandı.");
                robotskor++;
            }

            // ✅ Her adım sonunda skor ekrana yazdırılıyor
            System.out.println("Skor: Siz " + kullaniciskor + " - " + robotskor + " Robot");

            System.out.println("-------------------------------------------------------");
        }

        if (kullaniciskor == 5) {
            System.out.println("Tebrikler kazandınız! Skorunuz ==> " + kullaniciskor);
            System.out.println("Robotun skoru: " + robotskor);
        } else {
            System.out.println("Robot Kazandı, üzgünüm.");
            System.out.println("Son skor: " + kullaniciskor + " - " + robotskor);
        }
        scanner.close();
    }
}
