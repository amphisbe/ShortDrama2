package LIIIiI;

import LIIIiI.Lil;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: renamed from: LIIIiI.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class Ll1 extends Lil implements Serializable, InterfaceC1253il {
    private static final long serialVersionUID = 7249069246863182397L;

    @Override // LIIIiI.Lil
    /* JADX INFO: renamed from: iI丨LLL1 */
    public final long mo1884iILLL1(long j, long j2) {
        return j + j2;
    }

    @Override // LIIIiI.InterfaceC1253il
    public void I1I() {
        ILil(1L);
    }

    @Override // LIIIiI.InterfaceC1253il
    public long IL1Iii() {
        long j = this.f1305;
        Lil.ILil[] iLilArr = this.f1304ill;
        if (iLilArr != null) {
            for (Lil.ILil iLil : iLilArr) {
                if (iLil != null) {
                    j += iLil.f22438IL1Iii;
                }
            }
        }
        return j;
    }

    @Override // LIIIiI.InterfaceC1253il
    public void ILil(long j) {
        int length;
        Lil.ILil iLil;
        Lil.ILil[] iLilArr = this.f1304ill;
        if (iLilArr == null) {
            long j2 = this.f1305;
            if (Ilil(j2, j2 + j)) {
                return;
            }
        }
        int[] iArr = (int[]) Lil.f1300LlIl.get();
        boolean zIL1Iii = true;
        if (iArr != null && iLilArr != null && (length = iLilArr.length) >= 1 && (iLil = iLilArr[(length - 1) & iArr[0]]) != null) {
            long j3 = iLil.f22438IL1Iii;
            zIL1Iii = iLil.IL1Iii(j3, j3 + j);
            if (zIL1Iii) {
                return;
            }
        }
        m1883L11I(j, iArr, zIL1Iii);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f1303L11 = 0;
        this.f1304ill = null;
        this.f1305 = objectInputStream.readLong();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(IL1Iii());
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return IL1Iii();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return IL1Iii();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) IL1Iii();
    }

    @Override // java.lang.Number
    public long longValue() {
        return IL1Iii();
    }

    public String toString() {
        return Long.toString(IL1Iii());
    }
}
