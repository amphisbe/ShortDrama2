package lli;

import org.greenrobot.greendao.generator.PropertyType;

/* JADX INFO: renamed from: lli.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3678LLlI1 {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public boolean f31537I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public PropertyType f31538I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llI f31539IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f31540ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final LL1IL f31541ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f17380ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String f31542Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f17381IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String f17382IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f31543Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f31544LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f17383Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String f17384L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public int f31545iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public String f31546iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String f17385iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f17386lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public String f17387lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f17388llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String f17389lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String f17390il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public L111 f17391lL;

    /* JADX INFO: renamed from: lli.丨丨LLlI1$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final C3678LLlI1 f31547IL1Iii;

        public IL1Iii I1I(String str) {
            this.f31547IL1Iii.f31542Ilil = str;
            this.f31547IL1Iii.f31537I11li1 = str != null;
            return this;
        }

        public IL1Iii IL1Iii() {
            if (!this.f31547IL1Iii.f31540ILL || this.f31547IL1Iii.f31538I1I != PropertyType.Long) {
                throw new RuntimeException("AUTOINCREMENT is only available to primary key properties of type long/Long");
            }
            this.f31547IL1Iii.f17380ILl = true;
            return this;
        }

        public IL1Iii ILil(String str, String str2) {
            this.f31547IL1Iii.f17385iILLL1 = str;
            this.f31547IL1Iii.f17382IiL = AbstractC3677lIII.m13509IL(str);
            this.f31547IL1Iii.f17384L11I = str2;
            this.f31547IL1Iii.f17390il = AbstractC3677lIII.m13509IL(str2);
            return this;
        }

        public IL1Iii Ilil(String str, boolean z) {
            L111 l111 = new L111();
            l111.IL1Iii(this.f31547IL1Iii);
            if (z) {
                l111.m13468lLi1LL();
            }
            l111.m13466IiL(str);
            this.f31547IL1Iii.f31541ILil.IL1Iii(l111);
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public C3678LLlI1 m13539IL() {
            return this.f31547IL1Iii;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public IL1Iii m13540IiL() {
            this.f31547IL1Iii.f31540ILL = true;
            return this;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public IL1Iii m13541L11I() {
            this.f31547IL1Iii.f31543Lil = true;
            return this;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public IL1Iii m13542iILLL1() {
            this.f31547IL1Iii.f31544LlLI1 = true;
            return this;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public IL1Iii m13543lLi1LL() {
            if (!this.f31547IL1Iii.f31538I1I.isScalar()) {
                throw new RuntimeException("Type is already non-primitive");
            }
            this.f31547IL1Iii.f17388llL1ii = true;
            return this;
        }

        public IL1Iii(llI lli2, LL1IL ll1il, PropertyType propertyType, String str) {
            this.f31547IL1Iii = new C3678LLlI1(lli2, ll1il, propertyType, str);
        }
    }

    public void I11li1() {
    }

    public boolean I11L() {
        return this.f31544LlLI1;
    }

    public String Lil() {
        return this.f17384L11I;
    }

    public String LlLI1() {
        return this.f17385iILLL1;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m13533LlLLL(PropertyType propertyType) {
        this.f31538I1I = propertyType;
    }

    public PropertyType iIi1() {
        return this.f31538I1I;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public String m13534lIlii() {
        return this.f17381IL;
    }

    public boolean llliI() {
        return this.f31540ILL;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public String m13535llL1ii() {
        return this.f31542Ilil;
    }

    public String toString() {
        return "Property " + this.f17381IL + " of " + this.f31541ILil.m13487lIiI();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m13536lL() {
        StringBuilder sb = new StringBuilder();
        if (this.f31540ILL) {
            sb.append("PRIMARY KEY");
            if (this.f17383Ll1) {
                sb.append(" ASC");
            }
            if (this.f17386lIiI) {
                sb.append(" DESC");
            }
            if (this.f17380ILl) {
                sb.append(" AUTOINCREMENT");
            }
        }
        if (this.f31544LlLI1 || (this.f31540ILL && this.f31538I1I == PropertyType.String)) {
            sb.append(" NOT NULL");
        }
        if (this.f31543Lil) {
            sb.append(" UNIQUE");
        }
        String strTrim = sb.toString().trim();
        if (sb.length() > 0) {
            this.f17387lIlii = strTrim;
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m13537l(L111 l111) {
        this.f17391lL = l111;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m135381(int i) {
        this.f31545iIi1 = i;
    }

    public C3678LLlI1(llI lli2, LL1IL ll1il, PropertyType propertyType, String str) {
        this.f31539IL1Iii = lli2;
        this.f31541ILil = ll1il;
        this.f17381IL = str;
        this.f31538I1I = propertyType;
    }

    public void iIlLiL() {
        m13536lL();
        if (this.f17389lLi1LL == null) {
            this.f17389lLi1LL = this.f31539IL1Iii.m13512ILl(this.f31538I1I);
        }
        String str = this.f31542Ilil;
        if (str == null) {
            this.f31542Ilil = AbstractC3677lIII.I1I(this.f17381IL);
            this.f31537I11li1 = false;
        } else if (this.f31540ILL && this.f31538I1I == PropertyType.Long && str.equals("_id")) {
            this.f31537I11li1 = false;
        }
        if (this.f31544LlLI1 && !this.f17388llL1ii) {
            this.f31546iIlLiL = this.f31539IL1Iii.Lil(this.f31538I1I);
        } else {
            this.f31546iIlLiL = this.f31539IL1Iii.LlLI1(this.f31538I1I);
        }
    }
}
