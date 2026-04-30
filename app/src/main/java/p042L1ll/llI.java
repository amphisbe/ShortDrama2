package p042L1ll;

import java.util.AbstractList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class llI extends AbstractList {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Object[] f1217ill;

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        return this.f1217ill[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f1217ill.length;
    }

    public llI(Object[] objArr) {
        this.f1217ill = objArr;
    }
}
