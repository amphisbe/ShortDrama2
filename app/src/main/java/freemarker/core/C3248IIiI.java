package freemarker.core;

import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;

/* JADX INFO: renamed from: freemarker.core.I丨Ii丨I, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3248IIiI implements InterfaceC1030 {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f14636L11 = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final InterfaceC3345ill f14637ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f14638;

    @Override // freemarker.template.InterfaceC1030
    public boolean hasNext() {
        return this.f14636L11 < this.f14638;
    }

    @Override // freemarker.template.InterfaceC1030
    public L111 next() {
        InterfaceC3345ill interfaceC3345ill = this.f14637ill;
        int i = this.f14636L11;
        this.f14636L11 = i + 1;
        return interfaceC3345ill.get(i);
    }

    public C3248IIiI(InterfaceC3345ill interfaceC3345ill) {
        this.f14637ill = interfaceC3345ill;
        this.f14638 = interfaceC3345ill.size();
    }
}
