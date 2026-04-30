package p042L1ll;

import java.lang.reflect.Array;
import java.util.AbstractList;

/* JADX INFO: renamed from: L1丨ll.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L11 extends AbstractList {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Object f1151ill;

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        return Array.get(this.f1151ill, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return Array.getLength(this.f1151ill);
    }

    public L11(Object obj) {
        this.f1151ill = obj;
    }
}
