public class diagonal_martix_multiplication {
    public static void main(String[]args){
        int martix[][]= {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int primary_diagonal=0;
        for (int x =0;x<martix.length;x++){
            primary_diagonal = primary_diagonal+martix[x][x];
        }
        int secondary_diagonal=0;
        int counter = 0;
        for(int x =martix.length-1;x>=0;x--){
            secondary_diagonal=secondary_diagonal+martix[x][counter];
            counter+=1;
        }
        System.out.println(primary_diagonal);
        System.out.println(secondary_diagonal);
    }
}
