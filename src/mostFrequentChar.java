public class mostFrequentChar {
    public static char mostFrequentChar(String s){
        int n=s.length();
        int [] freq=new int[26];
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int index=ch-'a';
            freq[index]++;
        }
        int maxfreq=-1;
        char ans='a';
        for(int i=0;i<26;i++){
            if(freq[i]>maxfreq){
                maxfreq=freq[i];
                ans=(char)(i+'a');
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String s="geeksforgeeks";
        System.out.println(mostFrequentChar(s));
    }

}
