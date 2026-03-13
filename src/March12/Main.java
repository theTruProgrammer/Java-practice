package March12;

public class Main {
    public static void main(String[] args) {
        int firstnum = 7;
        int secondnum = 16;

        int addition = firstnum + secondnum;
        System.out.println("Add " + addition);

        int substraction= firstnum- secondnum;
        System.out.println("sub " + substraction);

        int multiplication=firstnum * secondnum;
        System.out.println("multi " + multiplication);

        int division= secondnum /  firstnum;
        System.out.println("div " + division);

        int mod=secondnum % firstnum;
        System.out.println("mod " + mod);

        System.out.println("firstnum " + firstnum);
        firstnum=firstnum+1;

        firstnum +=multiplication;
        System.out.println(firstnum);

        firstnum-=8;
        System.out.println(firstnum);


    }
}
