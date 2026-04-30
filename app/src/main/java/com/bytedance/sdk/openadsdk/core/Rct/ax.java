package com.bytedance.sdk.openadsdk.core.Rct;

import com.bytedance.sdk.openadsdk.core.Rct.ax.gb;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.ax;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ax {
    protected List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> Czi;
    private String LQ;
    protected String Ofk;
    private bwT Rct;
    protected gb.EnumC0263gb ax;
    protected List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> cHk;
    protected int gb;
    protected gb.pFY gq;
    protected String jK;
    protected int pFY;
    private final AtomicBoolean Is = new AtomicBoolean(false);
    protected String id = "endcard_click";

    public void gb(long j) {
        com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(null, this.cHk, null, j, this.LQ, new ax.pFY(this.id, this.Rct), null);
    }

    public int pFY() {
        return this.gb;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Rct.ax$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[gb.pFY.values().length];
            gb = iArr;
            try {
                iArr[gb.pFY.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[gb.pFY.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                gb[gb.pFY.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static float gb(int i, int i2, int i3, int i4, gb.pFY pfy, gb.EnumC0263gb enumC0263gb) {
        if (i2 == 0 || i4 == 0) {
            return 0.0f;
        }
        float f = i;
        float f2 = i3;
        return gb(pfy, enumC0263gb) / ((Math.abs((f / i2) - (f2 / i4)) + Math.abs((f - f2) / f)) + 1.0f);
    }

    public int ax() {
        return this.pFY;
    }

    public String cHk() {
        return this.jK;
    }

    public String gq() {
        int i = AnonymousClass1.gb[this.gq.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.jK;
            }
            if (i != 3) {
                return null;
            }
            return "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.gb + "\" height=\"" + this.pFY + "\" src=\"" + this.jK + "\"></iframe>";
        }
        gb.EnumC0263gb enumC0263gb = this.ax;
        if (enumC0263gb == gb.EnumC0263gb.IMAGE) {
            return "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.jK + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
        }
        if (enumC0263gb != gb.EnumC0263gb.JAVASCRIPT) {
            return null;
        }
        return "<script src=\"" + this.jK + "\"></script>";
    }

    public String jK() {
        if (this.gq == gb.pFY.STATIC_RESOURCE && this.ax == gb.EnumC0263gb.IMAGE) {
            return this.jK;
        }
        return null;
    }

    public void pFY(long j) {
        if (this.Is.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.pFY((bwT) null, this.Czi, (com.bytedance.sdk.openadsdk.core.Rct.gb.gb) null, j, this.LQ, (String) null);
        }
    }

    public ax(int i, int i2, gb.EnumC0263gb enumC0263gb, gb.pFY pfy, String str, List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list, List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list2, String str2) {
        this.cHk = new ArrayList();
        this.Czi = new ArrayList();
        this.gb = i;
        this.pFY = i2;
        this.ax = enumC0263gb;
        this.gq = pfy;
        this.jK = str;
        this.cHk = list;
        this.Czi = list2;
        this.Ofk = str2;
    }

    public static ax pFY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        String strOptString = jSONObject.optString("creativeType", gb.EnumC0263gb.NONE.toString());
        String strOptString2 = jSONObject.optString("resourceType", gb.pFY.HTML_RESOURCE.toString());
        String strOptString3 = jSONObject.optString("contentUrl");
        String strOptString4 = jSONObject.optString("clickThroughUri");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(new ax.gb(jSONArrayOptJSONArray.optString(i)).gb());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
            arrayList2.add(new ax.gb(jSONArrayOptJSONArray2.optString(i2)).gb());
        }
        return new ax(iOptInt, iOptInt2, gb.EnumC0263gb.valueOf(strOptString), gb.pFY.valueOf(strOptString2), strOptString3, arrayList, arrayList2, strOptString4);
    }

    private static float gb(gb.pFY pfy, gb.EnumC0263gb enumC0263gb) {
        int i = AnonymousClass1.gb[pfy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return i != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        }
        if (gb.EnumC0263gb.JAVASCRIPT.equals(enumC0263gb)) {
            return 1.0f;
        }
        return gb.EnumC0263gb.IMAGE.equals(enumC0263gb) ? 0.8f : 0.0f;
    }

    public void gb(String str) {
        this.LQ = str;
    }

    public JSONObject gb() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.gb);
        jSONObject.put("height", this.pFY);
        jSONObject.put("creativeType", this.ax.toString());
        jSONObject.put("resourceType", this.gq.toString());
        jSONObject.put("contentUrl", this.jK);
        jSONObject.put("clickThroughUri", this.Ofk);
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.cHk));
        jSONObject.put("creativeViewTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.Czi));
        return jSONObject;
    }

    public void gb(bwT bwt) {
        this.Rct = bwt;
    }
}
