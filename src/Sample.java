import java.util.Scanner;

public class Sample{
    public static void main(String[]args)
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the no of rows");
    int row = sc.nextInt();
    System.out.println("Enter the no of columns");
    int column = sc.nextInt();
    int a[][] = new int[row][column];
    for (int x = 0;x<row;x++){
        for(int y=0;y< column;y++){
            System.out.print("Enter the value for array a and position "+ x+" " + y + " ");
            a[x][y] = sc.nextInt();
        }
    }

        System.out.println("Enter the no of rows for b");
        int row_b = sc.nextInt();
        System.out.println("Enter the no of columns for b");
        int column_b = sc.nextInt();
        int b[][] = new int[row_b][column_b];
    for (int x = 0;x<row_b;x++){
        for(int y=0;y< column_b;y++){
            System.out.print("Enter the value for array b and position "+ x+" " + y + " ");
            b[x][y] = sc.nextInt();
        }
    }
     for(int x=0;x<a.length;x++){
         for (int y=0;y<a[x].length;y++){
             System.out.print(a[x][y]+b[x][y]+" ");
         }
         System.out.println();
     }


    }
}
