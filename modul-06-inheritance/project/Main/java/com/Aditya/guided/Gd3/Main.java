public class Main {
    public static void main(String[] args) {
        Lagu d,e;
        d = new Lagu();
        e = new Lagu();

        d.isiparam("Lagu1");
        e.isiparam("Lagu2", "aku");

        d.tampilkan();
        e.tampilkan();

    }

}
