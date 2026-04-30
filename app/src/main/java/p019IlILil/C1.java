package p019IlILil;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: IlIL丨il.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class C1 {
    public static final List IL1Iii(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1198lIII abstractC1198lIII = (AbstractC1198lIII) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", abstractC1198lIII.IL1Iii());
            bundle.putLong("event_timestamp", abstractC1198lIII.ILil());
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static final void ILil(int i, List list) {
        list.add(AbstractC1198lIII.I1I(i, System.currentTimeMillis()));
    }
}
