public class Main {
    public static void main(String[] args){
        for(int x=0; x <4;x++){
            for (int y =0;y<4;y++){
                System.out.print("*");
            }
            System.out.println();
        }

        for (int x=0;x<5;x++){
            for (int y=0;y<=x;y++){
                System.out.print("*");
            }
            System.out.println();
        }

        for (int x= 0;x<4;x++){
            for (int y=0;y<4;y++){
                if (x==0 || x == 3 || y==0 || y==3) {
                    System.out.print("*");
                }
                else{
                        System.out.print(" ");
                    }
                }
            System.out.println(" ");

            }
        }
    }
