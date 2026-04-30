package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.activity.pFY;
import com.bytedance.sdk.openadsdk.component.reward.gb.Rct;
import com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2;
import com.bytedance.sdk.openadsdk.core.CJb;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.eo;
import com.bytedance.sdk.openadsdk.core.model.Wm;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.model.lK;
import com.bytedance.sdk.openadsdk.core.model.lw;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gq extends com.bytedance.sdk.openadsdk.activity.ax implements Handler.Callback {
    private boolean BPf;
    private boolean Bn;
    private int CJb;
    private boolean ChH;
    private final LinearLayoutManager Czi;
    private final HashSet<String> Db;
    private boolean Dy;
    private boolean ED;
    private boolean HMo;
    private JSONObject HzY;
    private final boolean Is;
    private final FrameLayout LQ;
    private FrameLayout Lb;
    private com.bytedance.sdk.openadsdk.activity.jK MW;
    private Ofk OR;
    private final TopLayoutDislike2 Ofk;
    private long QLD;
    private final AtomicBoolean Rct;
    private int UF;
    private boolean VsY;
    private boolean Wm;
    private JSONObject Xia;
    private final HashSet<Integer> YM;
    private final PAGLogoView ZMn;
    private int bwT;
    private final gb cHk;
    private Message cP;
    private int eo;
    private final ArrayList<Message> fw;
    private final Handler id;
    private boolean iwK;
    private int ixo;
    private final RecyclerView jK;
    private JSONObject jnv;
    private View jtD;
    private final boolean kf;
    private boolean lK;
    private int lw;
    private boolean nU;
    private int oD;
    private final boolean pn;
    private pFY.jK pst;
    private boolean rpe;
    private boolean sNp;
    private long tR;
    private boolean td;
    private Wm.gb vA;
    private long we;
    private cHk xQf;

    public static class ax extends jK {
        private final TextView gb;

        @Override // com.bytedance.sdk.openadsdk.activity.gq.jK
        public void gb(gq gqVar, C0239gq c0239gq, int i) {
            this.gb.setText(c0239gq.ax);
        }

        public ax(@NonNull View view) {
            super(view);
            com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(view.getContext());
            this.gb = ofk;
            ofk.setTextColor(Color.parseColor("#99FFFFFF"));
            ofk.setTextSize(14.0f);
            ofk.setGravity(17);
            ofk.setPadding(0, 24, 0, 24);
            ((FrameLayout) view).addView(ofk, new FrameLayout.LayoutParams(-1, -2));
        }
    }

    public static abstract class cHk implements Runnable {
        private long ax;
        private final Handler gb = new Handler(Looper.getMainLooper());
        private long gq;
        private final long pFY;

        public abstract void gb();

        public void ax() {
            long j = this.pFY - this.gq;
            if (j < 0) {
                return;
            }
            this.gb.removeCallbacks(this);
            this.gb.postDelayed(this, j);
            this.ax = SystemClock.elapsedRealtime();
        }

        public void gq() {
            this.gb.removeCallbacks(this);
        }

        public void jK() {
            this.gb.postDelayed(this, this.pFY);
            this.ax = SystemClock.elapsedRealtime();
        }

        public void pFY() {
            this.gb.removeCallbacks(this);
            this.gq += SystemClock.elapsedRealtime() - this.ax;
        }

        public cHk(long j) {
            this.pFY = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            gb();
        }
    }

    public static class gb extends RecyclerView.Adapter<jK> {
        private final gq ax;
        private boolean gq;
        private boolean jK;
        private final ArrayList<C0239gq> gb = new ArrayList<>();
        private final ArrayList<Ofk> pFY = new ArrayList<>();

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(@NonNull jK jKVar) {
            super.onViewRecycled(jKVar);
            if (jKVar instanceof pFY) {
                pFY pfy = (pFY) jKVar;
                Ofk ofk = pfy.ax;
                if (ofk != null) {
                    this.pFY.remove(ofk);
                    pfy.pFY();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public jK onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            if (i == -1) {
                com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(viewGroup.getContext());
                axVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                return new ax(axVar);
            }
            com.bytedance.sdk.openadsdk.component.reward.view.pFY pfy = new com.bytedance.sdk.openadsdk.component.reward.view.pFY(viewGroup.getContext(), this.ax.kf, this.ax.pn, Lb.pFY(viewGroup.getContext(), 10.0f));
            pfy.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return new pFY(this, pfy);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
        public void onViewDetachedFromWindow(@NonNull jK jKVar) {
            Ofk ofk;
            super.onViewDetachedFromWindow(jKVar);
            if (!(jKVar instanceof pFY) || (ofk = ((pFY) jKVar).ax) == null) {
                return;
            }
            ofk.lK().bwT.jnv();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.jK) {
                return Integer.MAX_VALUE;
            }
            return this.gb.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return this.gb.get(i % this.gb.size()).gb == 0 ? 1 : -1;
        }

        public int gq() {
            return this.gq ? this.gb.size() - 1 : this.gb.size();
        }

        public List<bwT> jK() {
            ArrayList arrayList = new ArrayList();
            for (C0239gq c0239gq : this.gb) {
                if (c0239gq.gb == 0) {
                    arrayList.add(c0239gq.pFY);
                }
            }
            return arrayList;
        }

        public gb(gq gqVar, List<bwT> list) {
            this.ax = gqVar;
            for (int i = 0; i < list.size(); i++) {
                bwT bwt = list.get(i);
                this.gb.add(new C0239gq(bwt));
                if (i != 0) {
                    bwt.wQh();
                }
            }
        }

        public ArrayList<Ofk> pFY() {
            return this.pFY;
        }

        public boolean ax() {
            return this.jK;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull jK jKVar, int i) {
            if (i >= this.gb.size()) {
                i %= this.gb.size();
            }
            jKVar.gb(this.ax, this.gb.get(i), i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public void onViewAttachedToWindow(@NonNull jK jKVar) {
            super.onViewAttachedToWindow(jKVar);
        }

        public int gb() {
            int itemCount = getItemCount();
            return this.gq ? itemCount - 1 : itemCount;
        }

        public void gb(String str) {
            int size = this.gb.size();
            C0239gq c0239gq = size > 0 ? this.gb.get(size - 1) : null;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (c0239gq == null || c0239gq.gb != 1) {
                if (zIsEmpty) {
                    return;
                }
                this.gb.add(new C0239gq(str));
                notifyItemInserted(size);
                this.gq = true;
                return;
            }
            if (!zIsEmpty) {
                c0239gq.ax = str;
                notifyItemChanged(size - 1);
            } else {
                this.gb.remove(c0239gq);
                notifyItemRemoved(size - 1);
                this.gq = false;
            }
        }

        public void gb(Ofk ofk) {
            this.pFY.add(ofk);
        }

        public void gb(List<bwT> list) {
            int size = this.gb.size();
            if (this.gq) {
                size--;
            }
            for (int i = 0; i < list.size(); i++) {
                bwT bwt = list.get(i);
                this.gb.add(size + i, new C0239gq(bwt));
                bwt.wQh();
            }
            notifyItemRangeInserted(size, list.size());
        }

        public void gb(int i, int i2) {
            if (this.jK) {
                return;
            }
            this.jK = true;
            if (i < 0) {
                i = 0;
            }
            int size = this.gb.size();
            notifyItemRangeInserted(size, (Integer.MAX_VALUE - i2) - (size - i));
            notifyItemRangeInserted(0, i2 - i);
        }
    }

    public static class pFY extends jK {
        private Ofk ax;
        private final gb gb;
        private final com.bytedance.sdk.openadsdk.component.reward.view.pFY pFY;

        public Ofk gb() {
            return this.ax;
        }

        public void pFY() {
            Ofk ofk = this.ax;
            if (ofk == null) {
                return;
            }
            ofk.CJb();
            this.ax = null;
            this.pFY.gb();
        }

        public pFY(gb gbVar, @NonNull View view) {
            super(view);
            this.gb = gbVar;
            this.pFY = (com.bytedance.sdk.openadsdk.component.reward.view.pFY) view;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.gq.jK
        public void gb(gq gqVar, C0239gq c0239gq, int i) {
            int bindingAdapterPosition = getBindingAdapterPosition();
            Activity activity = gqVar.gb;
            if (!com.bytedance.sdk.component.utils.pFY.gb(activity) && this.ax == null) {
                bwT bwt = c0239gq.pFY;
                com.bytedance.sdk.openadsdk.activity.pFY pfy = gqVar.gq;
                this.ax = bwt.BQT() ? new Czi(pfy, bwt, bindingAdapterPosition, i, false) : new com.bytedance.sdk.openadsdk.activity.cHk(pfy, bwt, bindingAdapterPosition, i, false);
                pFY.jK jKVar = new pFY.jK(1, null);
                jKVar.gq = gqVar.rpe;
                this.ax.pFY(activity, jKVar);
                this.gb.gb(this.ax);
                com.bytedance.sdk.openadsdk.component.reward.view.id idVarGb = this.ax.gb();
                if (idVarGb == null) {
                    return;
                }
                ViewParent parent = idVarGb.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(idVarGb);
                }
                if (!gqVar.pn) {
                    float fTQ = bwt.tQ();
                    if (fTQ > 0.0f) {
                        this.pFY.setWidthAndHeightRatio(fTQ);
                    } else {
                        this.pFY.setWidthOrHeightInParentRatio(0.8f);
                    }
                }
                this.pFY.gb(idVarGb, new FrameLayout.LayoutParams(-1, -1));
                this.pFY.setScene(this.ax);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public com.bytedance.sdk.openadsdk.component.reward.top.ax Db() {
        return null;
    }

    public static abstract class jK extends RecyclerView.ViewHolder {
        public abstract void gb(gq gqVar, C0239gq c0239gq, int i);

        public jK(@NonNull View view) {
            super(view);
        }
    }

    private int CJb() {
        if (!this.ED || this.cHk.ax() || this.Rct.get() || this.iwK) {
            return 0;
        }
        int iGb = gb(this.ixo, this.cHk.gq(), LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
        this.cHk.gb(this.ixo, iGb);
        if (this.ixo < 0) {
            this.jK.scrollToPosition(iGb);
            return iGb;
        }
        this.ixo = iGb;
        return iGb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ED() {
        if (this.iwK) {
            return;
        }
        if (this.ED) {
            CJb();
        } else {
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.gq.2
                @Override // java.lang.Runnable
                public void run() {
                    if (com.bytedance.sdk.component.utils.pFY.gb(gq.this.gb)) {
                        return;
                    }
                    gq.this.cHk.gb(com.bytedance.sdk.component.utils.bwT.gb(ZMn.gb(), "tt_list_end_tip"));
                }
            });
        }
    }

    private void MW() {
        if (this.tR != 0) {
            Ofk ofk = this.OR;
            if (ofk != null && ixo.pFY(ofk.id)) {
                int iCurrentTimeMillis = this.oD - ((int) ((System.currentTimeMillis() - this.tR) / 1000));
                this.oD = iCurrentTimeMillis;
                if (iCurrentTimeMillis < 0) {
                    this.oD = 0;
                }
            }
            this.tR = 0L;
        }
        if (this.oD >= 0) {
            this.id.removeMessages(1);
            this.id.sendEmptyMessage(1);
        }
        cHk chk = this.xQf;
        if (chk != null) {
            chk.ax();
        }
    }

    private void OR() {
        if (this.Lb != null || this.HzY == null || this.VsY) {
            return;
        }
        this.Dy = true;
        this.Lb = new com.bytedance.sdk.openadsdk.core.jK.ax(this.gb) { // from class: com.bytedance.sdk.openadsdk.activity.gq.10
            @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/gq$10;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
                DetectTouchUtils.viewOnTouch(h.u, this, motionEvent);
                return safedk_gq$10_dispatchTouchEvent_2c809234d13d3098a712bccb6d3f93b1(motionEvent);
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

            public boolean safedk_gq$10_dispatchTouchEvent_2c809234d13d3098a712bccb6d3f93b1(MotionEvent p0) {
                gq.this.id.removeMessages(4);
                gq.this.id.sendEmptyMessage(4);
                return super.dispatchTouchEvent(p0);
            }
        };
        View view = this.jtD;
        if (view != null && view.getParent() == null) {
            this.Lb.addView(this.jtD, new FrameLayout.LayoutParams(-1, -1));
        }
        this.LQ.addView(this.Lb, new FrameLayout.LayoutParams(-1, -1));
        this.id.sendEmptyMessageDelayed(4, ((long) this.eo) * 1000);
        Ofk ofk = this.OR;
        if (ofk instanceof com.bytedance.sdk.openadsdk.activity.gb) {
            ((com.bytedance.sdk.openadsdk.activity.gb) ofk).MW();
        }
        nU();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wm() {
        com.bytedance.sdk.openadsdk.activity.jK jKVar = this.MW;
        if (jKVar == null || !jKVar.pst()) {
            this.gq.gq();
            return;
        }
        pFY(this.MW);
        this.LQ.removeView(this.jK);
        this.Ofk.setVisibility(8);
        this.ZMn.setVisibility(8);
    }

    private void bwT() {
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.gq.5
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.pFY.gb(gq.this.gb)) {
                    return;
                }
                gq.this.Rct.set(false);
                if (!gq.this.ED) {
                    gq.this.cHk.gb(com.bytedance.sdk.component.utils.bwT.gb(ZMn.gb(), "tt_list_end_tip"));
                } else {
                    gq.this.cHk.gb("");
                    gq.this.ED();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eo() {
        if (this.Rct.compareAndSet(false, true)) {
            AdSlot adSlotMIe = this.pFY.MIe();
            lK lKVar = new lK();
            lKVar.cHk = true;
            if (this.pFY.PeT() != null || this.pFY.xw() != null) {
                lKVar.id = 2;
            }
            lKVar.Czi = this.Xia;
            this.cHk.gb(com.bytedance.sdk.component.utils.bwT.gb(this.gb, "tt_loading_more"));
            if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
                ZMn.ax().gb(adSlotMIe, lKVar, this.pFY.qX(), (CJb) new eo() { // from class: com.bytedance.sdk.openadsdk.activity.gq.18
                    @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
                    public void gb(int i, String str) {
                        gq.this.gb(i, str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
                    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                        gq.this.gb(gbVar, axVar);
                    }
                });
            } else {
                ZMn.ax().gb(adSlotMIe, lKVar, this.pFY.qX(), new ED.gb() { // from class: com.bytedance.sdk.openadsdk.activity.gq.19
                    @Override // com.bytedance.sdk.openadsdk.core.ED.gb
                    public void gb(int i, String str) {
                        gq.this.gb(i, str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ED.gb
                    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                        gq.this.gb(gbVar, axVar);
                    }
                });
            }
        }
    }

    private void ixo() {
        if (this.HzY == null) {
            return;
        }
        new com.bytedance.sdk.openadsdk.core.Is.id.gb(this.gb).gb(this.HzY, com.bytedance.sdk.openadsdk.core.id.gb.pFY.pFY(), this.jnv, new com.bytedance.sdk.openadsdk.core.Is.Czi.gq() { // from class: com.bytedance.sdk.openadsdk.activity.gq.9
            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.gq
            public void gb(int i, String str) {
                gq.this.VsY = true;
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.gq
            public void gb(com.bytedance.adsdk.ugeno.pFY.ax<View> axVar) {
                View viewIs = axVar.Is();
                ViewGroup viewGroup = (ViewGroup) viewIs.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewIs);
                }
                gq.this.jtD = viewIs;
                if (gq.this.Lb != null) {
                    gq.this.Lb.addView(viewIs, new FrameLayout.LayoutParams(-1, -1));
                }
            }
        });
    }

    private void lK() {
        Ofk ofk;
        if (!this.Is || this.gq.Db() || (ofk = this.OR) == null) {
            return;
        }
        ofk.we();
    }

    private void lw() {
        FrameLayout frameLayout = this.Lb;
        if (frameLayout == null) {
            return;
        }
        ViewParent parent = frameLayout.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.Lb);
        }
        this.Lb = null;
        Ofk ofk = this.OR;
        if (ofk instanceof com.bytedance.sdk.openadsdk.activity.gb) {
            ((com.bytedance.sdk.openadsdk.activity.gb) ofk).nU();
        }
        MW();
        Message message = this.cP;
        if (message != null) {
            handleMessage(message);
            this.cP = null;
        }
    }

    private void nU() {
        if (this.sNp) {
            this.tR = System.currentTimeMillis();
        }
        this.id.removeMessages(1);
        cHk chk = this.xQf;
        if (chk != null) {
            chk.pFY();
        }
    }

    private boolean oD() {
        FrameLayout frameLayout = this.Lb;
        return (frameLayout == null || frameLayout.getParent() == null) ? false : true;
    }

    private void pst() {
        Wm wmRct;
        com.bytedance.sdk.openadsdk.core.model.gb gbVarAx = this.pFY.ax();
        if (gbVarAx == null || (wmRct = gbVarAx.Rct()) == null || TextUtils.isEmpty(wmRct.Czi())) {
            return;
        }
        this.MW = new com.bytedance.sdk.openadsdk.activity.jK(this.gq, this.pFY, -1, 1, false, false, true);
    }

    private void rpe() {
        if (this.Dy || this.HzY == null) {
            return;
        }
        this.id.removeMessages(3);
        this.id.sendEmptyMessageDelayed(3, ((long) this.CJb) * 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    /* JADX INFO: renamed from: BPf, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.openadsdk.activity.gb pn() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.jK.findViewHolderForAdapterPosition(this.ixo + 1);
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof pFY)) {
            return null;
        }
        Ofk ofkGb = ((pFY) viewHolderFindViewHolderForAdapterPosition).gb();
        if (ofkGb instanceof com.bytedance.sdk.openadsdk.activity.gb) {
            return (com.bytedance.sdk.openadsdk.activity.gb) ofkGb;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public int Is() {
        return this.Db.size();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public Ofk Rct() {
        return this.OR;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public List<bwT> YM() {
        return this.cHk.jK();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void ZMn() {
        if (this.td) {
            return;
        }
        this.td = true;
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.we;
        long jCurrentTimeMillis = System.currentTimeMillis();
        bwT bwt = this.pFY;
        com.bytedance.sdk.openadsdk.gq.ax.gb(jCurrentTimeMillis, bwt, bwt.gq(), "first_ad_loaded", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.activity.gq.11
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", jElapsedRealtime);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public boolean cHk() {
        return this.rpe;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void fw() {
        super.fw();
        this.sNp = true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (this.ChH) {
            this.fw.add(this.id.obtainMessage(message.what, message.arg1, message.arg2, message.obj));
            return false;
        }
        int i = message.what;
        if (i == 1) {
            int i2 = this.oD;
            if (i2 > 0) {
                if (i2 <= this.lw) {
                    lK();
                }
                TopLayoutDislike2 topLayoutDislike2 = this.Ofk;
                StringBuilder sb = new StringBuilder();
                int i3 = this.oD;
                this.oD = i3 - 1;
                sb.append(i3);
                sb.append(CmcdData.STREAMING_FORMAT_SS);
                topLayoutDislike2.setSkipText(sb.toString());
                if (this.oD >= 0) {
                    this.id.removeMessages(message.what);
                    this.id.sendEmptyMessageDelayed(message.what, 1000L);
                }
            } else {
                lK();
                if (jK()) {
                    this.Ofk.showSkipButton();
                } else {
                    this.Ofk.showCloseButton();
                }
            }
        } else if (i == 3) {
            OR();
        } else if (i == 4) {
            lw();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public int id() {
        return this.oD;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public boolean jK() {
        return this.MW != null;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.gq$gq, reason: collision with other inner class name */
    public static class C0239gq {
        public String ax;
        public int gb = 0;
        public bwT pFY;

        public C0239gq(bwT bwt) {
            this.pFY = bwt;
        }

        public C0239gq(String str) {
            this.ax = str;
        }
    }

    public gq(final Activity activity, final bwT bwt, final com.bytedance.sdk.openadsdk.activity.pFY pfy) {
        boolean z;
        boolean z2;
        Wm wmRct;
        boolean z3;
        super(activity, bwt, pfy);
        this.id = new Handler(Looper.getMainLooper(), this);
        boolean z4 = false;
        this.Rct = new AtomicBoolean(false);
        this.Db = new HashSet<>();
        this.YM = new HashSet<>();
        this.fw = new ArrayList<>();
        this.CJb = 5;
        this.eo = 3;
        this.ixo = -1;
        int i = 1;
        this.pst = new pFY.jK(1, null);
        if (bwt.HMo() == 44) {
            z = true;
        } else {
            z = false;
        }
        this.pn = z;
        boolean zBQT = bwt.BQT();
        this.Is = zBQT;
        if (Rct.gb(activity, bwt) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.kf = z2;
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(activity) { // from class: com.bytedance.sdk.openadsdk.activity.gq.1
            @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/gq$1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
                DetectTouchUtils.viewOnTouch(h.u, this, motionEvent);
                return safedk_gq$1_dispatchTouchEvent_e0c0b0be406c664fc5a6ce8c01acd454(motionEvent);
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

            public boolean safedk_gq$1_dispatchTouchEvent_e0c0b0be406c664fc5a6ce8c01acd454(MotionEvent p0) {
                gq.this.HzY = null;
                return super.dispatchTouchEvent(p0);
            }
        };
        this.LQ = axVar;
        if (Build.VERSION.SDK_INT >= 35) {
            axVar.setFitsSystemWindows(true);
        }
        activity.setContentView(axVar);
        com.bytedance.sdk.openadsdk.core.model.gb gbVarAx = bwt.ax();
        if (gbVarAx != null && (wmRct = gbVarAx.Rct()) != null) {
            this.nU = wmRct.kf();
            this.vA = wmRct.cHk();
            this.oD = Math.max(0, wmRct.id());
            this.lK = wmRct.pn();
            this.Wm = wmRct.Is();
            this.bwT = wmRct.Ofk();
            this.Xia = wmRct.Rct();
            this.ED = wmRct.LQ();
            this.BPf = wmRct.gb();
            if (this.bwT > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.iwK = z3;
            this.CJb = wmRct.gq();
            this.eo = wmRct.jK();
            this.HzY = wmRct.pFY();
            this.jnv = wmRct.ax();
            if (!this.Wm) {
                this.nU = false;
            }
        }
        if (zBQT) {
            this.lw = (int) ((1.0f - (Math.max(0, Math.min(100, bwt.Cp() < 0 ? ZMn.gq().lw(String.valueOf(bwt.ItR())).cHk : r3)) / 100.0f)) * this.oD);
        }
        RecyclerView recyclerView = new RecyclerView(activity);
        this.jK = recyclerView;
        Wm.gb gbVar = this.vA;
        if (gbVar != null) {
            int iAx = gbVar.ax();
            int iGq = this.vA.gq();
            if (iAx > 0 || iGq > 0) {
                recyclerView.setPadding(Lb.pFY(activity, iAx), 0, Lb.pFY(activity, iGq), 0);
            }
            int iPFY = this.vA.pFY();
            int iGb = this.vA.gb();
            int iJK = this.vA.jK();
            if (iPFY > 0 || iJK > 0 || iGb > 0) {
                final int iPFY2 = Lb.pFY(activity, iPFY);
                final int iPFY3 = Lb.pFY(activity, iGb);
                final int iPFY4 = Lb.pFY(activity, iJK);
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.bytedance.sdk.openadsdk.activity.gq.12
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView2, @NonNull RecyclerView.State state) {
                        int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                        int itemCount = recyclerView2.getAdapter().getItemCount();
                        if (childAdapterPosition == 0) {
                            rect.top = iPFY2;
                        } else {
                            rect.top = iPFY4 / 2;
                        }
                        if (childAdapterPosition == itemCount - 1) {
                            rect.bottom = iPFY3;
                        } else {
                            rect.bottom = iPFY4 / 2;
                        }
                    }
                });
            }
        }
        axVar.addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        TopLayoutDislike2 topLayoutDislike2 = new TopLayoutDislike2(activity);
        this.Ofk = topLayoutDislike2;
        axVar.addView(topLayoutDislike2, new FrameLayout.LayoutParams(-1, -2));
        topLayoutDislike2.load(bwt);
        topLayoutDislike2.setShowDislike(true);
        topLayoutDislike2.setShowSound(true);
        boolean zYM = ZMn.gq().YM(String.valueOf(bwt.ItR()));
        this.rpe = zYM;
        topLayoutDislike2.setSoundMute(zYM);
        topLayoutDislike2.setListener(new com.bytedance.sdk.openadsdk.component.reward.top.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.gq.13
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view) {
                com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
                bwT bwt2 = bwt;
                com.bytedance.sdk.openadsdk.gq.ax.gb("skip", bwt2, bwt2.gq(), (Map<String, Object>) null);
                com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = bwt.BuU();
                if (gqVarBuU != null && (gqVarGb = gqVarBuU.gb()) != null) {
                    gqVarGb.cHk(0L);
                    gqVarGb.jK(0L);
                }
                gq.this.Wm();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gq(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void ax(View view) {
                pfy.gq();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void pFY(View view) {
                if (gq.this.OR != null) {
                    gq.this.OR.c_();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view, String str) {
                if (gq.this.OR != null) {
                    gq.this.OR.gb(str);
                    gq.this.rpe = !r1.rpe;
                }
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity, i, z4) { // from class: com.bytedance.sdk.openadsdk.activity.gq.14
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public void calculateExtraLayoutSpace(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
                super.calculateExtraLayoutSpace(state, iArr);
                int height = gq.this.jK.getHeight();
                iArr[0] = height;
                iArr[1] = height;
            }
        };
        this.Czi = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        gb gbVar2 = new gb(this, bwt.Sks());
        this.cHk = gbVar2;
        recyclerView.setAdapter(gbVar2);
        if (!this.iwK && !this.ED) {
            gbVar2.gb(com.bytedance.sdk.component.utils.bwT.gb(activity, "tt_list_end_tip"));
        }
        if (z) {
            new PagerSnapHelper().attachToRecyclerView(recyclerView);
        } else if (this.Wm) {
            new com.bytedance.sdk.openadsdk.component.reward.view.gb().attachToRecyclerView(recyclerView);
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.sdk.openadsdk.activity.gq.15
            private int jK;
            private final Rect ax = new Rect();
            private int gq = -1;

            /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private void gb() {
                /*
                    r8 = this;
                    com.bytedance.sdk.openadsdk.activity.gq r0 = com.bytedance.sdk.openadsdk.activity.gq.this
                    boolean r0 = com.bytedance.sdk.openadsdk.activity.gq.jK(r0)
                    if (r0 != 0) goto La
                    goto L93
                La:
                    com.bytedance.sdk.openadsdk.activity.gq r0 = com.bytedance.sdk.openadsdk.activity.gq.this
                    com.bytedance.sdk.openadsdk.activity.gq$gb r0 = com.bytedance.sdk.openadsdk.activity.gq.cHk(r0)
                    int r0 = r0.gq()
                    if (r0 != 0) goto L18
                    goto L93
                L18:
                    com.bytedance.sdk.openadsdk.activity.gq r1 = com.bytedance.sdk.openadsdk.activity.gq.this
                    androidx.recyclerview.widget.LinearLayoutManager r1 = com.bytedance.sdk.openadsdk.activity.gq.Czi(r1)
                    int r1 = r1.findFirstVisibleItemPosition()
                    com.bytedance.sdk.openadsdk.activity.gq r2 = com.bytedance.sdk.openadsdk.activity.gq.this
                    androidx.recyclerview.widget.LinearLayoutManager r2 = com.bytedance.sdk.openadsdk.activity.gq.Czi(r2)
                    int r2 = r2.findLastVisibleItemPosition()
                    int r3 = r2 % r0
                    int r4 = r8.gq
                    if (r3 <= r4) goto L93
                    r3 = r1
                L33:
                    if (r3 > r2) goto L93
                    int r4 = r3 % r0
                    int r5 = r8.gq
                    if (r4 <= r5) goto L90
                    if (r3 == r1) goto L3f
                    if (r3 != r2) goto L6d
                L3f:
                    com.bytedance.sdk.openadsdk.activity.gq r5 = com.bytedance.sdk.openadsdk.activity.gq.this
                    androidx.recyclerview.widget.LinearLayoutManager r5 = com.bytedance.sdk.openadsdk.activity.gq.Czi(r5)
                    android.view.View r5 = r5.findViewByPosition(r3)
                    if (r5 == 0) goto L6d
                    android.graphics.Rect r6 = r8.ax
                    r6.setEmpty()
                    android.graphics.Rect r6 = r8.ax
                    r5.getGlobalVisibleRect(r6)
                    int r5 = r5.getHeight()
                    if (r5 <= 0) goto L90
                    android.graphics.Rect r6 = r8.ax
                    int r6 = r6.height()
                    float r6 = (float) r6
                    r7 = 1065353216(0x3f800000, float:1.0)
                    float r6 = r6 * r7
                    float r5 = (float) r5
                    float r6 = r6 / r5
                    r5 = 1056964608(0x3f000000, float:0.5)
                    int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
                    if (r5 < 0) goto L90
                L6d:
                    com.bytedance.sdk.openadsdk.activity.gq r5 = com.bytedance.sdk.openadsdk.activity.gq.this
                    androidx.recyclerview.widget.RecyclerView r5 = com.bytedance.sdk.openadsdk.activity.gq.gq(r5)
                    androidx.recyclerview.widget.RecyclerView$ViewHolder r5 = r5.findViewHolderForAdapterPosition(r3)
                    boolean r6 = r5 instanceof com.bytedance.sdk.openadsdk.activity.gq.pFY
                    if (r6 == 0) goto L8a
                    com.bytedance.sdk.openadsdk.activity.gq$pFY r5 = (com.bytedance.sdk.openadsdk.activity.gq.pFY) r5
                    com.bytedance.sdk.openadsdk.activity.Ofk r6 = com.bytedance.sdk.openadsdk.activity.gq.pFY.gb(r5)
                    if (r6 == 0) goto L8a
                    com.bytedance.sdk.openadsdk.activity.Ofk r5 = com.bytedance.sdk.openadsdk.activity.gq.pFY.gb(r5)
                    r5.OR()
                L8a:
                    int r5 = r8.gq
                    if (r4 <= r5) goto L90
                    r8.gq = r4
                L90:
                    int r3 = r3 + 1
                    goto L33
                L93:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.gq.AnonymousClass15.gb():void");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView2, int i2) {
                boolean z5;
                super.onScrollStateChanged(recyclerView2, i2);
                if (!com.bytedance.sdk.component.utils.pFY.gb(activity)) {
                    int iFindFirstCompletelyVisibleItemPosition = gq.this.Czi.findFirstCompletelyVisibleItemPosition();
                    gq.this.Czi.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = gq.this.Czi.findLastVisibleItemPosition();
                    if (iFindFirstCompletelyVisibleItemPosition >= 0) {
                        if (i2 == 0 && iFindFirstCompletelyVisibleItemPosition != gq.this.ixo) {
                            boolean z6 = true;
                            if (iFindFirstCompletelyVisibleItemPosition == gq.this.UF) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            gq gqVar = gq.this;
                            if (!gqVar.nU || !z5) {
                                z6 = false;
                            }
                            gqVar.gb(iFindFirstCompletelyVisibleItemPosition, z6);
                            if (gq.this.nU && !z5 && gq.this.lK) {
                                gq.this.nU = false;
                            }
                            if (gq.this.xQf != null) {
                                gq.this.xQf.gq();
                                gq.this.xQf = null;
                            }
                        }
                        if (i2 == 0) {
                            gq.this.UF = -1;
                        }
                        if (gq.this.iwK && gq.this.bwT > 0 && iFindLastVisibleItemPosition >= gq.this.cHk.gb() - gq.this.bwT) {
                            gq.this.eo();
                        }
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NonNull RecyclerView recyclerView2, int i2, int i3) {
                super.onScrolled(recyclerView2, i2, i3);
                if (i3 != 0 && !com.bytedance.sdk.component.utils.pFY.gb(activity)) {
                    gb();
                    int iFindLastVisibleItemPosition = gq.this.Czi.findLastVisibleItemPosition();
                    if (i3 > 0 && gq.this.iwK && gq.this.bwT > 0 && iFindLastVisibleItemPosition >= gq.this.cHk.gb() - gq.this.bwT) {
                        gq.this.eo();
                    }
                    if (this.jK != iFindLastVisibleItemPosition) {
                        this.jK = iFindLastVisibleItemPosition;
                        if (!gq.this.YM.isEmpty() && gq.this.YM.contains(Integer.valueOf(iFindLastVisibleItemPosition))) {
                            gq.this.YM.remove(Integer.valueOf(iFindLastVisibleItemPosition));
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                            if (viewHolderFindViewHolderForAdapterPosition instanceof pFY) {
                                pFY pfy2 = (pFY) viewHolderFindViewHolderForAdapterPosition;
                                pfy2.ax.jK(true);
                                pfy2.ax.oD();
                                return;
                            }
                            return;
                        }
                        if (gq.this.Bn) {
                            gq.this.Bn = false;
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                            if (viewHolderFindViewHolderForAdapterPosition2 instanceof pFY) {
                                pFY pfy3 = (pFY) viewHolderFindViewHolderForAdapterPosition2;
                                if (pfy3.ax instanceof com.bytedance.sdk.openadsdk.activity.gb) {
                                    pfy3.ax.jK(true);
                                    ((com.bytedance.sdk.openadsdk.activity.gb) pfy3.ax).pst();
                                }
                            }
                        }
                    }
                }
            }
        });
        pst();
        final int iCJb = CJb();
        recyclerView.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.gq.16
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.pFY.gb(activity)) {
                    return;
                }
                gq.this.gb(iCJb, true);
            }
        });
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(activity, bwt);
        this.ZMn = pAGLogoViewCreatePAGLogoViewByMaterial;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 83;
        layoutParams.leftMargin = Lb.pFY(activity, 16.0f);
        axVar.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams);
        pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.gq.17
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/gq$17;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_gq$17_onClick_4050fcc85932abbe0caeb9b8201683c2(view);
            }

            public void safedk_gq$17_onClick_4050fcc85932abbe0caeb9b8201683c2(View p0) {
                Context context = p0.getContext();
                bwT bwt2 = bwt;
                TTWebsiteActivity.gb(context, bwt2, bwt2.gq());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(Ofk ofk) {
        Ofk ofk2 = this.OR;
        if (ofk != ofk2) {
            return;
        }
        if (this.nU) {
            if (this.ixo < this.cHk.gb() - 1) {
                int i = this.ixo + 1;
                this.UF = i;
                if (this.pn) {
                    this.jK.smoothScrollToPosition(i);
                } else {
                    gb(i);
                }
            } else {
                this.UF = 0;
                this.jK.scrollToPosition(0);
                this.jK.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.gq.8
                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.bytedance.sdk.component.utils.pFY.gb(gq.this.gb)) {
                            return;
                        }
                        gq gqVar = gq.this;
                        gqVar.gb(gqVar.UF, true);
                    }
                });
            }
        } else if (this.HMo) {
            ofk2.ax();
        } else {
            ofk2.UF();
        }
        this.xQf = null;
        this.HMo = false;
    }

    private void pFY(Ofk ofk) {
        for (Ofk ofk2 : this.cHk.pFY()) {
            if (ofk2 != ofk) {
                ofk2.gb(this.OR, ofk, this.pst);
            }
        }
        com.bytedance.sdk.openadsdk.activity.jK jKVar = this.MW;
        if (jKVar != null && jKVar != ofk) {
            jKVar.gb(this.OR, ofk, this.pst);
        }
        Ofk ofk3 = this.OR;
        this.OR = ofk;
        if (ofk3 != null) {
            ofk3.Db = false;
            ofk3.Db();
            ofk3.gq();
        }
        ofk.Db = true;
        ofk.pFY(this.gb, new pFY.jK(1, null));
        com.bytedance.sdk.openadsdk.component.reward.view.id idVarGb = ofk.gb();
        if (idVarGb.getVisibility() != 0) {
            idVarGb.setVisibility(0);
        }
        if (idVarGb.getParent() == null) {
            this.LQ.addView(idVarGb, new FrameLayout.LayoutParams(-1, -1));
        }
        this.gq.pFY(ofk);
        if (ofk.d_() != this.rpe) {
            ofk.gb("card_sync");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gq() {
        super.gq();
        Ofk ofk = this.OR;
        if (ofk != null) {
            ofk.HzY();
        }
        com.bytedance.sdk.openadsdk.activity.jK jKVar = this.MW;
        if (jKVar != null) {
            jKVar.CJb();
        }
        Iterator<Ofk> it = this.cHk.pFY().iterator();
        while (it.hasNext()) {
            it.next().CJb();
        }
        this.id.removeCallbacksAndMessages(null);
        cHk chk = this.xQf;
        if (chk != null) {
            chk.gq();
            this.xQf = null;
        }
        Ofk ofk2 = this.OR;
        if (ofk2 == null || ofk2.bwT() || this.pFY.Hb()) {
            return;
        }
        pn.pFY().post(new pFY.ax(this.pFY));
    }

    private static int gb(int i, int i2, int i3) {
        if (i < 0) {
            i = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 + i4;
            if (i5 % i2 == i) {
                return i5;
            }
            int i6 = i3 - i4;
            if (i6 % i2 == i) {
                return i6;
            }
        }
        return i3;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(Bundle bundle) {
        super.gb(bundle);
        ixo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i, String str) {
        this.iwK = false;
        bwT();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
        this.iwK = false;
        if (gbVar.gq() != null && !gbVar.gq().isEmpty()) {
            gb(gbVar);
            return;
        }
        axVar.gb(-3);
        axVar.ax(1);
        com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
        bwT();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void ax() {
        super.ax();
        this.ChH = true;
        Ofk ofk = this.OR;
        if (ofk != null) {
            ofk.Db();
        }
        nU();
        this.HMo = this.xQf != null;
        this.id.removeMessages(3);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void pFY() {
        super.pFY();
        this.ChH = false;
        this.sNp = false;
        Ofk ofk = this.OR;
        if (ofk != null && !this.HMo) {
            ofk.ax();
        }
        if (this.we == 0) {
            this.we = SystemClock.elapsedRealtime();
        }
        MW();
        rpe();
        Iterator<Message> it = this.fw.iterator();
        while (it.hasNext()) {
            handleMessage(it.next());
        }
        this.fw.clear();
    }

    private void gb(final com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        Wm wmRct = gbVar.Rct();
        if (wmRct != null) {
            this.Xia = wmRct.Rct();
            this.iwK = wmRct.Db();
        }
        if (!this.pn) {
            for (bwT bwt : gbVar.gq()) {
                if (bwt.hZZ() != null && bwT.jK(bwt)) {
                    com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(bwt.Wa()).gb(), bwt);
                    pfyGb.gb("material_meta", bwt);
                    pfyGb.gb("ad_slot", bwt.MIe());
                    com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(pfyGb, new com.bykv.vk.openvk.gb.gb.gb.jK.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.gq.3
                        @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                        public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i) {
                        }

                        @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                        public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i, String str) {
                        }
                    });
                }
            }
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.gq.4
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.pFY.gb(gq.this.gb)) {
                    return;
                }
                gq.this.Rct.set(false);
                gq.this.cHk.gb("");
                gq.this.cHk.gb(gbVar.gq());
                gq.this.ED();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void pFY(Ofk ofk, int i) {
        Ofk ofk2 = this.OR;
        if (ofk != ofk2) {
            return;
        }
        if (i == 2) {
            nU();
            return;
        }
        if (i == 1) {
            if (oD()) {
                Ofk ofk3 = this.OR;
                if (ofk3 instanceof com.bytedance.sdk.openadsdk.activity.gb) {
                    ((com.bytedance.sdk.openadsdk.activity.gb) ofk3).MW();
                    return;
                }
                return;
            }
            MW();
            return;
        }
        if (i == 3 || i == 4) {
            try {
                ofk2.lK().bwT.pst();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.ax("CardsLayoutManager", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i, boolean z) {
        int i2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.jK.findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition == null || !(viewHolderFindViewHolderForAdapterPosition instanceof pFY) || (i2 = this.ixo) == i) {
            return;
        }
        gb(i2, i, z);
        this.ixo = i;
        this.QLD = SystemClock.elapsedRealtime();
        Ofk ofkGb = ((pFY) viewHolderFindViewHolderForAdapterPosition).gb();
        if (ofkGb == null) {
            return;
        }
        pFY(ofkGb);
        this.Db.add(ofkGb.id.Dy());
        if (this.iwK && this.bwT > 0 && this.ixo >= this.cHk.gb() - this.bwT) {
            eo();
        }
        com.bytedance.sdk.openadsdk.activity.gb gbVarPn = pn();
        if (gbVarPn != null) {
            if (!this.pn && this.Czi.findLastVisibleItemPosition() >= this.ixo + 1) {
                gbVarPn.jK(true);
            }
            this.YM.add(Integer.valueOf(this.ixo + 1));
            gbVarPn.pst();
            this.Bn = false;
            return;
        }
        this.Bn = true;
    }

    private void gb(int i, int i2, boolean z) {
        String str;
        if (i < 0 || i2 < 0 || i == i2) {
            return;
        }
        if (z) {
            str = "auto_down";
        } else {
            str = i2 > i ? "down" : "up";
        }
        final String str2 = str;
        final long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.QLD) / 1000;
        List<bwT> listJK = this.cHk.jK();
        final int size = i % listJK.size();
        final int size2 = i2 % listJK.size();
        bwT bwt = listJK.get(size);
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, bwt.gq(), "slide", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.activity.gq.6
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(TypedValues.TransitionType.S_FROM, size + 1);
                    jSONObject3.put("to", size2 + 1);
                    jSONObject3.put("direction", str2);
                    jSONObject3.put("click_user_remaining", jElapsedRealtime);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2);
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(Activity activity) {
        super.gb(activity);
        Lb.gb(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(final Ofk ofk, Ofk ofk2, pFY.jK jKVar) {
        long jAx;
        if (ofk != this.OR) {
            return;
        }
        if (ofk.rpe() || ixo.pFY(ofk.id)) {
            jAx = 500;
        } else {
            lw lwVarTG = ofk.id.tG();
            jAx = lwVarTG != null ? ((long) lwVarTG.ax()) * 1000 : 0L;
        }
        cHk chk = this.xQf;
        if (chk != null) {
            chk.gq();
        }
        cHk chk2 = new cHk(Math.max(500L, jAx)) { // from class: com.bytedance.sdk.openadsdk.activity.gq.7
            @Override // com.bytedance.sdk.openadsdk.activity.gq.cHk
            public void gb() {
                if (com.bytedance.sdk.component.utils.pFY.gb(gq.this.gb)) {
                    return;
                }
                gq.this.ax(ofk);
            }
        };
        this.xQf = chk2;
        chk2.jK();
    }

    private void gb(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int iFindFirstVisibleItemPosition = this.Czi.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.Czi.findLastVisibleItemPosition();
        if (i < iFindFirstVisibleItemPosition) {
            this.jK.smoothScrollToPosition(i);
            return;
        }
        if (i <= iFindLastVisibleItemPosition) {
            int i2 = i - iFindFirstVisibleItemPosition;
            int childCount = this.jK.getChildCount();
            if (i2 <= 0 || i2 >= childCount || (viewHolderFindViewHolderForAdapterPosition = this.jK.findViewHolderForAdapterPosition(i - 1)) == null) {
                return;
            }
            this.jK.smoothScrollBy(0, viewHolderFindViewHolderForAdapterPosition.itemView.getBottom());
            return;
        }
        this.jK.smoothScrollToPosition(this.UF);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(boolean z) {
        super.gb(z);
        Ofk ofk = this.OR;
        if (ofk != null) {
            ofk.ax(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public boolean gb(Ofk ofk, int i) {
        com.bytedance.sdk.openadsdk.activity.jK jKVar = this.MW;
        return jKVar != null && jKVar == ofk;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(View view) {
        super.gb(view);
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.LQ.addView(view, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(Map<String, Object> map, Ofk ofk, float f, float f2) {
        Object jSONObject = map.get("pag_json_data");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject instanceof JSONObject) {
            try {
                com.bytedance.sdk.openadsdk.component.reward.view.id idVarGb = ofk.gb();
                ((JSONObject) jSONObject).put("width", idVarGb.getWidth());
                ((JSONObject) jSONObject).put("height", idVarGb.getHeight());
                int i = ofk.Is;
                ((JSONObject) jSONObject).put("click_feed_top", i == this.Czi.findFirstVisibleItemPosition() ? 1 : 0);
                ((JSONObject) jSONObject).put("click_on_final", i == this.cHk.gq() ? 1 : 0);
                ((JSONObject) jSONObject).put("click_countdown_remaining", this.oD);
                ((JSONObject) jSONObject).put("click_user_remaining", i == this.ixo ? (SystemClock.elapsedRealtime() - this.QLD) / 1000 : 0L);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Exception unused) {
            }
        }
    }
}
