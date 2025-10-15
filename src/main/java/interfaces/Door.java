package interfaces;

public class Door implements Closeable{
    @Override
    public void close() {
        System.out.println("Дверь закрыли");
    }
}
