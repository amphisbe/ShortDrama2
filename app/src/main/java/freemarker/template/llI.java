package freemarker.template;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class llI implements InterfaceC3345ill {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f15113ill;

    @Override // freemarker.template.InterfaceC3345ill
    public L111 get(int i) {
        return (L111) this.f15113ill.get(i);
    }

    @Override // freemarker.template.InterfaceC3345ill
    public int size() {
        return this.f15113ill.size();
    }

    public llI(List list) {
        this.f15113ill = list;
    }
}
