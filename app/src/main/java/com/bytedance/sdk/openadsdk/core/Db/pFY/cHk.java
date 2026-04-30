package com.bytedance.sdk.openadsdk.core.Db.pFY;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.activity.Ll1;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.Db.pFY.ax;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.id.Wm;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.vA;
import com.bytedance.sdk.openadsdk.gq.Czi;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.kf;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk extends com.bytedance.sdk.openadsdk.core.jK.ax implements ax.gb, rpe.gb, ax.gb {
    private static final Integer ED = 0;
    private static final Integer bwT = 1;
    private boolean BPf;
    private boolean CJb;
    protected RelativeLayout Czi;
    protected int Db;
    private final AtomicBoolean Dy;
    private final Runnable HzY;
    protected boolean Is;
    protected ImageView LQ;
    private ViewTreeObserver.OnGlobalLayoutListener Lb;
    private boolean MW;
    private long OR;
    protected ImageView Ofk;
    private final ViewTreeObserver.OnScrollChangedListener QLD;
    protected String Rct;
    private final String UF;
    private String Wm;
    private View Xia;
    public pFY YM;
    private final Context ZMn;
    protected FrameLayout ax;
    public Czi cHk;
    private String eo;
    private ViewGroup fw;
    protected final bwT gb;
    protected boolean gq;
    protected ImageView id;
    private ax.InterfaceC0185ax iwK;
    private boolean ixo;
    public boolean jK;
    private final AtomicBoolean jnv;
    protected boolean kf;
    private boolean lK;
    private boolean lw;
    private long nU;
    private final Handler oD;
    protected ax pFY;
    boolean pn;
    private final boolean pst;
    private boolean rpe;
    private boolean vA;

    public interface gb {
        void gb(View view, int i);
    }

    public interface pFY {
        void gb(boolean z, long j, long j2, long j3, boolean z2);
    }

    public cHk(@NonNull Context context, @NonNull bwT bwt, boolean z, Czi czi) {
        this(context, bwt, z, "embeded_ad", false, false, czi);
    }

    private void ED() {
        this.YM = null;
        if (Ll1.IL1Iii(this.pFY) && !MW()) {
            this.pFY.Xia();
        }
        Is();
        gb(false);
        bwT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
    public void gb() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
    public void pFY(long j, int i) {
    }

    public cHk(@NonNull Context context, @NonNull bwT bwt, String str, boolean z, boolean z2, Czi czi) {
        this(context, bwt, false, str, z, z2, czi);
    }

    private void BPf() {
        this.pFY = new ax(this.ZMn, this.ax, this.gb, this.Rct, !MW(), this.lK, this.rpe, this.cHk);
        CJb();
        if (this.Lb == null) {
            this.Lb = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    cHk chk;
                    ax axVar;
                    if (cHk.this.fw == null || cHk.this.fw.getViewTreeObserver() == null || (axVar = (chk = cHk.this).pFY) == null) {
                        return;
                    }
                    axVar.gb(chk.fw.getWidth(), cHk.this.fw.getHeight());
                    cHk.this.fw.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    cHk.this.Lb = null;
                }
            };
            this.fw.getViewTreeObserver().addOnGlobalLayoutListener(this.Lb);
        }
    }

    private void CJb() {
        ax axVar = this.pFY;
        if (axVar == null) {
            return;
        }
        axVar.gq(this.BPf);
        this.pFY.gb((ax.gb) this);
        this.pFY.gb((ax.gb) this);
    }

    private boolean MW() {
        return this.CJb;
    }

    private void OR() {
        if (this.pFY == null || MW()) {
            return;
        }
        if ((!lw() || com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_is_update_flag", false)) && lw()) {
            long jId = this.pFY.id();
            long jCzi = this.pFY.Czi() + jId;
            boolean zGb = com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_native_video_complete", false);
            long jGb = com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_current_play_position", 0L);
            long jGb2 = com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_total_play_duration", jCzi);
            long jGb3 = com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_duration", jId);
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
            this.pFY.pFY(zGb);
            this.pFY.pFY(jGb);
            this.pFY.ax(jGb2);
            this.pFY.gq(jGb3);
        }
    }

    private void bwT() {
        if (!this.Dy.get()) {
            this.Dy.set(true);
            ax axVar = this.pFY;
            if (axVar != null) {
                axVar.gb(true, 3);
            }
        }
        this.jnv.set(false);
    }

    private void eo() {
        ax axVar = this.pFY;
        if (axVar == null) {
            BPf();
        } else if (Ll1.IL1Iii(axVar) && !MW()) {
            this.pFY.YM();
        }
        if (this.pFY == null || !this.Dy.get()) {
            return;
        }
        this.Dy.set(false);
        pFY();
        if (!Ofk()) {
            if (this.pFY.Db()) {
                this.pFY.Db();
                pFY(true);
                return;
            } else {
                Czi();
                Lb.gb((View) this.Czi, 0);
                return;
            }
        }
        Lb.gb((View) this.Czi, 8);
        ImageView imageView = this.id;
        if (imageView != null) {
            Lb.gb((View) imageView, 8);
        }
        bwT bwt = this.gb;
        if (bwt == null || bwt.hZZ() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(this.gb.Wa()).ax(), this.gb);
        pfyGb.pFY(this.gb.yP());
        pfyGb.pFY(this.fw.getWidth());
        pfyGb.ax(this.fw.getHeight());
        pfyGb.ax(this.gb.Ii());
        pfyGb.gb(0L);
        pfyGb.gb(id());
        gb(pfyGb);
        this.pFY.gb(pfyGb);
        this.pFY.pFY(false);
    }

    private void gq() {
        gb(0L, 0);
        this.iwK = null;
    }

    private void ixo() {
        this.oD.removeMessages(1);
        pn.ax().removeCallbacks(this.HzY);
    }

    private void jK() {
        addView(gb(this.ZMn));
        BPf();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                cHk.this.fw();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                cHk.this.fw();
            }
        });
    }

    private boolean lw() {
        bwT bwt = this.gb;
        if (bwt == null) {
            return false;
        }
        return bwt.zy();
    }

    private void nU() {
        Lb.jK(this.id);
        Lb.jK(this.Czi);
    }

    private boolean oD() {
        return 5 == ZMn.gq().pFY(this.gb.ItR());
    }

    private boolean pst() {
        return 2 == ZMn.gq().pFY(this.gb.ItR());
    }

    public void Czi() {
        View view;
        if (this.ZMn == null || (view = this.Xia) == null || view.getParent() == null || this.gb == null || this.Czi != null) {
            return;
        }
        ViewParent parent = this.Xia.getParent();
        RelativeLayout relativeLayoutPFY = pFY(this.ZMn);
        if (parent != null && (parent instanceof ViewGroup)) {
            gb(relativeLayoutPFY, (ViewGroup) parent, this.Xia);
        }
        this.Czi = relativeLayoutPFY;
        if (this.Is) {
            Lb.gb((View) this.LQ, 0);
        }
        if (this.gb.hZZ() != null && this.gb.hZZ().LQ() != null) {
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.gb.hZZ().LQ(), this.gb.hZZ().ax(), this.gb.hZZ().pFY(), this.Ofk, this.gb);
        }
        ImageView imageView = this.LQ;
        if (imageView != null) {
            imageView.setClickable(true);
            this.LQ.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/Db/pFY/cHk$2;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view2);
                    safedk_cHk$2_onClick_792ce74fdea32d83e5d7fb7eea47e8a4(view2);
                }

                public void safedk_cHk$2_onClick_792ce74fdea32d83e5d7fb7eea47e8a4(View p0) {
                    cHk.this.ax();
                }
            });
        }
    }

    public void Is() {
        jK jKVarEo;
        ax axVar = this.pFY;
        if (axVar == null || (jKVarEo = axVar.Rct()) == null) {
            return;
        }
        jKVarEo.gb();
        View viewAx = jKVarEo.ax();
        if (viewAx != null) {
            viewAx.setVisibility(8);
            if (viewAx.getParent() != null) {
                ((ViewGroup) viewAx.getParent()).removeView(viewAx);
            }
        }
    }

    public void LQ() {
        ax axVar = this.pFY;
        if (axVar != null) {
            jK jKVarEo = axVar.Rct();
            if (jKVarEo != null) {
                jKVarEo.gb();
            }
            nU();
        }
    }

    public boolean Ofk() {
        return this.BPf;
    }

    public boolean Rct() {
        return vA.gb(this, 50, Wm.pFY(this.Rct) ? 1 : 5, false);
    }

    public void YM() {
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        bwT bwt = this.gb;
        if (bwt == null || (gqVarBuU = bwt.BuU()) == null || (gqVarGb = gqVarBuU.gb()) == null) {
            return;
        }
        gqVarGb.jK(this.OR);
    }

    public void ax() {
        if (Db()) {
            return;
        }
        kf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.ax.gb
    public void cHk() {
        ax.InterfaceC0185ax interfaceC0185ax = this.iwK;
        if (interfaceC0185ax != null) {
            interfaceC0185ax.g_();
        }
    }

    public double getCurrentPlayTime() {
        if (this.pFY != null) {
            return (r0.cHk() * 1.0d) / 1000.0d;
        }
        return 0.0d;
    }

    public ax getNativeVideoController() {
        return this.pFY;
    }

    public boolean id() {
        return this.gq;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        pFY pfy;
        ax axVar;
        if (!this.CJb && (pfy = this.YM) != null && (axVar = this.pFY) != null) {
            pfy.gb(axVar.Db(), this.pFY.id(), this.pFY.nU(), this.pFY.cHk(), this.BPf);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        ax axVar;
        ax axVar2;
        ax axVar3;
        ax axVar4;
        if ("open_ad".equals(this.Rct)) {
            ixo();
            return;
        }
        this.lw = z;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(this.gb, z);
        OR();
        if (this.kf) {
            if (lK() && (axVar4 = this.pFY) != null && axVar4.Db()) {
                rpe();
                Lb.gb((View) this.Czi, 8);
                pFY(true);
                gq();
                return;
            }
            pFY();
            if (!MW() && Ofk() && (axVar2 = this.pFY) != null && !axVar2.bwT()) {
                if (this.oD != null) {
                    if (z && (axVar3 = this.pFY) != null && !axVar3.Db()) {
                        this.oD.obtainMessage(1).sendToTarget();
                        return;
                    } else {
                        ixo();
                        gb(false, ED.intValue());
                        return;
                    }
                }
                return;
            }
            if (Ofk()) {
                return;
            }
            if (!z && (axVar = this.pFY) != null && axVar.Is() != null && this.pFY.Is().cHk()) {
                ixo();
                gb(false, ED.intValue());
            } else if (z) {
                this.oD.obtainMessage(1).sendToTarget();
            }
        }
    }

    public void setAdCreativeClickListener(gb gbVar) {
        ax axVar = this.pFY;
        if (axVar != null) {
            axVar.gb(gbVar);
        }
    }

    public void setControllerStatusCallBack(pFY pfy) {
        this.YM = pfy;
    }

    public void setIsAutoPlay(boolean z) {
        if (this.vA) {
            return;
        }
        int iPFY = ZMn.gq().pFY(this.gb.ItR());
        if (z && iPFY != 4 && (!fw.jK(this.ZMn) ? !(!fw.cHk(this.ZMn) ? fw.gq(this.ZMn) : pst() || oD()) : !pst())) {
            z = false;
        }
        this.BPf = z;
        ax axVar = this.pFY;
        if (axVar != null) {
            axVar.gq(z);
        }
        if (this.BPf) {
            Lb.gb((View) this.Czi, 8);
        } else {
            Czi();
            RelativeLayout relativeLayout = this.Czi;
            if (relativeLayout != null) {
                Lb.gb((View) relativeLayout, 0);
                bwT bwt = this.gb;
                if (bwt != null && bwt.hZZ() != null) {
                    com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.gb.hZZ().LQ(), this.gb.hZZ().ax(), this.gb.hZZ().pFY(), this.Ofk, this.gb);
                }
            }
        }
        this.vA = true;
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.Is = z;
    }

    public void setNeedSelfManagerVideo(boolean z) {
        this.kf = z;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        ax axVar = this.pFY;
        if (axVar != null) {
            axVar.gb(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(ax.InterfaceC0185ax interfaceC0185ax) {
        this.iwK = interfaceC0185ax;
    }

    public void setVideoAdLoadListener(ax.gq gqVar) {
        ax axVar = this.pFY;
        if (axVar != null) {
            axVar.gb(gqVar);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.eo = str;
    }

    public void setVideoPlayCallback(com.bytedance.sdk.openadsdk.core.Db.pFY.pFY pfy) {
        ax axVar = this.pFY;
        if (axVar != null) {
            axVar.gb(pfy);
        }
    }

    public cHk(@NonNull Context context, @NonNull bwT bwt, Czi czi) {
        this(context, bwt, false, czi);
    }

    private void Wm() {
        this.MW = Rct();
        UF.gb(this.HzY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fw() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.oD;
        if (handler != null && jElapsedRealtime - this.nU > 500) {
            this.nU = jElapsedRealtime;
            handler.sendEmptyMessageDelayed(1, 500L);
        }
    }

    private boolean lK() {
        if (MW() || !lw()) {
            return false;
        }
        boolean zGb = com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
        if (!com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_is_from_detail_page", false) && !zGb) {
            return false;
        }
        return true;
    }

    private void rpe() {
        if (!MW() && lw()) {
            Boolean bool = Boolean.FALSE;
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_is_from_detail_page", bool);
        }
    }

    public boolean Db() {
        boolean z = false;
        if (fw.ax(ZMn.gb()) == 0) {
            return false;
        }
        if (this.pFY.Is() != null && this.pFY.Is().cHk()) {
            gb(false, ED.intValue());
            Handler handler = this.oD;
            z = true;
            if (handler != null) {
                handler.removeMessages(1);
            }
        }
        return z;
    }

    public void kf() {
        if (fw.ax(ZMn.gb()) != 0 && Rct()) {
            if (this.pFY.Is() != null) {
                if (this.pFY.Is().Czi()) {
                    gb(true, bwT.intValue());
                    pFY();
                    Handler handler = this.oD;
                    if (handler != null) {
                        handler.sendEmptyMessageDelayed(1, 500L);
                        return;
                    }
                    return;
                }
                if (this.pFY.Is().pFY() && !this.kf) {
                    LQ();
                    if (Ll1.IL1Iii(this.pFY)) {
                        this.pFY.Lb();
                        return;
                    }
                    return;
                }
            }
            if (!Ofk() && !this.jnv.get()) {
                this.jnv.set(true);
                nU();
                bwT bwt = this.gb;
                if (bwt != null && bwt.hZZ() != null) {
                    nU();
                    this.gb.hZZ();
                    com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(this.gb.Wa()).ax(), this.gb);
                    pfyGb.pFY(this.gb.yP());
                    pfyGb.pFY(this.fw.getWidth());
                    pfyGb.ax(this.fw.getHeight());
                    pfyGb.ax(this.gb.Ii());
                    pfyGb.gb(this.OR);
                    pfyGb.gb(id());
                    pfyGb.gb(CacheDirFactory.getICacheDir(this.gb.Wa()).ax());
                    gb(pfyGb);
                    this.pFY.gb(pfyGb);
                }
                Handler handler2 = this.oD;
                if (handler2 != null) {
                    handler2.sendEmptyMessageDelayed(1, 500L);
                }
                gb(false);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        eo();
        if (this.kf) {
            getViewTreeObserver().addOnScrollChangedListener(this.QLD);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ED();
        if (this.kf) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnScrollChangedListener(this.QLD);
            }
            ViewGroup viewGroup = this.fw;
            if (viewGroup != null && this.Lb != null) {
                ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
                if (viewTreeObserver2.isAlive()) {
                    viewTreeObserver2.removeOnGlobalLayoutListener(this.Lb);
                    this.Lb = null;
                }
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        eo();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        ED();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        ax axVar;
        bwT bwt;
        ax axVar2;
        ax axVar3;
        super.onWindowVisibilityChanged(i);
        OR();
        if (lK() && (axVar3 = this.pFY) != null && axVar3.Db()) {
            rpe();
            Lb.gb((View) this.Czi, 8);
            pFY(true);
            gq();
            return;
        }
        pFY();
        if (!MW() && Ofk() && (axVar = this.pFY) != null && !axVar.bwT() && (bwt = this.gb) != null) {
            if (this.ixo && bwt.hZZ() != null) {
                this.gb.hZZ();
                com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(this.gb.Wa()).ax(), this.gb);
                pfyGb.pFY(this.gb.yP());
                pfyGb.pFY(this.fw.getWidth());
                pfyGb.ax(this.fw.getHeight());
                pfyGb.ax(this.gb.Ii());
                pfyGb.gb(this.OR);
                pfyGb.gb(id());
                gb(pfyGb);
                this.pFY.gb(pfyGb);
                this.ixo = false;
                Lb.gb((View) this.Czi, 8);
            }
            if (i == 0 && this.kf && this.oD != null && (axVar2 = this.pFY) != null && !axVar2.Db()) {
                this.oD.obtainMessage(1).sendToTarget();
            }
        }
    }

    public void pFY() {
        bwT bwt = this.gb;
        if (bwt == null) {
            return;
        }
        int iItR = bwt.ItR();
        int iPFY = ZMn.gq().pFY(iItR);
        int iAx = fw.ax(ZMn.gb());
        if (iPFY == 1) {
            this.BPf = iwK.gq(iAx);
        } else if (iPFY == 2) {
            this.BPf = iwK.jK(iAx) || iwK.gq(iAx) || iwK.cHk(iAx);
        } else if (iPFY == 3) {
            this.BPf = false;
        } else if (iPFY == 4) {
            this.pn = true;
        } else if (iPFY == 5) {
            this.BPf = iwK.gq(iAx) || iwK.cHk(iAx);
        }
        if (!this.CJb) {
            if (!this.jK || !Wm.pFY(this.Rct)) {
                this.gq = ZMn.gq().pFY(String.valueOf(iItR));
            }
        } else {
            this.gq = false;
        }
        if ("open_ad".equals(this.Rct)) {
            this.BPf = true;
            this.gq = true;
        }
        if (Wm.pFY(this.Rct)) {
            this.gq = true;
        }
        ax axVar = this.pFY;
        if (axVar != null) {
            axVar.gq(this.BPf);
        }
        this.jK = true;
    }

    public void pn() {
        if (getNativeVideoController() != null && Ll1.IL1Iii(getNativeVideoController())) {
            ax nativeVideoController = getNativeVideoController();
            nativeVideoController.gb(nativeVideoController.Rct(), this);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 4 && i != 8) {
            return;
        }
        bwT();
    }

    public cHk(@NonNull Context context, @NonNull bwT bwt, boolean z, String str, boolean z2, boolean z3, Czi czi) {
        super(context);
        this.BPf = true;
        this.gq = true;
        this.CJb = false;
        this.jK = false;
        this.lw = true;
        this.lK = false;
        this.rpe = true;
        this.Is = true;
        this.Rct = "embeded_ad";
        this.Db = 50;
        this.ixo = true;
        this.pst = false;
        this.oD = new rpe(pn.pFY().getLooper(), this);
        this.vA = false;
        this.UF = Build.MODEL;
        this.pn = false;
        this.kf = true;
        this.Dy = new AtomicBoolean(false);
        this.HzY = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.4
            @Override // java.lang.Runnable
            public void run() {
                cHk chk = cHk.this;
                chk.gb(chk.MW, cHk.ED.intValue());
            }
        };
        this.jnv = new AtomicBoolean(false);
        this.QLD = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.6
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                cHk.this.fw();
            }
        };
        try {
            if (bwt.rc()) {
                this.Wm = CacheDirFactory.getICacheDir(0).pFY();
            }
        } catch (Throwable unused) {
        }
        if (czi != null) {
            this.cHk = czi;
        }
        this.Rct = str;
        this.ZMn = context;
        this.gb = bwt;
        this.CJb = z;
        setContentDescription("NativeVideoTsView");
        this.lK = z2;
        this.rpe = z3;
        pFY();
        jK();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
    public void gb(long j, int i) {
        ax.InterfaceC0185ax interfaceC0185ax = this.iwK;
        if (interfaceC0185ax != null) {
            interfaceC0185ax.j_();
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
    public void gb(long j, long j2) {
        ax.InterfaceC0185ax interfaceC0185ax = this.iwK;
        if (interfaceC0185ax != null) {
            interfaceC0185ax.gb(j, j2);
        }
    }

    private View gb(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.fw = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.ax = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.Xia = view;
        return frameLayout;
    }

    private RelativeLayout pFY(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        czi.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        czi.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        gqVar.setLayoutParams(layoutParams);
        gqVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.Ofk = gqVar;
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        gqVar2.setLayoutParams(layoutParams2);
        gqVar2.setVisibility(8);
        gqVar2.setBackground(com.bytedance.sdk.component.utils.bwT.ax(context, "tt_new_play_video"));
        this.LQ = gqVar2;
        czi.addView(gqVar);
        czi.addView(gqVar2);
        return czi;
    }

    private void gb(View view, ViewGroup viewGroup, View view2) {
        int iIndexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    public boolean gb(long j, boolean z, boolean z2) {
        boolean zGb = false;
        this.fw.setVisibility(0);
        this.OR = j;
        if (!MW()) {
            return true;
        }
        this.pFY.gb(false);
        bwT bwt = this.gb;
        if (bwt != null && bwt.hZZ() != null) {
            com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(this.gb.Wa()).ax(), this.gb);
            pfyGb.pFY(this.gb.yP());
            pfyGb.pFY(this.fw.getWidth());
            pfyGb.ax(this.fw.getHeight());
            pfyGb.ax(this.gb.Ii());
            pfyGb.gb(j);
            pfyGb.gb(id());
            gb(pfyGb);
            if (z2) {
                this.pFY.pFY(pfyGb);
                return true;
            }
            zGb = this.pFY.gb(pfyGb);
        }
        if (((j > 0 && !z && !z2) || (j > 0 && z)) && this.pFY != null) {
            kf.gb gbVar = new kf.gb();
            gbVar.pFY(this.pFY.cHk());
            gbVar.gq(this.pFY.id());
            gbVar.ax(this.pFY.Czi());
            gbVar.ax(this.pFY.UF());
            com.bytedance.sdk.openadsdk.gq.jK.gb.gb.pFY(this.pFY.Rct(), gbVar);
        }
        return zGb;
    }

    public void pFY(boolean z) {
        ax axVar = this.pFY;
        if (axVar != null) {
            axVar.pFY(z);
            jK jKVarEo = this.pFY.Rct();
            if (jKVarEo != null) {
                jKVarEo.pFY();
                View viewAx = jKVarEo.ax();
                if (viewAx != null) {
                    if (viewAx.getParent() != null) {
                        ((ViewGroup) viewAx.getParent()).removeView(viewAx);
                    }
                    viewAx.setVisibility(0);
                    addView(viewAx);
                    jKVarEo.gb(this.gb, new WeakReference<>(this.ZMn), false);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        if (message.what == 1) {
            Wm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(boolean z, int i) {
        if (this.gb == null || this.pFY == null) {
            return;
        }
        boolean zLK = lK();
        rpe();
        if (zLK && this.pFY.Db()) {
            this.pFY.Db();
            pFY(true);
            gq();
            return;
        }
        if (z && this.lw && !this.pFY.Db() && !this.pFY.bwT()) {
            if (this.pFY.Is() != null && this.pFY.Is().Czi()) {
                if (this.BPf || i == 1) {
                    ax axVar = this.pFY;
                    if (axVar != null) {
                        gb(axVar.Wm(), "changeVideoStatus");
                    }
                    if ("ALP-AL00".equals(this.UF)) {
                        this.pFY.ax();
                    } else {
                        if (!id.pFY().YM()) {
                            zLK = true;
                        }
                        this.pFY.Czi(zLK);
                    }
                    gb(false);
                    ax.InterfaceC0185ax interfaceC0185ax = this.iwK;
                    if (interfaceC0185ax != null) {
                        interfaceC0185ax.i_();
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.BPf && this.pFY.Is() == null) {
                if (!this.Dy.get()) {
                    this.Dy.set(true);
                }
                this.jnv.set(false);
                eo();
                return;
            }
            return;
        }
        if (this.pFY.Is() == null || !this.pFY.Is().cHk()) {
            return;
        }
        this.pFY.pFY();
        gb(true);
        ax.InterfaceC0185ax interfaceC0185ax2 = this.iwK;
        if (interfaceC0185ax2 != null) {
            interfaceC0185ax2.h_();
        }
    }

    public void gb(boolean z, String str) {
        if (Wm.pFY(this.Rct)) {
            z = true;
        }
        this.gq = z;
        ax axVar = this.pFY;
        if (axVar != null) {
            axVar.gb(z, str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.ax.gb
    public void gb(int i) {
        pFY();
    }

    public void gb(boolean z) {
        if (this.id == null) {
            this.id = new ImageView(getContext());
            if (id.pFY().ZMn() != null) {
                this.id.setImageBitmap(id.pFY().ZMn());
            } else {
                this.id.setImageResource(com.bytedance.sdk.component.utils.bwT.gq(ZMn.gb(), "tt_new_play_video"));
            }
            this.id.setScaleType(ImageView.ScaleType.FIT_XY);
            int iPFY = Lb.pFY(getContext(), this.Db);
            int iPFY2 = Lb.pFY(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iPFY, iPFY);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = iPFY2;
            layoutParams.bottomMargin = iPFY2;
            this.fw.addView(this.id, layoutParams);
            this.id.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/Db/pFY/cHk$5;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_cHk$5_onClick_db133c226479bd2d97230f8e92d988b0(view);
                }

                public void safedk_cHk$5_onClick_db133c226479bd2d97230f8e92d988b0(View p0) {
                    cHk.this.kf();
                }
            });
        }
        if (z) {
            this.id.setVisibility(0);
        } else {
            this.id.setVisibility(8);
        }
    }

    public com.bytedance.sdk.openadsdk.core.Rct.cHk gb(List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (Ll1.IL1Iii(this.pFY)) {
            return this.pFY.gb(this, list);
        }
        return null;
    }

    private void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        try {
            if (this.gb.rc()) {
                axVar.gb(this.Wm);
            }
        } catch (Throwable unused) {
        }
    }
}
