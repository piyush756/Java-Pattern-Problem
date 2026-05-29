import java.util.*;
class pat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of rows:");
        int r = sc.nextInt();
        int n = 1;
        int z = 0;
        //System.out.println("enter number of coloumns :");
        //int c = sc.nextInt();
        for(int i = 1;i<=r;i++) {
            for(int j = 1; j<=i;j++) {
                if((i+j) % 2 == 0) {
                    System.out.print("1");
                }else {
                    System.out.print("0");
                }    
            }System.out.println();
        }


    }    

}