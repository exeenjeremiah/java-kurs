package phoneexercise;

import java.awt.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Osoba> znajomi = List.of(
                new Osoba("Ryszard", "Millie", "123-456-789"),
                new Osoba("Tomasz", "Problem", "100-200-300"),
                new Osoba("Zbigniew", "Piździsko", "444-555-666")
        );

        List<Telefon> telefony = List.of(
                new Telefon("2G", Color.BLACK),
                new Komorka("2G", Color.BLUE),
                new Smartfon("5G", Color.WHITE, znajomi)
        );

        List<String> numery = List.of(
                "100-100-100",
                "123-456-789",
                "200-200-200",
                "111-222-333",
                "300-300-300",
                "444-555-666",
                "400-400-400",
                "123-456-789",
                "500-500-500",
                "111-222-333"
        );

        for (Telefon telefon : telefony) {

            for (String numer : numery) {
                wykonajPolaczenie(telefon, numer);
            }
        }

        for (Telefon telefon : telefony) {
            System.out.println("Historia: " + telefon.getClass().getSimpleName());
            telefon.wyswietlHistoriePolaczen();
        }
    }

    private static void wykonajPolaczenie(Telefon telefon, String numer) {

        try {
            telefon.zadzwon(numer);
        } catch (NiepoprawnyNumerException | PelnaHistoriaException e) {
            System.out.println(e.getMessage());
        }
    }
}