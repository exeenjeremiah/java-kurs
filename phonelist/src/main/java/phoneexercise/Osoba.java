package phoneexercise;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Osoba {

    private final String imie;
    private final String nazwisko;
    private final String numer;

    @Override
    public String toString() {
        return imie + " " + nazwisko + " " + numer;
    }
}