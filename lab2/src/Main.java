import pokemon.*;
import ru.ifmo.se.pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();
        Pokemon p1 = new Dhelmise("Чувак 1", 50);
        Pokemon p2 = new Politoed("Чувак 2", 45);
        Pokemon p3 = new Octillery("Чувак 3", 40);

        Pokemon p4 = new Poliwag("Чувак 4", 35);
        Pokemon p5 = new Poliwhirl("Чувак 5", 30);
        Pokemon p6 = new Remoraid("Чувак 6", 35);

        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p3);

        b.addFoe(p4);
        b.addFoe(p5);
        b.addFoe(p6);

        b.go();
    }
}
