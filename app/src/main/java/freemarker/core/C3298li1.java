package freemarker.core;

import freemarker.template.InterfaceC1030;
import freemarker.template.L111;

/* JADX INFO: renamed from: freemarker.core.li丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3298li1 implements InterfaceC1030 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final freemarker.template.iIi1 f14857ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public InterfaceC1030 f14858;

    public final void IL1Iii() {
        if (this.f14858 == null) {
            this.f14858 = this.f14857ill.iterator();
        }
    }

    public C3298li1(freemarker.template.iIi1 iii1) {
        this.f14857ill = iii1;
    }

    @Override // freemarker.template.InterfaceC1030
    public boolean hasNext() {
        IL1Iii();
        return this.f14858.hasNext();
    }

    @Override // freemarker.template.InterfaceC1030
    public L111 next() {
        IL1Iii();
        return this.f14858.next();
    }
}
