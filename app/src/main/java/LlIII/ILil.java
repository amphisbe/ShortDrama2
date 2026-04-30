package LlIII;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class ILil implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2027L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int[] f2028ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f2029 = 0;

    public final void I1I() {
        ILil iLil = new ILil(this.f2029 * 2);
        int length = this.f2028ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f2028ill = iLil.f2028ill;
                this.f2027L11 = iLil.f2027L11;
                return;
            } else {
                int i = this.f2028ill[length];
                if (i != 0) {
                    iLil.IL1Iii(i);
                }
            }
        }
    }

    public int IL1Iii(int i) {
        int length = this.f2028ill.length;
        int i2 = i % length;
        while (true) {
            int[] iArr = this.f2028ill;
            int i3 = iArr[i2];
            if (i3 == 0) {
                iArr[i2] = i;
                int i4 = this.f2029 + 1;
                this.f2029 = i4;
                if (i4 > this.f2027L11) {
                    I1I();
                }
                return i;
            }
            if (i3 == i) {
                iArr[i2] = i;
                return i;
            }
            i2++;
            if (i2 == length) {
                i2 = 0;
            }
        }
    }

    public boolean ILil(int i) {
        int length = this.f2028ill.length;
        int i2 = i % length;
        while (true) {
            int i3 = this.f2028ill[i2];
            if (i3 == 0) {
                return false;
            }
            if (i3 == i) {
                return true;
            }
            i2++;
            if (i2 == length) {
                i2 = 0;
            }
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int length = this.f2028ill.length;
        for (int i = 0; i < length; i++) {
            int i2 = this.f2028ill[i];
            if (i2 != 0) {
                stringBuffer.append(i2);
                if (i != length - 1) {
                    stringBuffer.append('\n');
                }
            }
        }
        return stringBuffer.toString();
    }

    public ILil(int i) {
        this.f2027L11 = i;
        int i2 = (int) (i * 1.75f);
        this.f2028ill = new int[i == i2 ? i2 + 1 : i2];
    }

    public Object clone() {
        ILil iLil = (ILil) super.clone();
        iLil.f2029 = this.f2029;
        iLil.f2027L11 = this.f2027L11;
        int length = this.f2028ill.length;
        int[] iArr = new int[length];
        iLil.f2028ill = iArr;
        System.arraycopy(this.f2028ill, 0, iArr, 0, length);
        return iLil;
    }
}
