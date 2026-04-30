package com.safedk.android.utils;

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class j {
    public static final String a = "sdk_key";
    public static final String b = "userUUID";
    public static final String c = "configuration";
    public static final String d = "last_reported_device_at";
    public static final String e = "last_reported_version";
    public static final String f = "configETag";
    public static final String g = "sdk_version";
    public static final String h = "versionCode";
    public static final String i = "randomToken";
    public static final int j = -1;
    public static final String k = "";
    private static final String l = "SharedPreferencesUtils";
    private static final String m = "offlineMode";
    private static final String n = "age";
    private static final String o = "region";
    private static final String p = "last_foreground_time";
    private static final String q = "last_foreground_report";
    private static final String r = "sdk_versions";
    private static final String s = "is_reported";
    private static final String w = "safedk_stored_version";
    private static final String x = "§§";
    private final SharedPreferences t;
    private boolean u;
    private JSONObject v;

    public j(SharedPreferences sharedPreferences, boolean z) {
        this.t = sharedPreferences;
        this.u = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e A[Catch: JSONException -> 0x006c, all -> 0x0090, TRY_LEAVE, TryCatch #1 {JSONException -> 0x006c, blocks: (B:8:0x0058, B:11:0x0060, B:13:0x0066, B:16:0x006e), top: B:27:0x0058, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.util.Map<java.lang.String, java.lang.String> r12) {
        /*
            r11 = this;
            java.lang.String r0 = "SharedPreferencesUtils"
            r1 = 1
            r2 = 0
            r3 = 2
            android.content.SharedPreferences r4 = r11.t     // Catch: java.lang.Throwable -> L90
            java.lang.String r5 = "sdk_versions"
            java.lang.String r6 = "{}"
            java.lang.String r4 = r4.getString(r5, r6)     // Catch: java.lang.Throwable -> L90
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L90
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L90
            r11.v = r5     // Catch: java.lang.Throwable -> L90
            java.util.Set r12 = r12.entrySet()     // Catch: java.lang.Throwable -> L90
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Throwable -> L90
        L1f:
            boolean r4 = r12.hasNext()     // Catch: java.lang.Throwable -> L90
            if (r4 == 0) goto L8a
            java.lang.Object r4 = r12.next()     // Catch: java.lang.Throwable -> L90
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: java.lang.Throwable -> L90
            java.lang.Object r5 = r4.getKey()     // Catch: java.lang.Throwable -> L90
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L90
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L90
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L90
            java.lang.String r6 = com.safedk.android.utils.SdksMapping.getSdkUUIDByPackage(r5)     // Catch: java.lang.Throwable -> L90
            r7 = 6
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L90
            java.lang.String r8 = "addDiscoveredVersionsToVersionsJson sdkPackage="
            r7[r2] = r8     // Catch: java.lang.Throwable -> L90
            r7[r1] = r5     // Catch: java.lang.Throwable -> L90
            java.lang.String r8 = ", version="
            r7[r3] = r8     // Catch: java.lang.Throwable -> L90
            r8 = 3
            r7[r8] = r4     // Catch: java.lang.Throwable -> L90
            r9 = 4
            java.lang.String r10 = ", uuid="
            r7[r9] = r10     // Catch: java.lang.Throwable -> L90
            r9 = 5
            r7[r9] = r6     // Catch: java.lang.Throwable -> L90
            com.safedk.android.utils.Logger.d(r0, r7)     // Catch: java.lang.Throwable -> L90
            if (r6 == 0) goto L6e
            int r7 = r6.length()     // Catch: org.json.JSONException -> L6c java.lang.Throwable -> L90
            if (r7 <= 0) goto L6e
            if (r4 == 0) goto L6e
            int r7 = r4.length()     // Catch: org.json.JSONException -> L6c java.lang.Throwable -> L90
            if (r7 <= 0) goto L6e
            org.json.JSONObject r5 = r11.v     // Catch: org.json.JSONException -> L6c java.lang.Throwable -> L90
            r5.put(r6, r4)     // Catch: org.json.JSONException -> L6c java.lang.Throwable -> L90
            goto L7d
        L6c:
            r4 = move-exception
            goto L7e
        L6e:
            java.lang.Object[] r4 = new java.lang.Object[r8]     // Catch: org.json.JSONException -> L6c java.lang.Throwable -> L90
            java.lang.String r6 = "UUID for sdkPackage "
            r4[r2] = r6     // Catch: org.json.JSONException -> L6c java.lang.Throwable -> L90
            r4[r1] = r5     // Catch: org.json.JSONException -> L6c java.lang.Throwable -> L90
            java.lang.String r5 = "is empty and will not be added to sdkVersionsJson"
            r4[r3] = r5     // Catch: org.json.JSONException -> L6c java.lang.Throwable -> L90
            com.safedk.android.utils.Logger.d(r0, r4)     // Catch: org.json.JSONException -> L6c java.lang.Throwable -> L90
        L7d:
            goto L89
        L7e:
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L90
            java.lang.String r6 = "error in addDiscoveredVersionsToVersionsJson"
            r5[r2] = r6     // Catch: java.lang.Throwable -> L90
            r5[r1] = r4     // Catch: java.lang.Throwable -> L90
            com.safedk.android.utils.Logger.d(r0, r5)     // Catch: java.lang.Throwable -> L90
        L89:
            goto L1f
        L8a:
            org.json.JSONObject r12 = r11.v     // Catch: java.lang.Throwable -> L90
            r11.a(r12)     // Catch: java.lang.Throwable -> L90
            goto L9c
        L90:
            r12 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "Exception in addDiscoveredVersionsToVersionsJson"
            r3[r2] = r4
            r3[r1] = r12
            com.safedk.android.utils.Logger.e(r0, r3)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.utils.j.a(java.util.Map):void");
    }

    private void a(JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit = this.t.edit();
        editorEdit.putString(r, jSONObject.toString());
        Logger.d(l, "saveSdkVersions saved (", Integer.valueOf(jSONObject.length()), " items) : ", jSONObject.toString());
        editorEdit.apply();
    }

    public String a() {
        return this.t.getString(b, null);
    }

    public boolean b() {
        return this.t.getBoolean(m, this.u);
    }

    public Integer c() {
        int i2 = this.t.getInt("age", -1);
        if (i2 < 0) {
            return null;
        }
        return new Integer(i2);
    }

    public String d() {
        return this.t.getString("region", null);
    }

    public Bundle e() {
        Logger.d(l, "getConfiguration started");
        return a(this.t, c);
    }

    public long f() {
        return this.t.getLong(d, 0L);
    }

    public int g() {
        return this.t.getInt(e, 0);
    }

    public long h() {
        return this.t.getLong(p, 0L);
    }

    public long i() {
        return this.t.getLong(q, 0L);
    }

    public JSONObject j() {
        return this.v;
    }

    public void a(long j2) {
        SharedPreferences.Editor editorEdit = this.t.edit();
        editorEdit.putLong(p, j2);
        editorEdit.apply();
    }

    public String k() {
        return this.t.getString(f, null);
    }

    public void a(String str) {
        SharedPreferences.Editor editorEdit = this.t.edit();
        editorEdit.putString(b, str);
        editorEdit.apply();
    }

    public boolean l() {
        return this.t.contains(c);
    }

    public void a(Bundle bundle) {
        try {
            SharedPreferences.Editor editorEdit = this.t.edit();
            String strP = p();
            String strA = a();
            editorEdit.clear();
            a(editorEdit, c, bundle);
            if (strP != null) {
                editorEdit.putString(w, strP);
            }
            if (strA != null) {
                editorEdit.putString(b, strA);
            }
            editorEdit.apply();
        } catch (Throwable th) {
            Logger.e(l, "Caught exception : ", th.getMessage(), th);
        }
    }

    public static void a(SharedPreferences.Editor editor, String str, Bundle bundle) {
        String str2 = str + x;
        for (String str3 : bundle.keySet()) {
            Object obj = bundle.get(str3);
            if (obj == null) {
                editor.remove(str2 + str3);
            } else if (obj instanceof Integer) {
                editor.putInt(str2 + str3, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                editor.putLong(str2 + str3, ((Long) obj).longValue());
            } else if (obj instanceof Boolean) {
                editor.putBoolean(str2 + str3, ((Boolean) obj).booleanValue());
            } else if (obj instanceof CharSequence) {
                editor.putString(str2 + str3, ((CharSequence) obj).toString());
            } else {
                if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 0 && (arrayList.get(0) instanceof String)) {
                        editor.putStringSet(str2 + str3, new HashSet(arrayList));
                    }
                }
                if (obj instanceof Bundle) {
                    a(editor, str2 + str3, (Bundle) obj);
                }
            }
        }
    }

    public static Bundle a(SharedPreferences sharedPreferences, String str) {
        Logger.d(l, "loadPreferencesBundle started, key=", str);
        Bundle bundle = new Bundle();
        Map<String, ?> all = sharedPreferences.getAll();
        String str2 = str + x;
        HashSet<String> hashSet = new HashSet();
        for (String str3 : all.keySet()) {
            if (str3.startsWith(str2)) {
                String strB = b(str3, str2);
                if (!strB.contains(x)) {
                    Object obj = all.get(str3);
                    if (obj != null) {
                        if (obj instanceof Integer) {
                            bundle.putInt(strB, ((Integer) obj).intValue());
                        } else if (obj instanceof Long) {
                            bundle.putLong(strB, ((Long) obj).longValue());
                        } else if (obj instanceof Boolean) {
                            bundle.putBoolean(strB, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof CharSequence) {
                            bundle.putString(strB, ((CharSequence) obj).toString());
                        } else if (obj instanceof HashSet) {
                            bundle.putStringArrayList(strB, new ArrayList<>((HashSet) obj));
                        }
                    }
                } else {
                    hashSet.add(a(strB, x));
                }
            }
        }
        for (String str4 : hashSet) {
            bundle.putBundle(str4, a(sharedPreferences, str2 + str4));
        }
        return bundle;
    }

    public static String a(String str, String str2) {
        if (b(str) || str2 == null) {
            return str;
        }
        if (str2.length() == 0) {
            return "";
        }
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf == -1) {
            return str;
        }
        return str.substring(0, iIndexOf);
    }

    public static boolean b(String str) {
        return str == null || str.length() == 0;
    }

    public static String b(String str, String str2) {
        if (!b(str) && !b(str2) && str.startsWith(str2)) {
            return str.substring(str2.length());
        }
        return str;
    }

    public void a(int i2, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = this.t.edit();
            editorEdit.putInt(h, i2);
            editorEdit.putString(i, str);
            editorEdit.putString("sdk_key", str2);
            Logger.d(l, "save sdk key ", str2, ", token ", str, ", version code ", Integer.valueOf(i2));
            editorEdit.apply();
        } catch (Throwable th) {
            Logger.d(l, "Caught exception", th);
        }
    }

    public String m() {
        String string = this.t.getString("sdk_key", null);
        Logger.d(l, "read sdk key ", string);
        return string;
    }

    public int n() {
        int i2 = this.t.getInt(h, 0);
        Logger.d(l, "read version code ", Integer.valueOf(i2));
        return i2;
    }

    public String o() {
        String string = this.t.getString(i, null);
        Logger.d(l, "read token ", string);
        return string;
    }

    public void c(String str) {
        SharedPreferences.Editor editorEdit = this.t.edit();
        editorEdit.putString(w, str);
        editorEdit.apply();
    }

    public String p() {
        return this.t.getString(w, null);
    }
}
