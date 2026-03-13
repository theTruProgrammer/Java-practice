package March13;

public class Main {
    public static void main(String[] args) {
        int fnum=18;
        int snum=15;

        int addition=fnum+snum;
        System.out.println(addition);

        int substraction=fnum-snum;
        System.out.println(substraction);

        int multiplication=fnum*snum;
        System.out.println(multiplication);

        int division=fnum / snum;
        System.out.println(division);

        int mod=fnum%snum;
        System.out.println(mod);

        fnum=fnum+1;
        fnum+=division;
        System.out.println(fnum);

        fnum+=addition;
    }
}
