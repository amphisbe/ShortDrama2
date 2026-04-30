package com.bytedance.sdk.openadsdk.mediation.Is;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ED {
    private static Map<String, ED> gb = new HashMap();
    private SharedPreferences pFY;

    public static void gb(JSONObject jSONObject) {
        try {
            String strPFY = gb("pagm_v3_temp", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).pFY("pagm_key_v3_bug");
            JSONArray jSONArray = !TextUtils.isEmpty(strPFY) ? new JSONArray(strPFY) : new JSONArray();
            if (jSONArray.length() >= 100) {
                jSONArray.put(99, jSONObject);
            } else {
                jSONArray.put(jSONObject);
            }
            gb("pagm_v3_temp", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).gb("pagm_key_v3_bug", jSONArray.toString());
        } catch (Throwable unused) {
        }
    }

    public int ax(@NonNull String str) {
        return pFY(str, -1);
    }

    public boolean jK(@NonNull String str) {
        return pFY(str, false);
    }

    public String pFY(@NonNull String str) {
        try {
            return pFY(str, "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public void Czi(@NonNull String str) {
        try {
            this.pFY.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }

    public void ax() {
        try {
            this.pFY.edit().clear().commit();
        } catch (Throwable unused) {
        }
    }

    public boolean cHk(@NonNull String str) {
        try {
            return this.pFY.contains(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public long gq(@NonNull String str) {
        return pFY(str, -1L);
    }

    public String pFY(@NonNull String str, @NonNull String str2) {
        try {
            return this.pFY.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    private ED(String str, Context context) {
        if (context != null) {
            try {
                this.pFY = context.getApplicationContext().getSharedPreferences(str, 0);
            } catch (Throwable unused) {
            }
        }
    }

    public int pFY(@NonNull String str, int i) {
        try {
            return this.pFY.getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    public long pFY(@NonNull String str, long j) {
        try {
            return this.pFY.getLong(str, j);
        } catch (Throwable unused) {
            return j;
        }
    }

    public boolean pFY(@NonNull String str, boolean z) {
        try {
            return this.pFY.getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    public Map<String, ?> pFY() {
        try {
            return this.pFY.getAll();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static ED gb(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "pagm_sdk_sp";
        }
        ED ed = gb.get(str);
        if (ed != null && ed.pFY != null) {
            return ed;
        }
        ED ed2 = new ED(str, context);
        gb.put(str, ed2);
        return ed2;
    }

    public void gb(String str) {
        gb("any_door_id", str);
    }

    public String gb() {
        return pFY("any_door_id", (String) null);
    }

    public void gb(@NonNull String str, @NonNull String str2) {
        try {
            this.pFY.edit().putString(str, str2).apply();
        } catch (Throwable unused) {
        }
    }

    public void gb(@NonNull String str, int i) {
        try {
            this.pFY.edit().putInt(str, i).apply();
        } catch (Throwable unused) {
        }
    }

    public void gb(@NonNull String str, long j) {
        try {
            this.pFY.edit().putLong(str, j).apply();
        } catch (Throwable unused) {
        }
    }

    public void gb(@NonNull String str, boolean z) {
        try {
            this.pFY.edit().putBoolean(str, z).apply();
        } catch (Throwable unused) {
        }
    }
}
