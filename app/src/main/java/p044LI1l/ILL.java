package p044LI1l;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lILi1lLl.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f22383IL1Iii = new ArrayList();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f22384ILil;

    public synchronized boolean I1I(List list) {
        this.f22383IL1Iii.clear();
        if (list.size() <= this.f22384ILil) {
            return this.f22383IL1Iii.addAll(list);
        }
        iILLL1.m12885lLi1LL().ILL("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f22384ILil);
        return this.f22383IL1Iii.addAll(list.subList(0, this.f22384ILil));
    }

    public synchronized List ILil() {
        return Collections.unmodifiableList(new ArrayList(this.f22383IL1Iii));
    }

    public ILL(int i) {
        this.f22384ILil = i;
    }

    public List IL1Iii() {
        List listILil = ILil();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listILil.size(); i++) {
            arrayList.add(((AbstractC1249il) listILil.get(i)).m1871IiL());
        }
        return arrayList;
    }
}
