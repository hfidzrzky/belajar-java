package pertemuan4;

public class Array2D3D {
    public static void main(String[] args) {
        System.out.println("=== ARRAY 2 DIMENSI ===");
        int[][] matriks = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 }
        };

        System.out.println("Nilai pada baris ke-2, kolom ke-3: " + matriks[1][2]);
        System.out.println("Seluruh isi Array 2D:");

        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.print(matriks[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\n=== ARRAY 3 DIMENSI ===");
        int[][][] kubus = {
                {
                        { 1, 2, 3 },
                        { 4, 5, 6 }
                },
                {
                        { 7, 8, 9 },
                        { 10, 11, 12 }
                }
        };

        System.out.println("Nilai pada blok ke-2, baris ke-1, kolom ke-3: " + kubus[1][0][2]);
        System.out.println("Seluruh isi Array 3D:");

        for (int i = 0; i < kubus.length; i++) {
            System.out.println("Blok " + i + ":");
            for (int j = 0; j < kubus[i].length; j++) {
                for (int k = 0; k < kubus[i][j].length; k++) {
                    System.out.print(kubus[i][j][k] + " ");
                }
                System.out.println();
            }
        }
    }
}