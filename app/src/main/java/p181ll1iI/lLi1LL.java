package p181ll1iI;

import p276LL1i1.I1I;
import p276LL1i1.IL1Iii;

/* JADX INFO: renamed from: l丨l1iI.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String[] f31929I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f31930IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public volatile String f31931ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f31932ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public I1I f31933Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String[] f17768IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public I1I f17769IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public volatile String f17770Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public I1I f17771L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public I1I f17772iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public I1I f17773lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public volatile String f17774il;

    public I1I I1I() {
        if (this.f17773lLi1LL == null) {
            I1I i1iCompileStatement = this.f31930IL1Iii.compileStatement(IL.ILL("INSERT OR REPLACE INTO ", this.f31932ILil, this.f31929I1I));
            synchronized (this) {
                try {
                    if (this.f17773lLi1LL == null) {
                        this.f17773lLi1LL = i1iCompileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f17773lLi1LL != i1iCompileStatement) {
                i1iCompileStatement.close();
            }
        }
        return this.f17773lLi1LL;
    }

    public I1I IL1Iii() {
        if (this.f17771L11I == null) {
            this.f17771L11I = this.f31930IL1Iii.compileStatement(IL.m13957L11I(this.f31932ILil));
        }
        return this.f17771L11I;
    }

    public I1I ILil() {
        if (this.f17769IiL == null) {
            I1I i1iCompileStatement = this.f31930IL1Iii.compileStatement(IL.m13961il(this.f31932ILil, this.f17768IL));
            synchronized (this) {
                try {
                    if (this.f17769IiL == null) {
                        this.f17769IiL = i1iCompileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f17769IiL != i1iCompileStatement) {
                i1iCompileStatement.close();
            }
        }
        return this.f17769IiL;
    }

    public String Ilil() {
        if (this.f17774il == null) {
            this.f17774il = IL.m13956Ll1(this.f31932ILil, "T", this.f31929I1I, false);
        }
        return this.f17774il;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public I1I m13962IL() {
        if (this.f31933Ilil == null) {
            I1I i1iCompileStatement = this.f31930IL1Iii.compileStatement(IL.ILL("INSERT INTO ", this.f31932ILil, this.f31929I1I));
            synchronized (this) {
                try {
                    if (this.f31933Ilil == null) {
                        this.f31933Ilil = i1iCompileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f31933Ilil != i1iCompileStatement) {
                i1iCompileStatement.close();
            }
        }
        return this.f31933Ilil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public I1I m13963IiL() {
        if (this.f17772iILLL1 == null) {
            I1I i1iCompileStatement = this.f31930IL1Iii.compileStatement(IL.m13959lIiI(this.f31932ILil, this.f31929I1I, this.f17768IL));
            synchronized (this) {
                try {
                    if (this.f17772iILLL1 == null) {
                        this.f17772iILLL1 = i1iCompileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f17772iILLL1 != i1iCompileStatement) {
                i1iCompileStatement.close();
            }
        }
        return this.f17772iILLL1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m13964iILLL1() {
        if (this.f17770Ll1 == null) {
            this.f17770Ll1 = Ilil() + "WHERE ROWID=?";
        }
        return this.f17770Ll1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m13965lLi1LL() {
        if (this.f31931ILL == null) {
            StringBuilder sb = new StringBuilder(Ilil());
            sb.append("WHERE ");
            IL.Ilil(sb, "T", this.f17768IL);
            this.f31931ILL = sb.toString();
        }
        return this.f31931ILL;
    }

    public lLi1LL(IL1Iii iL1Iii, String str, String[] strArr, String[] strArr2) {
        this.f31930IL1Iii = iL1Iii;
        this.f31932ILil = str;
        this.f31929I1I = strArr;
        this.f17768IL = strArr2;
    }
}
