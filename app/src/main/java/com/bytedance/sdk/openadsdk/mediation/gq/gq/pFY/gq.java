package com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY;

import android.content.Context;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gq extends ax {
    private int nU;
    private int wQM;

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.cHk, com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK, com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public void gb(int i, boolean z) {
        try {
            gb(i);
        } catch (Throwable unused) {
        }
        super.gb(i, z);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public int o_() {
        return 2;
    }

    public int ax() {
        return this.nU;
    }

    public gq(Context context, String str) {
        super(context, str);
        this.nU = 0;
        this.wQM = -1;
    }

    private void gb(int i) {
        Integer num;
        Map<Integer, List<kf>> map;
        List<kf> list;
        if (i > this.wQM) {
            this.wQM = i;
            List<Integer> list2 = this.kf;
            if (list2 == null || i >= list2.size() || (num = this.kf.get(i)) == null || (map = this.jK) == null || !map.containsKey(num) || (list = this.jK.get(num)) == null) {
                return;
            }
            this.nU += list.size();
        }
    }
}
