package ilIlIiI;

import java.util.LinkedList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LinkedList f30408IL1Iii = new LinkedList();

    public final boolean I1I(Object obj) {
        return this.f30408IL1Iii.contains(obj);
    }

    public Object IL1Iii() {
        return this.f30408IL1Iii.poll();
    }

    public void ILil() {
        this.f30408IL1Iii.clear();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean mo10668IL(Object obj) {
        if (I1I(obj)) {
            return false;
        }
        return this.f30408IL1Iii.add(obj);
    }
}
