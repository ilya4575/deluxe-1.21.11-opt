package client.settings;

import java.util.function.Supplier;

public abstract class Setting<T extends Setting<T>> {

    public final String name;

    public final String description;

    private Supplier<Boolean> visibility = () -> Boolean.TRUE;

    private Runnable changeListener;

    public T operation3276(Supplier<Boolean> value1) {
        return this.operation3277(value1);
    }

    public T operation3277(Supplier<Boolean> value1_2) {
        if (value1_2 != null) {
            this.visibility = value1_2;
        }
        return this.operation3278();
    }

    protected final T operation3278() {
        return (T) this;
    }

    public T operation3279(Runnable value1_3) {
        this.changeListener = value1_3;
        return this.operation3278();
    }

    protected Setting(String text1, String text2) {
        this.name = text1;
        this.description = text2 == null ? "" : text2;
    }

    protected Setting(String text1_2) {
        this(text1_2, "");
    }

    public boolean operation3280() {
        Boolean value1_4 = this.visibility.get();
        return value1_4 == null || value1_4;
    }

    protected void operation3282() {
        if (this.changeListener != null) {
            this.changeListener.run();
        }
    }
}
