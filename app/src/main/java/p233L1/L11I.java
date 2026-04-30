package p233L1;

import iI11.ILL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eclipse.text.edits.MalformedTreeException;
import p165lil.LlLLL;

/* JADX INFO: renamed from: 丨L丨1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f33439I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILL f33440IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public lLi1LL f33441ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public MalformedTreeException f33442Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f19710IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List f19711lLi1LL;

    public L11I(ILL ill, lLi1LL lli1ll, int i) {
        this(ill, lli1ll, i, false);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m15826IL(lLi1LL lli1ll) {
        return true;
    }

    public L11I(ILL ill, lLi1LL lli1ll, int i, boolean z) {
        LlLLL.I1I(ill);
        LlLLL.I1I(lli1ll);
        this.f33440IL1Iii = ill;
        this.f33441ILil = lli1ll;
        if (lli1ll instanceof I1I) {
            ((I1I) lli1ll).m15817LlIl(0);
        }
        this.f33439I1I = i;
        if (z) {
            this.f19710IL = true;
            this.f19711lLi1LL = new ArrayList();
        }
    }

    public final void I1I() {
        for (List list : this.f19711lLi1LL) {
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((lLi1LL) it.next()).m15849(this, this.f33440IL1Iii);
                }
            }
        }
    }

    public void IL1Iii() {
        ArrayList arrayList = new ArrayList();
        this.f19711lLi1LL = arrayList;
        this.f33441ILil.m15832IIi(this, this.f33440IL1Iii, arrayList);
        if (this.f33441ILil.m15840lIlii() > this.f33440IL1Iii.getLength()) {
            throw new MalformedTreeException(null, this.f33441ILil, IiL.IL1Iii("TextEditProcessor.invalid_length"));
        }
    }

    public void ILil() {
        if (this.f33441ILil.m15840lIlii() > this.f33440IL1Iii.getLength()) {
            throw new MalformedTreeException(null, this.f33441ILil, IiL.IL1Iii("TextEditProcessor.invalid_length"));
        }
    }

    public final boolean Ilil() {
        return (this.f33439I1I & 1) != 0;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ILL m15827IiL() {
        if (this.f19710IL) {
            MalformedTreeException malformedTreeException = this.f33442Ilil;
            if (malformedTreeException != null) {
                throw malformedTreeException;
            }
        } else {
            this.f33441ILil.mo15821ILl(this);
        }
        return this.f33441ILil.Lil(this);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m15828L11I() {
        return (this.f33439I1I & 2) != 0;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ILL m15829iILLL1() {
        C3795il c3795il = new C3795il(this.f33441ILil);
        try {
            if (Ilil()) {
                c3795il.I1I(this.f33440IL1Iii);
            }
            lLi1LL[] lli1llArrLlLI1 = this.f33441ILil.LlLI1();
            for (int length = lli1llArrLlLI1.length - 1; length >= 0; length--) {
                lli1llArrLlLI1[length].mo15819l1IIi1(this.f33440IL1Iii);
            }
            c3795il.m15850IL(this.f33440IL1Iii);
            return c3795il.f33448IL1Iii;
        } catch (Throwable th) {
            c3795il.m15850IL(this.f33440IL1Iii);
            throw th;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILL m15830lLi1LL() {
        C3795il c3795il = new C3795il(this.f33441ILil);
        try {
            if (Ilil()) {
                c3795il.I1I(this.f33440IL1Iii);
            }
            I1I();
            this.f33441ILil.m15833LIll(this, this.f33440IL1Iii);
            if (m15828L11I()) {
                this.f33441ILil.m15838ill(this, this.f33440IL1Iii, 0, false);
            }
            c3795il.m15850IL(this.f33440IL1Iii);
            return c3795il.f33448IL1Iii;
        } catch (Throwable th) {
            c3795il.m15850IL(this.f33440IL1Iii);
            throw th;
        }
    }
}
