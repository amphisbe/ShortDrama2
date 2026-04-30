package com.bytedance.adsdk.gb.pFY.pFY.gb;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LQ implements com.bytedance.adsdk.gb.pFY.pFY.gb {
    private com.bytedance.adsdk.gb.pFY.gb.gb ax;
    private com.bytedance.adsdk.gb.pFY.pFY.gb[] gb;
    private String pFY;

    public void gb(com.bytedance.adsdk.gb.pFY.pFY.gb[] gbVarArr) {
        this.gb = gbVarArr;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        com.bytedance.adsdk.gb.pFY.gb.gb gbVar = new com.bytedance.adsdk.gb.pFY.gb.gb();
        this.ax = gbVar;
        gbVar.gb(this.pFY);
        Object[] objArr = new Object[this.gb.length];
        int i = 0;
        while (true) {
            com.bytedance.adsdk.gb.pFY.pFY.gb[] gbVarArr = this.gb;
            if (i >= gbVarArr.length) {
                this.ax.gb(objArr);
                return com.bytedance.adsdk.gb.Is.gb(this.pFY).gb(map.get("default_key"), objArr);
            }
            com.bytedance.adsdk.gb.pFY.pFY.gb gbVar2 = gbVarArr[i];
            if (gbVar2 != null) {
                objArr[i] = gbVar2.gb(map);
            }
            i++;
        }
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public String pFY() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.pFY);
        sb.append("(");
        com.bytedance.adsdk.gb.pFY.pFY.gb[] gbVarArr = this.gb;
        if (gbVarArr != null && gbVarArr.length > 0) {
            int i = 0;
            while (true) {
                com.bytedance.adsdk.gb.pFY.pFY.gb[] gbVarArr2 = this.gb;
                if (i >= gbVarArr2.length) {
                    break;
                }
                sb.append(gbVarArr2[i].pFY());
                sb.append(",");
                i++;
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public LQ(String str) {
        this.pFY = str;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public com.bytedance.adsdk.gb.pFY.gq.jK gb() {
        return com.bytedance.adsdk.gb.pFY.gq.pFY.METHOD;
    }
}
