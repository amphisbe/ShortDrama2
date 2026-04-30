package p096iI1;

import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: iI丨1.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class AbstractC3362il implements Cloneable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final AbstractC3362il f15318ill = new ILil();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final String[] f15319 = new String[0];

    /* JADX INFO: renamed from: iI丨1.丨il$IL1Iii */
    public static class IL1Iii extends AbstractC3362il {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public int f15320IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f15321L11 = 0;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public String[] f15322LlIl;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public String[] f15323lliiI1;

        @Override // p096iI1.AbstractC3362il
        public void I1I(String str, String str2) {
            int length = this.f15322LlIl.length - 1;
            int iHashCode = str.hashCode();
            while (true) {
                int i = iHashCode & length;
                String[] strArr = this.f15322LlIl;
                String str3 = strArr[i];
                if (str3 == null) {
                    strArr[i] = str;
                    this.f15323lliiI1[i] = str2;
                    this.f15321L11++;
                    return;
                } else {
                    if (str3.equals(str)) {
                        this.f15323lliiI1[i] = str2;
                        return;
                    }
                    iHashCode = i + 1;
                }
            }
        }

        @Override // p096iI1.AbstractC3362il
        public String ILil(String str) {
            int length = this.f15322LlIl.length - 1;
            int iHashCode = str.hashCode();
            while (true) {
                int i = iHashCode & length;
                String str2 = this.f15322LlIl[i];
                if (str2 == null) {
                    return null;
                }
                if (str2.equals(str)) {
                    return this.f15323lliiI1[i];
                }
                iHashCode = i + 1;
            }
        }

        @Override // p096iI1.AbstractC3362il
        public AbstractC3362il Ilil(String str, String str2) {
            IL1Iii iL1Iii;
            int length = this.f15322LlIl.length;
            if (this.f15321L11 + 1 > this.f15320IIiI) {
                iL1Iii = new IL1Iii(length * 2);
                while (true) {
                    length--;
                    if (length < 0) {
                        break;
                    }
                    String str3 = this.f15322LlIl[length];
                    if (str3 != null) {
                        iL1Iii.I1I(str3, this.f15323lliiI1[length]);
                    }
                }
            } else {
                iL1Iii = new IL1Iii(length);
                String[] strArr = this.f15322LlIl;
                System.arraycopy(strArr, 0, iL1Iii.f15322LlIl, 0, strArr.length);
                String[] strArr2 = this.f15323lliiI1;
                System.arraycopy(strArr2, 0, iL1Iii.f15323lliiI1, 0, strArr2.length);
                iL1Iii.f15321L11 = this.f15321L11;
            }
            iL1Iii.I1I(str, str2);
            return iL1Iii;
        }

        @Override // p096iI1.AbstractC3362il
        /* JADX INFO: renamed from: I丨L */
        public String[] mo10233IL() {
            int i = this.f15321L11;
            if (i == 0) {
                return AbstractC3362il.f15319;
            }
            String[] strArr = new String[i];
            int i2 = 0;
            for (String str : this.f15322LlIl) {
                if (str != null) {
                    strArr[i2] = str;
                    i2++;
                }
            }
            return strArr;
        }

        @Override // p096iI1.AbstractC3362il
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public void mo10234L11I(iIi1 iii1) {
            String[] strArr = this.f15322LlIl;
            if (strArr == null) {
                return;
            }
            for (int i = 0; i < strArr.length; i++) {
                String str = strArr[i];
                if (str != null) {
                    strArr[i] = iii1.IL1Iii(str);
                }
            }
            String[] strArr2 = this.f15323lliiI1;
            if (strArr2 == null) {
                return;
            }
            for (int i2 = 0; i2 < strArr2.length; i2++) {
                String str2 = strArr2[i2];
                if (str2 != null) {
                    strArr2[i2] = iii1.IL1Iii(str2);
                }
            }
        }

        @Override // p096iI1.AbstractC3362il
        /* JADX INFO: renamed from: l丨Li1LL */
        public AbstractC3362il mo10235lLi1LL(String str) {
            int length = this.f15322LlIl.length - 1;
            int iHashCode = str.hashCode();
            while (true) {
                int i = iHashCode & length;
                String str2 = this.f15322LlIl[i];
                if (str2 == null) {
                    return this;
                }
                if (str2.equals(str)) {
                    int i2 = this.f15321L11;
                    if (i2 <= 1) {
                        return AbstractC3362il.f15318ill;
                    }
                    AbstractC3362il abstractC3362ilIL1Iii = AbstractC3362il.IL1Iii((int) (i2 / 0.45f));
                    for (int i3 = 0; i3 < i; i3++) {
                        String str3 = this.f15322LlIl[i3];
                        if (str3 != null) {
                            abstractC3362ilIL1Iii.I1I(str3, this.f15323lliiI1[i3]);
                        }
                    }
                    for (int i4 = i + 1; i4 <= length; i4++) {
                        String str4 = this.f15322LlIl[i4];
                        if (str4 != null) {
                            abstractC3362ilIL1Iii.I1I(str4, this.f15323lliiI1[i4]);
                        }
                    }
                    return abstractC3362ilIL1Iii;
                }
                iHashCode = i + 1;
            }
        }

        public IL1Iii(int i) {
            int i2 = 1;
            while (i2 < i) {
                i2 *= 2;
            }
            this.f15322LlIl = new String[i2];
            this.f15323lliiI1 = new String[i2];
            this.f15320IIiI = (int) (i2 * 0.45f);
        }
    }

    /* JADX INFO: renamed from: iI丨1.丨il$ILil */
    public static class ILil extends AbstractC3362il {
        @Override // p096iI1.AbstractC3362il
        public String ILil(String str) {
            return null;
        }

        @Override // p096iI1.AbstractC3362il
        public AbstractC3362il Ilil(String str, String str2) {
            AbstractC3362il abstractC3362ilIL1Iii = AbstractC3362il.IL1Iii(4);
            abstractC3362ilIL1Iii.I1I(str, str2);
            return abstractC3362ilIL1Iii;
        }

        @Override // p096iI1.AbstractC3362il
        /* JADX INFO: renamed from: l丨Li1LL */
        public AbstractC3362il mo10235lLi1LL(String str) {
            return this;
        }

        @Override // p096iI1.AbstractC3362il
        public void I1I(String str, String str2) {
            throw new IllegalStateException();
        }

        @Override // p096iI1.AbstractC3362il
        /* JADX INFO: renamed from: I丨L */
        public String[] mo10233IL() {
            return AbstractC3362il.f15319;
        }
    }

    public abstract void I1I(String str, String str2);

    public abstract String ILil(String str);

    public abstract AbstractC3362il Ilil(String str, String str2);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract String[] mo10233IL();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo10234L11I(iIi1 iii1) {
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract AbstractC3362il mo10235lLi1LL(String str);

    public static AbstractC3362il IL1Iii(int i) {
        return i <= 0 ? f15318ill : new IL1Iii(i);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : mo10233IL()) {
            sb.append(str);
            sb.append(" -> ");
            sb.append(ILil(str));
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return sb.toString();
    }
}
