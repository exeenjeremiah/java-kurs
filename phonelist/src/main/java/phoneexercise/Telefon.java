package phoneexercise;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.awt.*;

@Getter
@AllArgsConstructor
public class Telefon {

    private final String interfejsKomunikacyjny;
    private final Color color;

    public void zadzwon(String numer) throws NiepoprawnyNumerException {

        if (numer == null || !numer.matches("[0-9]{3}-[0-9]{3}-[0-9]{3}")) {
            throw new NiepoprawnyNumerException("Niepoprawny numer: " + numer);
        }
        zapiszPolaczenie(numer);
        System.out.println("Dzwonie pod numer: " + numer);
    }

    protected void zapiszPolaczenie(String numer) {
    }

    public void wyswietlHistoriePolaczen() {
        System.out.println("Brak histori połączeń");
    }
}