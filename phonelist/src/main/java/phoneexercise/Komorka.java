package phoneexercise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class Komorka extends Telefon {

    private final List<String> historiaPolaczen = new ArrayList<>();

    public Komorka(String interfejsKomunikacyjny, Color color) {
        super(interfejsKomunikacyjny, color);
    }

    protected List<String> getHistoriaPolaczen() {
        return historiaPolaczen;
    }

    @Override
    protected void zapiszPolaczenie(String numer) {

        if (historiaPolaczen.size() >= 10) {
            throw new PelnaHistoriaException("Historia połączen jest pelna");
        }
        historiaPolaczen.add(numer);
    }

    @Override
    public void wyswietlHistoriePolaczen() {
        historiaPolaczen
                .forEach(System.out::println);
    }
}