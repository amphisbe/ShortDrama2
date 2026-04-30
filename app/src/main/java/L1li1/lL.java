package L1li1;

import L1li1.AbstractC1233il;
import android.content.Context;
import java.util.Collections;
import java.util.Set;
import p058LL.lLi1LL;
import p123iliiL.InterfaceC3397il;

/* JADX INFO: renamed from: L1li1.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lL implements I11li1 {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static volatile I11L f22231Ilil;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final lLi1LL f22232I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p133iLI.IL1Iii f22233IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p133iLI.IL1Iii f22234ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final p201IL1iLI.LlLI1 f1112IL;

    public static lL I1I() {
        I11L i11l = f22231Ilil;
        if (i11l != null) {
            return i11l.I1I();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Set m1674IL(iILLL1 iilll1) {
        return iilll1 instanceof IiL ? Collections.unmodifiableSet(((IiL) iilll1).IL1Iii()) : Collections.singleton(p123iliiL.I1I.ILil("proto"));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m1675lLi1LL(Context context) {
        if (f22231Ilil == null) {
            synchronized (lL.class) {
                try {
                    if (f22231Ilil == null) {
                        f22231Ilil = lLi1LL.IL1Iii().IL1Iii(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // L1li1.I11li1
    public void IL1Iii(LlLI1 llLI1, p123iliiL.ILL ill) {
        this.f22232I1I.IL1Iii(llLI1.mo1647lLi1LL().m1670lLi1LL(llLI1.I1I().mo10706IL()), ILil(llLI1), ill);
    }

    public p201IL1iLI.LlLI1 Ilil() {
        return this.f1112IL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public InterfaceC3397il m1676iILLL1(iILLL1 iilll1) {
        return new lIlii(m1674IL(iilll1), llL1ii.IL1Iii().ILil(iilll1.getName()).I1I(iilll1.getExtras()).IL1Iii(), this);
    }

    public lL(p133iLI.IL1Iii iL1Iii, p133iLI.IL1Iii iL1Iii2, lLi1LL lli1ll, p201IL1iLI.LlLI1 llLI1, p201IL1iLI.iIlLiL iillil) {
        this.f22233IL1Iii = iL1Iii;
        this.f22234ILil = iL1Iii2;
        this.f22232I1I = lli1ll;
        this.f1112IL = llLI1;
        iillil.I1I();
    }

    public final AbstractC1233il ILil(LlLI1 llLI1) {
        AbstractC1233il.IL1Iii iL1IiiMo1662iILLL1 = AbstractC1233il.IL1Iii().mo1661L11I(this.f22233IL1Iii.IL1Iii()).Lil(this.f22234ILil.IL1Iii()).mo1657ILl(llLI1.mo1646iILLL1()).mo1659IiL(new L11I(llLI1.ILil(), llLI1.m1668IL())).mo1662iILLL1(llLI1.I1I().IL1Iii());
        if (llLI1.I1I().Ilil() != null && llLI1.I1I().Ilil().IL1Iii() != null) {
            iL1IiiMo1662iILLL1.mo1660Ll1(llLI1.I1I().Ilil().IL1Iii());
        }
        llLI1.I1I().ILil();
        return iL1IiiMo1662iILLL1.mo1658IL();
    }
}
