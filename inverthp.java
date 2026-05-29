import java.util.*;
class inverthp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of rows");
        int r = sc.nextInt();
        for(int i = r;i>=1;i = i - 1) {
            for(int j = 1; j<=i;j++) {
                System.out.print("*");
            }System.out.println();
        }
    }
}
