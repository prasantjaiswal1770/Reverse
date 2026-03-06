public class Chararray {
    public static void main(String[] args) {
        String s=" Welcome to 360 Degree Cloud ";
        String [] arr=s.split("\\s+");
        StringBuilder sb=new StringBuilder("");
        int i;
        for(i=arr.length-1;i>=0;i--) {
            sb.append(arr[i]+ " ");
        }
        String ans=sb.toString();
        ans=ans.trim();
        System.out.println(ans);

    }
}
