package com.bytedance.sdk.openadsdk.core.Db.pFY;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.Db.pFY.cHk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pFY.gb;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.core.widget.BPf;
import com.bytedance.sdk.openadsdk.core.widget.fw;
import com.bytedance.sdk.openadsdk.utils.Is;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.internal.NativeProtocol;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class jK implements com.bykv.vk.openvk.gb.gb.gb.cHk.gb, com.bykv.vk.openvk.gb.gb.gb.gq.pFY<bwT>, rpe.gb, gb.InterfaceC0274gb, BPf.pFY, fw.gb {
    int BPf;
    int CJb;
    View Czi;
    com.bytedance.sdk.openadsdk.core.widget.gb Db;
    boolean ED;
    ImageView Is;
    View LQ;
    com.bytedance.sdk.openadsdk.core.pFY.gb MW;
    boolean OR;
    ImageView Ofk;
    View Rct;
    private cHk.gb UF;
    int Wm;
    private long Xia;
    TextView YM;
    int ZMn;
    ViewGroup ax;
    int bwT;
    View cHk;
    boolean eo;
    int fw;
    protected final int gb;
    com.bykv.vk.openvk.gb.gb.gb.cHk.pFY gq;
    View id;
    private final String iwK;
    gb ixo;
    ImageView jK;
    TextView kf;
    Context lK;
    bwT lw;
    com.bytedance.sdk.openadsdk.core.pFY.gb nU;
    com.bykv.vk.openvk.gb.gb.gb.gq.ax oD;
    protected final int pFY;
    TextView pn;
    com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk pst;
    BPf rpe;
    boolean vA;

    public jK(Context context, ViewGroup viewGroup, boolean z, int i, bwT bwt, com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar, boolean z2) {
        this.gb = 228;
        this.pFY = 160;
        this.eo = true;
        this.OR = true;
        this.vA = true;
        this.iwK = Build.MODEL;
        if (this instanceof gq) {
            return;
        }
        this.lK = ZMn.gb().getApplicationContext();
        gq(z2);
        this.ax = viewGroup;
        this.eo = z;
        this.Wm = i;
        this.oD = axVar;
        this.lw = bwt;
        gq(8);
        gb(context, this.ax);
        gq();
        Rct();
    }

    public void Is() {
        gb(true, false);
    }

    public boolean LQ() {
        return false;
    }

    public void ax(boolean z) {
    }

    public void cHk() {
    }

    public void gb(int i) {
    }

    public void gq() {
        this.gq.gb(this);
        this.jK.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.jK.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/Db/pFY/jK$4;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_jK$4_onClick_630db3518faba3395bf715c1d5404375(view);
            }

            public void safedk_jK$4_onClick_630db3518faba3395bf715c1d5404375(View p0) {
                if (jK.this.YM()) {
                    TextView textView = jK.this.YM;
                    if (textView == null || textView.getVisibility() != 0) {
                        jK jKVar = jK.this;
                        jKVar.ixo.gb(jKVar, p0);
                    }
                }
            }
        });
    }

    public void jK() {
    }

    public void pFY(@Nullable ViewGroup viewGroup) {
    }

    private void cHk(int i) {
        Lb.gb(this.Rct, i);
    }

    private int jK(int i) {
        if (this.BPf <= 0 || this.CJb <= 0) {
            return 0;
        }
        int iPFY = Lb.pFY(this.lK, 228.0f);
        int iPFY2 = Lb.pFY(this.lK, 160.0f);
        int i2 = (int) (this.CJb * ((i * 1.0f) / this.BPf));
        return i2 > iPFY ? iPFY : i2 < iPFY2 ? iPFY2 : i2;
    }

    private boolean lw() {
        return bwT.jK(this.lw) && (!com.bytedance.sdk.openadsdk.core.Is.gq.gb(this.lw.KiD()) ? this.lw.PeT() == null : this.lw.xw() == null) && this.lw.Kj() == 1;
    }

    public void BPf() {
        try {
            Lb.gb(this.LQ, 8);
            Lb.gb((View) this.Is, 8);
            Lb.gb(this.Rct, 8);
            Lb.gb((View) this.Db, 8);
            Lb.gb((View) this.pn, 8);
            Lb.gb((View) this.kf, 8);
            Lb.gb((View) this.YM, 8);
        } catch (Exception unused) {
        }
    }

    public void CJb() {
        ImageView imageView = this.Is;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        com.bytedance.sdk.openadsdk.core.widget.gb gbVar = this.Db;
        if (gbVar != null) {
            gbVar.setImageBitmap(null);
        }
    }

    public void Czi() {
        bwT bwt;
        Lb.cHk(this.cHk);
        Lb.cHk(this.Czi);
        if (this.Ofk != null && (bwt = this.lw) != null && bwt.hZZ() != null && this.lw.hZZ().LQ() != null) {
            Lb.cHk(this.Ofk);
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.lw.hZZ().LQ(), this.lw.hZZ().ax(), this.lw.hZZ().pFY(), this.Ofk, this.lw);
        }
        if (this.jK.getVisibility() == 0) {
            Lb.gb((View) this.jK, 8);
        }
    }

    public com.bykv.vk.openvk.gb.gb.gb.cHk.pFY Db() {
        return this.gq;
    }

    public boolean ED() {
        return this.ED;
    }

    public void Ofk() {
        Lb.jK(this.cHk);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Rct() {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Db.pFY.jK.Rct():void");
    }

    public boolean Wm() {
        return (this.Wm & 4) != 4 || this.eo;
    }

    public boolean YM() {
        return this.ixo != null;
    }

    public void ZMn() {
        Lb.cHk(this.cHk);
        Lb.cHk(this.Czi);
        if (this.jK.getVisibility() == 0) {
            Lb.gb((View) this.jK, 8);
        }
    }

    public void ax(int i) {
        Lb.gb((View) this.ax, 0);
        com.bykv.vk.openvk.gb.gb.gb.cHk.pFY pfy = this.gq;
        if (pfy != null) {
            pfy.setVisibility(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.fw.gb
    public boolean bwT() {
        BPf bPf = this.rpe;
        return bPf != null && bPf.gb();
    }

    public boolean eo() {
        return this.eo;
    }

    public void fw() {
        Lb.gb((View) this.ax, 0);
        com.bykv.vk.openvk.gb.gb.gb.cHk.pFY pfy = this.gq;
        if (pfy != null) {
            Lb.gb(pfy.getView(), 0);
        }
    }

    public void gb(long j) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.pFY.gb.InterfaceC0274gb
    public long getVideoProgress() {
        if (this.Xia <= 0) {
            bwT bwt = this.lw;
            if (bwt != null && bwt.hZZ() != null) {
                this.Xia = (long) (this.lw.hZZ().cHk() * 1000.0d);
            }
            com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.oD;
            if (axVar != null) {
                this.Xia = axVar.id();
            }
        }
        return this.Xia;
    }

    public void id() {
        gq(8);
        if (Wm()) {
            this.gq.setVisibility(8);
        }
        ImageView imageView = this.Ofk;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        gq(8);
        Lb.gb(this.LQ, 8);
        Lb.gb((View) this.Is, 8);
        Lb.gb(this.Rct, 8);
        Lb.gb((View) this.Db, 8);
        Lb.gb((View) this.pn, 8);
        Lb.gb((View) this.kf, 8);
        BPf bPf = this.rpe;
        if (bPf != null) {
            bPf.gb(true);
        }
    }

    public void kf() {
        BPf bPf = this.rpe;
        if (bPf != null) {
            bPf.gb(false);
        }
    }

    public void pFY(boolean z) {
    }

    public void pn() {
        if (this.ixo == null || this.rpe != null) {
            return;
        }
        System.currentTimeMillis();
        BPf bPf = new BPf();
        this.rpe = bPf;
        bPf.gb(this.lK, this.ax);
        this.rpe.gb(this.ixo, this);
        System.currentTimeMillis();
    }

    public void gb(long j, long j2) {
    }

    public void gq(boolean z) {
        this.OR = z;
        if (z) {
            com.bytedance.sdk.openadsdk.core.pFY.gb gbVar = this.MW;
            if (gbVar != null) {
                gbVar.gb(true);
            }
            com.bytedance.sdk.openadsdk.core.pFY.gb gbVar2 = this.nU;
            if (gbVar2 != null) {
                gbVar2.gb(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.pFY.gb gbVar3 = this.MW;
        if (gbVar3 != null) {
            gbVar3.gb(false);
        }
        com.bytedance.sdk.openadsdk.core.pFY.gb gbVar4 = this.nU;
        if (gbVar4 != null) {
            gbVar4.gb(false);
        }
    }

    public boolean pFY(int i) {
        return false;
    }

    public void gb(Message message) {
    }

    public void pFY(boolean z, boolean z2) {
        ImageView imageView = this.jK;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(Is.gb(this.lK, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(Is.gb(this.lK, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void ax(int i, int i2) {
        this.BPf = i;
        this.CJb = i2;
    }

    public void gb(View view, boolean z) {
    }

    public void gb(@Nullable ViewGroup viewGroup) {
    }

    public void ax(@Nullable ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.ax.getParent() == null) {
            viewGroup.addView(this.ax);
        }
        gq(0);
    }

    public void gb(String str) {
    }

    public void pFY(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.ax.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.ax.setLayoutParams(layoutParams);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.pFY
    public View ax() {
        return this.ax;
    }

    public /* bridge */ /* synthetic */ void gb(Object obj, WeakReference weakReference, boolean z) {
        gb((bwT) obj, (WeakReference<Context>) weakReference, z);
    }

    public void gb(cHk.gb gbVar) {
        this.UF = gbVar;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.pFY
    public void pFY() {
        Lb.jK(this.cHk);
        Lb.jK(this.Czi);
        ImageView imageView = this.Ofk;
        if (imageView != null) {
            Lb.jK(imageView);
        }
    }

    public void gb(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.pFY.gb gbVar = this.MW;
        if (gbVar != null) {
            gbVar.gb(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.pFY.gb gbVar2 = this.nU;
        if (gbVar2 != null) {
            gbVar2.gb(pAGNativeAd);
        }
    }

    public void gq(int i) {
        this.bwT = i;
        Lb.gb((View) this.ax, i);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.gb
    public void pFY(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.gq.getHolder()) {
            return;
        }
        this.ED = false;
        if (YM()) {
            this.ixo.pFY(this, surfaceHolder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, android.widget.RelativeLayout] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, com.bykv.vk.openvk.gb.gb.gb.cHk.pFY] */
    public void gb(Context context, View view) {
        ?? axVar;
        System.currentTimeMillis();
        bwT bwt = this.lw;
        if ((bwt == null || ((!bwt.UL() && !this.lw.GV()) || Db.Bt().bWe())) && view != null) {
            view.setKeepScreenOn(true);
        }
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar2 = this.oD;
        if (axVar2 != null && axVar2.kf()) {
            axVar = new com.bykv.vk.openvk.gb.gb.gb.cHk.gq(this.lK);
        } else {
            axVar = new com.bykv.vk.openvk.gb.gb.gb.cHk.ax(this.lK);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(axVar, 0, layoutParams);
        }
        Lb.gb((View) axVar, 8);
        this.gq = axVar;
        this.jK = (ImageView) view.findViewById(YM.AHb);
        this.cHk = view.findViewById(YM.Id);
        this.Czi = view.findViewById(YM.bzC);
        this.Ofk = (ImageView) view.findViewById(YM.HSF);
        this.id = view.findViewById(YM.rQe);
        System.currentTimeMillis();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.gb
    public void pFY(SurfaceTexture surfaceTexture) {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.oD;
        if (axVar != null) {
            axVar.gb(surfaceTexture);
        }
    }

    public jK(Context context, ViewGroup viewGroup, boolean z, int i, bwT bwt, com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar) {
        this(context, viewGroup, z, i, bwt, axVar, true);
    }

    public void gb(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.id) == null || view2.getParent() == null || this.LQ != null) {
            return;
        }
        this.LQ = this.id;
        this.Is = (ImageView) view.findViewById(YM.BbD);
        this.Rct = view.findViewById(YM.Kq);
        this.Db = (com.bytedance.sdk.openadsdk.core.widget.gb) view.findViewById(YM.Dy);
        this.pn = (TextView) view.findViewById(YM.HzY);
        this.kf = (TextView) view.findViewById(YM.jnv);
        this.YM = (TextView) view.findViewById(YM.QLD);
    }

    public boolean gb(int i, com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy, boolean z) {
        BPf bPf = this.rpe;
        return bPf == null || bPf.gb(i, pfy, z);
    }

    public void gb(com.bykv.vk.openvk.gb.gb.gb.gq.gb gbVar) {
        if (gbVar instanceof gb) {
            this.ixo = (gb) gbVar;
            pn();
        }
    }

    public void gb(int i, int i2) {
        if (i == -1) {
            i = Lb.ax(this.lK);
        }
        if (i <= 0) {
            return;
        }
        this.ZMn = i;
        if (!eo() && !LQ() && (this.Wm & 8) != 8) {
            this.fw = jK(i);
        } else {
            this.fw = i2;
        }
        pFY(this.ZMn, this.fw);
    }

    public void gb() {
        gb(false, this.eo);
        BPf();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.pFY
    public void gb(boolean z) {
        this.vA = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(com.bytedance.sdk.openadsdk.core.model.bwT r7, java.lang.ref.WeakReference<android.content.Context> r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Db.pFY.jK.gb(com.bytedance.sdk.openadsdk.core.model.bwT, java.lang.ref.WeakReference, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final int i, final String str, final bwT bwt) {
        com.bytedance.sdk.openadsdk.gq.ax.gb(new Ofk("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.jK.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
                    jSONObject.put("description", i + ":" + str);
                    jSONObject.put("url", jK.this.lw.SMs().gb());
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.gq.ax.pFY(jK.this.lw, jK.this.lw != null ? iwK.ax(bwt.azh()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.gb
    public void gb(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.gq.getHolder()) {
            return;
        }
        this.ED = true;
        if (YM()) {
            this.ixo.gb(this, surfaceHolder);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.gb
    public void gb(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder != this.gq.getHolder()) {
            return;
        }
        YM();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.gb
    public void gb(SurfaceTexture surfaceTexture, int i, int i2) {
        this.ED = true;
        if (YM()) {
            this.ixo.gb(this, surfaceTexture);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.gb
    public boolean gb(SurfaceTexture surfaceTexture) {
        this.ED = false;
        if (!YM()) {
            return true;
        }
        this.ixo.pFY(this, surfaceTexture);
        return true;
    }

    public void gb(boolean z, boolean z2, boolean z3) {
        Lb.gb((View) this.jK, (!z || this.cHk.getVisibility() == 0) ? 8 : 0);
    }

    public void gb(boolean z, boolean z2) {
        Lb.gb((View) this.jK, 8);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.pFY
    public void gb(Drawable drawable) {
        ViewGroup viewGroup = this.ax;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }
}
