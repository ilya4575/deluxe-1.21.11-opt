package client.utils;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface EventListener<T> {

    void onEvent(T value1);
}
