package freemarker.core;

import freemarker.template.InterfaceC1030;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: renamed from: freemarker.core.LLi丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LLi extends L1I1Ll {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final freemarker.template.iIlLiL f14667L11;

    @Override // freemarker.core.C1lIii
    /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
    public LLi mo9476iILLL1() {
        return new LLi(I1I(), this.f14667L11, true);
    }

    @Override // freemarker.template.iIlLiL
    public boolean isEmpty() {
        return this.f14667L11.isEmpty();
    }

    @Override // freemarker.template.iIlLiL
    public int size() {
        return this.f14667L11.size();
    }

    public LLi(InterfaceC1030 interfaceC1030, freemarker.template.iIlLiL iillil, boolean z) {
        super(interfaceC1030, z);
        NullArgumentException.check(iillil);
        this.f14667L11 = iillil;
    }
}
