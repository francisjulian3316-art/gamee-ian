import java.util.Scanner;

public class arenaPertarungan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        musuh[] gelombangMonster = new musuh[3];
        gelombangMonster[0] = new slime();
        gelombangMonster[1] = new naga();
        gelombangMonster[2] = new zombi();

        System.out.println("===========================");
        System.out.println("selamat datang di arena rpg");
        System.out.println("===========================\n");

        boolean isBermain = true;

        while (isBermain) {
            System.out.println(" pilihan monster ");

            for (int i = 0; i < gelombangMonster.length; i++) {
                System.out.println((i + 1) + "."
                        + gelombangMonster[i].namaMusuh + "(hp :"
                        + gelombangMonster[i].healthPoint + ")");
            }
            System.out.println("4.kabur dari pertarungan :");
            System.out.println("pilih target monster yang mau diserang (1/2/3) atau 4 untuk surend :");

            int pilihanTarget = input.nextInt();

            if (pilihanTarget == 4) {
                System.out.println("anda surend");
                isBermain = false;
                continue;
            }

            if (pilihanTarget < 1 || pilihanTarget > 3) {
                System.out.println("pilihan tidak valid! anda membuang pilihan");
            } else {
                System.out.println("masukan kukuatan serangan anda(10 - 100)");
                int power = input.nextInt();

                System.out.println("\n>>> hasil serangan anda <<<");
                int indeksMonster = pilihanTarget - 1;
                gelombangMonster[indeksMonster].terimaDamage(power);
            }

            System.out.println("\n>>> giliran balasan monster <<<");
            // semua monster akan menyerang
            for (int i = 0; i < gelombangMonster.length; i++) {
                if (gelombangMonster[i].healthPoint > 0) {
                    gelombangMonster[i] .Bersuara();
                    gelombangMonster[i] .Serangpemain();
                    
                } else {
                    System.out.println(gelombangMonster[i].namaMusuh + "sudah mati dan tidak bisa menyerang.");
                }
            }
            System.out.println("---");

        }
        input.close();
        System.out.println("permainan berakhri");

    }

}
