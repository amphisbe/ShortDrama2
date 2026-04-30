package freemarker.template;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class SimpleNumber implements IIi, Serializable {
    private final Number value;

    public SimpleNumber(Number number) {
        this.value = number;
    }

    @Override // freemarker.template.IIi
    public Number getAsNumber() {
        return this.value;
    }

    public String toString() {
        return this.value.toString();
    }

    public SimpleNumber(byte b) {
        this.value = Byte.valueOf(b);
    }

    public SimpleNumber(short s) {
        this.value = Short.valueOf(s);
    }

    public SimpleNumber(int i) {
        this.value = Integer.valueOf(i);
    }

    public SimpleNumber(long j) {
        this.value = Long.valueOf(j);
    }

    public SimpleNumber(float f) {
        this.value = Float.valueOf(f);
    }

    public SimpleNumber(double d) {
        this.value = Double.valueOf(d);
    }
}
