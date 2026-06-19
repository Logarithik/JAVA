public class vowels {
    public static void main(String[] args) {
        String a="Elephant";
        int count=0;
        for(int i=0;i<a.length();i++){
             char ch  = Character.toLowerCase(a.charAt(i));
            if(ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U' ||ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                count+=1;
            }
        }
        System.out.println(count);
    }
    
}
