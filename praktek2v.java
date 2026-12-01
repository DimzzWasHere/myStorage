import java.util.Scanner;
public class praktek2v {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("---PROGRAM PEMESANAN HOTEL---");
        System.out.print("Masukkan jummlah pemesanan kamar: ");
        int noUrut = scanner.nextInt();
        scanner.nextLine();
        String[] namaTamu_003 = new String[noUrut];
        int[] tipeKamar_003 = new int[noUrut];
        int[] lamaInap_003 = new int[noUrut];
        int[] tarif_003 = new int[noUrut];
        String[] jenis_003 = new String[noUrut];

        InputData(noUrut, namaTamu_003, tipeKamar_003, lamaInap_003, tarif_003, jenis_003);

        outputData(noUrut, namaTamu_003, tipeKamar_003, lamaInap_003, tarif_003, jenis_003);
        scanner.close();
    }
    public static void InputData(int noUrut,String[] namaTamu, int[] tipeKamar, int[] lamaInap, int[] tarif, String[] jenis){
        Scanner scanner = new Scanner(System.in);
        int i=0;
        do{
            System.out.println("DATA TAMU KE-"+(i+1));
            System.out.println("Masukkan nama tamu: ");
            namaTamu[i]=scanner.nextLine();
            System.out.println("Masukkan tipe kamar: ");
            tipeKamar[i]=scanner.nextInt();
            int data1_003 = tipeKamar[i];
            tarif[i]=tarif(data1_003);
            jenis[i]=jenis(data1_003);
            System.out.println("Masukkan lama menginap: ");
            lamaInap[i]=scanner.nextInt();
            scanner.nextLine();
            i++;
        }while(i < noUrut);
        scanner.close();
    }

    private static int tarif(int data1_003){
        int tarif_003 = 0;
        if(data1_003==1){
            tarif_003=300000;
        }else if(data1_003==2){
            tarif_003=500000;
        }else if(data1_003==3){
            tarif_003=800000;
        }else{
            tarif_003=0;
        }
        return tarif_003;
    }

    private static String jenis(int data1_003){
        String jenis_003;
        if(data1_003==1){
            jenis_003="Standard";
        }else if(data1_003==2){
            jenis_003="Deluxe";
        }else if(data1_003==3){
            jenis_003="Suite";
        }else{
            jenis_003="Kamar tidak valid";
        }
        return jenis_003;
    }

    public static void outputData(int noUrut, String[] namaTamu, int[] tipeKamar, int[] lamaInap, int[] tarif, String[] jenis){
        int i=0;
        do{
            System.out.println("===DATA TAMU KE-"+(i+1)+"===");
            System.out.println("Nama tamu: "+namaTamu[i]);
            System.out.println("Tipe kamar (1/2/3): "+tipeKamar[i]);
            System.out.println("Jenis kamar: "+jenis[i]);
            System.out.println("Lama menginap: "+lamaInap[i]);
            int totalBiaya = tarif[i]*lamaInap[i];
            System.out.println("Total biaya: "+totalBiaya);
            i++;
        }while(i < noUrut);
    }
}

