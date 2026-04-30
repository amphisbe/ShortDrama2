package p042L1ll;

import freemarker.template.L111;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: L1丨ll.LlLiL丨L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlLiLL extends lIiI {
    public LlLiLL(iILLL1 iilll1) {
        super(iilll1);
    }

    @Override // p042L1ll.lIiI, freemarker.template.l
    public /* bridge */ /* synthetic */ L111 get(String str) {
        return super.get(str);
    }

    @Override // p042L1ll.lIiI, freemarker.template.l
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // p042L1ll.lIiI
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L111 mo1756lLi1LL(Class cls) {
        Object[] enumConstants = cls.getEnumConstants();
        if (enumConstants == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : enumConstants) {
            Enum r2 = (Enum) obj;
            linkedHashMap.put(r2.name(), r2);
        }
        return new iI1iI(linkedHashMap, m1789IiL());
    }
}
