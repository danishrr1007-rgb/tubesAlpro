
import java.util.Scanner;

//method-method dipisah dalam file baru untuk memudahkan membaca kode
public class Methods{
    
    //procedure cls gunanya untuk format interface (otomatis 'enter' layar agar lebih rapih)
    public static void cls(){
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    //startingMenu mengisi array dari awal dengan 6 menu pertama
    //fitur ini bisa dimatikan dengan mengisi 'false' pada line 15 index.java
    public static String[][] startingMenu(String[][] menu, boolean z){
        if (z) {    //mengecek kebenaran z (boolean isiDataAwal pada index.java)
            menu[0][0] = "Ayam Bakar";      menu[0][1] = "Makanan"; menu[0][2] = "20000"; menu[0][3] = "Main Course";
            menu[1][0] = "Bakso";           menu[1][1] = "Makanan"; menu[1][2] = "15000"; menu[1][3] = "Main Course";
            menu[2][0] = "Mie Goreng";      menu[2][1] = "Makanan"; menu[2][2] = "12000"; menu[2][3] = "Main Course";
            menu[3][0] = "Nasi Goreng";     menu[3][1] = "Makanan"; menu[3][2] = "15000"; menu[3][3] = "Main Course";
            menu[4][0] = "Sate Ayam";       menu[4][1] = "Makanan"; menu[4][2] = "15000"; menu[4][3] = "Snack";
            menu[5][0] = "Sate Kambing";    menu[5][1] = "Makanan"; menu[5][2] = "17000"; menu[5][3] = "Snack";
        }
        return menu;
    }

    public static boolean namaSudahAda(String[][] menu, int n, String nama, int kecuali){
    for (int i = 0; i < n; i++) {
        if (i != kecuali && menu[i][0].equalsIgnoreCase(nama)) {
            return true;
        }
    }
    return false;
}
    //tambahMenu berguna untuk menambah menu
    //mengembalikan nilai n (banyak data menu dalam array)
    public static int tambahMenu(String[][] menu, int n){
        Scanner input = new Scanner(System.in);

        cls();
        System.out.printf("\n\nSistem Manajemen Pemesanan Makanan");

        System.out.printf("\n\nBanyak menu yang akan ditambah (0 untuk kembali): ");
        int m = input.nextInt(); input.nextLine();

        //mengisi array menu
        for (int i = 0; i < m; i++) {  
            String nama;
while (true) {
    System.out.printf("\nNama (ketik 'cancel' untuk kembali): ");
    nama = input.nextLine().trim(); //buang spasi di awal dan akhir

    if (nama.equalsIgnoreCase("cancel")) {
        cls();
        return n;
    } else if (nama.isEmpty()) {
        System.out.println("Nama tidak boleh kosong.");
    } else if (namaSudahAda(menu, n, nama, -1)) {
        System.out.println("Menu dengan nama tersebut sudah ada.");
    } else {
        break;
    }
}
menu[n][0] = nama;
            int doStopper = 1;
            do {
                System.out.printf("\nJenis: \n1. Makanan\n2. Minuman\n3. Lainnya\n\nOpsi: ");        
                int jenis = input.nextInt();
                input.nextLine();
                switch (jenis) {
                    case 1:
                        menu[n][1] = "Makanan";
                        doStopper = 0;
                        break;
                    case 2:
                        menu[n][1] = "Minuman";
                        doStopper = 0;
                        break;
                    case 3:
                        menu[n][1] = "Lainnya";
                        doStopper = 0;
                        break;
                    default:
                        System.out.println("Input diluar pilihan yang disediakan.");
                        System.out.printf("\nKembali (Enter) ");
                        input.nextLine();
                        cls();
                }
            } while (doStopper == 1);
            System.out.printf("\nHarga: ");        
            menu[n][2] = input.nextLine();
            doStopper = 1;
            do {
                System.out.printf("\nKategori: \n1. Main Course\n2. Snack\n3. Coffee\n4. Beverages\n5. Others\n\nOpsi: ");        
                int kateg = input.nextInt();
                input.nextLine();
                switch (kateg) {
                    case 1:
                        menu[n][3] = "Main Course";
                        doStopper = 0;
                        break;
                    case 2:
                        menu[n][3] = "Snack";
                        doStopper = 0;
                        break;
                    case 3:
                        menu[n][3] = "Coffee";
                        doStopper = 0;
                        break;
                    case 4:
                        menu[n][3] = "Beverages";
                        doStopper = 0;
                        break;
                    case 5:
                        menu[n][3] = "Others";
                        doStopper = 0;
                        break;
                    
                    default:
                        System.out.println("Input diluar pilihan yang disediakan.");
                        System.out.printf("\nKembali (Enter) ");
                        input.nextLine();
                        cls();
                }
            } while (doStopper == 1);
            n++;
            cls();
            System.out.printf("\n\n");
        }

        return n; 
    }
    
    //tampilMenu menampilkan menu
    public static void tampilMenu(String[][] menu, int n){
        Scanner input = new Scanner(System.in);

        if (menu==null) {
            System.out.printf("Menu masih kosong. Isi dengan pilihan '1'.");
        } else {
            System.out.printf("\n\n\n");
            System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
            System.out.printf("| Index | %-16s| %-16s| %-16s| %-16s|\n", "Nama", "Jenis", "Harga","Kategori");
            System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
            for (int i = 0; i < n; i++) {       
                System.out.printf("| %-6s|  ", i+1);
                for (int j = 0; j < 4; j++) {      
                    System.out.printf("%-15s|  ", menu[i][j]); //ngeprint menu berdasarkan increment i dan j
                }
                System.out.println();
            }
            System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
        } 
    }

    //editMenu ngedit isi menu yang udah ada
    public static void editMenu(String[][] menu, int n) {
        Scanner input = new Scanner(System.in);
        cls();
        System.out.printf("\n\nSistem Manajemen Pemesanan Makanan");
        tampilMenu(menu, n);

        System.out.printf("\nIndex menu yang ingin diganti (0 untuk kembali): ");
        int x = input.nextInt()-1;
        input.nextLine();
        if (x == -1) {return;} //kembali kalo input 0
        else if (x>=n) {       //error kalau lebih dari n (banyak menu)
            System.out.println("Input diluar pilihan yang disediakan.");
            System.out.printf("\nKembali (Enter) ");
            input.nextLine();
            cls();
            return;
        }
        String nama;
while (true) {
    System.out.printf("\nNama (ketik 'cancel' untuk kembali): ");
    nama = input.nextLine().trim(); //buang spasi di awal dan akhir

    if (nama.equalsIgnoreCase("cancel")) {
        cls();
        return;
    } else if (nama.isEmpty()) {
        System.out.println("Nama tidak boleh kosong.");
    } else if (namaSudahAda(menu, n, nama, x)) {
        System.out.println("Menu dengan nama tersebut sudah ada.");
    } else {
        break;
    }
}
menu[x][0] = nama;
        int doStopper = 1;
        do {
            System.out.printf("\nJenis: \n1. Makanan\n2. Minuman\n3. Lainnya\n\nOpsi: ");        
            int jenis = input.nextInt();
            input.nextLine();
            switch (jenis) {
                case 1:
                    menu[x][1] = "Makanan";
                    doStopper = 0;
                    break;
                case 2:
                    menu[x][1] = "Minuman";
                    doStopper = 0;
                    break;
                case 3:
                    menu[x][1] = "Lainnya";
                    doStopper = 0;
                    break;
                default:
                    System.out.println("Input diluar pilihan yang disediakan.");
                    System.out.printf("\nKembali (Enter) ");
                    input.nextLine();
                    cls();
            }
        } while (doStopper == 1);
        System.out.printf("\nHarga: ");        
        menu[x][2] = input.nextLine();
        doStopper = 1;
        do {
            System.out.printf("\nKategori: \n1. Main Course\n2. Snack\n3. Coffee\n4. Beverages\n5. Others\n\nOpsi: ");        
            int jenis = input.nextInt();
            input.nextLine();
            switch (jenis) {
                case 1:
                    menu[x][3] = "Main Course";
                    doStopper = 0;
                    break;
                case 2:
                    menu[x][3] = "Snack";
                    doStopper = 0;
                    break;
                case 3:
                    menu[x][3] = "Coffee";
                    doStopper = 0;
                    break;
                case 4:
                    menu[x][3] = "Beverages";
                    doStopper = 0;
                    break;
                case 5:
                    menu[x][3] = "Others";
                    doStopper = 0;
                    break;
                
                default:
                    System.out.println("Input diluar pilihan yang disediakan.");
                    System.out.printf("\nKembali (Enter) ");
                    input.nextLine();
                    cls();
            }
        } while (doStopper == 1);
    }

    //hapus menu
    //mengembalikan nilai n (banyak menu) yang sudah dikurangi
    public static int hapusMenu(String[][] menu, int n){
        Scanner input = new Scanner(System.in);
        cls();
        System.out.printf("\n\nSistem Manajemen Pemesanan Makanan");
        tampilMenu(menu, n);
        System.out.printf("\nIndex menu yang ingin dihapus (0 untuk kembali): ");
        int x = input.nextInt()-1;
        input.nextLine();
        if (x == -1) {return n;}
        else if (x>=n) {
            System.out.println("Input diluar pilihan yang disediakan.");
            System.out.printf("\nKembali (Enter) ");
            input.nextLine();
            cls();
            return n;
        }
        //menu di geser mulai dari kanannya x (index yang ingin dihapus) ke kiri 
        for (int i = x; i < n; i++) {
            menu[i][0] = menu[i+1][0];
            menu[i][1] = menu[i+1][1];
            menu[i][2] = menu[i+1][2];
            menu[i][3] = menu[i+1][3];   
        }
        n= n-1;

        return n;
    }

    //nyari menu
    //mengambil array out, yang diisi index data cocok yang didapat dari child method pencarian
    //cariMenu akan menampilkan menu cocok berdasarkan array out
    public static void cariMenu(String[][] menu, int n){
        Scanner input = new Scanner(System.in);
        cls();
        System.out.printf("\n\nSistem Manajemen Pemesanan Makanan");
        System.out.printf("\n\n\nMencari menu berdasarkan:");
        System.out.printf("\n1. Nama\n2. Jenis\n3. Kategori\n4. Budget\n0. Kembali\n\nOpsi: ");
        int x = input.nextInt(), z; int[] out = new int[n];
        input.nextLine();
        switch (x) {
            case 0:
                break;
            case 1:
                z = cariNama(menu, out, n);
                if (z==0){
                    System.out.printf("\n\nTidak ada menu bernama tersebut.");
                    System.out.printf("\n\nKembali (Enter) ");
                    input.nextLine();
                    cls();
                } else {
                    System.out.printf("\n\n");
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    System.out.printf("| Index | %-16s| %-16s| %-16s| %-16s|\n", "Nama", "Jenis", "Harga","Kategori");
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    for (int i = 0; i < z; i++) {       
                        System.out.printf("| %-6s|  ", out[i]+1);
                        for (int j = 0; j < 4; j++) {      
                            System.out.printf("%-15s|  ", menu[out[i]][j]);
                        }
                        System.out.println();
                    }
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    System.out.printf("\nKembali (Enter) ");
                    input.nextLine();
                    cls();
                }
                break;
            case 2:
                z = cariJenis(menu, out, n);
                if (z==0){
                    System.out.printf("\n\nTidak ada menu berjenis tersebut.");
                    System.out.printf("\n\nKembali (Enter) ");
                    input.nextLine();
                    cls();
                } else {
                    System.out.printf("\n\n");
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    System.out.printf("| Index | %-16s| %-16s| %-16s| %-16s|\n", "Nama", "Jenis", "Harga","Kategori");
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    for (int i = 0; i < z; i++) {       
                        System.out.printf("| %-6s|  ", out[i]+1);
                        for (int j = 0; j < 4; j++) {      
                            System.out.printf("%-15s|  ", menu[out[i]][j]);
                        }
                        System.out.println();
                    }
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    System.out.printf("\nKembali (Enter) ");
                    input.nextLine();
                    cls();
                }
                break;
            case 3:
                z = cariKategori(menu, out, n);
                if (z==0){
                    System.out.printf("\n\nTidak ada menu berkategori tersebut.");
                    System.out.printf("\n\nKembali (Enter) ");
                    input.nextLine();
                    cls();
                } else {
                    System.out.printf("\n\n");
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    System.out.printf("| Index | %-16s| %-16s| %-16s| %-16s|\n", "Nama", "Jenis", "Harga","Kategori");
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    for (int i = 0; i < z; i++) {       
                        System.out.printf("| %-6s|  ", out[i]+1);
                        for (int j = 0; j < 4; j++) {      
                            System.out.printf("%-15s|  ", menu[out[i]][j]);
                        }
                        System.out.println();
                    }
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    System.out.printf("\nKembali (Enter) ");
                    input.nextLine();
                    cls();
                }
                break;
            case 4:
                z = cariBudget(menu, out, n);
                if (z==0){
                    System.out.printf("\n\nTidak ada menu dibawah budget tersebut.");
                    System.out.printf("\n\nKembali (Enter) ");
                    input.nextLine();
                    cls();
                } else {
                    System.out.printf("\n\n");
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    System.out.printf("| Index | %-16s| %-16s| %-16s| %-16s|\n", "Nama", "Jenis", "Harga","Kategori");
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    for (int i = 0; i < z; i++) {       
                        System.out.printf("| %-6s|  ", out[i]+1);
                        for (int j = 0; j < 4; j++) {      
                            System.out.printf("%-15s|  ", menu[out[i]][j]);
                        }
                        System.out.println();
                    }
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    System.out.printf("\nKembali (Enter) ");
                    input.nextLine();
                    cls();
                }
                break;
            default:
                    System.out.println("Input diluar pilihan yang disediakan.");
                    System.out.printf("\nKembali (Enter) ");
                    input.nextLine();
                    cls();
        }

    }

    //cariNama dipanggil oleh cariMenu
    //mengembalikan array out yang sudah diisi oleh index data cocok berdasarkan nama
    public static int cariNama(String[][] menu,int[] out, int n){
        Scanner input = new Scanner(System.in);
        System.out.printf("\n\nNama: ");
        String srch = input.nextLine();
        int i = 0, j = 0;
        do { 
            if (srch.equalsIgnoreCase("cancel")) {
                return -1;
            } else if (menu[i][0].toLowerCase().contains(srch)) {
                out[j]=i;
                j++;
            }
            i++;
        } while (i < n);
        return j;
    }

    //cariJenis dipanggil oleh cariMenu
    //mengembalikan array out yang sudah diisi oleh index data cocok berdasarkan jenis
    public static int cariJenis(String[][] menu,int[] out, int n){
        Scanner input = new Scanner(System.in);
        String srch = null;
            do {
                System.out.printf("\n\nJenis: \n1. Makanan\n2. Minuman\n3. Lainnya\n\nOpsi: ");
                int jenis = input.nextInt();
                input.nextLine(); 
                switch (jenis) {
                    case 1:
                        srch = "Makanan";
                        break;
                    case 2:
                        srch = "Minuman";
                        break;
                    case 3:
                        srch = "Lainnya";
                        break;
                    default:
                        System.out.println("Input diluar pilihan yang disediakan.");
                        System.out.printf("\nKembali (Enter) ");
                        input.nextLine();
                        cls();
                }
            } while (srch==null);

        int i = 0, j = 0;
        do { 
            if (menu[i][1].equals(srch)) {
                out[j]=i;
                j++;
            }
            i++;
        } while (i < n);
        return j;
    }

    //cariKategori dipanggil oleh cariMenu
    //mengembalikan array out yang sudah diisi oleh index data cocok berdasarkan kategori
    public static int cariKategori(String[][] menu,int[] out, int n){
        Scanner input = new Scanner(System.in);
        String srch = null;
            do {
                System.out.printf("\nKategori: \n1. Main Course\n2. Snack\n3. Coffee\n4. Beverages\n5. Others\n\nOpsi: ");
                int jenis = input.nextInt();
                input.nextLine(); 
                switch (jenis) {
                    case 1:
                        srch = "Main Course";
                        break;
                    case 2:
                        srch = "Snack";
                        break;
                    case 3:
                        srch = "Coffee";
                        break;
                    case 4:
                        srch = "Beverages";
                        break;
                    case 5:
                        srch = "Others";
                        break;
                    default:
                        System.out.println("Input diluar pilihan yang disediakan.");
                        System.out.printf("\nKembali (Enter) ");
                        input.nextLine();
                        cls();
                }
            } while (srch==null);

        int i = 0, j = 0;
        do { 
            if (menu[i][3].equals(srch)) {
                out[j]=i;
                j++;
            }
            i++;
        } while (i < n);
        return j;
    }

    //cariBudget dipanggil oleh cariMenu
    //mengembalikan array out yang sudah diisi oleh index data cocok yang dibawah budget yang diinput
    public static int cariBudget(String[][] menu,int[] out, int n){
        Scanner input = new Scanner(System.in);
        System.out.printf("\n\nBudget: ");
        int srch = input.nextInt();
        input.nextLine();
        int i = 0, j = 0;
        do { 
            if (Integer.parseInt(menu[i][2]) <= srch) {
                out[j]=i;
                j++;
            }
            i++;
        } while (i < n);
        return j;
    }

    //mengurutkan harga dari termurah ke termahal
    //selection sort, kalau lebih besar, akan ditukar
    public static void urutHargaNaik(String[][] menu, int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (Integer.parseInt(menu[j][2]) > Integer.parseInt(menu[i][2])) {
                    String temp = menu[i][0];
                    menu[i][0] = menu[j][0];
                    menu[j][0] = temp;
                    
                    temp = menu[i][1];
                    menu[i][1] = menu[j][1];
                    menu[j][1] = temp;

                    temp = menu[i][2];
                    menu[i][2] = menu[j][2];
                    menu[j][2] = temp;

                    temp = menu[i][3];
                    menu[i][3] = menu[j][3];
                    menu[j][3] = temp;
                }
            }
        }
        tampilMenu(menu, n);
    }

    //mengurutkan harga dari termahal ke termurah
    //selection sort, kalau lebih kecil, akan ditukar
    public static void urutHargaTurun(String[][] menu, int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (Integer.parseInt(menu[j][2]) < Integer.parseInt(menu[i][2])) {
                    String temp = menu[i][0];
                    menu[i][0] = menu[j][0];
                    menu[j][0] = temp;
                    
                    temp = menu[i][1];
                    menu[i][1] = menu[j][1];
                    menu[j][1] = temp;

                    temp = menu[i][2];
                    menu[i][2] = menu[j][2];
                    menu[j][2] = temp;

                    temp = menu[i][3];
                    menu[i][3] = menu[j][3];
                    menu[j][3] = temp;
                }
            }
        }
        tampilMenu(menu, n);
    }

    //mengurutkan nama dari A ke Z
    //selection sort, kalau lebih duluan, akan ditukar
    public static void urutNamaNaik(String[][] menu, int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (menu[j][0].compareTo(menu[i][0]) > 0) {
                    String temp = menu[i][0];
                    menu[i][0] = menu[j][0];
                    menu[j][0] = temp;
                    
                    temp = menu[i][1];
                    menu[i][1] = menu[j][1];
                    menu[j][1] = temp;

                    temp = menu[i][2];
                    menu[i][2] = menu[j][2];
                    menu[j][2] = temp;

                    temp = menu[i][3];
                    menu[i][3] = menu[j][3];
                    menu[j][3] = temp;
                }
            }
        }
        tampilMenu(menu, n);
    }

    //mengurutkan nama dari Z ke A
    //selection sort, kalau kurang duluan, akan ditukar
    public static void urutNamaTurun(String[][] menu, int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (menu[j][0].compareTo(menu[i][0]) < 0) {
                    String temp = menu[i][0];
                    menu[i][0] = menu[j][0];
                    menu[j][0] = temp;
                    
                    temp = menu[i][1];
                    menu[i][1] = menu[j][1];
                    menu[j][1] = temp;

                    temp = menu[i][2];
                    menu[i][2] = menu[j][2];
                    menu[j][2] = temp;

                    temp = menu[i][3];
                    menu[i][3] = menu[j][3];
                    menu[j][3] = temp;
                }
            }
        }
        tampilMenu(menu, n);
    }

    //memesan menu
    //mengisi array order dengan index menu pesanan terpilih
    //mengembalikan nilai k (variable orders di index.java) yang merupakan banyaknya menu yang dipesan
    public static int pesanMenu(String[][] menu, int[] order, int[] qty, int n, int k){
        Scanner input = new Scanner(System.in);
        int[] out = new int[n];
        int pilih, z;
        do {
            cls();
            System.out.printf("\n\nSistem Manajemen Pemesanan Makanan");
            System.out.printf("\n\nCari nama menu (ketik 'cancel' untuk kembali)");
            z = cariNama(menu, out, n);
                
                if (z==-1) {
                    break;
                } else if (z==0){
                    System.out.printf("\n\nTidak ada menu bernama tersebut.");
                    System.out.printf("\n\nKembali (Enter) ");
                    input.nextLine();
                } else {
                    System.out.printf("\n\n");
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    System.out.printf("| Index | %-16s| %-16s| %-16s| %-16s|\n", "Nama", "Jenis", "Harga","Kategori");
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    for (int i = 0; i < z; i++) {       
                        System.out.printf("| %-6s|  ", out[i]+1);
                        for (int j = 0; j < 4; j++) {      
                            System.out.printf("%-15s|  ", menu[out[i]][j]);
                        }
                        System.out.println();
                    }
                    System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                    System.out.printf("\nPilih index menu (isi 0 untuk keluar): ");
                    pilih = input.nextInt();
                    input.nextLine();
                    if (pilih == 0) {
                        break;
                    } else if (pilih > n) {
                        System.out.printf("\n\nTidak ada menu berindex tersebut.");
                        System.out.printf("\n\nKembali (Enter) ");
                        input.nextLine();
                        cls();
                    }
                    else {
                        order[k] = pilih-1;
                        System.out.printf("Banyak porsi: ");
                        int x = input.nextInt();
                        qty[k] = x;
                        k++;
                        cls();
                    }
                }
            
        } while (true);
        return k;
    }

    //menampilkan pesanan berdasarkan array order
    //menyelesaikan pembayaran dan mem print bon
    //mengembalikan nilai k (variable orders di index.java) yang merupakan banyaknya menu yang dipesan, di reset jadi 0
    public static int tampilPesanan(String[][] menu, int[] order, int[] qty, int n, int k){
        Scanner input = new Scanner(System.in);
        cls();
        System.out.printf("\n\nSistem Manajemen Pemesanan Makanan");

        if (k==0){
            System.out.printf("\n\nBelum ada menu dipesan.");
            System.out.printf("\n\nKembali (Enter) ");
            input.nextLine();
            cls();
        } else {
            System.out.printf("\n\n");
            System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
            System.out.printf("| Index | %-16s| %-16s| %-16s| %-16s|\n", "Nama", "Jenis", "Harga","Banyak");
            System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
            for (int i = 0; i < k; i++) {       
                System.out.printf("| %-6s|  ", order[i]+1);
                for (int j = 0; j < 3; j++) {      
                    System.out.printf("%-15s|  ", menu[order[i]][j]);
                }
                System.out.printf("%-15d|",qty[i]);
                System.out.println();
            }
            System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
            System.out.printf("|%-28s%-18s%-33d|","", "Subtotal", total(menu, order, qty, n, k));
            double pajaked = (total(menu, order, qty, n, k)*3)/100;
            System.out.printf("\n|%-28s%-18s%-33d|","", "Pajak", (int)pajaked);
            System.out.printf("\n|%-28s%-18s%-33d|","", "Total", (total(menu, order, qty, n, k)+(int)pajaked));
            System.out.printf("\n+-------+-----------------+-----------------+-----------------+-----------------+\n");

            System.out.printf("\n\nBayar: ");
            System.out.printf("\n1. Ya\n2. Kembali\n\nOpsi: ");
            int in = input.nextInt(), uang, kembalian;
            switch (in) {
                case 1:
                    cls();
                    System.out.printf("\n\nSistem Manajemen Pemesanan Makanan");
                    System.out.printf("\n\n\n%-16s%-15d", "Total\t\t:", (total(menu, order, qty, n, k)+(int)pajaked));
                    System.out.printf("\n%-15s", "Uang\t\t:");
                    uang = input.nextInt();
                    input.nextLine();
                    if (uang < (total(menu, order, qty, n, k)+(int)pajaked)) {
                        System.out.println("Uang tidak cukup!");
                        System.out.printf("\nKembali (Enter)");
                        input.nextLine();
                    } else {
                        kembalian = uang - ((total(menu, order, qty, n, k)+(int)pajaked));
                        System.out.printf("\nLunas!\n+-------+-----------------+-----------------+-----------------+-----------------+\n");
                        System.out.printf("| Index | %-16s| %-16s| %-16s| %-16s|\n", "Nama", "Jenis", "Harga","Banyak");
                        System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                        for (int i = 0; i < k; i++) {       
                            System.out.printf("| %-6s|  ", order[i]+1);
                            for (int j = 0; j < 3; j++) {      
                                System.out.printf("%-15s|  ", menu[order[i]][j]);
                            }
                            System.out.printf("%-15d|",qty[i]);
                            System.out.println();
                        }
                        System.out.printf("+-------+-----------------+-----------------+-----------------+-----------------+\n");
                        System.out.printf("|%-28s%-16s%-35d|","", "Subotal", total(menu, order, qty, n, k));
                        System.out.printf("\n|%-28s%-16s%-35d|","", "Pajak", (int)pajaked);
                        System.out.printf("\n|%-28s%-16s%-35d|","", "Total", (total(menu, order, qty, n, k)+(int)pajaked));
                        System.out.printf("\n|%-28s%-16s%-35d|","", "Uang ", uang);
                        System.out.printf("\n|%-28s%-16s%-35d|","", "Kembalian ", kembalian);
                        System.out.printf("\n+-------+-----------------+-----------------+-----------------+-----------------+\n");
                        hapusArr(order);
                        hapusArr(qty);
                        k = 0;
                        System.out.printf("\nKembali (Enter) ");
                        input.nextLine();
                        break;
                    }
                case 2:
                    break;
                default:
                    System.out.println("Input diluar pilihan yang disediakan.");
                    System.out.printf("\nKembali (Enter) ");
                    input.nextLine();
            }
        }
        
        cls();
        return k;
    }

    //dipanggil oleh tampilPesanan
    //mengembalikan total harga sebelum pajak
    public static int total(String[][] menu, int[] order, int[] qty, int n, int k){
        int total = 0;
        for (int i = 0; i < k; i++) {
            total += (Integer.parseInt(menu[order[i]][2])*qty[i]);
        }
        return total;
    }

    //menghapus array
    //dipanggil di tampilPesanan untuk mereset array order dan quantity, yang menyimpan data pesanan
    public static void hapusArr(int[] arr){
        for (int i = 0; i < 100; i++) {
            arr[i] = 0;
        }
    }
}