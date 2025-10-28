import com.mandiri.oop.Jalan;
import com.mandiri.oop.Mobil;
import com.mandiri.oop.Motor;

public class Main {
    public static void main(String[] args) {
        Jalan anggrek = new Jalan("Anggrek", 20.0);
        Motor yamaha = new Motor("Yamaha", 5.0);
        Mobil ayla = new Mobil("Ayla", 25);
        System.out.println(yamaha);
        System.out.println(ayla);
        yamaha.bergerak(anggrek);
        ayla.bergerak(anggrek);
    }
}