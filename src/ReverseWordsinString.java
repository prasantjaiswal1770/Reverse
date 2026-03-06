public class ReverseWordsinString {
    public static void main(String[] args) {
        String s="The Sky is Blue";
        String[] words = s.split(" ");
        for(String word:words) {
            String reversed = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                reversed += word.charAt(i);
            }
            System.out.print(reversed +" ");
        }
    }
}
