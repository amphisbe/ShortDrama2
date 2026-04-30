package freemarker.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class I1LI11 {

    public static class IL1Iii implements Comparator {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            Map.Entry entry = (Map.Entry) obj;
            ii111i ii111iVar = (ii111i) entry.getValue();
            Map.Entry entry2 = (Map.Entry) obj2;
            ii111i ii111iVar2 = (ii111i) entry2.getValue();
            int i = ii111iVar.f14771L11 - ii111iVar2.f14771L11;
            if (i != 0) {
                return i;
            }
            int i2 = ii111iVar.f14774 - ii111iVar2.f14774;
            if (i2 != 0) {
                return i2;
            }
            if (entry == entry2) {
                return 0;
            }
            return ((String) entry.getKey()).compareTo((String) entry.getKey());
        }
    }

    public static ii111i IL1Iii(ii111i ii111iVar) {
        while (ii111iVar instanceof C3312II) {
            ii111iVar = ((C3312II) ii111iVar).LIlLi();
        }
        return ii111iVar;
    }

    public static List ILil(Map map) {
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, new IL1Iii());
        return arrayList;
    }
}
