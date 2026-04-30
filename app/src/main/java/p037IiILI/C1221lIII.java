package p037IiILI;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: I丨丨iILI.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C1221lIII extends LL1IL {
    public C1221lIII(Object obj, Field field, Class cls) {
        super(obj, field, Array.newInstance((Class<?>) cls, 0).getClass());
    }

    public final void Ilil(Collection collection) {
        int length;
        Object[] objArr = (Object[]) IL1Iii();
        int i = 0;
        if (objArr == null) {
            length = 0;
        } else {
            length = objArr.length;
        }
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) m1268lLi1LL(), length + collection.size());
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, collection.size(), objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[i] = it.next();
            i++;
        }
        I1I(objArr2);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1267IL(Collection collection) {
        int length;
        Object[] objArr = (Object[]) IL1Iii();
        if (objArr == null) {
            length = 0;
        } else {
            length = objArr.length;
        }
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) m1268lLi1LL(), collection.size() + length);
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[length] = it.next();
            length++;
        }
        I1I(objArr2);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Class m1268lLi1LL() {
        return ILil().getType().getComponentType();
    }
}
