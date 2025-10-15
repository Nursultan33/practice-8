package interfaces;

public interface DoubleCloseable extends Closeable{
    void lock();

    default void doSomething() {
        System.out.println(1);
    }
}
