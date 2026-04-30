package LlIII;

import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f23139I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int[] f23140IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Object[] f23141ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f2025IL;

    public I1I() {
        this(13);
    }

    public I1I(int i) {
        this.f23139I1I = 0;
        this.f2025IL = i;
        int i2 = (int) (i * 1.75f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f23140IL1Iii = new int[i2];
        this.f23141ILil = new Object[i2];
    }

    public final void I1I() {
        I1I i1i = new I1I(this.f23139I1I * 2);
        int length = this.f23140IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f23140IL1Iii = i1i.f23140IL1Iii;
                this.f23141ILil = i1i.f23141ILil;
                this.f2025IL = i1i.f2025IL;
                return;
            } else {
                int i = this.f23140IL1Iii[length];
                if (i != 0) {
                    i1i.ILil(i, this.f23141ILil[length]);
                }
            }
        }
    }

    public Object IL1Iii(int i) {
        int length = this.f23140IL1Iii.length;
        int i2 = i % length;
        while (true) {
            int i3 = this.f23140IL1Iii[i2];
            if (i3 == 0) {
                return null;
            }
            if (i3 == i) {
                return this.f23141ILil[i2];
            }
            i2++;
            if (i2 == length) {
                i2 = 0;
            }
        }
    }

    public Object ILil(int i, Object obj) {
        int length = this.f23140IL1Iii.length;
        int i2 = i % length;
        while (true) {
            int[] iArr = this.f23140IL1Iii;
            int i3 = iArr[i2];
            if (i3 == 0) {
                iArr[i2] = i;
                this.f23141ILil[i2] = obj;
                int i4 = this.f23139I1I + 1;
                this.f23139I1I = i4;
                if (i4 > this.f2025IL) {
                    I1I();
                }
                return obj;
            }
            if (i3 == i) {
                this.f23141ILil[i2] = obj;
                return obj;
            }
            i2++;
            if (i2 == length) {
                i2 = 0;
            }
        }
    }

    public String toString() {
        int length = this.f23141ILil.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            Object obj = this.f23141ILil[i];
            if (obj != null) {
                str = String.valueOf(str) + this.f23140IL1Iii[i] + " -> " + obj.toString() + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }
}
