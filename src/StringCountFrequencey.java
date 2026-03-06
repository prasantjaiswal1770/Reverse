import java.lang.Integer;
import java.util.HashMap;

public class StringCountFrequencey {
    public  int calculateSumOfNumber(int num1, int num2){
        int a = 0;
        int b= 0;
        if(num1 != 0){
            a = num1;
        }
        if(num2 != 0 ){
            b=num2;
        }
        if(a !=0 && b != 0){
            return a+b;
        }else if(a != 0){
            return a;
        }else if(b != 0 ){
            return b;
        }
        return 0;

    }
    public static void main(String[] args) {
        String str="Java is the Programming language in java";
        StringCountFrequencey newIns = new StringCountFrequencey();
        int sumOfNum = newIns.calculateSumOfNumber(2, 3);
        System.out.println("sumOfNum:::  "+sumOfNum);
        str=str.toLowerCase();
        String[] words=str.split("");
        HashMap<String, Integer> map=new HashMap<>();
        for(String word:words){
            if(map.containsKey(word)){
                map.put(word,map.get(word)+ 1);
            }
            else{
                map.put(word,1);
            }
        }
        for(String key:map.keySet()){
            //System.out.println(key +" = " + map.get(key));
        }
    }
}
