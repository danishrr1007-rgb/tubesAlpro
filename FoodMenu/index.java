import java.util.Scanner;

public class index{
    public static void main(String[] args){
        System.out.print("\033[H\033[2J");
        Scanner input = new Scanner(System.in);
        String[][] menu = new String[100][4];
        int[] order = new int[100];
        int[] quantity = new int[100];
        int n = 0, in = 0, orders = 0;
        //variable n merupakan banyak entry pada array menu
        //order nyimpan index menu yang dipesan (berbeda dengan orders, yang merupakan banyaknya pesanan), quantity untuk kuantitas per pesanan
        //order dan quantity tidak disatukan dalam satu array dua dimensi karena order akan dipakai untuk menampilkan pesanan dengan algoritma yang mirip dengan method tampilPesanan

        boolean isiDataAwal = true; //isi true untuk mengisi array menu dengan 5 menu awalan
        Methods.startingMenu(menu, isiDataAwal); if (isiDataAwal) {n = 6;}

        //interface
        do{ 
            System.out.printf("\n\nSistem Manajemen Pemesanan Makanan\n\nPilih Opsi:\n\n");
            System.out.printf("1.\tTambah Menu\n2.\tEdit Menu\n3.\tHapus Menu\n4.\tCari Menu\n5.\tTampilkan Menu\n6.\tUrutkan Menu Berdasarkan Harga\n7.\tUrutkan Menu Berdasarkan Nama\n8.\tPesan Menu\n9.\tTampilkan Pesanan\n10.\tKeluar\n\n");
            System.out.print("Opsi: ");
            in = input.nextInt(); //input opsi
            input.nextLine();
            System.out.printf("\n\n");

            switch (in) {
                case 1:
                    n = Methods.tambahMenu(menu, n);
                    break;
                case 2:
                    Methods.editMenu(menu, n);
                    break;
                case 3:
                    n = Methods.hapusMenu(menu, n);
                    break;
                case 4:
                    Methods.cariMenu(menu, n);
                    break;
                case 5:
                    Methods.cls();  //procedure cls gunanya untuk format interface (otomatis 'enter' layar agar lebih rapih)
                    System.out.printf("\n\nSistem Manajemen Pemesanan Makanan");
                    Methods.tampilMenu(menu, n);
                    System.out.printf("\n\nKembali (Enter) ");
                    input.nextLine();
                    Methods.cls();
                    break;
                case 6:
                    System.out.printf("1. Dari harga terendah\n2. Dari harga tertinggi\n0. Kembali\n\n");
                    System.out.print("Opsi: ");
                    int uh = input.nextInt();
                    input.nextLine();
                    switch (uh) {
                        case 0:
                            break;
                        case 1:
                            Methods.urutHargaNaik(menu, n);
                            break;
                        case 2:
                            Methods.urutHargaTurun(menu, n);
                            break;
                        default:
                            System.out.println("Input diluar pilihan yang disediakan.");
                            System.out.printf("\nKembali (Enter) ");
                            input.nextLine();
                    }
                    break;
                case 7:
                    System.out.printf("1. Dari A\n2. Dari Z\n0. Kembali\n\n");
                    System.out.print("Opsi: ");
                    int un = input.nextInt();
                    input.nextLine();
                    switch (un) {
                        case 0:
                            break;
                        case 1:
                            Methods.urutNamaNaik(menu, n);
                            break;
                        case 2:
                            Methods.urutNamaTurun(menu, n);
                            break;
                        default:
                            System.out.println("Input diluar pilihan yang disediakan.");
                            System.out.printf("\nKembali (Enter) ");
                            input.nextLine();
                    }
                    break;
                case 8:
                    orders = Methods.pesanMenu(menu, order, quantity, n, orders);
                    break;
                case 9:
                    orders = Methods.tampilPesanan(menu, order, quantity, n, orders);
                    break;
                case 10:
                    break;
                default:
                    System.out.println("Input diluar pilihan yang disediakan.");
                    System.out.printf("\nKembali (Enter) ");
                    input.nextLine();
                    
            }
            Methods.cls();
        } while(in!=10);  //looping akan selesai setelah input in == 10 (aplikasi ditutup)
    }

    
}
