package freemarker.core;

import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: renamed from: freemarker.core.L11Li丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class L11Li extends L1I1Ll {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final InterfaceC3345ill f14643L11;

    public L11Li(InterfaceC1030 interfaceC1030, InterfaceC3345ill interfaceC3345ill) {
        super(interfaceC1030, true);
        NullArgumentException.check(interfaceC3345ill);
        this.f14643L11 = interfaceC3345ill;
    }

    @Override // freemarker.core.C1lIii
    /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
    public L11Li mo9476iILLL1() {
        return this;
    }

    @Override // freemarker.template.iIlLiL
    public boolean isEmpty() {
        return this.f14643L11.size() == 0;
    }

    @Override // freemarker.template.iIlLiL
    public int size() {
        return this.f14643L11.size();
    }
}
