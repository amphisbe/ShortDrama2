package iLiIi;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class LlLI1 {
    public static Collection I1I(Iterator... itArr) {
        HashMap map = new HashMap();
        for (Iterator it : itArr) {
            while (it.hasNext()) {
                LL1IL ll1il = (LL1IL) it.next();
                map.merge(ll1il.f30091IL1Iii.trim().toLowerCase(), ll1il, new BiFunction() { // from class: iLiIi.Lil
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return LlLI1.ILil((LL1IL) obj, (LL1IL) obj2);
                    }
                });
            }
        }
        return map.values();
    }

    public static LL1IL ILil(LL1IL ll1il, LL1IL ll1il2) {
        return ll1il.f30092ILil >= ll1il2.f30092ILil ? ll1il : ll1il2;
    }
}
