package llliI;

import java.util.List;
import p110iiIIi11.IL1Iii;

/* JADX INFO: renamed from: llliI.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL implements IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public List f31610IL1Iii;

    @Override // p110iiIIi11.IL1Iii
    public int IL1Iii() {
        return this.f31610IL1Iii.size();
    }

    @Override // p110iiIIi11.IL1Iii
    public Object getItem(int i) {
        return (i < 0 || i >= this.f31610IL1Iii.size()) ? "" : this.f31610IL1Iii.get(i);
    }

    public IL(List list) {
        this.f31610IL1Iii = list;
    }
}
