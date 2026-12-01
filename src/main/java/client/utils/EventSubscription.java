package client.utils;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface EventSubscription {

    void rebuildListeners();

    void subscribe(Object value1);

    void unsubscribe(Object value1_2);
}
