package com.bytedance.sdk.openadsdk.mediation.Rct.LQ;

import com.bytedance.sdk.openadsdk.mediation.Is.id;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.LQ.gb$gb, reason: collision with other inner class name */
    public static class C0292gb {
        public int gb;
        public String pFY;

        public int gb() {
            return this.gb;
        }

        public void gb(int i) {
            this.gb = i;
        }

        public String pFY() {
            return this.pFY;
        }

        public void gb(String str) {
            this.pFY = str;
        }
    }

    public static C0292gb gb(Object obj, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar, int i) {
        String strDb;
        String strPn;
        String[] strArrOfk;
        if (gbVar == null) {
            return null;
        }
        try {
            strDb = gbVar.Db();
            strPn = gbVar.pn();
            strArrOfk = i != 1 ? i != 3 ? i != 5 ? i != 7 ? i != 8 ? null : gbVar.Ofk() : gbVar.id() : gbVar.Is() : gbVar.Rct() : gbVar.LQ();
        } catch (Throwable th) {
            id.gb("AdMobHookUtils", th.getMessage());
        }
        if (strArrOfk != null && strDb != null && strPn != null) {
            String[] strArr = (String[]) Arrays.copyOf(strArrOfk, strArrOfk.length + 1);
            strArr[strArr.length - 1] = strDb;
            Object objGb = gb(obj, strArr);
            String[] strArr2 = (String[]) Arrays.copyOf(strArrOfk, strArrOfk.length + 1);
            strArr2[strArr.length - 1] = strPn;
            Object objGb2 = gb(obj, strArr2);
            if (objGb != null && objGb2 != null) {
                C0292gb c0292gb = new C0292gb();
                c0292gb.gb(Integer.parseInt(String.valueOf(objGb)));
                c0292gb.gb(String.valueOf(objGb2));
                return c0292gb;
            }
            return null;
        }
        return null;
    }

    private static Object gb(Object obj, String[] strArr) {
        try {
            Arrays.toString(strArr);
            for (String str : strArr) {
                obj = gb(obj, str);
                if (obj == null) {
                    return null;
                }
            }
            return obj;
        } catch (Throwable th) {
            id.gb("AdMobHookUtils", th.getMessage());
            return null;
        }
    }

    private static final Object gb(Object obj, String str) {
        try {
            Field declaredField = null;
            for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                try {
                    declaredField = superclass.getDeclaredField(str);
                    declaredField.setAccessible(true);
                    break;
                } catch (Throwable th) {
                    id.gb("AdMobHookUtils", th.getMessage());
                }
            }
            if (declaredField != null) {
                return declaredField.get(obj);
            }
        } catch (Throwable th2) {
            id.gb("AdMobHookUtils", th2.getMessage());
        }
        return null;
    }
}
