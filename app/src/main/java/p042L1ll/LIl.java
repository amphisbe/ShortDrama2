package p042L1ll;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.safedk.android.analytics.brandsafety.m;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.StringTokenizer;
import li1.lL;

/* JADX INFO: renamed from: L1丨ll.LI丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class LIl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Set f22261IL1Iii = ILil();

    public static boolean I1I(Method method) {
        return f22261IL1Iii.contains(method);
    }

    public static Map IL1Iii() {
        HashMap map = new HashMap();
        map.put(TypedValues.Custom.S_BOOLEAN, Boolean.TYPE);
        map.put("byte", Byte.TYPE);
        map.put("char", Character.TYPE);
        map.put("short", Short.TYPE);
        map.put(m.w, Integer.TYPE);
        map.put("long", Long.TYPE);
        map.put(TypedValues.Custom.S_FLOAT, Float.TYPE);
        map.put("double", Double.TYPE);
        return map;
    }

    public static final Set ILil() throws Throwable {
        try {
            Properties propertiesM13075lIiI = lL.m13075lIiI(iILLL1.class, "unsafeMethods.properties");
            HashSet hashSet = new HashSet((propertiesM13075lIiI.size() * 4) / 3, 1.0f);
            Map mapIL1Iii = IL1Iii();
            Iterator it = propertiesM13075lIiI.keySet().iterator();
            while (it.hasNext()) {
                try {
                    hashSet.add(m1721IL((String) it.next(), mapIL1Iii));
                } catch (ClassNotFoundException e) {
                    if (C1236Lil.f22267LlLI1) {
                        throw e;
                    }
                } catch (NoSuchMethodException e2) {
                    if (C1236Lil.f22267LlLI1) {
                        throw e2;
                    }
                }
            }
            return hashSet;
        } catch (Exception e3) {
            throw new RuntimeException("Could not load unsafe method set", e3);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Method m1721IL(String str, Map map) {
        int iIndexOf = str.indexOf(40);
        int iLastIndexOf = str.lastIndexOf(46, iIndexOf);
        Class clsM13070IL = lL.m13070IL(str.substring(0, iLastIndexOf));
        String strSubstring = str.substring(iLastIndexOf + 1, iIndexOf);
        StringTokenizer stringTokenizer = new StringTokenizer(str.substring(iIndexOf + 1, str.length() - 1), ",");
        int iCountTokens = stringTokenizer.countTokens();
        Class<?>[] clsArr = new Class[iCountTokens];
        for (int i = 0; i < iCountTokens; i++) {
            String strNextToken = stringTokenizer.nextToken();
            Class<?> cls = (Class) map.get(strNextToken);
            clsArr[i] = cls;
            if (cls == null) {
                clsArr[i] = lL.m13070IL(strNextToken);
            }
        }
        return clsM13070IL.getMethod(strSubstring, clsArr);
    }
}
