public class RemoveDuplicate {
    public static void main(String[] args) {
        String s="Programming";
        String result="";
        for(int i=0;i<s.length();i++){
            char current =s.charAt(i);
            boolean isDuplicate=false;
            for(int j=0;j<result.length();j++){
                if(current==result.charAt(j)){
                    isDuplicate=true;
                    break;
                }
            }
            if(!isDuplicate){
                result+=current;
            }
        }
        System.out.println(result);

    }
}
