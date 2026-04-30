package p172ll1lLI;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import p046LIIi.ILil;

/* JADX INFO: renamed from: ll丨1lL丨I.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lIlii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31663I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii[] f31664IL1Iii;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ReferenceQueue f17511IL = new ReferenceQueue();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31665ILil = 0;

    /* JADX INFO: renamed from: ll丨1lL丨I.lI丨lii$IL1Iii */
    public static class IL1Iii extends WeakReference {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f31666IL1Iii;

        /* JADX WARN: Multi-variable type inference failed */
        public boolean equals(Object obj) {
            if (!(obj instanceof IL1Iii)) {
                return false;
            }
            char[] cArr = (char[]) get();
            char[] cArr2 = (char[]) ((IL1Iii) obj).get();
            return cArr == null ? cArr2 == null : ILil.I11li1(cArr, cArr2);
        }

        public int hashCode() {
            return this.f31666IL1Iii;
        }

        public IL1Iii(char[] cArr, ReferenceQueue referenceQueue) {
            super(cArr, referenceQueue);
            this.f31666IL1Iii = ILil.m1966lIII(cArr);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public String toString() {
            char[] cArr = (char[]) get();
            if (cArr == null) {
                return "[hashCode=" + this.f31666IL1Iii + "] <referent was garbage collected>";
            }
            return "[hashCode=" + this.f31666IL1Iii + "] \"" + new String(cArr) + '\"';
        }
    }

    public final void I1I() {
        IL1Iii[] iL1IiiArr;
        while (true) {
            IL1Iii iL1Iii = (IL1Iii) this.f17511IL.poll();
            if (iL1Iii == null) {
                return;
            }
            int i = iL1Iii.f31666IL1Iii;
            int length = this.f31664IL1Iii.length;
            int i2 = (Integer.MAX_VALUE & i) % length;
            while (true) {
                IL1Iii iL1Iii2 = this.f31664IL1Iii[i2];
                if (iL1Iii2 != null) {
                    if (iL1Iii2 == iL1Iii) {
                        int i3 = i2;
                        while (true) {
                            iL1IiiArr = this.f31664IL1Iii;
                            int i4 = (i3 + 1) % length;
                            IL1Iii iL1Iii3 = iL1IiiArr[i4];
                            if (iL1Iii3 == null || iL1Iii3.f31666IL1Iii != i) {
                                break;
                            } else {
                                i3 = i4;
                            }
                        }
                        iL1IiiArr[i2] = iL1IiiArr[i3];
                        iL1IiiArr[i3] = null;
                        this.f31665ILil--;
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
    public final void m13663IL() {
        lIlii lilii = new lIlii(this.f31665ILil * 2);
        lilii.f17511IL = this.f17511IL;
        int length = this.f31664IL1Iii.length;
        for (int i = 0; i < length; i++) {
            IL1Iii iL1Iii = this.f31664IL1Iii[i];
            if (iL1Iii != null) {
                lilii.ILil(iL1Iii);
            }
        }
        this.f31664IL1Iii = lilii.f31664IL1Iii;
        this.f31663I1I = lilii.f31663I1I;
        this.f31665ILil = lilii.f31665ILil;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        char[] cArr;
        StringBuffer stringBuffer = new StringBuffer("{");
        int length = this.f31664IL1Iii.length;
        for (int i = 0; i < length; i++) {
            IL1Iii iL1Iii = this.f31664IL1Iii[i];
            if (iL1Iii != null && (cArr = (char[]) iL1Iii.get()) != null) {
                stringBuffer.append('\"');
                stringBuffer.append(cArr);
                stringBuffer.append("\", ");
            }
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public lIlii(int i) {
        this.f31663I1I = i;
        int i2 = (int) (i * 1.75f);
        this.f31664IL1Iii = new IL1Iii[i == i2 ? i2 + 1 : i2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public char[] IL1Iii(char[] cArr) {
        I1I();
        int length = this.f31664IL1Iii.length;
        int iM1966lIII = (ILil.m1966lIII(cArr) & Integer.MAX_VALUE) % length;
        while (true) {
            IL1Iii[] iL1IiiArr = this.f31664IL1Iii;
            IL1Iii iL1Iii = iL1IiiArr[iM1966lIII];
            if (iL1Iii == null) {
                iL1IiiArr[iM1966lIII] = new IL1Iii(cArr, this.f17511IL);
                int i = this.f31665ILil + 1;
                this.f31665ILil = i;
                if (i > this.f31663I1I) {
                    m13663IL();
                }
                return cArr;
            }
            char[] cArr2 = (char[]) iL1Iii.get();
            if (ILil.I11li1(cArr, cArr2)) {
                return cArr2;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ILil(IL1Iii iL1Iii) {
        char[] cArr = (char[]) iL1Iii.get();
        if (cArr != null) {
            int length = this.f31664IL1Iii.length;
            int i = (iL1Iii.f31666IL1Iii & Integer.MAX_VALUE) % length;
            while (true) {
                IL1Iii[] iL1IiiArr = this.f31664IL1Iii;
                IL1Iii iL1Iii2 = iL1IiiArr[i];
                if (iL1Iii2 == null) {
                    iL1IiiArr[i] = iL1Iii;
                    int i2 = this.f31665ILil + 1;
                    this.f31665ILil = i2;
                    if (i2 > this.f31663I1I) {
                        m13663IL();
                        return;
                    }
                    return;
                }
                if (ILil.I11li1(cArr, (char[]) iL1Iii2.get())) {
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
