package p139il1Li;

import android.util.Pair;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.apache.commons.io.FilenameUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: i丨l1Li.Lil, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C3509Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final C3509Lil f30820IL1Iii = new C3509Lil();

    public final boolean I1I(String str) {
        return str == null || str.length() == 0;
    }

    public final JSONArray IL1Iii(Collection c) throws JSONException {
        Intrinsics.checkNotNullParameter(c, "c");
        JSONArray jSONArray = new JSONArray();
        for (Object obj : c) {
            if (obj instanceof Map) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                jSONArray.put(ILil((Map) obj));
            } else if (obj instanceof Collection) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                jSONArray.put(IL1Iii((Collection) obj));
            } else if (obj instanceof iILLL1) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.adjoe.sdk.internal.sentry.JSONSerializableObject");
                jSONArray.put(((iILLL1) obj).a());
            } else if (obj instanceof JSONObject ? true : obj instanceof JSONArray) {
                jSONArray.put(obj);
            } else if (obj instanceof Integer) {
                jSONArray.put(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                jSONArray.put(((Number) obj).longValue());
            } else if (obj instanceof Boolean) {
                jSONArray.put(((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                jSONArray.put(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                jSONArray.put(((Number) obj).doubleValue());
            } else {
                jSONArray.put(String.valueOf(obj));
            }
        }
        return jSONArray;
    }

    public final JSONObject ILil(Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String strValueOf = String.valueOf(key);
            if (value instanceof Map) {
                jSONObject.put(strValueOf, ILil((Map) value));
            } else if (value instanceof List) {
                jSONObject.put(strValueOf, IL1Iii((Collection) value));
            } else if (value instanceof iILLL1) {
                jSONObject.put(strValueOf, ((iILLL1) value).a());
            } else if (value instanceof JSONObject ? true : value instanceof JSONArray) {
                jSONObject.put(strValueOf, value);
            } else if (value instanceof Integer) {
                jSONObject.put(strValueOf, ((Number) value).intValue());
            } else if (value instanceof Long) {
                jSONObject.put(strValueOf, ((Number) value).longValue());
            } else if (value instanceof Boolean) {
                jSONObject.put(strValueOf, ((Boolean) value).booleanValue());
            } else if (value instanceof Float) {
                jSONObject.put(strValueOf, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                jSONObject.put(strValueOf, ((Number) value).doubleValue());
            } else {
                jSONObject.put(strValueOf, String.valueOf(value));
            }
        }
        return jSONObject;
    }

    public final Pair Ilil(String fqClassName) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(fqClassName, "fqClassName");
        List<String> listSplit = new Regex("\\.").split(fqClassName, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        String str = strArr[strArr.length - 1];
        StringBuilder sb = new StringBuilder();
        int length = strArr.length - 1;
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            sb.append(strArr[i]);
        }
        return new Pair(sb.toString(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m11091IL(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "fqPackageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "java"
            r1 = 0
            r2 = 2
            r3 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r0, r1, r2, r3)
            r4 = 1
            if (r0 != 0) goto La9
            java.lang.String r0 = "android"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r0, r1, r2, r3)
            if (r0 == 0) goto L1b
            goto La9
        L1b:
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 28
            if (r0 < r5) goto L26
            java.lang.String r0 = androidx.work.impl.utils.IL.IL1Iii()
            goto L4f
        L26:
            java.lang.String r0 = "android.app.ActivityThread"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> L3e
            java.lang.String r5 = "currentProcessName"
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r5, r3)     // Catch: java.lang.Exception -> L3e
            java.lang.Object r0 = r0.invoke(r3, r3)     // Catch: java.lang.Exception -> L3e
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r5)     // Catch: java.lang.Exception -> L3e
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L3e
            goto L4f
        L3e:
            java.lang.String r0 = "PID"
            java.lang.StringBuilder r0 = p139il1Li.L111.IL1Iii(r0)
            int r5 = android.os.Process.myPid()
            r0.append(r5)
            java.lang.String r0 = r0.toString()
        L4f:
            if (r0 != 0) goto L52
            goto L9f
        L52:
            kotlin.text.Regex r5 = new kotlin.text.Regex
            java.lang.String r6 = ":"
            r5.<init>(r6)
            java.util.List r0 = r5.split(r0, r1)
            boolean r5 = r0.isEmpty()
            if (r5 != 0) goto L88
            int r5 = r0.size()
            java.util.ListIterator r5 = r0.listIterator(r5)
        L6b:
            boolean r6 = r5.hasPrevious()
            if (r6 == 0) goto L88
            java.lang.Object r6 = r5.previous()
            java.lang.String r6 = (java.lang.String) r6
            int r6 = r6.length()
            if (r6 != 0) goto L7e
            goto L6b
        L7e:
            int r5 = r5.nextIndex()
            int r5 = r5 + r4
            java.util.List r0 = kotlin.collections.CollectionsKt.take(r0, r5)
            goto L8c
        L88:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L8c:
            java.lang.String[] r5 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r5)
            java.lang.String[] r0 = (java.lang.String[]) r0
            int r5 = r0.length
            if (r5 != 0) goto L99
            r5 = r4
            goto L9a
        L99:
            r5 = r1
        L9a:
            if (r5 != 0) goto L9f
            r0 = r0[r1]
            goto La0
        L9f:
            r0 = r3
        La0:
            if (r0 != 0) goto La3
            return r1
        La3:
            boolean r8 = kotlin.text.StringsKt.contains$default(r8, r0, r1, r2, r3)
            r8 = r8 ^ r4
            return r8
        La9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p139il1Li.C3509Lil.m11091IL(java.lang.String):boolean");
    }
}
