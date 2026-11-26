package android.support.car.input;

/* JADX INFO: loaded from: classes.dex */
public abstract class CarInputManager {
    public abstract boolean isCurrentCarEditable(android.widget.EditText editText);

    public abstract boolean isInputActive();

    public abstract boolean isValid();

    public abstract void startInput(android.widget.EditText editText);

    public abstract void stopInput();
}
