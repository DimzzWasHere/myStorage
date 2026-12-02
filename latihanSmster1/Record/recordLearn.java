package latihanSmster1.Record;
import java.util.Scanner;

public class recordLearn {
    public static void main(String[] args) {
        record Mahasiswa(String nama, String nim, int umur){};
        Scanner inputInt = new Scanner(System.in);
        Scanner inputString = new Scanner(System.in);
        int jmlData=0;

        System.out.print("Masukkan jumlah data: ");
        jmlData = inputInt.nextInt();
        String namaMhs="";
        String nimMhs="";
        int umurMhs=0;
        int i=0;
        Mahasiswa[] mhs = new Mahasiswa[jmlData];

        while (i<jmlData){
            System.out.println("Masukkan nama mahasiswa ke-"+(i+1)+": ");
            namaMhs=inputString.nextLine();
            System.out.println("Masukkan nim mahasiswa ke-"+(i+1)+": ");
            nimMhs=inputString.nextLine();
            System.out.println("Masukkan umur mahasiswa ke-"+(i+1)+": ");
            umurMhs=inputInt.nextInt();
            mhs [i] = new Mahasiswa(namaMhs, nimMhs, umurMhs);
            i++;
        }

        System.out.println();
        System.out.println("====================");
        System.out.println("===DATA MAHASISWA===");
        System.out.println("====================");
        for (int k=0; k < jmlData; k++){
            System.out.println("Data Nama Mahasiswa ke-"+(k+1)+": "+mhs[k].nama());
            System.out.println("Data NIM Mahasiswa ke-"+(k+1)+": "+mhs[k].nim());
            System.out.println("Data Umur Mahasiswa ke-"+(k+1)+": "+mhs[k].umur());
            System.out.println("====================");
        }

        inputInt.close();
        inputString.close();
    }
}
