public class Main {

    public static void main(String[] args) {

        Student student = new Student("Tom", "Davis", "555/55");

        Predmet predmet = new Predmet("Programiranje");

        Ispit ispit = new Ispit("Programiranje", "27.12.2026");

        System.out.println(student.informacijeOStudentu());

        System.out.println("Predmet: " + predmet.nazivPredmeta);

        System.out.println("Ispit: " + ispit.nazivPredmeta);

        System.out.println("Datum ispita: " + ispit.datumOdrzavanja);
    }
}