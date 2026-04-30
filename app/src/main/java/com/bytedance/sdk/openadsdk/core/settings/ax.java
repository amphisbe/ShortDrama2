package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.utils.nU;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax {
    private static final ConcurrentHashMap<String, pFY> gb = new ConcurrentHashMap<>();

    @WorkerThread
    public static void gb(boolean z) {
        File filePFY = pFY();
        try {
            if (filePFY.exists()) {
                HashMap<String, pFY> mapPFY = pFY(new JSONArray(new String(com.bytedance.sdk.component.utils.Czi.gq(filePFY))));
                if (mapPFY.isEmpty()) {
                    return;
                }
                for (Map.Entry<String, pFY> entry : mapPFY.entrySet()) {
                    gb.put(entry.getKey(), entry.getValue());
                }
                return;
            }
            String strPFY = com.bytedance.sdk.openadsdk.multipro.pFY.ax() ? com.bytedance.sdk.openadsdk.multipro.gq.gb.pFY("tt_sdk_settings", "ad_slot_conf", null) : nU.gb("tt_sdk_settings", ZMn.gb()).gb("ad_slot_conf", (String) null);
            if (TextUtils.isEmpty(strPFY)) {
                return;
            }
            HashMap<String, pFY> mapPFY2 = pFY(new JSONArray(strPFY));
            if (mapPFY2.isEmpty()) {
                return;
            }
            ConcurrentHashMap<String, pFY> concurrentHashMap = gb;
            concurrentHashMap.clear();
            concurrentHashMap.putAll(mapPFY2);
        } catch (Exception unused) {
        }
    }

    @NonNull
    private static HashMap<String, pFY> pFY(JSONArray jSONArray) {
        HashMap<String, pFY> map = new HashMap<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                pFY pfyGb = gb(jSONArray.getJSONObject(i));
                if (pfyGb != null) {
                    map.put(pfyGb.gb, pfyGb);
                }
            } catch (Exception unused) {
            }
        }
        return map;
    }

    @NonNull
    private static File pFY() {
        return new File(ZMn.gb().getFilesDir(), "tt_ads_conf_sr");
    }

    private static pFY pFY(String str) {
        return new pFY(str, 1);
    }

    private static pFY gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new pFY(jSONObject);
    }

    @NonNull
    public static pFY gb(String str) {
        pFY pfy = gb.get(str);
        return pfy == null ? pFY(str) : pfy;
    }

    @WorkerThread
    public static void gb(JSONArray jSONArray) throws Throwable {
        if (jSONArray == null) {
            return;
        }
        File filePFY = pFY();
        File file = new File(filePFY.getParent(), filePFY.getName() + ".tmp");
        FileWriter fileWriter = null;
        try {
            if (file.exists()) {
                file.delete();
            }
            FileWriter fileWriter2 = new FileWriter(file);
            try {
                fileWriter2.write(jSONArray.toString());
                file.renameTo(filePFY);
                nU.gb("tt_sdk_settings", ZMn.gb()).gb("ad_slot_conf");
                if (file.exists()) {
                    file.delete();
                }
                com.bytedance.sdk.openadsdk.utils.Db.gb(fileWriter2);
            } catch (Exception unused) {
                fileWriter = fileWriter2;
                if (file.exists()) {
                    file.delete();
                }
                com.bytedance.sdk.openadsdk.utils.Db.gb(fileWriter);
            } catch (Throwable th) {
                th = th;
                fileWriter = fileWriter2;
                if (file.exists()) {
                    file.delete();
                }
                com.bytedance.sdk.openadsdk.utils.Db.gb(fileWriter);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        HashMap<String, pFY> mapPFY = pFY(jSONArray);
        if (mapPFY.isEmpty()) {
            return;
        }
        for (Map.Entry<String, pFY> entry : mapPFY.entrySet()) {
            gb.put(entry.getKey(), entry.getValue());
        }
    }

    public static void gb() {
        File filePFY = pFY();
        if (filePFY.exists()) {
            filePFY.delete();
        }
    }
}
