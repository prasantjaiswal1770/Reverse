public class newstr {
    public static void main(String[] args) {
        String s=" The sky is blue";
        String [] arr=s.split("\s+");
        StringBuilder sb=new StringBuilder("");
        for(int i=arr.length-1;i>=0;i--){
            sb.append(arr[i] + " ");
        }
        String ans=sb.toString();
        ans=ans.trim();
        System.out.println(ans);
    }
}
