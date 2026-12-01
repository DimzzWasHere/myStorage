package latihanSmster1.Sorting;
import java.util.Scanner;

public class mergeSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ukuran Array: ");
        int N = scanner.nextInt();
        scanner.nextLine();
        int[] larik = new int[N];
        
        inputArray(larik, N);

        mergeConNaik(larik, 0, N-1);

        outputArray(larik, N-1);

        scanner.close();
    }

    public static void inputArray(int[] larik, int N){
        Scanner scanner = new Scanner(System.in);
        int i=0;
        do{
            System.out.println("Masukkan nilai ke- "+ (i+1));
            larik[i]=scanner.nextInt();
            i++;
        }while(i < N);
        scanner.close();
    }

    public static void outputArray(int[] larik, int N){
        for (int k = 0; k <= N; k++){
            System.out.print(larik[k]+",");
        }
    }

    public static void mergeConNaik(int[] larik, int kiri, int kanan){
        int tengah=0;
        if(kiri < kanan){
            tengah = (kiri+kanan) / 2;
            mergeConNaik(larik, kiri, tengah);
            mergeConNaik(larik, tengah + 1, kanan);
            mergeNaik(larik, kiri, tengah, kanan);
        }
    }

    public static void mergeNaik(int[] larik, int kiri, int tengah, int kanan){
        int i, j , k;
        int[] temp = new int[larik.length];

        i = kiri;
        j = tengah + 1;
        k = kiri;

        while((i <= tengah) && (j <= kanan)){
            if(larik[i] <= larik[j]){
                temp[k] = larik[i];
                i++;
            }else{
                temp[k] = larik[j];
                j++;
            }
            k++;
        }

        while(i<=tengah){
            temp[k] = larik[i];
            i++;
            k++;
        }

        while(j<=kanan){
            temp[k]= larik[j];
            j++;
            k++;
        }

        for(k=kiri; k <= kanan ;k++){
                larik[k] = temp[k];
        }
    }
}