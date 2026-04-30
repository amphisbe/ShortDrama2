package com.bytedance.sdk.openadsdk.core.pFY;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.UF;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.model.Rct;
import com.bytedance.sdk.openadsdk.core.model.YM;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends ax {
    private static int vA = Integer.MIN_VALUE;
    protected com.bytedance.sdk.openadsdk.core.id.pFY BPf;
    protected int CJb;
    protected final String Czi;
    protected PAGNativeAd Db;
    protected Rct Is;
    protected WeakReference<View> LQ;
    protected final int Ofk;
    protected gb Rct;
    protected com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk YM;
    protected Map<String, Object> ZMn;
    private boolean ax;
    protected final bwT cHk;
    protected com.bytedance.sdk.openadsdk.core.ax.gb fw;
    private String gb;
    protected Context gq;
    protected WeakReference<View> id;
    public YM jK;
    protected boolean kf;
    private WeakReference<Activity> pFY;
    protected com.bykv.vk.openvk.gb.gb.gb.gq.ax pn;

    public interface gb {
        void gb(View view, int i);
    }

    public pFY(@NonNull Context context, @NonNull bwT bwt, @NonNull String str, int i) {
        this.kf = false;
        this.CJb = 0;
        this.ax = false;
        this.gq = context;
        this.cHk = bwt;
        this.Czi = str;
        this.Ofk = i;
    }

    public void ax(int i) {
        this.rpe = i;
    }

    public boolean gb(Rct rct, Map<String, Object> map) {
        return false;
    }

    public View gq() {
        WeakReference<Activity> weakReference = this.pFY;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.pFY.get().findViewById(R.id.content);
    }

    public void jK(boolean z) {
        this.kf = z;
    }

    public void pFY(View view) {
        if (view == null) {
            return;
        }
        this.LQ = new WeakReference<>(view);
    }

    public static boolean ax(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || gb(view.getContext()) == view.getId() || com.bytedance.sdk.openadsdk.utils.YM.bWe == view.getId() || com.bytedance.sdk.openadsdk.utils.YM.vc == view.getId();
    }

    public String cHk() {
        return this.gb;
    }

    public void gb(com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk chk) {
        this.YM = chk;
    }

    public View jK() {
        WeakReference<Activity> weakReference = this.pFY;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        View viewFindViewById = this.pFY.get().findViewById(520093713);
        return viewFindViewById == null ? this.pFY.get().findViewById(520093713) : viewFindViewById;
    }

    public void pFY(int i) {
        this.ixo = i;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.id.pFY pfy) {
        this.BPf = pfy;
    }

    public void gq(int i) {
        this.CJb = i;
    }

    public void gb(PAGNativeAd pAGNativeAd) {
        this.Db = pAGNativeAd;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.ax.gb gbVar) {
        this.fw = gbVar;
    }

    public void gb(com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar) {
        this.pn = axVar;
    }

    public void gb(gb gbVar) {
        this.Rct = gbVar;
    }

    public void gb(Activity activity) {
        if (activity == null) {
            return;
        }
        this.pFY = new WeakReference<>(activity);
    }

    public pFY(@NonNull Context context, @NonNull bwT bwt, @NonNull String str, int i, boolean z) {
        this(context, bwt, str, i);
        this.ax = z;
    }

    public void gb(View view) {
        if (view == null) {
            return;
        }
        this.id = new WeakReference<>(view);
    }

    public void gb(Map<String, Object> map) {
        Map<String, Object> map2 = this.ZMn;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.ZMn);
        }
        this.ZMn = map;
    }

    public void gb(int i) {
        this.OR = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pFY.ax
    public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
        int i;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        if (this.gq == null) {
            this.gq = ZMn.gb();
        }
        if ((this.ax || !gb(view, 1, f, f2, f3, f4, sparseArray, z)) && this.gq != null) {
            YM ym = this.jK;
            if (ym != null) {
                int i2 = ym.Rct;
                JSONObject jSONObject3 = ym.Db;
                JSONObject jSONObject4 = ym.ZMn;
                z2 = ym.fw;
                i = i2;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                i = -1;
                z2 = false;
                jSONObject = null;
                jSONObject2 = null;
            }
            long j = this.lw;
            long j2 = this.lK;
            WeakReference<View> weakReference = this.id;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.LQ;
            Rct rctGb = gb(f, f2, f3, f4, sparseArray, j, j2, view2, weakReference2 == null ? null : weakReference2.get(), cHk(), Lb.Ofk(this.gq), Lb.LQ(this.gq), Lb.id(this.gq), i, jSONObject, jSONObject2);
            this.Is = rctGb;
            if (gb(rctGb, this.ZMn)) {
                return;
            }
            if (this.pn != null) {
                if (this.ZMn == null) {
                    this.ZMn = new HashMap();
                }
                this.ZMn.put("duration", Long.valueOf(this.pn.cHk()));
            }
            bwT bwt = this.cHk;
            if (!this.ax && !z2) {
                gb gbVar = this.Rct;
                if (gbVar != null) {
                    gbVar.gb(view, -1);
                }
                if (gb(view, z)) {
                    boolean zPFY = ixo.pFY(bwt);
                    String strGb = zPFY ? this.Czi : iwK.gb(this.Ofk);
                    if (view != null) {
                        try {
                            if (((Boolean) view.getTag(520093762)).booleanValue()) {
                                UF.gb(true);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    Activity activityGb = view != null ? com.bytedance.sdk.component.utils.pFY.gb(view) : null;
                    boolean zGb = UF.gb(activityGb == null ? this.gq : activityGb, bwt, this.Ofk, this.Db, this.fw, strGb, this.YM, zPFY, 0);
                    UF.gb(false);
                    if (zGb || bwt == null || bwt.FB() == null || bwt.FB().ax() != 2) {
                        if (bwt != null && !zGb && TextUtils.isEmpty(bwt.zC()) && com.bytedance.sdk.openadsdk.gq.pFY.gb(this.Czi)) {
                            com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(this.gq, this.Czi).ax(bwt);
                        }
                        com.bytedance.sdk.openadsdk.gq.ax.gb("click", bwt, this.Is, this.Czi, zGb, this.ZMn, z ? 1 : 2);
                        return;
                    }
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb("click", bwt, this.Is, this.Czi, true, this.ZMn, z ? 1 : 2);
            com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = bwt.BuU();
            if (gqVarBuU == null || bwt.QU() || (gqVarGb = gqVarBuU.gb()) == null) {
                return;
            }
            com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.pn;
            gqVarGb.Czi(axVar != null ? axVar.cHk() : 0L);
        }
    }

    public boolean gb(View view, boolean z) {
        return gb(view, this.cHk, z);
    }

    public static boolean gb(View view, bwT bwt, boolean z) {
        if (view != null && bwt != null) {
            try {
                int i = com.bytedance.sdk.component.adexpress.dynamic.gb.CJb;
                String strValueOf = String.valueOf(view.getTag(i));
                if (view.getTag(i) != null && !TextUtils.isEmpty(strValueOf)) {
                    if ("click".equals(strValueOf)) {
                        return z;
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            if (ax(view)) {
                return bwt.tR() != 1 || z;
            }
            if (bwt.VsY() == 1 && !z) {
                return false;
            }
        }
        return true;
    }

    public Rct gb(float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, long j, long j2, View view, View view2, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        return new Rct.gb().cHk(f).jK(f2).gq(f3).ax(f4).pFY(j).gb(j2).pFY(Lb.gb(view)).gb(Lb.gb(view2)).ax(Lb.ax(view)).gq(Lb.ax(view2)).gq(this.rpe).jK(this.ixo).cHk(this.OR).gb(sparseArray).pFY(id.pFY().gb() ? 1 : 2).gb(str).gb(f5).ax(i).pFY(f6).gb(i2).gb(jSONObject).pFY(jSONObject2).gb();
    }

    public boolean gb(View view, int i, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
        if (this.BPf == null) {
            return false;
        }
        int[] iArrGb = new int[2];
        int[] iArrAx = new int[2];
        WeakReference<View> weakReference = this.LQ;
        if (weakReference != null) {
            iArrGb = Lb.gb(weakReference.get());
            iArrAx = Lb.ax(this.LQ.get());
        }
        this.BPf.gb(view, i, new YM.gb().gq(f).ax(f2).pFY(f3).gb(f4).pFY(this.lw).gb(this.lK).gq(iArrGb[0]).jK(iArrGb[1]).cHk(iArrAx[0]).Czi(iArrAx[1]).gb(sparseArray).gb(z).gb());
        return true;
    }

    private static int gb(Context context) {
        if (vA == Integer.MIN_VALUE) {
            vA = com.bytedance.sdk.component.utils.bwT.jK(context, "btn_native_creative");
        }
        return vA;
    }

    public void gb(String str) {
        this.gb = str;
    }
}
