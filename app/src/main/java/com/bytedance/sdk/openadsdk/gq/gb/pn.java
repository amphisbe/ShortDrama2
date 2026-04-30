package com.bytedance.sdk.openadsdk.gq.gb;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pn {
    public static pn gb = new pn();
    private final Map<String, gb> ax = new HashMap();
    private volatile boolean gq;
    private gb pFY;

    public static class gb {
        private final int gb;
        private final int pFY;

        public int gb() {
            return this.gb;
        }

        public int pFY() {
            return this.pFY;
        }

        public gb(int i, int i2) {
            this.gb = (i < 0 || i > 5) ? 3 : i;
            this.pFY = i2 < 10 ? 30 : i2;
        }
    }

    private int pFY() {
        gb gbVar = this.pFY;
        if (gbVar != null) {
            return gbVar.gb();
        }
        return 3;
    }

    public void gb(gb gbVar) {
        this.pFY = gbVar;
    }

    private int ax() {
        gb gbVar = this.pFY;
        if (gbVar != null) {
            return gbVar.pFY();
        }
        return 30;
    }

    public void gb(String str, gb gbVar) {
        if (TextUtils.isEmpty(str) || gbVar == null) {
            return;
        }
        this.ax.put(str, gbVar);
    }

    public int pFY(String str) {
        gb gbVar = this.ax.get(str);
        if (gbVar == null) {
            return ax();
        }
        return gbVar.pFY();
    }

    public int gb(String str) {
        if (!gb()) {
            return 4;
        }
        gb gbVar = this.ax.get(str);
        if (gbVar == null) {
            return pFY();
        }
        return gbVar.gb();
    }

    public boolean gb() {
        return this.gq;
    }

    public void gb(boolean z) {
        this.gq = z;
    }
}
