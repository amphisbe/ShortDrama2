package com.bytedance.sdk.component.Czi.pFY;

import android.text.TextUtils;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Rct;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ax {
    protected Is ax;
    int cHk;
    String jK;
    protected String gq = null;
    protected final Map<String, String> Czi = new HashMap();
    protected String Ofk = null;
    protected boolean id = false;

    public void ax(String str) {
        this.gq = str;
    }

    public void gb(String str) {
        this.jK = str;
    }

    public void gq(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.Czi.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public void pFY(String str) {
        this.Ofk = str;
    }

    public String ax() {
        return this.gq;
    }

    public void gb(int i) {
        this.cHk = i;
    }

    public void pFY(String str, String str2) {
        this.Czi.put(str, str2);
    }

    public ax(Is is) {
        this.ax = is;
        try {
            ax(UUID.randomUUID().toString());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void gb(Rct.gb gbVar) {
        if (gbVar != null && this.Czi.size() > 0) {
            for (Map.Entry<String, String> entry : this.Czi.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    gbVar.pFY(key, value);
                }
            }
        }
    }

    public String gq() {
        return this.Ofk;
    }

    public void pFY() {
        Is is;
        if (this.gq == null || (is = this.ax) == null) {
            return;
        }
        com.bytedance.sdk.component.pFY.gb.gq gqVarGb = is.gb();
        synchronized (gqVarGb) {
            try {
                for (com.bytedance.sdk.component.pFY.gb.pFY pfy : gqVarGb.ax()) {
                    if (this.gq.equals(pfy.gb().gb())) {
                        pfy.ax();
                    }
                }
                for (com.bytedance.sdk.component.pFY.gb.pFY pfy2 : gqVarGb.gq()) {
                    if (this.gq.equals(pfy2.gb().gb())) {
                        pfy2.ax();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
