package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.openadsdk.component.reward.Db;
import com.bytedance.sdk.openadsdk.component.reward.Is;
import com.bytedance.sdk.openadsdk.component.reward.gb.Rct;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY {
    private static com.bytedance.sdk.openadsdk.gb.ax.pFY ax;
    private static com.bytedance.sdk.openadsdk.gb.jK.gb pFY;
    private boolean CJb;
    private com.bytedance.sdk.openadsdk.gb.jK.gb Czi;
    private Activity Db;
    private com.bytedance.sdk.openadsdk.activity.ax Is;
    private final boolean LQ;
    private com.bytedance.sdk.openadsdk.gb.ax.pFY Ofk;
    private final boolean Rct;
    private boolean YM;
    private boolean ZMn;
    private final com.bytedance.sdk.openadsdk.Rct.id cHk;
    private Runnable fw;
    public Is gb;
    private final bwT gq;
    private final boolean id;
    private Bundle kf;
    private int pn;
    private final Bundle jK = new Bundle();
    private final Rct.pFY BPf = new Rct.pFY();

    public static class ax implements Runnable {
        private final bwT gb;

        @Override // java.lang.Runnable
        public void run() {
            if (this.gb.Hb()) {
                return;
            }
            if (this.gb.BQT()) {
                Db.gb(ZMn.gb()).gb(this.gb.MIe());
            } else {
                com.bytedance.sdk.openadsdk.component.reward.jK.gb(ZMn.gb()).gb(this.gb.MIe());
            }
        }

        public ax(bwT bwt) {
            this.gb = bwt;
        }
    }

    public static class gb extends AbstractC0240pFY {
        @Override // com.bytedance.sdk.openadsdk.activity.pFY.AbstractC0240pFY
        public int gb(bwT bwt) {
            if (bwt != null) {
                return bwt.sj();
            }
            return 5;
        }

        public gb(pFY pfy, bwT bwt, com.bytedance.sdk.openadsdk.component.reward.top.ax axVar) {
            super(pfy, bwt, axVar);
        }
    }

    public static class gq extends AbstractC0240pFY {
        private boolean Is;
        private int LQ;
        private final int id;

        @Override // com.bytedance.sdk.openadsdk.activity.pFY.AbstractC0240pFY
        public int gb(bwT bwt) {
            if (bwt != null) {
                return bwt.qam();
            }
            return 30;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.pFY.AbstractC0240pFY
        public void gb(int i, bwT bwt) {
            boolean z = this.jK == 0;
            int i2 = this.gq;
            super.gb(i, bwt);
            if (!z) {
                if (this.ax < i2) {
                    this.LQ = (int) ((1.0f - (this.id / 100.0f)) * this.gq);
                    return;
                }
                return;
            }
            if (this.jK == 1) {
                this.LQ = 3;
            } else {
                this.LQ = (int) ((1.0f - (this.id / 100.0f)) * this.ax);
            }
            Is is = this.gb.gb;
            if (is != null) {
                is.gb(this.gq);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.activity.pFY.AbstractC0240pFY, android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (!this.Is && this.gq <= this.LQ) {
                this.Is = true;
                Ofk Ofk = this.gb.Ofk();
                if (Ofk != null) {
                    Ofk.we();
                }
            }
            super.handleMessage(message);
            return true;
        }

        public gq(pFY pfy, bwT bwt, com.bytedance.sdk.openadsdk.component.reward.top.ax axVar) {
            super(pfy, bwt, axVar);
            if (bwt != null) {
                if (bwt.Cp() >= 0) {
                    this.id = Math.min(100, bwt.Cp());
                    return;
                } else {
                    this.id = ZMn.gq().lw(String.valueOf(bwt.ItR())).cHk;
                    return;
                }
            }
            this.id = 100;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.pFY$pFY, reason: collision with other inner class name */
    public static abstract class AbstractC0240pFY implements Handler.Callback {
        private int BPf;
        private int CJb;
        private boolean Db;
        private int ED;
        private final Context Is;
        private final com.bytedance.sdk.openadsdk.component.reward.top.ax LQ;
        private boolean Wm;
        private float YM;
        protected float ax;
        private int bwT;
        private int eo;
        private int fw;
        protected final pFY gb;
        protected int gq;
        private int ixo;
        protected int jK;
        private boolean kf;
        private int lK;
        private boolean lw;
        protected bwT pFY;
        private boolean pn;
        private boolean pst;
        private boolean rpe;
        private final Handler id = new Handler(Looper.getMainLooper(), this);
        private final int Rct = 1000;
        protected int cHk = -1;
        private int ZMn = 1000;
        private boolean OR = false;
        boolean Czi = false;
        public int Ofk = -1;

        private void gq(int i) {
            if (this.cHk > 0 && this.kf && i == 3) {
                this.jK = i;
                gb(i, 1000);
            }
        }

        private void jK(int i) {
            if (this.pst && i == 4) {
                this.jK = i;
                gb(i, 1000);
            }
        }

        public void ax() {
            this.id.removeMessages(this.jK);
        }

        public void cHk() {
            this.lw = true;
        }

        public int gb() {
            return this.gq;
        }

        public abstract int gb(bwT bwt);

        public void pFY() {
            this.pst = false;
            this.Czi = false;
            this.ixo = 0;
            this.Ofk = -1;
            this.OR = false;
            com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = this.LQ;
            if (axVar != null) {
                axVar.setShowPlayableNextAd(false, this.pFY);
            }
        }

        private void Czi() {
            int i = this.cHk;
            if (i > 0) {
                this.cHk = i - 1;
            }
            if (this.cHk == 0 && this.kf) {
                this.kf = false;
                pFY pfy = this.gb;
                if (pfy == null || pfy.Ofk() == null) {
                    return;
                }
                Ofk Ofk = this.gb.Ofk();
                if (Ofk instanceof com.bytedance.sdk.openadsdk.activity.jK) {
                    ((com.bytedance.sdk.openadsdk.activity.jK) Ofk).lw();
                }
            }
        }

        private void Ofk() {
            if (this.gb.rpe()) {
                this.LQ.showSkipButton();
                this.Db = true;
            } else {
                this.pn = true;
                this.LQ.showCloseButton();
            }
            this.LQ.setShowPlayableNextAd(false, this.pFY);
        }

        public void ax(int i) {
            this.cHk = i;
            if (i > 0) {
                this.kf = true;
                if (this.gq <= 0 || this.Db) {
                    gq(3);
                }
            }
        }

        public void gb(boolean z) {
            this.Wm = z;
            if (z) {
                int i = this.eo;
                int i2 = this.BPf;
                this.fw = i - i2;
                this.bwT = i2;
                this.ED = i;
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i == 1 || i == 2) {
                gb(message);
            } else if (i == 3) {
                if (this.cHk > 0) {
                    Czi();
                    if (this.cHk >= 0) {
                        gb(message.what, 1000);
                    }
                }
            } else if (i == 4 && this.pst) {
                jK();
                if (this.pst && !this.rpe) {
                    gb(message.what, 1000);
                }
            }
            return true;
        }

        public AbstractC0240pFY(pFY pfy, bwT bwt, com.bytedance.sdk.openadsdk.component.reward.top.ax axVar) {
            this.gb = pfy;
            this.pFY = bwt;
            this.LQ = axVar;
            this.Is = axVar.getContext();
            this.gq = gb(bwt);
        }

        public void gq() {
            if (this.Db || this.pn) {
                return;
            }
            gb(-1);
            this.OR = true;
            com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = this.LQ;
            if (axVar != null) {
                axVar.setSkipText("");
                this.LQ.setShowEndCardNextAd(true, this.pFY);
            }
        }

        public void jK() {
            int i = this.lK;
            boolean z = this.lw;
            boolean z2 = this.Wm;
            boolean z3 = this.rpe;
            if (z && this.pst) {
                if (this.pn) {
                    this.pst = false;
                }
                if (z3) {
                    return;
                }
                int i2 = i + 1;
                this.lK = i2;
                if (z2) {
                    this.ED = this.eo;
                } else {
                    this.ED = this.fw + this.BPf;
                }
                if (i2 >= this.fw) {
                    if (!this.Czi) {
                        this.ixo++;
                        this.Czi = true;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("click_countdown_remaining", this.gq);
                            jSONObject.put("hint_sequence", this.ixo);
                            com.bytedance.sdk.openadsdk.gq.ax.cHk(this.pFY, this.gb.Ofk().b_(), jSONObject);
                        } catch (Throwable unused) {
                        }
                    }
                    com.bytedance.sdk.openadsdk.activity.ax axVar = this.gb.Is;
                    int i3 = this.bwT;
                    this.bwT = i3 - 1;
                    axVar.gb(i3, this.gq);
                } else {
                    this.Czi = false;
                    this.gb.Is.gb(-1, this.gq);
                }
                if (this.Wm && this.lK >= this.CJb) {
                    boolean z4 = this.Db;
                    boolean z5 = this.pn;
                    if (!z4 && !z5) {
                        this.LQ.setShowPlayableNextAd(true, this.pFY);
                    }
                }
                if (this.lK < this.ED || this.gb.Ofk() == null) {
                    return;
                }
                Ofk Ofk = this.gb.Ofk();
                if (Ofk instanceof com.bytedance.sdk.openadsdk.activity.jK) {
                    this.id.removeMessages(4);
                    ((com.bytedance.sdk.openadsdk.activity.jK) Ofk).lw();
                }
            }
        }

        public void gb(int i) {
            int i2 = this.jK;
            if (i != -1) {
                this.Ofk = i;
            }
            this.id.removeMessages(i2);
        }

        public void pFY(int i) {
            if (this.Ofk != 2 || i == 1) {
                if (i != -1) {
                    this.Ofk = i;
                }
                if (this.id.hasMessages(this.jK) || this.OR) {
                    return;
                }
                pFY pfy = this.gb;
                if (pfy == null || pfy.Ofk() == null || this.gb.Ofk().lK() == null || !this.gb.Ofk().lK().Is.get()) {
                    int i2 = this.gq;
                    boolean z = this.Db;
                    int i3 = this.jK;
                    if (i3 == 1 || i3 == 2) {
                        if (i2 < 0 || z || this.pn) {
                            return;
                        }
                        this.id.sendEmptyMessageDelayed(i3, this.ZMn);
                        return;
                    }
                    if (i3 == 3) {
                        gq(3);
                    } else if (i3 == 4) {
                        jK(4);
                    }
                }
            }
        }

        private void gb(@NonNull Message message) {
            if (this.gq > 0) {
                com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = this.LQ;
                StringBuilder sb = new StringBuilder();
                int i = this.gq;
                this.gq = i - 1;
                sb.append(i);
                sb.append(CmcdData.STREAMING_FORMAT_SS);
                axVar.setSkipText(sb.toString());
                Czi();
                jK();
                if (this.gq >= 0) {
                    gb(message.what, this.ZMn);
                    return;
                }
                return;
            }
            gq(3);
            jK(4);
            Ofk();
        }

        private void gb(int i, int i2) {
            if (this.OR) {
                return;
            }
            this.id.removeMessages(i);
            this.id.sendEmptyMessageDelayed(i, i2);
        }

        public void pFY(boolean z) {
            if (z) {
                this.ZMn = (int) (1000.0f / this.YM);
            } else {
                this.ZMn = 1000;
            }
        }

        public void gb(bwT bwt, boolean z) {
            this.fw = ixo.bwT(bwt);
            this.BPf = ixo.rpe(bwt);
            this.CJb = ixo.ixo(bwt);
            this.eo = ixo.OR(bwt);
            this.bwT = this.BPf;
            this.lw = false;
            this.Wm = false;
            this.lK = 0;
            this.pst = true;
            com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = this.LQ;
            if (axVar != null) {
                axVar.setShowPlayableNextAd(false, bwt);
            }
            this.rpe = z;
            if (this.gq <= 0 || this.Db) {
                jK(4);
            }
        }

        public void gb(int i, bwT bwt) {
            if (bwt != null && bwt.Rs() != null) {
                this.YM = bwt.Rs().gb();
                this.pFY = bwt;
            }
            int i2 = this.gq;
            boolean z = this.Db;
            boolean z2 = this.pn;
            int i3 = this.jK;
            if (z || z2) {
                return;
            }
            float f = i;
            this.ax = f;
            if (f <= i2) {
                this.jK = 2;
                this.gq = (int) f;
            } else if (i3 == 0) {
                this.jK = 1;
            }
            int i4 = this.jK;
            if (i3 == i4 && this.id.hasMessages(i4)) {
                return;
            }
            this.id.removeCallbacksAndMessages(null);
            this.id.sendEmptyMessage(this.jK);
        }
    }

    public void YM() {
        this.YM = true;
        this.Is.ZMn();
    }

    public void gq(TTAdActivity tTAdActivity) {
        this.pn = 5;
        this.Is.Ofk();
    }

    public void jK(TTAdActivity tTAdActivity) {
        this.pn = 6;
        this.Is.gq();
        this.BPf.gb(tTAdActivity);
        this.Db = null;
    }

    public void pn() {
        this.ZMn = true;
        Is is = this.gb;
        if (is != null) {
            is.ax();
        }
    }

    public static class jK {
        public final com.bytedance.sdk.openadsdk.component.reward.gb.gb ax;
        public final Bundle gb = new Bundle();
        public boolean gq;
        public boolean jK;
        public final int pFY;

        public jK(int i, com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
            this.pFY = i;
            this.ax = gbVar;
        }

        public String toString() {
            return super.toString();
        }
    }

    private void lK() {
        if (this.gq.BQT()) {
            this.gb = new Is(new Is.gb() { // from class: com.bytedance.sdk.openadsdk.activity.pFY.1
                @Override // com.bytedance.sdk.openadsdk.component.reward.Is.gb
                public void gb() {
                    Ofk Ofk;
                    if (pFY.this.id().getBoolean("reward_verify", false) || pFY.this.Db() || pFY.this.id().getBoolean("user_has_give_up_reward", false) || (Ofk = pFY.this.Ofk()) != null) {
                        return;
                    }
                    Ofk.gq(1);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean rpe() {
        return this.Is.jK();
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.ax BPf() {
        return this.Is.Db();
    }

    public Ofk CJb() {
        return this.Is.pn();
    }

    public int Czi() {
        return this.Is.Is();
    }

    public boolean Db() {
        return this.ZMn;
    }

    public boolean ED() {
        return this.CJb;
    }

    public void Is() {
        com.bytedance.sdk.openadsdk.gb.jK.gb gbVar = this.Czi;
        if (gbVar != null) {
            gbVar.pFY();
            return;
        }
        com.bytedance.sdk.openadsdk.gb.ax.pFY pfy = this.Ofk;
        if (pfy != null) {
            pfy.pFY();
        }
    }

    public void LQ() {
        com.bytedance.sdk.openadsdk.gb.jK.gb gbVar = this.Czi;
        if (gbVar != null) {
            gbVar.onAdClicked();
            return;
        }
        com.bytedance.sdk.openadsdk.gb.ax.pFY pfy = this.Ofk;
        if (pfy != null) {
            pfy.onAdClicked();
        }
    }

    public Ofk Ofk() {
        return this.Is.Rct();
    }

    public void Wm() {
        this.Is.fw();
    }

    public com.bytedance.sdk.openadsdk.Rct.id ZMn() {
        return this.cHk;
    }

    public boolean ax() {
        return this.id;
    }

    public List<bwT> bwT() {
        return this.Is.YM();
    }

    public void cHk() {
        this.Is.LQ();
    }

    public boolean eo() {
        return this.Is instanceof com.bytedance.sdk.openadsdk.activity.gq;
    }

    public boolean fw() {
        return this.Is.cHk();
    }

    public boolean gb() {
        return this.Rct;
    }

    public Bundle id() {
        return this.jK;
    }

    public boolean kf() {
        return this.YM;
    }

    public int lw() {
        return this.Is.id();
    }

    public boolean pFY() {
        if (this.gq != null && this.id) {
            return this.LQ || this.Rct;
        }
        return false;
    }

    public pFY(Activity activity, bwT bwt) {
        boolean z;
        this.gq = bwt;
        this.Db = activity;
        this.cHk = new com.bytedance.sdk.openadsdk.Rct.id(activity.getApplicationContext());
        boolean zIwK = bwt.iwK();
        this.id = zIwK;
        boolean z2 = false;
        if (zIwK && 39 == bwt.HMo()) {
            z = true;
        } else {
            z = false;
        }
        this.LQ = z;
        if (zIwK && 40 == bwt.HMo()) {
            z2 = true;
        }
        this.Rct = z2;
        int iHMo = bwt.HMo();
        if (iHMo != 43 && iHMo != 44) {
            this.Is = new id(this.Db, bwt, this);
        } else {
            this.Is = new com.bytedance.sdk.openadsdk.activity.gq(this.Db, bwt, this);
        }
        this.Is.gb();
        lK();
    }

    public void Rct() {
        if (!kf()) {
            YM();
            com.bytedance.sdk.openadsdk.gb.jK.gb gbVar = this.Czi;
            if (gbVar != null) {
                gbVar.gb();
            } else {
                com.bytedance.sdk.openadsdk.gb.ax.pFY pfy = this.Ofk;
                if (pfy != null) {
                    pfy.gb();
                }
            }
            Runnable runnable = this.fw;
            if (runnable != null) {
                runnable.run();
                this.fw = null;
            }
        }
    }

    public void ax(TTAdActivity tTAdActivity) {
        this.pn = 4;
        this.Is.ax();
        Is is = this.gb;
        if (is != null) {
            is.gb();
        }
    }

    public boolean gb(bwT bwt) {
        return (bwt == null || bwt.tG() == null || bwt.tG().ax() <= 0) ? false : true;
    }

    public void gq() {
        Activity activity = this.Db;
        if (activity != null) {
            activity.finish();
        }
    }

    public void gb(TTAdActivity tTAdActivity, Bundle bundle, com.bytedance.sdk.openadsdk.gb.jK.gb gbVar, com.bytedance.sdk.openadsdk.gb.ax.pFY pfy) {
        this.kf = bundle;
        this.pn = 1;
        this.Czi = gbVar;
        this.Ofk = pfy;
        if (gbVar == null && bundle != null) {
            this.Czi = pFY;
            pFY = null;
        }
        if (pfy == null && bundle != null) {
            this.Ofk = ax;
            ax = null;
        }
        this.Is.gb(bundle);
    }

    public Activity jK() {
        com.bytedance.sdk.openadsdk.activity.ax axVar = this.Is;
        if (axVar == null) {
            return this.Db;
        }
        return axVar.gb;
    }

    public void pFY(TTAdActivity tTAdActivity) {
        this.pn = 3;
        this.Is.pFY();
        Is is = this.gb;
        if (is != null) {
            is.pFY();
        }
        this.BPf.gb(tTAdActivity, this.gq.Rnz(), this.gq.wIH());
    }

    public void pFY(Ofk ofk) {
        ofk.gb(this.Db, this.kf);
        int i = this.pn;
        if (i == 2) {
            ofk.Rct();
            return;
        }
        if (i == 3) {
            ofk.Rct();
            ofk.ax();
            ofk.ax(true);
        } else if (i == 4) {
            ofk.ax(false);
            ofk.Db();
        } else {
            if (i != 5) {
                return;
            }
            ofk.gq();
        }
    }

    public void gb(TTAdActivity tTAdActivity) {
        this.pn = 2;
        this.Is.Czi();
    }

    public void gb(boolean z) {
        this.Is.gb(z);
    }

    public void gb(TTAdActivity tTAdActivity, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(this.gq, tTAdActivity != null ? tTAdActivity.getIntent() : null, bundle);
        com.bytedance.sdk.openadsdk.gb.jK.gb gbVar = this.Czi;
        if (gbVar != null) {
            pFY = gbVar;
            return;
        }
        com.bytedance.sdk.openadsdk.gb.ax.pFY pfy = this.Ofk;
        if (pfy != null) {
            ax = pfy;
        }
    }

    public void pFY(Ofk ofk, jK jKVar) {
        this.Is.gb(ofk, jKVar);
    }

    public void pFY(boolean z) {
        this.CJb = z;
    }

    public void pFY(Ofk ofk, int i) {
        this.Is.pFY(ofk, i);
    }

    public void gb(Ofk ofk, jK jKVar) {
        this.Is.gb(ofk, null, jKVar);
    }

    public void gb(Activity activity) {
        this.Is.gb(activity);
    }

    public void gb(final Ofk ofk, final boolean z, final int i, final String str, final int i2, final String str2) {
        Activity activity;
        if (!this.YM) {
            this.fw = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.pFY.2
                @Override // java.lang.Runnable
                public void run() {
                    pFY.this.gb(ofk, z, i, str, i2, str2);
                }
            };
            return;
        }
        if (Db()) {
            return;
        }
        pn();
        if (this.Czi == null || (activity = this.Db) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.pFY.3
            @Override // java.lang.Runnable
            public void run() {
                pFY.this.Czi.gb(z, i, str, i2, str2);
            }
        });
        if (ax()) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), ofk.id, ofk.b_(), z ? "reward_success" : "reward_fail");
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.activity.gb gbVar, boolean z) {
        this.Is.gb(gbVar, z);
    }

    public void gb(Ofk ofk) {
        com.bytedance.sdk.openadsdk.activity.ax axVar = this.Is;
        if (axVar == null) {
            return;
        }
        axVar.gb(ofk);
    }

    public void gb(Ofk ofk, boolean z) {
        com.bytedance.sdk.openadsdk.activity.ax axVar = this.Is;
        if (axVar == null) {
            return;
        }
        axVar.gb(ofk, z);
    }

    public void gb(View view) {
        this.Is.gb(view);
    }

    public void gb(View view, boolean z) {
        this.Is.gb(view, z);
    }

    public boolean gb(Ofk ofk, int i) {
        return this.Is.gb(ofk, i);
    }

    public void gb(float f) {
        this.Is.gb(f);
    }

    public void gb(Map<String, Object> map, Ofk ofk, float f, float f2) {
        this.Is.gb(map, ofk, f, f2);
    }

    public void gb(Ofk ofk, boolean z, boolean z2, boolean z3, int i) {
        this.Is.gb(ofk, z, z2, z3, i);
    }
}
