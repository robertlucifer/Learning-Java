public class Matrix_multiplication {
    public static void main(String[] args) {
        int martic1[][] = {
                {1, 2, 3},
                {4, 5, 6}
        };
        int martic2[][] = {
                {1, 2},
                {3, 4},
                {5, 6}
        };
        int c[][]= new int[martic1[0].length][martic1.length];
        for (int x=0;x<martic1.length;x++) {
            for (int y = 0; y < martic1[0].length; y++) {
                c[y][x] = martic1[x][y];

            }
        }
        for (int rows[]:c){
            for (int values:rows){
                System.out.print (values + " " );
            }
            System.out.println();
        }
    }
}
