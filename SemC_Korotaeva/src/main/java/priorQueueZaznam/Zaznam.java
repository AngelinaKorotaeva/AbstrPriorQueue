package priorQueueZaznam;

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
        return "Priorita: " + priority + ", Zaznam " + ID + ", jmeno: " + jmeno;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) {
//            return true;
//        }
//        if (!(obj instanceof Zaznam other)) {
//            return false;
//        }
//        return this.priority == other.priority;
//    }
//
//    @Override
//    public int hashCode() {
//        return Integer.hashCode(priority);
//    }

}
