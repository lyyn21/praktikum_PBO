public class Driver {
    public static void main(String[] args) {
        Share s1 = new Share(4, 4);
        System.out.println(s1.toString());

        Share s2 = new Share(8, 2);
        System.out.println(s1.toString());
        System.out.println(s2.toString());

        Share s3 = new Share(6, 22);
        System.out.println(s1.toString());
        System.out.println(s2.toString());
        System.out.println(s3.toString());
    }
}
