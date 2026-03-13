package March11;

public class Main {
    public static void main(String[] args) {

        String sentence = "Hello World";
        System.out.println(sentence.length());

        String word = "Learning";
        System.out.println(word.substring(2,5));

        String word1 = "Practice";
        System.out.println(word1.toUpperCase());

        String x = "Hello";
        String y = "HELLO";
        System.out.println(x.equals(y));
        System.out.println(x.equalsIgnoreCase(y));

        String phrase = "Learning is fun";
        System.out.println(phrase.contains("fun"));

        String word2 = "Banana";
        System.out.println(word2.indexOf("n"));
        System.out.println(word2.indexOf("ana"));

        String word3 = "Banana";
        System.out.println(word3.replace("a", "o"));


    }
}
