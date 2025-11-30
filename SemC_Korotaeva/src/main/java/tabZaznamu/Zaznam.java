package tabZaznamu;

public class Zaznam {
    private int priority;
    private final int ID;
    private final String jmeno;

    public Zaznam(int ID, String jmeno) {
        this.ID = ID;
        this.jmeno = jmeno;
    }

    public int getID() {
        return ID;
    }

    public String getJmeno() {
        return jmeno;
    }

    @Override
    public String toString() {
        return "Zaznam " + ID + ", jmeno: " + jmeno;
    }
    
}
