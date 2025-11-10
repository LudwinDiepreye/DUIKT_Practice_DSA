package Task2.Problem3;

public class Troll {
    public static String disemvowel(String str) {
        // Code away...

        StringBuilder sb = new StringBuilder();

        for(int i=0;i < str.length(); i++){

            char c = str.charAt(i);

            if(c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u' &&
                    c != 'A' && c != 'E' && c != 'I' && c != 'O' && c != 'U' ){
                sb.append(c);
            }

        }
        return sb.toString();
    }
}