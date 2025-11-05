import com.mandiri.oop.*;

public class Main {
    public static void main(String[] args) {
//        System.out.println("Start");
//        try {
//            ExampleError exampleError = new ExampleError();
//            exampleError.exampleThrow();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        for (int i = 0; i < 5; i++) {
//            System.out.println(5);
//        }
//        System.out.println("Finish");

        System.out.println(Gender.MALE);
        System.out.println(Gender.FEMALE);

        for(Gender g : Gender.values()){
            System.out.println(g);
        }

        Gender gender = Gender.FEMALE;

        switch (gender){
            case FEMALE:
                System.out.println("Mengandung");
                break;
            case MALE:
                System.out.println("Tidak mengandung");
                break;
            default:
                System.out.println("Tidak ada gender lainnya");
        }

        System.out.println(Gender.MALE.ordinal());
        System.out.println(Gender.values()[0]);
    }
}