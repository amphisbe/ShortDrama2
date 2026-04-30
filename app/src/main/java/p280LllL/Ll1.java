package p280LllL;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p016IiL.LlLI1;

/* JADX INFO: renamed from: 丨丨LllL.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class Ll1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Map f34091IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Map f34092ILil;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(16);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(16);
        IL1Iii(linkedHashMap, linkedHashMap2, Boolean.TYPE, Boolean.class);
        IL1Iii(linkedHashMap, linkedHashMap2, Byte.TYPE, Byte.class);
        IL1Iii(linkedHashMap, linkedHashMap2, Character.TYPE, Character.class);
        IL1Iii(linkedHashMap, linkedHashMap2, Double.TYPE, Double.class);
        IL1Iii(linkedHashMap, linkedHashMap2, Float.TYPE, Float.class);
        IL1Iii(linkedHashMap, linkedHashMap2, Integer.TYPE, Integer.class);
        IL1Iii(linkedHashMap, linkedHashMap2, Long.TYPE, Long.class);
        IL1Iii(linkedHashMap, linkedHashMap2, Short.TYPE, Short.class);
        IL1Iii(linkedHashMap, linkedHashMap2, Void.TYPE, Void.class);
        f34091IL1Iii = Collections.unmodifiableMap(linkedHashMap);
        f34092ILil = Collections.unmodifiableMap(linkedHashMap2);
    }

    public static Set ILil() {
        return f34092ILil.keySet();
    }

    public static Class I1I(Class cls) {
        LlLI1.m416llL1ii(cls);
        Class cls2 = (Class) f34092ILil.get(cls);
        if (cls2 == null) {
            return cls;
        }
        return cls2;
    }

    public static void IL1Iii(Map map, Map map2, Class cls, Class cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Class m17182IL(Class cls) {
        LlLI1.m416llL1ii(cls);
        Class cls2 = (Class) f34091IL1Iii.get(cls);
        if (cls2 == null) {
            return cls;
        }
        return cls2;
    }
}
