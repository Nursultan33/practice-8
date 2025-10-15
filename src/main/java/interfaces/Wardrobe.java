package interfaces;

public class Wardrobe implements Closeable{
    @Override
    public void close() {
        System.out.println("Шкаф закрыли");
    }
}
