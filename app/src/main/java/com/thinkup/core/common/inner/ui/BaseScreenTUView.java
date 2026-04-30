package com.thinkup.core.common.inner.ui;

import android.content.Context;
import android.content.Intent;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.core.basead.ui.web.WebProgressBarView;
import com.thinkup.core.common.inner.oo.o0;
import com.thinkup.core.common.inner.oo.oo;
import com.thinkup.core.common.inner.ui.BaseEndCardView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.ooo.o00;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class BaseScreenTUView extends BaseTUView {
    public static final int FORMAT_INTERSTITIAL = 3;
    public static final int FORMAT_REWARD_VIDEO = 1;
    public static final String TAG = "BaseScreenTUView";
    public boolean hasClick;
    protected int m;
    protected boolean m0;
    protected long mm;
    private CountDownView mm0;
    private WebProgressBarView mmo;
    protected int mn;
    protected int mo;
    private long mom;
    private long mon;
    private long moo;
    protected int n;
    protected boolean n0;
    protected boolean nm;
    protected RelativeLayout nn;
    protected boolean no;
    protected int o;
    protected int o0;
    protected PanelView o00;
    protected CloseImageView o0m;
    protected CloseShadeView o0n;
    protected BaseEndCardView o0o;
    protected int om;
    protected o0 om0;
    protected int omm;
    protected int omn;
    protected boolean omo;
    protected int on;
    protected int on0;
    protected int ono;
    protected int oo;
    protected ViewGroup oo0;
    com.thinkup.core.common.inner.ui.oo.o oom;
    protected com.thinkup.core.common.inner.ui.component.o oon;
    protected MuteImageView ooo;
    public int ranDom;

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.ui.BaseScreenTUView$1, reason: invalid class name */
    public class AnonymousClass1 implements BaseEndCardView.o {
        @Override // com.thinkup.core.common.inner.ui.BaseEndCardView.o
        public final void m() {
        }

        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.inner.ui.BaseEndCardView.o
        public final void o() {
            String str = BaseScreenTUView.TAG;
        }
    }

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.ui.BaseScreenTUView$2, reason: invalid class name */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseScreenTUView.this.n0();
        }
    }

    public BaseScreenTUView(Context context) {
        super(context);
        this.hasClick = false;
    }

    private static void on0() {
    }

    private void onn() {
        m(4);
    }

    public void handleFullScreenClick(ViewGroup viewGroup) {
    }

    public final void m(int i) {
        com.thinkup.core.common.inner.ui.component.o oVar = this.oon;
        if (oVar != null) {
            oVar.o(i);
        }
    }

    public void m0() {
    }

    public void mm() {
    }

    public void mn() {
    }

    public void mo() {
    }

    public abstract void n0();

    public void nm() {
        m(0);
        MuteImageView muteImageView = this.ooo;
        if (muteImageView == null || muteImageView.getVisibility() == 0) {
            return;
        }
        this.ooo.setVisibility(0);
    }

    public final void o(com.thinkup.core.common.inner.m.o oVar) {
        o0 o0Var = this.om0;
        if (o0Var != null) {
            o0Var.o(oVar);
        }
    }

    public abstract boolean o(int i);

    public void o0m() {
    }

    public abstract void o0o();

    public void om() {
        this.n0 = true;
        this.mo = on();
        EndCardView endCardView = new EndCardView(getContext(), this.m00, this.onn);
        endCardView.setSize(this.n, this.o0);
        endCardView.init(false, false, new AnonymousClass1());
        this.o0o = endCardView;
        o0o();
        endCardView.load();
        if (o(this.mo)) {
            nn();
        }
        o0m();
    }

    public abstract int on();

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void oo() {
    }

    private void m00() {
        CloseImageView closeImageView = this.o0m;
        if (closeImageView != null) {
            closeImageView.setVisibility(8);
            this.o0m.setOnClickListener(new AnonymousClass2());
        }
    }

    private void m0m() {
        com.thinkup.core.common.inner.ui.component.o oVar = this.oon;
        if (oVar != null) {
            oVar.o();
        }
    }

    private void m0n() {
        if (1 == this.o) {
            o00();
            if (this.no) {
                return;
            }
            this.no = true;
            o0 o0Var = this.om0;
            if (o0Var != null) {
                o0Var.n();
            }
        }
    }

    private void m0o() {
        MuteImageView muteImageView = this.ooo;
        if (muteImageView == null || muteImageView.getVisibility() == 0) {
            return;
        }
        this.ooo.setVisibility(0);
    }

    private void omm() {
        com.thinkup.core.common.inner.ui.oo.o oVar = new com.thinkup.core.common.inner.ui.oo.o(this.m00, this.onn);
        this.oom = oVar;
        oVar.m(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void omo() {
        /*
            r6 = this;
            com.thinkup.core.common.on.oom r0 = r6.onn
            com.thinkup.core.common.on.oon r0 = r0.oo0
            int r0 = r0.nn()
            if (r0 <= 0) goto L16
            com.thinkup.core.common.on.oom r0 = r6.onn
            com.thinkup.core.common.on.oon r0 = r0.oo0
            int r0 = r0.nn()
            int r0 = r0 * 1000
        L14:
            long r0 = (long) r0
            goto L1f
        L16:
            com.thinkup.core.common.on.oom r0 = r6.onn
            com.thinkup.core.common.on.oon r0 = r0.oo0
            int r0 = r0.nn()
            goto L14
        L1f:
            r6.moo = r0
            com.thinkup.core.common.on.oom r0 = r6.onn
            com.thinkup.core.common.on.oon r0 = r0.oo0
            int r0 = r0.o00()
            if (r0 <= 0) goto L37
            com.thinkup.core.common.on.oom r0 = r6.onn
            com.thinkup.core.common.on.oon r0 = r0.oo0
            int r0 = r0.o00()
            int r0 = r0 * 1000
        L35:
            long r0 = (long) r0
            goto L40
        L37:
            com.thinkup.core.common.on.oom r0 = r6.onn
            com.thinkup.core.common.on.oon r0 = r0.oo0
            int r0 = r0.o00()
            goto L35
        L40:
            r6.mom = r0
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L52
            long r4 = r6.moo
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 < 0) goto L52
            long r4 = r4 + r0
            r6.mon = r4
            goto L54
        L52:
            r6.mon = r0
        L54:
            com.thinkup.core.common.on.oom r0 = r6.onn
            com.thinkup.core.common.on.oon r0 = r0.oo0
            int r0 = r0.o0n()
            int r0 = r0 * 1000
            r6.on = r0
            com.thinkup.core.common.on.oom r0 = r6.onn
            com.thinkup.core.common.on.oon r0 = r0.oo0
            int r0 = r0.o()
            r6.mn = r0
            com.thinkup.core.common.on.oom r0 = r6.onn
            com.thinkup.core.common.on.oon r0 = r0.oo0
            int r0 = r0.o0m()
            if (r0 != 0) goto L76
            r0 = 1
            goto L77
        L76:
            r0 = 0
        L77:
            r6.nm = r0
            com.thinkup.core.common.on.oom r0 = r6.onn
            int r0 = r0.mm
            r1 = 34
            if (r0 == r1) goto L8e
            r1 = 58
            if (r0 == r1) goto L8e
            r1 = 2
            if (r0 == r1) goto L8e
            r1 = 39
            if (r0 != r1) goto L8d
            goto L8e
        L8d:
            return
        L8e:
            r0 = -1
            r6.mn = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.inner.ui.BaseScreenTUView.omo():void");
    }

    @Override // com.thinkup.core.common.inner.ui.BaseTUView
    public final void a_() {
        o0 o0Var = this.om0;
        if (o0Var != null) {
            o0Var.o(new oo());
        }
    }

    public long getHideBannerTime() {
        return this.mon;
    }

    public long getShowBannerTime() {
        return this.moo;
    }

    public boolean hasReward() {
        return this.no;
    }

    public boolean isShowEndCard() {
        return this.n0;
    }

    public boolean isVideoMute() {
        return this.nm;
    }

    public final void nn() {
        PanelView panelView = this.o00;
        if (panelView != null) {
            if (panelView.getVisibility() != 0) {
                panelView.setVisibility(0);
            }
            if (panelView.getCTAButton() == null || panelView.getCTAButton().getVisibility() != 0) {
                return;
            }
            ScanningAnimButton scanningAnimButton = this.mo0;
            if (scanningAnimButton == null || !scanningAnimButton.equals(panelView.getCTAButton())) {
                this.mo0 = (ScanningAnimButton) panelView.getCTAButton();
            }
        }
    }

    public final void no() {
        o0 o0Var = this.om0;
        if (o0Var != null) {
            o0Var.o0();
        }
    }

    public void o00() {
        CloseImageView closeImageView = this.o0m;
        if (closeImageView == null || closeImageView.getVisibility() == 0) {
            return;
        }
        this.o0m.setVisibility(0);
    }

    public final CloseImageView o0n() {
        return this.o0m;
    }

    public final boolean om0() {
        oon oonVar;
        oom oomVar = this.onn;
        return (oomVar == null || (oonVar = oomVar.oo0) == null || oonVar.o0o() == 0) ? false : true;
    }

    public final PanelView oo0() {
        return this.o00;
    }

    public final boolean oom() {
        oom oomVar = this.onn;
        return oomVar != null && oomVar.mm == 2;
    }

    public final boolean oon() {
        oom oomVar = this.onn;
        return oomVar != null && oomVar.mm == 39;
    }

    public final boolean ooo() {
        oom oomVar = this.onn;
        return oomVar != null && oomVar.mm == 59;
    }

    public void setHasReward(boolean z) {
        this.no = z;
    }

    public void setHideBannerTime(long j) {
        this.mon = j;
    }

    public void setIsShowEndCard(boolean z) {
        this.n0 = z;
    }

    public void setListener(o0 o0Var) {
        this.om0 = o0Var;
    }

    public void setShowBannerTime(long j) {
        this.moo = j;
    }

    public void setVideoMute(boolean z) {
        this.nm = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BaseScreenTUView(android.content.Context r5, com.thinkup.core.common.on.oom r6, com.thinkup.core.common.on.ooo r7, java.lang.String r8, int r9, int r10) {
        /*
            r4 = this;
            r4.<init>(r5, r6, r7, r8)
            r5 = 0
            r4.hasClick = r5
            r4.o = r9
            r4.m = r10
            r4.omo = r5
            java.util.Random r6 = new java.util.Random
            r6.<init>()
            r7 = 100
            int r6 = r6.nextInt(r7)
            r7 = 1
            int r6 = r6 + r7
            r4.ranDom = r6
            com.thinkup.core.common.on.oom r6 = r4.onn
            com.thinkup.core.common.on.oon r6 = r6.oo0
            int r6 = r6.nn()
            if (r6 <= 0) goto L31
            com.thinkup.core.common.on.oom r6 = r4.onn
            com.thinkup.core.common.on.oon r6 = r6.oo0
            int r6 = r6.nn()
            int r6 = r6 * 1000
        L2f:
            long r8 = (long) r6
            goto L3a
        L31:
            com.thinkup.core.common.on.oom r6 = r4.onn
            com.thinkup.core.common.on.oon r6 = r6.oo0
            int r6 = r6.nn()
            goto L2f
        L3a:
            r4.moo = r8
            com.thinkup.core.common.on.oom r6 = r4.onn
            com.thinkup.core.common.on.oon r6 = r6.oo0
            int r6 = r6.o00()
            if (r6 <= 0) goto L52
            com.thinkup.core.common.on.oom r6 = r4.onn
            com.thinkup.core.common.on.oon r6 = r6.oo0
            int r6 = r6.o00()
            int r6 = r6 * 1000
        L50:
            long r8 = (long) r6
            goto L5b
        L52:
            com.thinkup.core.common.on.oom r6 = r4.onn
            com.thinkup.core.common.on.oon r6 = r6.oo0
            int r6 = r6.o00()
            goto L50
        L5b:
            r4.mom = r8
            r0 = 0
            int r6 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r6 <= 0) goto L6d
            long r2 = r4.moo
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 < 0) goto L6d
            long r2 = r2 + r8
            r4.mon = r2
            goto L6f
        L6d:
            r4.mon = r8
        L6f:
            com.thinkup.core.common.on.oom r6 = r4.onn
            com.thinkup.core.common.on.oon r6 = r6.oo0
            int r6 = r6.o0n()
            int r6 = r6 * 1000
            r4.on = r6
            com.thinkup.core.common.on.oom r6 = r4.onn
            com.thinkup.core.common.on.oon r6 = r6.oo0
            int r6 = r6.o()
            r4.mn = r6
            com.thinkup.core.common.on.oom r6 = r4.onn
            com.thinkup.core.common.on.oon r6 = r6.oo0
            int r6 = r6.o0m()
            if (r6 != 0) goto L90
            r5 = r7
        L90:
            r4.nm = r5
            com.thinkup.core.common.on.oom r5 = r4.onn
            int r5 = r5.mm
            r6 = 34
            if (r5 == r6) goto La7
            r6 = 58
            if (r5 == r6) goto La7
            r6 = 2
            if (r5 == r6) goto La7
            r6 = 39
            if (r5 != r6) goto La6
            goto La7
        La6:
            return
        La7:
            r5 = -1
            r4.mn = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.inner.ui.BaseScreenTUView.<init>(android.content.Context, com.thinkup.core.common.on.oom, com.thinkup.core.common.on.ooo, java.lang.String, int, int):void");
    }

    private void omn() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.n = i;
        int i2 = displayMetrics.heightPixels;
        this.o0 = i2;
        this.omm = i;
        this.omn = i2;
    }

    private void onm() {
        destroy();
    }

    private void ono() {
        this.mo = on();
        EndCardView endCardView = new EndCardView(getContext(), this.m00, this.onn);
        endCardView.setSize(this.n, this.o0);
        endCardView.init(false, false, new AnonymousClass1());
        this.o0o = endCardView;
        o0o();
        endCardView.load();
        if (o(this.mo)) {
            nn();
        }
        o0m();
    }

    @Override // com.thinkup.core.common.inner.ui.BaseTUView
    public void b_() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.n = i;
        int i2 = displayMetrics.heightPixels;
        this.o0 = i2;
        this.omm = i;
        this.omn = i2;
        m0();
    }

    @Override // com.thinkup.core.common.inner.ui.BaseTUView
    public void destroy() {
        super.destroy();
        this.om0 = null;
    }

    public void init() {
        o0();
    }

    public final void m(long j) {
        com.thinkup.core.common.inner.ui.component.o oVar = this.oon;
        if (oVar != null) {
            oVar.o(j);
        }
    }

    @Override // com.thinkup.core.common.inner.ui.BaseTUView
    public final void o(oo ooVar) {
        o0 o0Var = this.om0;
        if (o0Var != null) {
            o0Var.m(ooVar);
        }
    }

    public void o0() {
        this.nn = (RelativeLayout) findViewById(o00.o(getContext(), "myoffer_rl_root", "id"));
        this.o0m = (CloseImageView) findViewById(o00.o(getContext(), "myoffer_btn_close_id", "id"));
        this.o0n = (CloseShadeView) findViewById(o00.o(getContext(), "myoffer_btn_close_shade_id", "id"));
        this.o00 = (PanelView) findViewById(o00.o(getContext(), "myoffer_banner_view_id", "id"));
        this.mm0 = (CountDownView) findViewById(o00.o(getContext(), "myoffer_count_down_view_id", "id"));
        this.ooo = (MuteImageView) findViewById(o00.o(getContext(), "myoffer_btn_mute_id", "id"));
        this.oo0 = (ViewGroup) findViewById(o00.o(getContext(), "myoffer_feedback_ll_id", "id"));
        WebProgressBarView webProgressBarView = (WebProgressBarView) findViewById(o00.o(getContext(), "myoffer_player_view_progress_bar_id", "id"));
        this.mmo = webProgressBarView;
        this.oon = new com.thinkup.core.common.inner.ui.component.o(this.onn.oo0, this.mm0, webProgressBarView);
        com.thinkup.core.common.inner.ui.oo.o oVar = new com.thinkup.core.common.inner.ui.oo.o(this.m00, this.onn);
        this.oom = oVar;
        oVar.m(this);
        m(4);
        mn();
        CloseImageView closeImageView = this.o0m;
        if (closeImageView != null) {
            closeImageView.setVisibility(8);
            this.o0m.setOnClickListener(new AnonymousClass2());
        }
        mo();
        mm();
        this.m0 = o(this.mo);
    }

    @Override // com.thinkup.core.common.inner.ui.BaseTUView
    public final void o(boolean z) {
        o0 o0Var = this.om0;
        if (o0Var != null) {
            o0Var.o(z);
        }
    }

    public final void o(long j) {
        com.thinkup.core.common.inner.ui.component.o oVar = this.oon;
        if (oVar != null) {
            oVar.m(j);
        }
    }
}
