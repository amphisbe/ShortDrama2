package p172ll1lLI;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: ll丨1lL丨I.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class llL1ii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31667I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii[] f31668IL1Iii;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ReferenceQueue f17512IL = new ReferenceQueue();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31669ILil = 0;

    /* JADX INFO: renamed from: ll丨1lL丨I.ll丨L1ii$IL1Iii */
    public static class IL1Iii extends WeakReference {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f31670IL1Iii;

        /* JADX WARN: Multi-variable type inference failed */
        public boolean equals(Object obj) {
            if (!(obj instanceof IL1Iii)) {
                return false;
            }
            T t = get();
            Object obj2 = ((IL1Iii) obj).get();
            return t == 0 ? obj2 == null : t.equals(obj2);
        }

        public int hashCode() {
            return this.f31670IL1Iii;
        }

        public IL1Iii(Object obj, ReferenceQueue referenceQueue) {
            super(obj, referenceQueue);
            this.f31670IL1Iii = obj.hashCode();
        }

        public String toString() {
            T t = get();
            if (t == 0) {
                return "[hashCode=" + this.f31670IL1Iii + "] <referent was garbage collected>";
            }
            return "[hashCode=" + this.f31670IL1Iii + "] " + t.toString();
        }
    }

    public final void I1I() {
        IL1Iii[] iL1IiiArr;
        while (true) {
            IL1Iii iL1Iii = (IL1Iii) this.f17512IL.poll();
            if (iL1Iii == null) {
                return;
            }
            int i = iL1Iii.f31670IL1Iii;
            int length = this.f31668IL1Iii.length;
            int i2 = (Integer.MAX_VALUE & i) % length;
            while (true) {
                IL1Iii iL1Iii2 = this.f31668IL1Iii[i2];
                if (iL1Iii2 != null) {
                    if (iL1Iii2 == iL1Iii) {
                        int i3 = i2;
                        while (true) {
                            iL1IiiArr = this.f31668IL1Iii;
                            int i4 = (i3 + 1) % length;
                            IL1Iii iL1Iii3 = iL1IiiArr[i4];
                            if (iL1Iii3 == null || iL1Iii3.f31670IL1Iii != i) {
                                break;
                            } else {
                                i3 = i4;
                            }
                        }
                        iL1IiiArr[i2] = iL1IiiArr[i3];
                        iL1IiiArr[i3] = null;
                        this.f31669ILil--;
                    } else {
                        i2++;
                        if (i2 == length) {
                            i2 = 0;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m13664IL() {
        llL1ii lll1ii = new llL1ii(this.f31669ILil * 2);
        lll1ii.f17512IL = this.f17512IL;
        int length = this.f31668IL1Iii.length;
        for (int i = 0; i < length; i++) {
            IL1Iii iL1Iii = this.f31668IL1Iii[i];
            if (iL1Iii != null) {
                lll1ii.ILil(iL1Iii);
            }
        }
        this.f31668IL1Iii = lll1ii.f31668IL1Iii;
        this.f31667I1I = lll1ii.f31667I1I;
        this.f31669ILil = lll1ii.f31669ILil;
    }

    public String toString() {
        T t;
        StringBuffer stringBuffer = new StringBuffer("{");
        int length = this.f31668IL1Iii.length;
        for (int i = 0; i < length; i++) {
            IL1Iii iL1Iii = this.f31668IL1Iii[i];
            if (iL1Iii != null && (t = iL1Iii.get()) != 0) {
                stringBuffer.append(t.toString());
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public llL1ii(int i) {
        this.f31667I1I = i;
        int i2 = (int) (i * 1.75f);
        this.f31668IL1Iii = new IL1Iii[i == i2 ? i2 + 1 : i2];
    }

    public Object IL1Iii(Object obj) {
        I1I();
        int length = this.f31668IL1Iii.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            IL1Iii[] iL1IiiArr = this.f31668IL1Iii;
            IL1Iii iL1Iii = iL1IiiArr[iHashCode];
            if (iL1Iii == null) {
                iL1IiiArr[iHashCode] = new IL1Iii(obj, this.f17512IL);
                int i = this.f31669ILil + 1;
                this.f31669ILil = i;
                if (i > this.f31667I1I) {
                    m13664IL();
                }
                return obj;
            }
            Object obj2 = iL1Iii.get();
            if (obj.equals(obj2)) {
                return obj2;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ILil(IL1Iii iL1Iii) {
        T t = iL1Iii.get();
        if (t != 0) {
            int length = this.f31668IL1Iii.length;
            int i = (iL1Iii.f31670IL1Iii & Integer.MAX_VALUE) % length;
            while (true) {
                IL1Iii[] iL1IiiArr = this.f31668IL1Iii;
                IL1Iii iL1Iii2 = iL1IiiArr[i];
                if (iL1Iii2 == null) {
                    iL1IiiArr[i] = iL1Iii;
                    int i2 = this.f31669ILil + 1;
                    this.f31669ILil = i2;
                    if (i2 > this.f31667I1I) {
                        m13664IL();
                        return;
                    }
                    return;
                }
                if (t.equals(iL1Iii2.get())) {
                    return;
                }
                i++;
                if (i == length) {
                    i = 0;
                }
            }
        }
    }
}
