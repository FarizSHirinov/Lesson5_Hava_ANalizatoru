import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String [] days = {"Bazar ertesi", "Cersenbe axsami", "Cersenbe", "Cume axsami", "Cume", "Senbe", "Bazar gunu"};
        double[] temperatures = {20.0, 21.5, 24.0, 19.5, 22.0, 25.0, 23.0};
        double sum = 0;
        double maxTemp = temperatures[0];

        for ( int i = 0; i < temperatures.length; i++) {
            maxTemp = temperatures[i];                    // cari temperaturu yeni deyisene yazmaq
            sum += temperatures[i];

            if (temperatures[i] > maxTemp) {                    // cari temperatur evvelkindən boyukdurse – en boyuyu yenile.
                maxTemp = temperatures[i];
            }
        }


        double average = sum / temperatures.length;               // orta tempereturun hesablanmasi

        System.out.println("\n Gun nomresini daxiledn (1-7) ");
        int dayNumber = sc.nextInt();

        System.out.println("Temperaturlar: [20.0, 21.5, 24.0, 19.5, 22.0, 25.0, 23.0]");
        System.out.println("Həftəlik orta temperatur: " + average);
        System.out.println("Ən yüksək temperatur: " + maxTemp);


        if (dayNumber >=1 && dayNumber <=7) {
            int num = dayNumber - 1;
            System.out.println("Secilen gun: " + days[num]);
            System.out.println("Temperatur: " + temperatures[num] + " " + "derece");
        } else {
            System.out.println("Yanlış gün nömrəsi daxil etdiniz! (1-7 daxil edin)");
        }
    }
}