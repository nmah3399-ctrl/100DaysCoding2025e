import java.util.Scanner;

public class Day74 {

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        int pilih;
        
        do{
            System.out.println("= menu =");
            System.out.println("1. januari");
            System.out.println("2. februari");
            System.out.println("3. maret");
            System.out.println("4. keluar");
            System.out.print("Pilih: ");
            pilih = n.nextInt();
        switch (pilih){
            case 1:
                System.out.println("bulan januari");
                break;
            case 2:
                System.out.println("bulan februari");
                break;
            case 3:
                System.out.println("bulan maret");
                break;
            case 4:
                System.out.println("program selesai");
                break;
            default:
                System.out.println("tidak ada"); 
        }
        } while(pilih != 4);
    }
    }
    
