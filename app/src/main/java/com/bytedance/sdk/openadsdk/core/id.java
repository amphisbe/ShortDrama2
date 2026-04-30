package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.ax.Czi;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class id {
    private static boolean Db;
    public static Db gb;
    public static final Set<String> pFY = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.id.1
        {
            add("8025677");
            add("5001121");
        }
    };
    private volatile ConcurrentHashMap<String, Czi.gb> BPf;
    private int Czi;
    private Integer Is;
    private Bitmap LQ;

    @Nullable
    private String Ofk;
    private int Rct;
    private boolean YM;
    private String ZMn;
    private boolean ax;

    @NonNull
    private String cHk;
    private com.bytedance.sdk.openadsdk.core.Db.ax.ax fw;

    @NonNull
    private String gq;
    private int id;
    private String jK;
    private int kf;
    private String pn;

    public static class gb {
        private static final id gb = new id();
    }

    public static int cHk() {
        try {
            String strGb = gb("config_fail_times", Long.MAX_VALUE);
            if (TextUtils.isEmpty(strGb)) {
                return 0;
            }
            return Integer.valueOf(strGb).intValue();
        } catch (Throwable th) {
            th.getMessage();
            return 0;
        }
    }

    public static int jK() {
        try {
            String strGb = gb("domain_index", Long.MAX_VALUE);
            if (TextUtils.isEmpty(strGb)) {
                return 0;
            }
            return Integer.valueOf(strGb).intValue();
        } catch (Throwable th) {
            th.getMessage();
            return 0;
        }
    }

    @NonNull
    public static id pFY() {
        return gb.gb;
    }

    public String Czi() {
        String str = this.jK;
        if (str != null) {
            return str;
        }
        String strGb = gb("mediation_info", Long.MAX_VALUE);
        this.jK = strGb;
        if (strGb == null) {
            this.jK = "";
        }
        return this.jK;
    }

    public int Is() {
        Integer num = this.Is;
        return num != null ? num.intValue() : com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_privacy", "tt_gdpr", -1);
    }

    public int LQ() {
        return com.bytedance.sdk.openadsdk.multipro.pFY.ax() ? com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_icon_id", "icon_id", 0) : this.Czi;
    }

    public int Ofk() {
        return this.kf;
    }

    public int Rct() {
        return this.Rct;
    }

    public boolean YM() {
        return true;
    }

    public boolean ax() {
        return com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_file", "sdk_activate_init", true);
    }

    @Nullable
    public String gq() {
        if (TextUtils.isEmpty(this.gq)) {
            String strGb = gb("app_id", Long.MAX_VALUE);
            if (!TextUtils.isEmpty(strGb)) {
                this.gq = strGb;
            }
        }
        return this.gq;
    }

    @NonNull
    public String id() {
        if (TextUtils.isEmpty(this.cHk)) {
            this.cHk = gb(ZMn.gb());
        }
        return this.cHk;
    }

    private id() {
        this.ax = false;
        this.id = 0;
        this.LQ = null;
        this.Is = null;
        this.Rct = -1;
        this.kf = 0;
        this.BPf = null;
    }

    private static JSONObject Rct(String str) {
        String strPFY = com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("sp_global_file", str, null);
        if (TextUtils.isEmpty(strPFY)) {
            return null;
        }
        try {
            return PangleNetworkBridge.jsonObjectInit(strPFY);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.GlobalInfo", e.getMessage());
            return null;
        }
    }

    public static void Wm() {
        if (Build.VERSION.SDK_INT == 26 && "MI 6".equals(Build.MODEL)) {
            Db = true;
        }
    }

    public static boolean bwT() {
        return Db;
    }

    public boolean BPf() {
        return "5001121".contains(this.gq);
    }

    public boolean CJb() {
        return "com.union_test.internationad".equals(iwK.cHk());
    }

    public boolean Db() {
        int i = this.Rct;
        return i < -1 || i > 1;
    }

    public void ED() {
        try {
            if (this.BPf == null || this.BPf.size() != 0) {
                return;
            }
            this.BPf = null;
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void Ofk(String str) {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_file", "adx_id", str);
        }
        this.pn = str;
    }

    public void ax(int i) {
        this.kf = i;
    }

    public String eo() {
        if (!TextUtils.isEmpty(this.ZMn)) {
            return this.ZMn;
        }
        String strGb = com.bytedance.sdk.openadsdk.utils.Rct.gb();
        this.ZMn = strGb;
        if (!TextUtils.isEmpty(strGb)) {
            return this.ZMn;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.Rct.gb(strValueOf);
        this.ZMn = strValueOf;
        return strValueOf;
    }

    public boolean fw() {
        return pFY.contains(this.gq);
    }

    public com.bytedance.sdk.openadsdk.core.Db.ax.ax kf() {
        if (this.fw == null) {
            this.fw = new com.bytedance.sdk.openadsdk.core.Db.ax.ax(10, 8);
        }
        return this.fw;
    }

    public void pFY(boolean z) {
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_file", "sdk_activate_init", Boolean.valueOf(z));
    }

    public static void gb(Db db) {
        gb = db;
    }

    public static void pFY(int i) {
        if (i >= 0) {
            gb("config_fail_times", String.valueOf(i));
        }
    }

    public Bitmap ZMn() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            return com.bytedance.sdk.component.utils.gq.gb(com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("sp_global_file", "pause_icon", null));
        }
        return this.LQ;
    }

    public void ax(@Nullable final String str) {
        Is(str);
        if (com.bytedance.sdk.openadsdk.utils.UF.cHk()) {
            pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.3
                @Override // java.lang.Runnable
                public void run() {
                    id.this.id(str);
                }
            });
        } else {
            id(str);
        }
    }

    public String lw() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            return com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("sp_global_file", "adx_id", "");
        }
        return this.pn;
    }

    @Nullable
    public String pn() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            return com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("sp_global_file", "extra_data", null);
        }
        return this.Ofk;
    }

    private static void Is(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 1000) {
            return;
        }
        Db db = gb;
        if (db != null) {
            db.fail(4000, "Data is very long, the longest is 1000");
        }
        com.bytedance.sdk.component.utils.CJb.ax("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
    }

    private static void LQ(String str) {
        Db db;
        if (TextUtils.isEmpty(str) && (db = gb) != null) {
            db.fail(4000, "appid cannot be empty");
        }
        com.bytedance.sdk.component.utils.CJb.ax("TTAD.GlobalInfo", "appid cannot be empty");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void id(String str) {
        if (!TextUtils.isEmpty(this.Ofk)) {
            try {
                HashMap map = new HashMap();
                JSONArray jSONArray = new JSONArray(this.Ofk);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("name");
                        if (!TextUtils.isEmpty(strOptString)) {
                            map.put(strOptString, jSONObjectOptJSONObject);
                        }
                    }
                }
                JSONArray jSONArray2 = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString2 = jSONObjectOptJSONObject2.optString("name");
                        String strOptString3 = jSONObjectOptJSONObject2.optString("value");
                        if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                            map.put(strOptString2, jSONObjectOptJSONObject2);
                        }
                    }
                }
                Collection collectionValues = map.values();
                JSONArray jSONArray3 = new JSONArray();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    jSONArray3.put((JSONObject) it.next());
                }
                this.Ofk = jSONArray3.toString();
            } catch (Throwable th) {
                th.getMessage();
            }
        } else {
            this.Ofk = str;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_file", "extra_data", this.Ofk);
        }
    }

    public boolean gb() {
        return this.YM;
    }

    public void pFY(String str) {
        this.jK = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        gb("mediation_info", str);
    }

    public void Czi(int i) {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_file", "title_bar_theme", Integer.valueOf(i));
        }
        this.id = i;
    }

    public void cHk(int i) {
        this.Rct = i;
    }

    public void gb(boolean z) {
        this.YM = z;
    }

    public void jK(final int i) {
        if (i == 1) {
            i = 0;
        } else if (i == 0) {
            i = 1;
        }
        if (i == 0 || i == 1 || i == -1) {
            final Integer num = this.Is;
            if (num == null || num.intValue() != i) {
                this.Is = Integer.valueOf(i);
                if (!com.bytedance.sdk.openadsdk.utils.UF.cHk()) {
                    gb(num, i);
                } else {
                    pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.2
                        @Override // java.lang.Runnable
                        public void run() {
                            id.this.gb(num, i);
                        }
                    });
                }
            }
        }
    }

    public static void gb(int i) {
        if (i >= 0) {
            gb("domain_index", String.valueOf(i));
        }
    }

    public void cHk(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                com.bytedance.sdk.openadsdk.ax.LQ.gb(6, str);
            } else if (this.BPf != null) {
                this.BPf.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    public void gq(int i) {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_icon_id", "icon_id", Integer.valueOf(i));
        }
        this.Czi = i;
    }

    public void ax(boolean z) {
        this.ax = z;
    }

    public void gb(@NonNull String str) {
        LQ(str);
        this.gq = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        gb("app_id", str);
        com.bytedance.sdk.openadsdk.core.settings.Db.Bt().gq(7);
    }

    public static boolean Czi(String str) {
        return (TextUtils.isEmpty(str) || !com.bytedance.sdk.openadsdk.utils.lK.gb || str.contains("sp_full_screen_video") || str.contains("sp_reward_video") || str.contains("tt_openad") || str.contains("pag_sp_bad_par")) ? false : true;
    }

    public static Pair<String, Long> gq(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectRct = Rct(str);
            if (jSONObjectRct == null) {
                return null;
            }
            return new Pair<>(jSONObjectRct.getString("value"), Long.valueOf(jSONObjectRct.getLong("time")));
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.GlobalInfo", e.getMessage());
            return null;
        }
    }

    public Czi.gb jK(String str) {
        try {
            if (this.BPf == null || str == null) {
                return null;
            }
            return this.BPf.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private String gb(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Integer num, int i) {
        if (num != null) {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_privacy", "tt_gdpr", Integer.valueOf(i));
            com.bytedance.sdk.openadsdk.core.settings.Db.Bt().gb(4, true);
        } else if (com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_privacy", "tt_gdpr", -1) != i) {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_privacy", "tt_gdpr", Integer.valueOf(i));
            com.bytedance.sdk.openadsdk.core.settings.Db.Bt().gb(4, true);
        }
    }

    public static void gb(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("sp_global_file", str, jSONObject.toString());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.GlobalInfo", e.getMessage());
        }
    }

    public static String gb(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectRct = Rct(str);
            if (jSONObjectRct == null) {
                return null;
            }
            if (System.currentTimeMillis() - jSONObjectRct.getLong("time") <= j) {
                return jSONObjectRct.getString("value");
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.GlobalInfo", e.getMessage());
        }
        return null;
    }

    public void gb(String str, Czi.gb gbVar) {
        try {
            if (TextUtils.isEmpty(str) || gbVar == null) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                com.bytedance.sdk.openadsdk.ax.LQ.gb(6, str, gbVar);
                return;
            }
            if (this.BPf == null) {
                synchronized (id.class) {
                    try {
                        if (this.BPf == null) {
                            this.BPf = new ConcurrentHashMap<>();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (this.BPf != null) {
                this.BPf.put(str, gbVar);
            }
        } catch (Throwable unused) {
        }
    }
}
