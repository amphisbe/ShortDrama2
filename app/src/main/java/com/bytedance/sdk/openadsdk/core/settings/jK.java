package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.component.utils.CJb;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface jK {
    public static final pFY<JSONObject> gb = new pFY<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.jK.1
        @Override // com.bytedance.sdk.openadsdk.core.settings.jK.pFY
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public JSONObject pFY(String str) {
            try {
                return PangleNetworkBridge.jsonObjectInit(str);
            } catch (Exception e) {
                CJb.gb("ISettingsDataRepository", "", e);
                return null;
            }
        }
    };
    public static final pFY<Set<String>> pFY = new pFY<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.jK.2
        @Override // com.bytedance.sdk.openadsdk.core.settings.jK.pFY
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public Set<String> pFY(String str) {
            HashSet hashSet = new HashSet();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    hashSet.add(jSONArray.getString(i));
                }
            } catch (Exception e) {
                CJb.gb("ISettingsDataRepository", "", e);
            }
            return hashSet;
        }
    };

    public interface gb {
        gb gb(String str);

        gb gb(String str, float f);

        gb gb(String str, int i);

        gb gb(String str, long j);

        gb gb(String str, String str2);

        gb gb(String str, boolean z);

        void gb();
    }

    public interface pFY<T> {
        T pFY(String str);
    }

    void gb(JSONObject jSONObject);
}
