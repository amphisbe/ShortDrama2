package freemarker.core;

import freemarker.template.InterfaceC1030;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: renamed from: freemarker.core.丨丨lLILiL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class lLILiL implements freemarker.template.iIi1 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public InterfaceC1030 f14999ill;

    public InterfaceC1030 I1I() {
        return this.f14999ill;
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() {
        InterfaceC1030 interfaceC1030 = this.f14999ill;
        if (interfaceC1030 == null) {
            throw new IllegalStateException("Can't return the iterator again, as this TemplateCollectionModel can only be iterated once.");
        }
        this.f14999ill = null;
        return interfaceC1030;
    }

    public lLILiL(InterfaceC1030 interfaceC1030) {
        NullArgumentException.check(interfaceC1030);
        this.f14999ill = interfaceC1030;
    }
}
