public class Lagu {
    String pencipta;
    String Judul;

    void isiparam(String param1){
    Judul = param1;
    pencipta = "tidak dikenal";
    }

    void isiparam(String param1, String param2){
    Judul = param1;
    pencipta = param2;
    }

    void tampilkan(){
    System.out.println("Judul: " + Judul + ", Pencipta: " + pencipta);
    }

}
