package interfaces;

public class Box implements Closeable{
    @Override
    public void close() {
        System.out.println("Коробка закрылась");
    }
    public void putItem() {

    }
}
