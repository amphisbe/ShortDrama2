package com.tramini.plugin.o.om;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class o0 extends om {
    public static com.tramini.plugin.o.o0.o o(JSONObject jSONObject, com.tramini.plugin.o.o0.n nVar, String str) {
        return o(om.o(jSONObject.optString("in_na"), str), "", jSONObject.optString(com.safedk.android.analytics.brandsafety.m.a), jSONObject.optString("mena"), jSONObject, nVar.oo);
    }

    private static Method n(Object obj, String str) {
        try {
            ArrayList<Method> arrayList = new ArrayList();
            om.m(obj.getClass(), arrayList);
            for (Method method : arrayList) {
                if (method.getGenericReturnType().toString().contains(str)) {
                    return method;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static String o0(Object obj, String str) {
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            if (jSONObject.has(str)) {
                return jSONObject.optString(str);
            }
            while (itKeys.hasNext()) {
                Object objOpt = jSONObject.opt(itKeys.next());
                if ((objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
                    String strO0 = o0(objOpt, str);
                    if (!TextUtils.isEmpty(strO0)) {
                        return strO0;
                    }
                }
            }
        }
        if (!(obj instanceof JSONArray)) {
            return null;
        }
        int i = 0;
        while (true) {
            JSONArray jSONArray = (JSONArray) obj;
            if (i >= jSONArray.length()) {
                return null;
            }
            Object objOpt2 = jSONArray.opt(i);
            if ((objOpt2 instanceof JSONObject) || (objOpt2 instanceof JSONArray)) {
                String strO02 = o0(objOpt2, str);
                if (!TextUtils.isEmpty(strO02)) {
                    return strO02;
                }
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.tramini.plugin.o.o0.o] */
    /* JADX WARN: Type inference failed for: r16v1, types: [com.tramini.plugin.o.o0.o] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.reflect.AccessibleObject, java.lang.reflect.Method] */
    private static com.tramini.plugin.o.o0.o o(Object obj, String str, String str2, String str3, JSONObject jSONObject, JSONArray jSONArray) {
        ?? r16;
        com.tramini.plugin.o.o0.o oVarO;
        Object objInvoke;
        ?? r162;
        ?? r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        if (obj != null) {
            String str4 = str2;
            if (obj.getClass().getName().startsWith(str4)) {
                String str5 = str + obj.getClass().getName() + ",";
                try {
                    ArrayList arrayList = new ArrayList();
                    om.o(obj.getClass(), arrayList);
                    int size = arrayList.size();
                    Field[] fieldArr = new Field[size];
                    arrayList.toArray(fieldArr);
                    if (size != 0) {
                        int i = 0;
                        while (i < size) {
                            Field field = fieldArr[i];
                            field.setAccessible(true);
                            Object obj2 = field.get(obj);
                            ?? N = n(obj2, str3);
                            if (obj2 == null || N == 0) {
                                r16 = r1;
                                if (obj2 != null) {
                                    try {
                                        if (!str5.contains(obj2.getClass().getName()) && (oVarO = o(obj2, str5, str4, str3, jSONObject, jSONArray)) != null) {
                                            return oVarO;
                                        }
                                    } catch (Throwable unused) {
                                        return r16;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                N.setAccessible(true);
                                try {
                                    objInvoke = N.invoke(obj2, r1);
                                } catch (Throwable unused2) {
                                }
                                if (objInvoke instanceof JSONObject) {
                                    String str6 = "";
                                    JSONObject jSONObject2 = new JSONObject();
                                    int i2 = 0;
                                    ?? r12 = r1;
                                    while (i2 < jSONArray.length()) {
                                        try {
                                            String strOptString = jSONArray.optString(i2);
                                            r162 = r12;
                                            try {
                                                String strOptString2 = jSONObject.optString(strOptString);
                                                if (TextUtils.equals(strOptString2, TtmlNode.COMBINE_ALL)) {
                                                    str6 = strOptString;
                                                } else {
                                                    String strO0 = o0(objInvoke, strOptString2);
                                                    if (!TextUtils.isEmpty(strO0)) {
                                                        jSONObject2.put(strOptString, strO0);
                                                    }
                                                }
                                            } catch (Throwable unused3) {
                                            }
                                        } catch (Throwable unused4) {
                                            r162 = r12;
                                        }
                                        i2++;
                                        r12 = r162;
                                    }
                                    r16 = r12;
                                    try {
                                        if (jSONObject2.length() > 0) {
                                            com.tramini.plugin.o.o0.o oVar = new com.tramini.plugin.o.o0.o();
                                            if (!TextUtils.isEmpty(str6)) {
                                                jSONObject2.put(str6, objInvoke.toString());
                                            }
                                            oVar.o = jSONObject2;
                                            return oVar;
                                        }
                                        continue;
                                    } catch (Throwable unused5) {
                                        continue;
                                    }
                                } else {
                                    r16 = r1;
                                }
                            }
                            i++;
                            str4 = str2;
                            r1 = r16;
                        }
                    }
                } catch (Throwable unused6) {
                }
            }
        }
        return r1;
    }
}
