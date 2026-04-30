package com.bytedance.sdk.openadsdk.fw;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.Czi.gb;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.jK.Is;
import com.bytedance.sdk.component.jK.YM;
import com.bytedance.sdk.component.pFY.gb.Ofk;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.bytedance.sdk.component.pFY.gb.gb.gb.LQ;
import com.bytedance.sdk.component.pFY.gb.gb.gb.jK;
import com.bytedance.sdk.component.pFY.gb.pn;
import com.bytedance.sdk.openadsdk.core.Wm;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.fw;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.fw.gb.ax;
import com.bytedance.sdk.openadsdk.multipro.gq.gq;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY {
    private static volatile pFY gb;
    private ax ax;
    private final Map<String, JSONObject> gq = new HashMap();
    private final com.bytedance.sdk.component.Czi.gb pFY;

    public class gb implements Ofk {
        public gb() {
        }

        @Override // com.bytedance.sdk.component.pFY.gb.Ofk
        public pn gb(Ofk.gb gbVar) throws IOException {
            JSONObject jSONObjectGb;
            Rct rctGb = gbVar.gb();
            if (rctGb.pFY() != null && !rctGb.pFY().gq().isEmpty()) {
                List<String> listGq = rctGb.pFY().gq();
                StringBuilder sb = new StringBuilder();
                for (String str : listGq) {
                    sb.append("/");
                    sb.append(str);
                }
                String string = sb.toString();
                if (!TextUtils.isEmpty(string) && string.equals("/monitor/collect/c/session")) {
                    return gbVar.gb(rctGb);
                }
            }
            Rct.gb gbVarId = rctGb.id();
            String strPFY = gq.pFY("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
            if (!TextUtils.isEmpty(strPFY) && (jSONObjectGb = pFY.this.gb(strPFY)) != null) {
                gbVarId.pFY("transfer-param", jSONObjectGb.optString("message"));
                if (jSONObjectGb.optInt("cypher") == 4) {
                    gbVarId.pFY("cypher", "4");
                } else {
                    gbVarId.pFY("cypher", "3");
                }
            }
            try {
                gbVarId.pFY("x-pangle-target-idc", Db.Bt().eE());
            } catch (Throwable unused) {
            }
            return gbVar.gb(gbVarId.pFY());
        }
    }

    private void jK() {
        if (this.ax == null) {
            this.ax = new ax();
        }
    }

    public static pFY pFY() {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        gb = new pFY(ZMn.gb());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public com.bytedance.sdk.component.Czi.gb ax() {
        return this.pFY;
    }

    public int gb() {
        try {
            return com.bytedance.sdk.openadsdk.eo.gb.gb("net_time_out", 10000);
        } catch (Throwable unused) {
            return 10000;
        }
    }

    private pFY(Context context) {
        int iGb = gb();
        gb.C0207gb c0207gb = new gb.C0207gb();
        long j = iGb;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.bytedance.sdk.component.Czi.gb gbVarGb = c0207gb.gb(j, timeUnit).pFY(j, timeUnit).ax(j, timeUnit).gb(new gb()).gb(true).gb();
        this.pFY = gbVarGb;
        com.bytedance.sdk.component.pFY.gb.gb.gb.gb.gb(new LQ() { // from class: com.bytedance.sdk.openadsdk.fw.pFY.1
            @Override // com.bytedance.sdk.component.pFY.gb.gb.gb.LQ
            public ExecutorService gb() {
                if (Db.Bt().UZV()) {
                    return UF.Is();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.pFY.gb.gb.gb.LQ
            public boolean pFY() {
                return Db.Bt().UZV();
            }
        });
        com.bytedance.sdk.component.Czi.gb.gb(new jK() { // from class: com.bytedance.sdk.openadsdk.fw.pFY.2
            @Override // com.bytedance.sdk.component.pFY.gb.gb.gb.jK
            public boolean gb() {
                return com.bytedance.sdk.openadsdk.eo.gb.gb("net_http_protocol", 0) == 1;
            }
        });
        com.bytedance.sdk.component.pFY.gb.gq gqVarGb = gbVarGb.cHk().gb();
        if (gqVarGb != null) {
            gqVarGb.gb(32);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject gb(String str) {
        JSONObject jSONObject = this.gq.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ipv6", str);
        } catch (JSONException unused) {
        }
        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject2, new Wm(PangleEncryptConstant.CryptDataScene.UNKNOWN));
        this.gq.put(str, jSONObjectEncryptType4);
        return jSONObjectEncryptType4;
    }

    public ax gq() {
        jK();
        return this.ax;
    }

    public void gb(String str, int i, int i2, ImageView imageView, bwT bwt) {
        com.bytedance.sdk.openadsdk.id.gq.gb(str).gb(i).pFY(i2).jK(Lb.jK(ZMn.gb())).gq(Lb.ax(ZMn.gb())).ax(1).gb(com.bytedance.sdk.openadsdk.id.ax.gb(bwt, str, imageView));
    }

    public void gb(int i, final ImageView imageView, final bwT bwt) {
        if (bwt == null || !TextUtils.isEmpty(bwt.YM())) {
            com.bytedance.sdk.openadsdk.id.gq.gb(bwt.YM()).gb(i).pFY(i).jK(Lb.jK(ZMn.gb())).gq(Lb.ax(ZMn.gb())).ax(1).gb(com.bytedance.sdk.openadsdk.id.ax.gb(bwt, bwt.YM(), imageView));
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.fw.pFY.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/fw/pFY$3;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view);
                        safedk_pFY$3_onClick_ed02265360c7ccc82cd2d2a1fe1e3c72(view);
                    }

                    public void safedk_pFY$3_onClick_ed02265360c7ccc82cd2d2a1fe1e3c72(View p0) {
                        if (imageView.getDrawable() != null) {
                            Intent intent = new Intent();
                            String strZMn = bwt.ZMn();
                            intent.setAction("android.intent.action.VIEW");
                            intent.setData(Uri.parse(strZMn));
                            try {
                                com.bytedance.sdk.component.utils.pFY.gb(ZMn.gb(), intent, null);
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
            }
        }
    }

    public void gb(fw fwVar, ImageView imageView, bwT bwt) {
        if (fwVar == null || TextUtils.isEmpty(fwVar.gb()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.id.gq.gb(fwVar).ax(1).gb(com.bytedance.sdk.openadsdk.id.ax.gb(bwt, fwVar.gb(), imageView));
    }

    public void gb(fw fwVar, ImageView imageView, bwT bwt, YM ym) {
        if (fwVar == null || TextUtils.isEmpty(fwVar.gb()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.id.gq.gb(fwVar).ax(1).gb(com.bytedance.sdk.openadsdk.id.ax.gb(bwt, fwVar.gb(), imageView, ym));
    }

    public void gb(String str, View view) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        com.bytedance.sdk.openadsdk.id.gq.gb(str).ax(2).gb(new com.bytedance.sdk.component.jK.Ofk() { // from class: com.bytedance.sdk.openadsdk.fw.pFY.5
            @Override // com.bytedance.sdk.component.jK.Ofk
            public Bitmap gb(Bitmap bitmap) {
                View view2 = (View) weakReference.get();
                if (view2 == null) {
                    return null;
                }
                return com.bytedance.sdk.component.adexpress.gq.gb.gb(view2.getContext(), bitmap, 10);
            }
        }).gb(new YM() { // from class: com.bytedance.sdk.openadsdk.fw.pFY.4
            @Override // com.bytedance.sdk.component.jK.YM
            public void gb(int i, String str2, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.jK.YM
            public void gb(Is is) {
                final View view2;
                if (is == null) {
                    return;
                }
                final Object objPFY = is.pFY();
                if (!(objPFY instanceof Bitmap) || (view2 = (View) weakReference.get()) == null) {
                    return;
                }
                if (!UF.cHk()) {
                    view2.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fw.pFY.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            View view3 = view2;
                            if (view3 instanceof ImageView) {
                                ((ImageView) view3).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) objPFY));
                            } else {
                                view3.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) objPFY));
                            }
                        }
                    });
                } else if (view2 instanceof ImageView) {
                    ((ImageView) view2).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) objPFY));
                } else {
                    view2.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) objPFY));
                }
            }
        });
    }
}
