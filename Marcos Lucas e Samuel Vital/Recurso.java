// so funciona pfvr

public class Recurso {
    private String id;

    public Recurso(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
    @Override
    public String toString() {
        return id;
    }
}