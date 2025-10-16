import com.defitech.tp.Auteur;
import com.defitech.tp.Livre;

import java.time.LocalDate;
import java.time.Month;

public class Main {
    public static void main(String[] args) {
        Auteur auteur1 = new Auteur("John", "Smith", "Americain" );
        Auteur auteur2 = new Auteur("Jeff", "Doe", "Americain" );
        Auteur auteur3 = new Auteur("Georges", "Mcgill", "Americain" );

        Livre livre1 = new Livre("Le monde en un clic", "978-2-34-567890-1", auteur1, LocalDate.of(2025, Month.APRIL, 15));
        Livre livre2 = new Livre("Devinr Billionnaire", "752-1-74-567890-1", auteur2, LocalDate.of(2025, Month.DECEMBER, 15));
        Livre livre3 = new Livre("How to get ", "854-0-34-874562-1", auteur3, LocalDate.of(2025, Month.JANUARY, 15));

        Bibliotheque bibliotheque = new Bibliotheque();

        System.out.println(livre1);
        System.out.println(livre2);
        System.out.println(livre3);


    }
}