package phoneexercise;

import java.awt.*;
import java.util.List;

public class Smartfon extends Komorka {
    private final List<Osoba> znajomi;

    public Smartfon(String interfejsKomunikacyjny, Color color, List<Osoba> znajomi) {
        super(interfejsKomunikacyjny, color);
        this.znajomi = znajomi;
    }

    @Override
    public void wyswietlHistoriePolaczen() {
        getHistoriaPolaczen().stream()
                .map(this::znajdzZnajomego)
                .forEach(System.out::println);
    }

    private String znajdzZnajomego(String numer) {
        return znajomi.stream()
                .filter(osoba -> osoba.getNumer().equals(numer))
                .findFirst()
                .map(Osoba::toString)
                .orElse(numer);
    }
}