package LlIII;

import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: LlIII.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f23167I1I = 0;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Integer[] f23168IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Object[] f23169ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f2064IL;

    public void IL1Iii() {
        int length = this.f23168IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f23167I1I = 0;
                return;
            } else {
                this.f23168IL1Iii[length] = null;
                this.f23169ILil[length] = null;
            }
        }
    }

    public final void Ilil() {
        lLi1LL lli1ll = new lLi1LL(this.f23167I1I * 2);
        int length = this.f23168IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f23168IL1Iii = lli1ll.f23168IL1Iii;
                this.f23169ILil = lli1ll.f23169ILil;
                this.f2064IL = lli1ll.f2064IL;
                return;
            } else {
                Integer num = this.f23168IL1Iii[length];
                if (num != null) {
                    lli1ll.m2527IL(num.intValue(), this.f23169ILil[length]);
                }
            }
        }
    }

    public String toString() {
        int length = this.f23169ILil.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            Object obj = this.f23169ILil[i];
            if (obj != null) {
                str = String.valueOf(str) + this.f23168IL1Iii[i] + " -> " + obj.toString() + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }

    public lLi1LL(int i) {
        this.f2064IL = i;
        int i2 = (int) (i * 1.75f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f23168IL1Iii = new Integer[i2];
        this.f23169ILil = new Object[i2];
    }

    public Object I1I(int i, Object obj) {
        Integer numValueOf = Integer.valueOf(i);
        int length = this.f23168IL1Iii.length;
        int iHashCode = numValueOf.hashCode() % length;
        while (true) {
            Integer[] numArr = this.f23168IL1Iii;
            Integer num = numArr[iHashCode];
            if (num == null) {
                numArr[iHashCode] = numValueOf;
                this.f23169ILil[iHashCode] = obj;
                int i2 = this.f23167I1I + 1;
                this.f23167I1I = i2;
                if (i2 > this.f2064IL) {
                    Ilil();
                }
                return obj;
            }
            if (num.equals(numValueOf)) {
                this.f23169ILil[iHashCode] = obj;
                return obj;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    public Object ILil(int i) {
        Integer numValueOf = Integer.valueOf(i);
        int length = this.f23168IL1Iii.length;
        int iHashCode = numValueOf.hashCode() % length;
        while (true) {
            Integer num = this.f23168IL1Iii[iHashCode];
            if (num == null) {
                return null;
            }
            if (num.equals(numValueOf)) {
                return this.f23169ILil[iHashCode];
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2527IL(int i, Object obj) {
        Integer[] numArr;
        Integer numValueOf = Integer.valueOf(i);
        int length = this.f23168IL1Iii.length;
        int iHashCode = numValueOf.hashCode() % length;
        while (true) {
            numArr = this.f23168IL1Iii;
            if (numArr[iHashCode] == null) {
                break;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
        numArr[iHashCode] = numValueOf;
        this.f23169ILil[iHashCode] = obj;
        int i2 = this.f23167I1I + 1;
        this.f23167I1I = i2;
        if (i2 > this.f2064IL) {
            Ilil();
        }
    }

    public Object clone() {
        lLi1LL lli1ll = (lLi1LL) super.clone();
        lli1ll.f23167I1I = this.f23167I1I;
        lli1ll.f2064IL = this.f2064IL;
        int length = this.f23168IL1Iii.length;
        Integer[] numArr = new Integer[length];
        lli1ll.f23168IL1Iii = numArr;
        System.arraycopy(this.f23168IL1Iii, 0, numArr, 0, length);
        int length2 = this.f23169ILil.length;
        Object[] objArr = new Object[length2];
        lli1ll.f23169ILil = objArr;
        System.arraycopy(this.f23169ILil, 0, objArr, 0, length2);
        return lli1ll;
    }
}
