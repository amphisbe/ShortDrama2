package p210IlL;

import java.util.List;
import org.greenrobot.eclipse.jdt.internal.formatter.Token;

/* JADX INFO: renamed from: 丨IlL丨.ii丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class ii1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f33182I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f33185Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f19342IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Token f19343IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Token f19344L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Token f19345iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f19346lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f33183IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f33184ILil = 0;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f19347il = false;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m15667L11I() {
        this.f19347il = true;
    }

    /* JADX INFO: renamed from: 丨il */
    public abstract boolean mo13569il(Token token, int i);

    public int I1I() {
        return this.f33185Ilil;
    }

    public Token IL1Iii() {
        return this.f19343IiL;
    }

    public int ILil() {
        return this.f19346lLi1LL;
    }

    public Token Ilil() {
        return this.f19345iILLL1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Token m15665IL() {
        return this.f19344L11I;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m15666IiL() {
        return this.f33182I1I;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m15668iILLL1() {
        return this.f19342IL;
    }

    public int ILL(List list, int i) {
        int iM15272ILl;
        Token token;
        m15669lLi1LL(list, i);
        while (true) {
            boolean z = true;
            if (i >= list.size()) {
                return list.size() - 1;
            }
            if (this.f19347il) {
                m15669lLi1LL(list, i);
            }
            this.f19344L11I = null;
            if (i < list.size() - 1) {
                this.f19344L11I = (Token) list.get(i + 1);
            }
            int iM15286lIiI = this.f19343IiL.m15286lIiI();
            Token token2 = this.f19344L11I;
            if (token2 != null) {
                iM15272ILl = token2.m15272ILl();
            } else {
                iM15272ILl = 0;
            }
            this.f19346lLi1LL = Math.max(iM15286lIiI, iM15272ILl);
            boolean zI11L = this.f19343IiL.I11L();
            this.f19342IL = zI11L;
            if (this.f19346lLi1LL == 0) {
                if (!zI11L && ((token = this.f19344L11I) == null || !token.llliI())) {
                    z = false;
                }
                this.f19342IL = z;
            }
            if (!mo13569il(this.f19343IiL, i)) {
                return i;
            }
            Token token3 = this.f19344L11I;
            if (token3 != null) {
                this.f19345iILLL1 = this.f19343IiL;
                this.f19343IiL = token3;
                int i2 = this.f19346lLi1LL;
                this.f33185Ilil = i2;
                this.f33182I1I = this.f19342IL;
                if (i2 > 0) {
                    this.f33182I1I = token3.llliI();
                }
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m15669lLi1LL(List list, int i) {
        int iM15286lIiI;
        Token token;
        if (!list.isEmpty()) {
            boolean z = false;
            this.f19347il = false;
            this.f19344L11I = null;
            this.f19345iILLL1 = null;
            if (i > 0) {
                this.f19345iILLL1 = (Token) list.get(i - 1);
            }
            this.f19343IiL = (Token) list.get(i);
            Token token2 = this.f19345iILLL1;
            if (token2 != null) {
                iM15286lIiI = token2.m15286lIiI();
            } else {
                iM15286lIiI = 0;
            }
            this.f33185Ilil = Math.max(iM15286lIiI, this.f19343IiL.m15272ILl());
            boolean zLlliI = this.f19343IiL.llliI();
            this.f33182I1I = zLlliI;
            if (this.f33185Ilil == 0) {
                if (zLlliI || ((token = this.f19345iILLL1) != null && token.I11L())) {
                    z = true;
                }
                this.f33182I1I = z;
            }
        }
    }
}
