package p165lil;

import p041L1.IL;

/* JADX INFO: renamed from: li丨l.l丨丨i11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class li11 implements L1l {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31349I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f31351ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f17221IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final L1l f17220lLi1LL = new li11(0, "unknown", 0, IL.IL1Iii("ok"), null);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final L1l f17219iILLL1 = new li11(8, "unknown", 1, "", null);

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final L1l[] f17218IiL = new L1l[0];

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f31350IL1Iii = 0;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Throwable f31352Ilil = null;

    public li11(int i, String str, int i2, String str2, Throwable th) {
        m13253Ll1(i);
        ILL(str);
        m13252IiL(i2);
        m13255il(str2);
        m13254L11I(th);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m13253Ll1(int i) {
        boolean z = true;
        if (i != 0 && i != 4 && i != 2 && i != 1 && i != 8) {
            z = false;
        }
        LlLLL.IL1Iii(z);
        this.f31350IL1Iii = i;
    }

    @Override // p165lil.L1l
    /* JADX INFO: renamed from: l丨Li1LL */
    public boolean mo10430lLi1LL() {
        return false;
    }

    @Override // p165lil.L1l
    public boolean I1I() {
        return this.f31350IL1Iii == 0;
    }

    @Override // p165lil.L1l
    public Throwable IL1Iii() {
        return this.f31352Ilil;
    }

    public void ILL(String str) {
        LlLLL.IL1Iii(str != null && str.length() > 0);
        this.f31351ILil = str;
    }

    @Override // p165lil.L1l
    public boolean ILil(int i) {
        return (i & this.f31350IL1Iii) != 0;
    }

    @Override // p165lil.L1l
    public String Ilil() {
        return this.f31351ILil;
    }

    @Override // p165lil.L1l
    /* JADX INFO: renamed from: I丨L */
    public int mo10427IL() {
        return this.f31350IL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m13252IiL(int i) {
        this.f31349I1I = i;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m13254L11I(Throwable th) {
        this.f31352Ilil = th;
    }

    @Override // p165lil.L1l
    public L1l[] getChildren() {
        return f17218IiL;
    }

    @Override // p165lil.L1l
    public int getCode() {
        return this.f31349I1I;
    }

    @Override // p165lil.L1l
    public String getMessage() {
        return this.f17221IL;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Status ");
        int i = this.f31350IL1Iii;
        if (i == 0) {
            sb.append("OK");
        } else if (i == 4) {
            sb.append("ERROR");
        } else if (i == 2) {
            sb.append("WARNING");
        } else if (i == 1) {
            sb.append("INFO");
        } else if (i == 8) {
            sb.append("CANCEL");
        } else {
            sb.append("severity=");
            sb.append(this.f31350IL1Iii);
        }
        sb.append(": ");
        sb.append(this.f31351ILil);
        sb.append(" code=");
        sb.append(this.f31349I1I);
        sb.append(' ');
        sb.append(this.f17221IL);
        sb.append(' ');
        sb.append(this.f31352Ilil);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m13255il(String str) {
        if (str == null) {
            this.f17221IL = "";
        } else {
            this.f17221IL = str;
        }
    }

    public li11(int i, String str, String str2, Throwable th) {
        m13253Ll1(i);
        ILL(str);
        m13255il(str2);
        m13254L11I(th);
        m13252IiL(0);
    }

    public li11(int i, String str, String str2) {
        m13253Ll1(i);
        ILL(str);
        m13255il(str2);
        m13252IiL(0);
        m13254L11I(null);
    }
}
