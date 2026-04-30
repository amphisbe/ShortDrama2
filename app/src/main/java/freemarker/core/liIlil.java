package freemarker.core;

import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;

/* JADX INFO: renamed from: freemarker.core.liIl丨il, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class liIlil implements InterfaceC1030 {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f14854L11 = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final InterfaceC3345ill f14855ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Integer f14856;

    @Override // freemarker.template.InterfaceC1030
    public boolean hasNext() {
        if (this.f14856 == null) {
            try {
                this.f14856 = Integer.valueOf(this.f14855ill.size());
            } catch (TemplateModelException e) {
                throw new RuntimeException("Error when getting sequence size", e);
            }
        }
        return this.f14854L11 < this.f14856.intValue();
    }

    @Override // freemarker.template.InterfaceC1030
    public L111 next() {
        InterfaceC3345ill interfaceC3345ill = this.f14855ill;
        int i = this.f14854L11;
        this.f14854L11 = i + 1;
        return interfaceC3345ill.get(i);
    }

    public liIlil(InterfaceC3345ill interfaceC3345ill) {
        this.f14855ill = interfaceC3345ill;
    }
}
