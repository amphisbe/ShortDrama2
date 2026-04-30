package lli;

import org.greenrobot.greendao.generator.PropertyType;

/* JADX INFO: renamed from: lli.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IIi {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final LL1IL f31502I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llI f31503IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final LL1IL f31504ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String[] f31505Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final C3678LLlI1[] f17338IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean f17339IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String f17340iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean[] f17341lLi1LL;

    /* JADX INFO: renamed from: lli.I丨Ii$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f31506IL1Iii;

        static {
            int[] iArr = new int[PropertyType.values().length];
            f31506IL1Iii = iArr;
            try {
                iArr[PropertyType.Byte.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31506IL1Iii[PropertyType.Short.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31506IL1Iii[PropertyType.Int.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31506IL1Iii[PropertyType.Long.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31506IL1Iii[PropertyType.Boolean.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31506IL1Iii[PropertyType.Float.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public String I1I() {
        return this.f17340iILLL1;
    }

    public boolean IL1Iii(PropertyType propertyType) {
        switch (IL1Iii.f31506IL1Iii[propertyType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public C3678LLlI1[] ILil() {
        return this.f17338IL;
    }

    public LL1IL Ilil() {
        return this.f31502I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String[] m13461IL() {
        return this.f31505Ilil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m13462IiL() {
        return this.f17339IiL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m13463L11I(String str) {
        this.f17340iILLL1 = str;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m13464iILLL1() {
        C3678LLlI1 c3678LLlI1M13495lL = this.f31502I1I.m13495lL();
        C3678LLlI1[] c3678LLlI1Arr = this.f17338IL;
        if (c3678LLlI1Arr.length != 1 || c3678LLlI1M13495lL == null) {
            throw new RuntimeException("Currently only single FK columns are supported: " + this);
        }
        C3678LLlI1 c3678LLlI1 = c3678LLlI1Arr[0];
        PropertyType propertyTypeIIi1 = c3678LLlI1.iIi1();
        if (propertyTypeIIi1 == null) {
            propertyTypeIIi1 = c3678LLlI1M13495lL.iIi1();
            c3678LLlI1.m13533LlLLL(propertyTypeIIi1);
            c3678LLlI1.iIlLiL();
            c3678LLlI1.I11li1();
        } else if (propertyTypeIIi1 != c3678LLlI1M13495lL.iIi1()) {
            System.err.println("Warning to-one property type does not match target key type: " + this);
        }
        this.f31505Ilil[0] = this.f31503IL1Iii.LlLI1(propertyTypeIIi1);
        this.f17341lLi1LL[0] = IL1Iii(propertyTypeIIi1);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m13465lLi1LL() {
        if (this.f17340iILLL1 == null) {
            char[] charArray = this.f31502I1I.m13487lIiI().toCharArray();
            charArray[0] = Character.toLowerCase(charArray[0]);
            this.f17340iILLL1 = new String(charArray);
        }
    }

    public String toString() {
        LL1IL ll1il = this.f31504ILil;
        String strM13487lIiI = ll1il != null ? ll1il.m13487lIiI() : null;
        LL1IL ll1il2 = this.f31502I1I;
        return "ToOne '" + this.f17340iILLL1 + "' from " + strM13487lIiI + " to " + (ll1il2 != null ? ll1il2.m13487lIiI() : null);
    }

    public IIi(llI lli2, LL1IL ll1il, LL1IL ll1il2, C3678LLlI1[] c3678LLlI1Arr, boolean z) {
        this.f31503IL1Iii = lli2;
        this.f31504ILil = ll1il;
        this.f31502I1I = ll1il2;
        this.f17338IL = c3678LLlI1Arr;
        this.f17339IiL = z;
        this.f31505Ilil = new String[c3678LLlI1Arr.length];
        this.f17341lLi1LL = new boolean[c3678LLlI1Arr.length];
    }
}
