package org.greenrobot.eclipse.jdt.internal.formatter;

import java.util.List;
import p259llii.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Token {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f32803I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f32804IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f32805ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f32806ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f18855ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f32807Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f18856IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f18857IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f32808Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public IL1Iii f32809LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f18858Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f18859L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f18860iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f18861lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public List f18862lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Token f18863llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f18864lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f18865il;

    public static class IL1Iii {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public static final IL1Iii f32810ILL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public static final IL1Iii f18866L11I;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public static final IL1Iii f18867il;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f32811I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final WrapMode f32812IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f32813ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f32814Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f18868IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final boolean f18869IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final boolean f18870iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final float f18871lLi1LL;

        public IL1Iii(WrapMode wrapMode, int i, int i2, int i3, int i4, float f, boolean z, boolean z2) {
            this.f32812IL1Iii = wrapMode;
            this.f32813ILil = i;
            this.f32811I1I = i2;
            this.f18868IL = i3;
            this.f32814Ilil = i4;
            this.f18871lLi1LL = f;
            this.f18870iILLL1 = z;
            this.f18869IiL = z2;
        }

        static {
            WrapMode wrapMode = WrapMode.DISABLED;
            f18866L11I = new IL1Iii(wrapMode, 0, 0);
            f18867il = new IL1Iii(wrapMode, 0, 0);
            f32810ILL = new IL1Iii(wrapMode, 0, 0);
        }

        public IL1Iii(WrapMode wrapMode, int i, int i2) {
            this(wrapMode, i, -1, i2, 0, 1.0f, false, false);
        }
    }

    public enum WrapMode {
        DISABLED,
        WHERE_NECESSARY,
        TOP_PRIORITY,
        FORCE,
        BLOCK_INDENT;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static WrapMode[] valuesCustom() {
            WrapMode[] wrapModeArrValuesCustom = values();
            int length = wrapModeArrValuesCustom.length;
            WrapMode[] wrapModeArr = new WrapMode[length];
            System.arraycopy(wrapModeArrValuesCustom, 0, wrapModeArr, 0, length);
            return wrapModeArr;
        }
    }

    public Token(int i, int i2, int i3) {
        this.f18857IiL = true;
        this.f18859L11I = true;
        this.f32804IL1Iii = i;
        this.f32806ILil = i2;
        this.f32803I1I = i3;
    }

    public void I1I() {
        this.f18860iILLL1 = 0;
    }

    public void IL1Iii() {
        m15282LlLLL(1);
    }

    public void ILil() {
        m15287lIII(1);
    }

    public void Ilil() {
        this.f32807Ilil = false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m15274IL() {
        this.f18864lLi1LL = 0;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public void m15275L11() {
        this.f18856IL = true;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m15285l1IIi1() {
        this.f32808Lil = true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15290lLi1LL() {
        this.f18856IL = false;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m15298() {
        this.f32807Ilil = true;
    }

    public boolean I11L() {
        return this.f32807Ilil;
    }

    public boolean I11li1() {
        return this.f18859L11I;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m15271IIiI() {
        this.f32805ILL--;
    }

    public int ILL() {
        return this.f32805ILL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int m15272ILl() {
        if (this.f18865il) {
            return 1;
        }
        return this.f18864lLi1LL;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m15273IIi(boolean z) {
        this.f18855ILl = z;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m15276L111(int i) {
        this.f18858Ll1 = i;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m15277LIll(IL1Iii iL1Iii) {
        this.f32809LlLI1 = iL1Iii;
    }

    public void LL1IL(int i) {
        this.f18861lIiI = i;
    }

    public Token Lil() {
        return this.f18863llL1ii;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String m15278LlIl(String str) {
        return str.substring(this.f32804IL1Iii, this.f32806ILil + 1);
    }

    public IL1Iii LlLI1() {
        return this.f32809LlLI1;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public List m15279Ll1() {
        return this.f18862lIlii;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m15280L1l(boolean z) {
        this.f18859L11I = z;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m15281L11I() {
        return this.f18861lIiI;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m15282LlLLL(int i) {
        this.f18860iILLL1 = Math.max(this.f18860iILLL1, i);
    }

    public boolean iIi1() {
        switch (this.f32803I1I) {
            case 1001:
            case 1002:
            case 1003:
                return true;
            default:
                return false;
        }
    }

    public boolean iIlLiL() {
        return this.f32808Lil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m15283iILLL1() {
        return (this.f32806ILil - this.f32804IL1Iii) + 1;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m15284ill(boolean z) {
        this.f18865il = z;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int m15286lIiI() {
        return this.f18860iILLL1;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m15287lIII(int i) {
        this.f18864lLi1LL = Math.max(this.f18864lLi1LL, i);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m15288lIlii() {
        this.f32805ILL++;
    }

    public void llI(Token token) {
        this.f18863llL1ii = token;
    }

    public boolean llliI() {
        return this.f18856IL;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m15289llL1ii() {
        return this.f18863llL1ii != null;
    }

    public String toString() {
        return "[" + this.f32804IL1Iii + "-" + this.f32806ILil + "]";
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m15291iILLl(boolean z) {
        this.f18857IiL = z;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m15292il() {
        return this.f18858Ll1;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean m15293lL() {
        return this.f18857IiL;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m15294l() {
        return this.f18855ILl;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m15295(List list) {
        this.f18862lIlii = list;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m15296LLlI1(int i) {
        this.f32805ILL = i;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m152971() {
        WrapMode wrapMode;
        IL1Iii iL1Iii = this.f32809LlLI1;
        return (iL1Iii == null || (wrapMode = iL1Iii.f32812IL1Iii) == WrapMode.DISABLED || wrapMode == WrapMode.BLOCK_INDENT) ? false : true;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Token m15270IiL(L111 l111, int i) {
        int iIIi1 = l111.iIi1();
        int iLlLI1 = l111.LlLI1();
        if (i == 1001) {
            while (iLlLI1 >= iIIi1) {
                char c = l111.f33814LlLI1[iLlLI1];
                if (c != '\r' && c != '\n') {
                    break;
                }
                iLlLI1--;
            }
        }
        return new Token(iIIi1, iLlLI1, i);
    }

    public Token(Token token) {
        this(token, token.f32804IL1Iii, token.f32806ILil, token.f32803I1I);
    }

    public Token(Token token, int i, int i2, int i3) {
        this.f18857IiL = true;
        this.f18859L11I = true;
        this.f32804IL1Iii = i;
        this.f32806ILil = i2;
        this.f32803I1I = i3;
        this.f18856IL = token.f18856IL;
        this.f32807Ilil = token.f32807Ilil;
        this.f18864lLi1LL = token.f18864lLi1LL;
        this.f18860iILLL1 = token.f18860iILLL1;
        this.f18857IiL = token.f18857IiL;
        this.f18859L11I = token.f18859L11I;
        this.f32805ILL = token.f32805ILL;
        this.f32808Lil = token.f32808Lil;
        this.f32809LlLI1 = token.f32809LlLI1;
        this.f18863llL1ii = token.f18863llL1ii;
        this.f18862lIlii = token.f18862lIlii;
    }
}
