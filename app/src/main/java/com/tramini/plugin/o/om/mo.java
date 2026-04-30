package com.tramini.plugin.o.om;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class mo extends om {
    public static com.tramini.plugin.o.o0.o o(JSONObject jSONObject, com.tramini.plugin.o.o0.n nVar, String str) {
        return o(om.o(jSONObject.optString("in_na"), str), "", jSONObject.optString(com.safedk.android.analytics.brandsafety.m.a), jSONObject.optString("mena"), jSONObject.optString("agu"), jSONObject, nVar.oo);
    }

    private static Method[] n(Object obj, String str) {
        try {
            ArrayList arrayList = new ArrayList();
            for (Method method : obj.getClass().getDeclaredMethods()) {
                if (method.getGenericReturnType().toString().contains(str)) {
                    arrayList.add(method);
                }
            }
            return (Method[]) arrayList.toArray(new Method[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.reflect.AccessibleObject, java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.tramini.plugin.o.o0.o] */
    /* JADX WARN: Type inference failed for: r16v1, types: [com.tramini.plugin.o.o0.o] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.reflect.Method[]] */
    private static com.tramini.plugin.o.o0.o o(Object obj, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONArray jSONArray) {
        ?? r16;
        com.tramini.plugin.o.o0.o oVarO;
        ?? r162;
        Object objInvoke;
        Object obj2 = obj;
        ?? r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        if (obj2 != null) {
            String str5 = str2;
            if (obj2.getClass().getName().startsWith(str5)) {
                String str6 = str + obj2.getClass().getName() + ",";
                try {
                    ArrayList arrayList = new ArrayList();
                    om.o(obj2.getClass(), arrayList);
                    int size = arrayList.size();
                    Field[] fieldArr = new Field[size];
                    arrayList.toArray(fieldArr);
                    if (size != 0) {
                        int i = 0;
                        while (i < size) {
                            Field field = fieldArr[i];
                            boolean z = true;
                            field.setAccessible(true);
                            Object obj3 = field.get(obj2);
                            ?? N = n(obj3, str3);
                            if (obj3 == null || N == 0) {
                                r16 = r1;
                                if (obj3 != null) {
                                    try {
                                        if (!str6.contains(obj3.getClass().getName()) && (oVarO = o(obj3, str6, str5, str3, str4, jSONObject, jSONArray)) != null) {
                                            return oVarO;
                                        }
                                    } catch (Throwable unused) {
                                        return r16;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                int length = N.length;
                                int i2 = 0;
                                ?? r12 = r1;
                                while (i2 < length) {
                                    ?? r14 = N[i2];
                                    r14.setAccessible(z);
                                    try {
                                        objInvoke = r14.invoke(obj3, r12);
                                    } catch (Throwable unused2) {
                                    }
                                    if (objInvoke instanceof JSONObject) {
                                        r162 = r12;
                                        if (((JSONObject) objInvoke).has(str4)) {
                                            JSONObject jSONObject2 = new JSONObject();
                                            int i3 = 0;
                                            while (i3 < jSONArray.length()) {
                                                try {
                                                    String strOptString = jSONArray.optString(i3);
                                                    int i4 = i3;
                                                    String strOptString2 = jSONObject.optString(strOptString);
                                                    if (TextUtils.equals(strOptString2, TtmlNode.COMBINE_ALL)) {
                                                        jSONObject2.put(strOptString, objInvoke.toString());
                                                    } else {
                                                        jSONObject2.put(strOptString, o(strOptString2, (JSONObject) objInvoke));
                                                    }
                                                    i3 = i4 + 1;
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            com.tramini.plugin.o.o0.o oVar = new com.tramini.plugin.o.o0.o();
                                            oVar.o = jSONObject2;
                                            return oVar;
                                        }
                                    } else {
                                        r162 = r12;
                                    }
                                    i2++;
                                    r12 = r162;
                                    z = true;
                                }
                                r16 = r12;
                            }
                            i++;
                            obj2 = obj;
                            str5 = str2;
                            r1 = r16;
                        }
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        return r1;
    }

    private static String o(String str, JSONObject jSONObject) {
        String[] strArrSplit;
        int i;
        try {
            strArrSplit = str.split(":");
            i = 0;
        } catch (Throwable unused) {
            return "";
        }
        while (i < strArrSplit.length) {
            int i2 = i + 1;
            if (i2 == strArrSplit.length) {
                return jSONObject.optString(strArrSplit[i]);
            }
            try {
                jSONObject = new JSONObject(jSONObject.optString(strArrSplit[i]));
            } catch (JSONException unused2) {
                jSONObject = new JSONArray(jSONObject.optString(strArrSplit[i])).getJSONObject(0);
            }
            i = i2;
            return "";
        }
        return "";
    }
}
