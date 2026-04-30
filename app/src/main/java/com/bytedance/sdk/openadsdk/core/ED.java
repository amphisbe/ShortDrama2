package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.bwT;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public interface ED<T> {

    public interface gb {
        void gb(int i, String str);

        void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar);
    }

    public interface pFY {
        void gb(int i, String str);

        void gb(bwT.pFY pfy);
    }

    com.bytedance.sdk.component.adexpress.gb.ax.gb gb();

    com.bytedance.sdk.openadsdk.gq.jK gb(JSONObject jSONObject, String str, boolean z);

    JSONObject gb(JSONObject jSONObject);

    void gb(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.lK lKVar, int i, CJb cJb);

    void gb(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.lK lKVar, int i, gb gbVar);

    void gb(String str);

    void gb(String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3);

    void gb(JSONObject jSONObject, pFY pfy);

    void gb(JSONObject jSONObject, String str);

    com.bytedance.sdk.openadsdk.gq.jK pFY(JSONObject jSONObject);
}
