public class Pattern {
    public static void main(String[] args) {
        for(int i=0;i<=5;i++){
            for(int j=0;j<=8;j++){
                if(i+j==4 || j-1==4){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
        }
    }
}
