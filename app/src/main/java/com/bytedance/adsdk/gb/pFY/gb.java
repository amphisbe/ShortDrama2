package com.bytedance.adsdk.gb.pFY;

import com.bytedance.adsdk.gb.pFY.ax.gb.Czi;
import com.bytedance.adsdk.gb.pFY.ax.gb.LQ;
import com.bytedance.adsdk.gb.pFY.ax.gb.Ofk;
import com.bytedance.adsdk.gb.pFY.ax.gb.ax;
import com.bytedance.adsdk.gb.pFY.ax.gb.cHk;
import com.bytedance.adsdk.gb.pFY.ax.gb.gq;
import com.bytedance.adsdk.gb.pFY.ax.gb.id;
import com.bytedance.adsdk.gb.pFY.ax.gb.jK;
import com.bytedance.adsdk.gb.pFY.ax.gb.pFY;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb {
    private static final com.bytedance.adsdk.gb.pFY.ax.gb gb;
    private com.bytedance.adsdk.gb.pFY.pFY.gb ax;
    private Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> gq = new LinkedList();
    private String jK;
    private final com.bytedance.adsdk.gb.pFY.ax.gb pFY;

    public static gb gb(String str) {
        return new gb(str, gb);
    }

    static {
        int i = 8;
        cHk[] chkArr = {new LQ(), new gq(), new id(), new pFY(), new jK(), new com.bytedance.adsdk.gb.pFY.ax.gb.gb(), new Czi(), new ax(), new Ofk()};
        final com.bytedance.adsdk.gb.pFY.ax.gb gbVar = new com.bytedance.adsdk.gb.pFY.ax.gb() { // from class: com.bytedance.adsdk.gb.pFY.gb.1
            @Override // com.bytedance.adsdk.gb.pFY.ax.gb
            public int gb(String str, int i2, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque) {
                return i2;
            }
        };
        while (i >= 0) {
            final cHk chk = chkArr[i];
            i--;
            gbVar = new com.bytedance.adsdk.gb.pFY.ax.gb() { // from class: com.bytedance.adsdk.gb.pFY.gb.2
                @Override // com.bytedance.adsdk.gb.pFY.ax.gb
                public int gb(String str, int i2, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque) {
                    return chk.gb(str, i2, deque, gbVar);
                }
            };
        }
        gb = gbVar;
    }

    private void gb() {
        int length = this.jK.length();
        int i = 0;
        while (i < length) {
            int iGb = this.pFY.gb(this.jK, i, this.gq);
            if (iGb == i) {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.jK.substring(0, i));
            }
            i = iGb;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.bytedance.adsdk.gb.pFY.pFY.gb gbVarPollFirst = this.gq.pollFirst();
            if (gbVarPollFirst == null) {
                this.ax = com.bytedance.adsdk.gb.pFY.jK.pFY.gb(arrayList, this.jK, i);
                this.gq = null;
                return;
            }
            arrayList.add(0, gbVarPollFirst);
        }
    }

    private gb(String str, com.bytedance.adsdk.gb.pFY.ax.gb gbVar) {
        this.pFY = gbVar;
        this.jK = str;
        try {
            gb();
        } catch (Exception e) {
            throw new com.bytedance.adsdk.gb.gb.pFY(str, e);
        }
    }

    public <T> T gb(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("default_key", jSONObject);
        return (T) gb(map);
    }

    public <T> T gb(Map<String, JSONObject> map) {
        return (T) this.ax.gb(map);
    }
}
