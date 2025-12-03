package praceZSoubory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import priorQueueZaznam.Zaznam;
import spravaOblasti.SpravaOblasti;
import java.util.Random;

public class CteniZText {
    
    private final Random rnd = new Random();
    
    public CteniZText() {
    }
    
    public void ObnovovaniZTextSoubor(String soubor, SpravaOblasti spravaOblasti) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(soubor));
            String radek1, radek2, radek3;
            while ((radek1 = reader.readLine()) != null
                    && (radek2 = reader.readLine()) != null
                    && (radek3 = reader.readLine()) != null) {
                Zaznam zaznam = new Zaznam(Integer.parseInt(radek2), radek3);
                int sortedKapacita = rnd.nextInt(4) + 3;
                zaznam.setPriority(sortedKapacita);
                spravaOblasti.vlozZaznam(zaznam);
            }
        } catch (IOException | NumberFormatException ex) {
            System.out.println("Chyba: " + ex.getMessage());
        }
    }
}
