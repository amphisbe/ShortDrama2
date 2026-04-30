package com.bytedance.sdk.openadsdk.component.reward.pFY;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.Db;
import com.bytedance.sdk.openadsdk.component.reward.gb.ZMn;
import com.bytedance.sdk.openadsdk.component.reward.view.LQ;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.Rct;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.fw;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.widget.Is;
import com.bytedance.sdk.openadsdk.gq.pFY;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.bytedance.sdk.openadsdk.utils.pn;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class pFY extends com.bytedance.sdk.openadsdk.component.reward.pFY.gb {
    public com.bytedance.sdk.openadsdk.core.widget.pFY Db;
    protected String Is;
    protected com.bytedance.sdk.openadsdk.core.pFY.jK Rct;
    private com.bytedance.sdk.openadsdk.Rct.cHk kf;
    public LinearLayout pn;

    public interface gb {
        void gb(boolean z);
    }

    public void BPf() {
    }

    public abstract void Czi();

    public void Db() {
    }

    public abstract boolean cHk();

    public abstract void gb(FrameLayout frameLayout);

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.gb
    public void gb(com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy, rpe rpeVar) {
        super.gb(pfy, rpeVar);
        if (this.gb.pFY.jK()) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
            if (gbVar.wQM) {
                gbVar.MW.gb(false);
            }
        }
        if (ixo.ZMn(this.gb.pFY)) {
            this.gb.lw.Rct();
        }
    }

    public gb gq() {
        return null;
    }

    public boolean ixo() {
        return true;
    }

    public abstract boolean jK();

    public void CJb() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        if (gbVar == null) {
            return;
        }
        gbVar.Bn = false;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
        boolean z = gbVar2.Bn;
        boolean z2 = gbVar2.td;
        if (!gbVar2.Is.get()) {
            this.gb.bwT.kf();
        }
        YM();
        this.gb.MW.eo();
        this.gb.lw.YM();
        this.gb.ED.set(true);
        if (this.gb.LQ.get()) {
            this.gb.eo.set(true);
        }
        pn pnVar = this.gb.Kj;
        if (pnVar != null) {
            pnVar.pFY();
        }
        this.gb.pFY();
    }

    public void ED() {
        LQ lq = this.gb.lK;
        if (lq != null) {
            lq.cHk();
        }
        Rct rct = this.gb.Xia;
        if (rct != null) {
            rct.pn();
        }
        this.gb.bwT.MW();
        if (!jK()) {
            this.gb.LQ.get();
        }
        ZMn zMn = this.gb.MW;
        if (zMn != null) {
            zMn.YM();
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.Ofk ofk = this.gb.lw;
        if (ofk != null) {
            ofk.Czi(com.bytedance.sdk.openadsdk.component.reward.gb.Ofk.gb);
        }
        Rct rct2 = this.gb.Xia;
        if (rct2 != null) {
            rct2.Rct();
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.jK jKVar = this.gb.UF;
        if (jKVar != null) {
            jKVar.ax();
        }
        pn pnVar = this.gb.Kj;
        if (pnVar != null) {
            pnVar.ax();
        }
    }

    public void Is() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        gbVar.rpe.gb(gbVar.gq);
        this.gb.Xia.pFY();
        this.gb.UF.gb();
        if (!this.gb.pFY.QU()) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
            if (gbVar2.Czi && TextUtils.isEmpty(bwT.gb(gbVar2.HzY, this.pFY))) {
                Rct();
            }
            this.gb.MW.gb();
            this.gb.nU.gb();
        }
        this.gb.lw.kf();
        this.gb.vA.gb();
        if (ixo.cHk(this.gb.pFY)) {
            this.gb.Xia.gq();
            Lb.gb((View) this.gb.MW.LQ(), 4);
        }
        if (CJb.gq(this.gb.pFY) || CJb.pFY(this.gb.pFY) || CJb.jK(this.gb.pFY)) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.gb;
        gbVar3.Xia.gb(Lb.pFY(gbVar3.HzY, gbVar3.jtD), Lb.pFY(this.gb.HzY, r2.VsY));
        this.gb.Wm.gb();
        if (ixo.ZMn(this.gb.pFY)) {
            this.gb.MW.gb(true);
            this.gb.MW.jK();
            gb(false, false, false, pFY.C0287pFY.ax);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = this.gb;
            if (gbVar4.TXb) {
                gbVar4.Xia.gb(0);
            }
        }
    }

    public View LQ() {
        com.bytedance.sdk.openadsdk.core.jK.Czi czi;
        if (this.pFY.gX() != 5) {
            czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(this.gb.Lb);
            czi.setId(YM.LJu);
        } else {
            czi = null;
        }
        Objects.toString(czi);
        return czi;
    }

    public RFEndCardBackUpLayout Ofk() {
        return new RFEndCardBackUpLayout(this.gb.HzY);
    }

    public void Rct() {
        LinearLayout linearLayout = (LinearLayout) this.gb.iwK.findViewById(YM.Db);
        this.pn = linearLayout;
        Lb.gb((View) linearLayout, 8);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        gbVar.Cp = new Db(gbVar.Lb, gbVar.pFY, "landingpage_endcard");
        this.gb.Cp.ax().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.pFY.pFY.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/pFY/pFY$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_pFY$1_onClick_c0575c23c6ff135e9ca9b3ed9c35d0f4(view);
            }

            public void safedk_pFY$1_onClick_c0575c23c6ff135e9ca9b3ed9c35d0f4(View p0) {
                View p02 = pFY.this.gb.Xia.LQ();
                p02.performClick();
            }
        });
        this.pn.addView(this.gb.Cp.jK(), new LinearLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
        gbVar2.MW.gb(gbVar2.Cp);
    }

    public void Wm() {
        this.gb.vA.ax();
        this.gb.vA.jK(true);
    }

    public void YM() {
        this.LQ.removeMessages(300);
    }

    public void ZMn() {
        if (this.gb.yF != null || ((!ixo.pFY(this.pFY) && !ixo.ax(this.pFY)) || (ixo.LQ(this.pFY) && this.gb.MW.iwK() && !this.gb.MW.HzY()))) {
            fw();
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        if (gbVar == null) {
            return;
        }
        pn pnVar = gbVar.Kj;
        if (pnVar != null) {
            pnVar.gb();
        }
        this.gb.gb();
    }

    public void eo() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        if (gbVar == null) {
            return;
        }
        Rct rct = gbVar.Xia;
        if (rct != null) {
            rct.YM();
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
        boolean z = gbVar2.td;
        gbVar2.oD.gb();
        DeviceUtils.Czi();
        this.gb.MW.CJb();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.gb;
        if (gbVar3.td) {
            gbVar3.Lb.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.pFY.pFY.2
                @Override // java.lang.Runnable
                public void run() {
                    if (pFY.this.gb.oD.gb() > 0) {
                        pFY.this.gb.oD.gb(false);
                    }
                }
            });
        }
    }

    public void fw() {
        int i;
        if (this.gb.LQ.get()) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
            if (!gbVar.Czi && gbVar.eo.getAndSet(false) && ((i = this.gb.Ofk) >= 0 || i == -1)) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
                messageObtain.arg1 = gbVar2.Ofk;
                gbVar2.jnv.sendMessage(messageObtain);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.gb;
        if (gbVar3.id <= 0 || !gbVar3.ED.getAndSet(false)) {
            return;
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 900;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = this.gb;
        messageObtain2.arg1 = gbVar4.id;
        gbVar4.jnv.sendMessage(messageObtain2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View id() {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.pFY.pFY.id():android.view.View");
    }

    public void kf() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        if (!gbVar.Czi && gbVar.gq()) {
            this.gb.vA.jK();
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
            if (gbVar2.KiD && (gbVar2.yF instanceof com.bytedance.sdk.openadsdk.activity.gb)) {
                return;
            }
            gbVar2.Xia.cHk(0);
        }
    }

    public void lw() {
        this.Rct = this.gb.ixo.ax();
    }

    public void pn() {
        com.bytedance.sdk.openadsdk.core.widget.pFY pfy = this.Db;
        if (pfy == null || !pfy.isShowing()) {
            return;
        }
        this.Db.dismiss();
    }

    public final void rpe() {
        if (this.gb.Lb.isFinishing()) {
            return;
        }
        this.gb.MW.kf();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        String str = gbVar.gq ? "reward_endcard" : "fullscreen_endcard";
        gbVar.MW.gb(this.kf, str, gbVar.Dy);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
        if (gbVar2.JCb) {
            gbVar2.lw.gb(this.kf, gbVar2.td);
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.gb;
        gbVar3.MW.gb(str, gbVar3.Dy);
        this.gb.MW.jK();
    }

    public pFY(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        super(gbVar);
    }

    public void bwT() {
        int iRuP;
        com.bytedance.sdk.openadsdk.component.reward.gb.Ofk ofk;
        com.bytedance.sdk.openadsdk.component.reward.gb.Db db;
        if (com.bytedance.sdk.openadsdk.core.ZMn.gq().CJb(String.valueOf(this.gb.cHk)) == 1) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
            if (gbVar.gq) {
                if (ixo.ax(gbVar.pFY)) {
                    iRuP = com.bytedance.sdk.openadsdk.core.ZMn.gq().gb(String.valueOf(this.gb.cHk), true);
                } else {
                    iRuP = this.gb.pFY.zU();
                }
            } else if (ixo.ax(gbVar.pFY)) {
                iRuP = com.bytedance.sdk.openadsdk.core.ZMn.gq().gb(String.valueOf(this.gb.cHk), false);
            } else {
                iRuP = this.gb.pFY.RuP();
            }
            Rct rct = this.gb.Xia;
            if (rct != null && rct.id()) {
                Rct rct2 = this.gb.Xia;
                if (rct2 != null) {
                    rct2.LQ().performClick();
                    return;
                }
                return;
            }
            if ((!this.gb.LQ.get() || ixo.ax(this.gb.pFY)) && iRuP != -1) {
                com.bytedance.sdk.openadsdk.component.reward.gb.YM ym = this.gb.bwT;
                if (((ym != null && ym.Db() >= ((long) iRuP) * 1000) || ((ofk = this.gb.lw) != null && ofk.gq(iRuP))) && (db = this.gb.vA) != null) {
                    db.gq();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void lK() {
        /*
            r4 = this;
            boolean r0 = r4.cHk()
            if (r0 != 0) goto L16
            boolean r0 = r4 instanceof com.bytedance.sdk.openadsdk.component.reward.pFY.Czi
            if (r0 != 0) goto Le
            boolean r0 = r4 instanceof com.bytedance.sdk.openadsdk.component.reward.pFY.Ofk
            if (r0 == 0) goto L16
        Le:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r4.gb
            com.bytedance.sdk.openadsdk.component.reward.gb.Is r0 = r0.ixo
            r0.pFY()
            return
        L16:
            com.bytedance.sdk.openadsdk.core.Db.gq.pFY r0 = r4.id
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r1 = r4.jK
            long r1 = r1.pn()
            r3 = 0
            boolean r0 = r0.gb(r1, r3)
            if (r0 != 0) goto L4f
            com.bytedance.sdk.component.utils.rpe r0 = r4.LQ
            r1 = 300(0x12c, float:4.2E-43)
            r0.removeMessages(r1)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r4.gb
            boolean r1 = r0.KiD
            if (r1 == 0) goto L3e
            com.bytedance.sdk.openadsdk.activity.Ofk r0 = r0.yF
            boolean r1 = r0 instanceof com.bytedance.sdk.openadsdk.activity.gb
            if (r1 == 0) goto L3e
            com.bytedance.sdk.openadsdk.activity.gb r0 = (com.bytedance.sdk.openadsdk.activity.gb) r0
            r0.lw()
            goto L4f
        L3e:
            int r0 = com.bytedance.sdk.openadsdk.gq.pFY.C0287pFY.gb
            r4.gb(r0)
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r0 = r4.jK
            boolean r1 = r0.vA()
            r1 = r1 ^ 1
            r2 = 4
            r0.gb(r1, r2)
        L4f:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r4.gb
            if (r0 == 0) goto L6e
            com.bytedance.sdk.openadsdk.core.model.bwT r1 = r0.pFY
            if (r1 == 0) goto L6e
            com.bytedance.sdk.openadsdk.utils.pn r0 = r0.Kj
            if (r0 == 0) goto L6e
            boolean r0 = r1.uSv()
            if (r0 == 0) goto L6e
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r4.gb
            com.bytedance.sdk.openadsdk.utils.pn r1 = r0.Kj
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r0 = r0.bwT
            long r2 = r0.lK()
            r1.gb(r2)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.pFY.pFY.lK():void");
    }

    public void gb(com.bytedance.sdk.openadsdk.component.reward.view.id idVar) {
        gb(idVar, this.gb);
    }

    public void gb(boolean z, boolean z2, boolean z3, int i) {
        this.gb.UF.gb(z, z2, z3, this, i);
    }

    public void gb(int i) {
        this.jK.BPf();
        gb(false, true, false, i);
        if (this.gb.gq) {
            this.id.gb(10000);
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.Rct.cHk chk) {
        this.kf = chk;
        ax();
        if (!this.gb.pFY.QU() && ixo()) {
            rpe();
        }
        if (ixo()) {
            this.gb.UF.pFY();
        }
        if (CJb.gq(this.gb.pFY) || CJb.jK(this.gb.pFY)) {
            this.LQ.sendEmptyMessageDelayed(500, 100L);
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        gbVar.Xia.gb(gbVar.HMo == 100.0f);
        lw();
        Czi();
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(android.os.Message r13) {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.pFY.pFY.gb(android.os.Message):void");
    }

    private void gb(long j, long j2) {
        long j3 = j2 - j;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        Activity activity = gbVar.Lb;
        if (activity instanceof TTRewardVideoActivity) {
            ((TTRewardVideoActivity) activity).pFY(j3, j2);
            return;
        }
        com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy = gbVar.Dy;
        if (pfy instanceof com.bytedance.sdk.openadsdk.activity.Czi) {
            ((com.bytedance.sdk.openadsdk.activity.Czi) pfy).gb(j3, j2);
        }
    }

    public static void gb(FrameLayout frameLayout, final com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        final com.bytedance.sdk.openadsdk.core.jK.gq gqVar;
        Context context = frameLayout.getContext();
        if (gbVar.wQM) {
            com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
            axVar.setId(YM.LQ);
            frameLayout.addView(axVar, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayoutGb = gb(context);
            String strGb = "";
            if (bwT.jK(gbVar.pFY)) {
                com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = gbVar.pFY.hZZ();
                if (pfyHZZ != null) {
                    strGb = pfyHZZ.LQ();
                }
            } else {
                List<fw> listLbW = gbVar.pFY.lbW();
                if (listLbW != null && !listLbW.isEmpty()) {
                    strGb = listLbW.get(0).gb();
                }
            }
            if (TextUtils.isEmpty(strGb)) {
                gqVar = null;
            } else {
                gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
                int i = YM.zAq;
                gqVar.setId(i);
                gqVar.setTag(i, strGb);
                gqVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
                frameLayoutGb.addView(gqVar);
            }
            axVar.addView(frameLayoutGb);
            axVar.addView(new Is(context), new FrameLayout.LayoutParams(-1, -1));
            View jKVar = new com.bytedance.sdk.openadsdk.component.reward.view.jK(context);
            jKVar.setId(YM.Rct);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(jKVar, layoutParams);
            jKVar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.pFY.pFY.3
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    int height = view.getHeight();
                    if (height > 0) {
                        View viewFindViewById = gbVar.iwK.findViewById(520093757);
                        if (viewFindViewById != null) {
                            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                                ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                            }
                        }
                        View viewFindViewById2 = gbVar.iwK.findViewById(YM.PQ);
                        if (viewFindViewById2 != null) {
                            ViewGroup.LayoutParams layoutParams3 = viewFindViewById2.getLayoutParams();
                            if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                                ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                            }
                        }
                        View viewFindViewById3 = gbVar.iwK.findViewById(YM.tEL);
                        if (viewFindViewById3 != null) {
                            ViewGroup.LayoutParams layoutParams4 = viewFindViewById3.getLayoutParams();
                            if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                                ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = height;
                            }
                        }
                        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = gqVar;
                        if (gqVar2 != null) {
                            ViewGroup.LayoutParams layoutParams5 = gqVar2.getLayoutParams();
                            if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                                ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = height;
                                gqVar.setLayoutParams(layoutParams5);
                            }
                        }
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
            jKVar2.setId(YM.Db);
            jKVar2.setOrientation(1);
            jKVar2.setVisibility(8);
            frameLayout.addView(jKVar2, new FrameLayout.LayoutParams(-1, -1));
        }
        if (gbVar.QLD) {
            View chk = new com.bytedance.sdk.component.id.cHk(context, true);
            chk.setId(YM.pn);
            chk.setLayerType(2, null);
            chk.setVisibility(4);
            frameLayout.addView(chk, new FrameLayout.LayoutParams(-1, -1));
            View frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(YM.kf);
            frameLayout2.setVisibility(4);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            if (ixo.pFY(gbVar.pFY)) {
                View axVar2 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
                axVar2.setId(YM.RU);
                axVar2.setVisibility(4);
                frameLayout.addView(axVar2, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        View chk2 = new com.bytedance.sdk.component.id.cHk(context, true);
        chk2.setId(YM.YM);
        chk2.setVisibility(8);
        frameLayout.addView(chk2, new FrameLayout.LayoutParams(-1, -1));
    }

    public static FrameLayout gb(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar.setId(YM.Is);
        axVar.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        axVar.setLayoutParams(layoutParams);
        return axVar;
    }
}
