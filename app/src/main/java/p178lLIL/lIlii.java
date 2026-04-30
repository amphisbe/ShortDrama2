package p178lLIL;

import Il1iLLi.AbstractC1188ili;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: l丨LIL.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lIlii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31900I1I = -1;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f31901IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31902ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public I11li1[] f31903Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public I11li1[] f17728IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f17729lLi1LL;

    public final boolean I1I(I11li1 i11li1, I11li1 i11li12) {
        if (i11li1 == null) {
            return i11li12 == null;
        }
        if (i11li12 == null) {
            return false;
        }
        return i11li1.equals(i11li12);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m13926Ll1(StringBuffer stringBuffer, lIlii lilii) {
        I11li1[] i11li1Arr = lilii.f17728IL;
        stringBuffer.append(MessageFormat.format("[pc : {0} locals: {1} stack items: {2}\nlocals: {3}\nstack: {4}\n]", Integer.toString(lilii.f31901IL1Iii), Integer.toString(lilii.m13928iILLL1()), Integer.toString(lilii.f31902ILil), ILL(lilii.f17728IL, i11li1Arr == null ? 0 : i11li1Arr.length), ILL(lilii.f31903Ilil, lilii.f31902ILil)));
    }

    public void IL1Iii(I11li1 i11li1) {
        if (i11li1 == null) {
            throw new IllegalArgumentException("info cannot be null");
        }
        I11li1[] i11li1Arr = this.f31903Ilil;
        if (i11li1Arr == null) {
            this.f31903Ilil = new I11li1[]{i11li1};
            this.f31902ILil = 1;
            return;
        }
        int length = i11li1Arr.length;
        if (this.f31902ILil == length) {
            I11li1[] i11li1Arr2 = new I11li1[length + 1];
            this.f31903Ilil = i11li1Arr2;
            System.arraycopy(i11li1Arr, 0, i11li1Arr2, 0, length);
        }
        I11li1[] i11li1Arr3 = this.f31903Ilil;
        int i = this.f31902ILil;
        this.f31902ILil = i + 1;
        i11li1Arr3[i] = i11li1;
    }

    public final String ILL(I11li1[] i11li1Arr, int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
        if (i11li1Arr != null) {
            for (int i2 = 0; i2 < i; i2++) {
                if (i2 != 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                I11li1 i11li1 = i11li1Arr[i2];
                if (i11li1 == null) {
                    stringBuffer.append(ViewHierarchyConstants.DIMENSION_TOP_KEY);
                } else {
                    stringBuffer.append(i11li1);
                }
            }
        }
        stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        return String.valueOf(stringBuffer);
    }

    public lIlii ILil() {
        HashMap map = new HashMap();
        int length = this.f17728IL.length;
        lIlii lilii = new lIlii(length);
        lilii.f31900I1I = -1;
        lilii.f17729lLi1LL = -1;
        lilii.f31901IL1Iii = this.f31901IL1Iii;
        lilii.f31902ILil = this.f31902ILil;
        if (length != 0) {
            lilii.f17728IL = new I11li1[length];
            for (int i = 0; i < length; i++) {
                lilii.f17728IL[i] = m13924IL(map, this.f17728IL[i]);
            }
        }
        int i2 = this.f31902ILil;
        if (i2 != 0) {
            lilii.f31903Ilil = new I11li1[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                lilii.f31903Ilil[i3] = m13924IL(map, this.f31903Ilil[i3]);
            }
        }
        return lilii;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m13923ILl() {
        I11li1 i11li1ILil = this.f31903Ilil[this.f31902ILil - 1].ILil();
        i11li1ILil.m13693lLi1LL();
        this.f31903Ilil[this.f31902ILil - 1] = i11li1ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final I11li1 m13924IL(Map map, I11li1 i11li1) {
        if (i11li1 == null) {
            return i11li1;
        }
        int i = i11li1.f31735IL1Iii;
        if (i != 8 && i != 6) {
            return i11li1.ILil();
        }
        I11li1 i11li12 = (I11li1) map.get(i11li1);
        if (i11li12 != null) {
            return i11li12;
        }
        I11li1 i11li1ILil = i11li1.ILil();
        map.put(i11li1, i11li1ILil);
        return i11li1ILil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m13925IiL(lIlii lilii) {
        if (lilii == null) {
            return this.f31901IL1Iii;
        }
        return lilii.f31901IL1Iii == -1 ? this.f31901IL1Iii : (this.f31901IL1Iii - r2) - 1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public lIlii m13927L11I(lIlii lilii, AbstractC1188ili abstractC1188ili) {
        int i;
        if (lilii.f31901IL1Iii != -1 && (i = this.f31902ILil) == lilii.f31902ILil) {
            for (int i2 = 0; i2 < i; i2++) {
                I11li1[] i11li1Arr = this.f31903Ilil;
                i11li1Arr[i2] = i11li1Arr[i2].m13692IL(lilii.f31903Ilil[i2], abstractC1188ili);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m13928iILLL1() {
        int i = this.f31900I1I;
        if (i != -1) {
            return i;
        }
        I11li1[] i11li1Arr = this.f17728IL;
        int i2 = 0;
        int length = i11li1Arr == null ? 0 : i11li1Arr.length;
        int i3 = 0;
        while (i2 < length) {
            I11li1 i11li1 = this.f17728IL[i2];
            if (i11li1 != null) {
                int iI1I = i11li1.I1I();
                if (iI1I == 7 || iI1I == 8) {
                    i2++;
                }
                i3++;
            }
            i2++;
        }
        this.f31900I1I = i3;
        return i3;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m13929lIiI(int i, I11li1 i11li1) {
        I11li1[] i11li1Arr = this.f17728IL;
        if (i11li1Arr == null) {
            I11li1[] i11li1Arr2 = new I11li1[i + 1];
            this.f17728IL = i11li1Arr2;
            i11li1Arr2[i] = i11li1;
        } else {
            int length = i11li1Arr.length;
            if (i >= length) {
                I11li1[] i11li1Arr3 = new I11li1[i + 1];
                this.f17728IL = i11li1Arr3;
                System.arraycopy(i11li1Arr, 0, i11li1Arr3, 0, length);
            }
            this.f17728IL[i] = i11li1;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m13930lLi1LL(int i) {
        for (int length = this.f17728IL.length - 1; length >= 0; length--) {
            if (this.f17728IL[length] != null && i - 1 == 0) {
                return length;
            }
        }
        return 0;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        m13926Ll1(stringBuffer, this);
        return String.valueOf(stringBuffer);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00ce A[ADDED_TO_REGION, LOOP:3: B:83:0x00ce->B:95:0x00e9, LOOP_START, PHI: r2 r8 r12 r13
  0x00ce: PHI (r2v7 int) = (r2v3 int), (r2v8 int) binds: [B:82:0x00cc, B:95:0x00e9] A[DONT_GENERATE, DONT_INLINE]
  0x00ce: PHI (r8v4 int) = (r8v1 int), (r8v5 int) binds: [B:82:0x00cc, B:95:0x00e9] A[DONT_GENERATE, DONT_INLINE]
  0x00ce: PHI (r12v3 int) = (r12v2 int), (r12v6 int) binds: [B:82:0x00cc, B:95:0x00e9] A[DONT_GENERATE, DONT_INLINE]
  0x00ce: PHI (r13v3 int) = (r13v2 int), (r13v4 int) binds: [B:82:0x00cc, B:95:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ef  */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m13931il(p178lLIL.lIlii r17) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p178lLIL.lIlii.m13931il(l丨LIL.lI丨lii):int");
    }

    public lIlii(int i) {
        this.f17729lLi1LL = -1;
        this.f17728IL = new I11li1[i];
        this.f17729lLi1LL = -1;
    }

    public int Ilil(lIlii lilii) {
        int iM13925IiL = m13925IiL(lilii);
        int i = this.f31902ILil;
        if (i == 0) {
            switch (m13931il(lilii)) {
                case -3:
                case -2:
                case -1:
                    return 1;
                case 0:
                    if (iM13925IiL <= 63) {
                        return 0;
                    }
                    return 3;
                case 1:
                case 2:
                case 3:
                    return 2;
                default:
                    return 4;
            }
        }
        if (i == 1 && m13931il(lilii) == 0) {
            if (iM13925IiL <= 63) {
                return 5;
            }
            return 6;
        }
        return 4;
    }
}
