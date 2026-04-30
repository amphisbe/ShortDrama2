package p178lLIL;

/* JADX INFO: renamed from: l丨LIL.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class llL1ii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31904I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Object[] f31905IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int[] f31906ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17730IL;

    public llL1ii() {
        this(13);
    }

    public llL1ii(int i) {
        this.f31904I1I = 0;
        this.f17730IL = (int) (i * 0.66f);
        this.f31905IL1Iii = new Object[i];
        this.f31906ILil = new int[i];
    }

    public int Ilil() {
        return this.f31904I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m13932IL() {
        llL1ii lll1ii = new llL1ii(this.f31905IL1Iii.length * 2);
        int length = this.f31905IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f31905IL1Iii = lll1ii.f31905IL1Iii;
                this.f31906ILil = lll1ii.f31906ILil;
                this.f17730IL = lll1ii.f17730IL;
                return;
            } else {
                Object obj = this.f31905IL1Iii[length];
                if (obj != null) {
                    lll1ii.I1I(obj, this.f31906ILil[length]);
                }
            }
        }
    }

    public int I1I(Object obj, int i) {
        int iILil = ILil(obj);
        int length = this.f31905IL1Iii.length;
        while (true) {
            Object[] objArr = this.f31905IL1Iii;
            Object obj2 = objArr[iILil];
            if (obj2 == null) {
                objArr[iILil] = obj;
                this.f31906ILil[iILil] = i;
                int i2 = this.f31904I1I + 1;
                this.f31904I1I = i2;
                if (i2 > this.f17730IL) {
                    m13932IL();
                }
                return i;
            }
            if (obj2 == obj) {
                this.f31906ILil[iILil] = i;
                return i;
            }
            iILil++;
            if (iILil == length) {
                iILil = 0;
            }
        }
    }

    public int IL1Iii(Object obj) {
        int iILil = ILil(obj);
        int length = this.f31905IL1Iii.length;
        while (true) {
            Object obj2 = this.f31905IL1Iii[iILil];
            if (obj2 == null) {
                return -1;
            }
            if (obj2 == obj) {
                return this.f31906ILil[iILil];
            }
            iILil++;
            if (iILil == length) {
                iILil = 0;
            }
        }
    }

    public int ILil(Object obj) {
        return (obj.hashCode() & Integer.MAX_VALUE) % this.f31905IL1Iii.length;
    }

    public String toString() {
        int iIlil = Ilil();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        for (int i = 0; i < iIlil; i++) {
            Object obj = this.f31905IL1Iii[i];
            if (obj != null) {
                stringBuffer.append(obj);
                stringBuffer.append("->");
                stringBuffer.append(this.f31906ILil[i]);
            }
            if (i < iIlil) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }
}
