package com.bytedance.sdk.openadsdk.ED;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY {
    private final String ax;
    private SharedPreferences gb;
    private final Context pFY;

    private SharedPreferences pFY() {
        Context context;
        SharedPreferences sharedPreferences = this.gb;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (TextUtils.isEmpty(this.ax) || (context = this.pFY) == null) {
            return null;
        }
        try {
            this.gb = context.getSharedPreferences(this.ax, 0);
        } catch (Throwable th) {
            th.getMessage();
        }
        return this.gb;
    }

    public void gb(JSONObject jSONObject) {
        try {
            SharedPreferences sharedPreferencesPFY = pFY();
            if (sharedPreferencesPFY != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesPFY.edit();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        if (!TextUtils.isEmpty(next)) {
                            Object obj = jSONObject.get(next);
                            if (obj instanceof Integer) {
                                editorEdit.putInt(next, ((Integer) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(next, ((Long) obj).longValue());
                            } else if (obj instanceof String) {
                                editorEdit.putString(next, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(next, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(next, ((Float) obj).floatValue());
                            } else if (obj instanceof Double) {
                                Double d = (Double) obj;
                                d.doubleValue();
                                editorEdit.putFloat(next, d.floatValue());
                            }
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                editorEdit.apply();
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public pFY(Context context, String str) {
        this.pFY = context;
        this.ax = str;
    }

    public long pFY(String str, long j) {
        try {
            SharedPreferences sharedPreferencesPFY = pFY();
            if (sharedPreferencesPFY != null && sharedPreferencesPFY.contains(str)) {
                return sharedPreferencesPFY.getLong(str, j);
            }
            return j;
        } catch (Throwable th) {
            th.getMessage();
            return j;
        }
    }

    public void gb(String str, long j) {
        try {
            SharedPreferences sharedPreferencesPFY = pFY();
            if (sharedPreferencesPFY != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesPFY.edit();
                editorEdit.putLong(str, j);
                editorEdit.apply();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public int gb(String str, int i) {
        try {
            SharedPreferences sharedPreferencesPFY = pFY();
            if (sharedPreferencesPFY != null && sharedPreferencesPFY.contains(str)) {
                return sharedPreferencesPFY.getInt(str, i);
            }
            return i;
        } catch (Throwable th) {
            th.getMessage();
            return i;
        }
    }

    public String gb(String str, String str2) {
        try {
            SharedPreferences sharedPreferencesPFY = pFY();
            if (sharedPreferencesPFY != null && sharedPreferencesPFY.contains(str)) {
                return sharedPreferencesPFY.getString(str, str2);
            }
            return str2;
        } catch (Throwable th) {
            th.getMessage();
            return str2;
        }
    }

    public boolean gb(String str, boolean z) {
        try {
            SharedPreferences sharedPreferencesPFY = pFY();
            if (sharedPreferencesPFY != null && sharedPreferencesPFY.contains(str)) {
                return sharedPreferencesPFY.getBoolean(str, z);
            }
            return z;
        } catch (Throwable th) {
            th.getMessage();
            return z;
        }
    }

    public void gb() {
        SharedPreferences sharedPreferencesPFY = pFY();
        if (sharedPreferencesPFY != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesPFY.edit();
            editorEdit.clear();
            editorEdit.commit();
        }
    }
}
