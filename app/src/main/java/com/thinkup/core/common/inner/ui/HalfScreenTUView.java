package com.thinkup.core.common.inner.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o00;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class HalfScreenTUView extends BaseScreenTUView {
    public static final String TAG = "HalfScreenTUView";
    protected final int mm0;
    protected int mmo;
    protected final int mom;
    protected final int mon;
    protected View moo;

    public HalfScreenTUView(Context context) {
        super(context);
        this.mom = 1;
        this.mon = 2;
        this.mm0 = 3;
    }

    public boolean isAttachRoot() {
        return true;
    }

    @Override // com.thinkup.core.common.inner.ui.BaseTUView
    public void o() {
        int i = this.mmo;
        if (i == 1) {
            this.moo = LayoutInflater.from(getContext()).inflate(o00.o(getContext(), "myoffer_half_screen_empty_info", "layout"), this, isAttachRoot());
        } else if (i != 2) {
            this.moo = LayoutInflater.from(getContext()).inflate(o00.o(getContext(), "myoffer_half_screen_horizontal", "layout"), this, isAttachRoot());
        } else {
            this.moo = LayoutInflater.from(getContext()).inflate(o00.o(getContext(), "myoffer_half_screen_vertical", "layout"), this, isAttachRoot());
        }
    }

    private boolean omm() {
        return this.omm <= this.omn;
    }

    private boolean omn() {
        return !com.thinkup.core.common.inner.o.o.o(this.m00);
    }

    private int omo() {
        int i = this.mmo;
        if (i != 1) {
            return i != 2 ? 4 : 3;
        }
        return 7;
    }

    private void on0() {
        int i;
        int i2;
        int i3;
        int iO;
        int i4;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o00.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.nn.getLayoutParams();
        int i5 = layoutParams2.leftMargin;
        int i6 = layoutParams2.rightMargin;
        int i7 = layoutParams2.topMargin;
        int i8 = layoutParams2.bottomMargin;
        View viewFindViewById = findViewById(o00.o(getContext(), "myoffer_player_view_id", "id"));
        RelativeLayout.LayoutParams layoutParams3 = viewFindViewById != null ? (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams() : null;
        int iM = o00.m(getContext());
        if (iM <= 0) {
            iM = o00.o(getContext(), 32.0f);
        }
        int i9 = this.mmo;
        if (i9 == 1) {
            if (this.m == 2) {
                i2 = (this.o0 - i7) - i8;
                i3 = (int) (i2 * 1.75f);
                iO = o00.o(getContext(), 120.0f);
                if (i7 < iM) {
                    layoutParams2.topMargin = (int) (iM * 1.1f);
                }
                layoutParams2.width = i3;
                this.nn.setLayoutParams(layoutParams2);
            } else if (omm()) {
                i3 = (this.n - i5) - i6;
                i2 = (int) (i3 / 0.5714286f);
                int i10 = this.o0;
                int i11 = iM * 4;
                if (i10 - i2 < i11) {
                    i2 = i10 - i11;
                }
                iO = o00.o(getContext(), 240.0f);
            } else {
                i3 = (this.n - i5) - i6;
                i2 = (int) (i3 / 1.032258f);
                iO = o00.o(getContext(), 120.0f);
            }
            this.oo = i3;
            this.om = i2;
        } else {
            if (i9 != 2) {
                View viewFindViewById2 = this.o00.findViewById(o00.o(getContext(), "myoffer_panel_view_blank", "id"));
                i = viewFindViewById2 != null ? ((RelativeLayout.LayoutParams) viewFindViewById2.getLayoutParams()).topMargin : 0;
                if (this.m == 1) {
                    i3 = (this.n - i5) - i6;
                    i2 = (int) (i3 / 1.032258f);
                    this.oo = i3;
                    int i12 = (int) (i3 / 2.0f);
                    this.om = i12;
                    iO = (i2 - i12) + i;
                } else {
                    if (i7 < iM) {
                        i7 = (int) (iM * 1.1f);
                        layoutParams2.topMargin = i7;
                    }
                    i2 = (this.o0 - i7) - i8;
                    i3 = (int) (i2 * 1.032258f);
                    this.oo = i3;
                    int i13 = (int) (i3 / 2.0f);
                    this.om = i13;
                    iO = (i2 - i13) + i;
                    layoutParams2.width = i3;
                    this.nn.setLayoutParams(layoutParams2);
                }
            } else {
                if (this.m != 1) {
                    if (i7 < iM) {
                        i7 = (int) (iM * 1.1f);
                        layoutParams2.topMargin = i7;
                    }
                    i2 = (this.o0 - i7) - i8;
                    i3 = (int) (i2 * 1.6f);
                    this.om = i2;
                    int i14 = (int) (i2 * 0.56f);
                    this.oo = i14;
                    i4 = i3 - i14;
                    layoutParams2.width = i3;
                    this.nn.setLayoutParams(layoutParams2);
                    iO = i2;
                    layoutParams2.width = i3;
                    layoutParams2.height = i2;
                    this.nn.setLayoutParams(layoutParams2);
                    if (layoutParams3 != null && viewFindViewById != null) {
                        layoutParams3.width = this.oo;
                        layoutParams3.height = this.om;
                        viewFindViewById.setLayoutParams(layoutParams3);
                    }
                    layoutParams.width = i4;
                    layoutParams.height = iO;
                    this.o00.setLayoutParams(layoutParams);
                }
                View viewFindViewById3 = this.o00.findViewById(o00.o(getContext(), "myoffer_panel_view_blank", "id"));
                i = viewFindViewById3 != null ? ((RelativeLayout.LayoutParams) viewFindViewById3.getLayoutParams()).topMargin : 0;
                i3 = (this.n - i5) - i6;
                float f = i3;
                int i15 = (int) (f / 0.5714286f);
                int i16 = this.o0;
                int i17 = iM * 4;
                if (i16 - i15 < i17) {
                    i15 = i16 - i17;
                }
                iO = (int) (f / 1.8181819f);
                this.oo = i3;
                this.om = (i15 - iO) + i;
                i2 = i15;
            }
        }
        i4 = i3;
        layoutParams2.width = i3;
        layoutParams2.height = i2;
        this.nn.setLayoutParams(layoutParams2);
        if (layoutParams3 != null) {
            layoutParams3.width = this.oo;
            layoutParams3.height = this.om;
            viewFindViewById.setLayoutParams(layoutParams3);
        }
        layoutParams.width = i4;
        layoutParams.height = iO;
        this.o00.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0192 A[ADDED_TO_REGION] */
    @Override // com.thinkup.core.common.inner.ui.BaseScreenTUView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o0() {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.inner.ui.HalfScreenTUView.o0():void");
    }

    @Override // com.thinkup.core.common.inner.ui.BaseScreenTUView
    public final int on() {
        return this.mo;
    }

    @Override // com.thinkup.core.common.inner.ui.BaseScreenTUView, com.thinkup.core.common.inner.ui.BaseTUView
    public final void b_() {
        super.b_();
        if (!com.thinkup.core.common.inner.o.o.o(this.m00)) {
            this.mmo = 1;
        } else if (omm()) {
            this.mmo = 2;
        } else {
            this.mmo = 3;
        }
    }

    @Override // com.thinkup.core.common.inner.ui.BaseScreenTUView
    public void m0() {
        super.m0();
        if (this.m00.ooo() == 1 && this.m00.m0o() > 0 && this.m00.m0m() > 0) {
            this.omm = this.m00.m0o();
            this.omn = this.m00.m0m();
        }
    }

    @Override // com.thinkup.core.common.inner.ui.BaseScreenTUView
    public void mm() {
        int i;
        super.mm();
        int i2 = this.mmo;
        if (i2 != 1) {
            if (i2 != 2) {
                i = 4;
            } else {
                i = 3;
            }
        } else {
            i = 7;
        }
        this.mo = i;
        if (oo0() != null) {
            oo0().setLayoutType(this.mo);
            if (o(this.mo)) {
                nn();
            } else {
                oo0().setVisibility(8);
            }
        }
    }

    @Override // com.thinkup.core.common.inner.ui.BaseScreenTUView
    public final void n0() {
        super.no();
    }

    @Override // com.thinkup.core.common.inner.ui.BaseScreenTUView
    public void o0o() {
        BaseEndCardView baseEndCardView;
        View viewFindViewById = findViewById(o00.o(getContext(), "myoffer_player_view_id", "id"));
        if (this.nn != null && (baseEndCardView = this.o0o) != null && baseEndCardView.getParent() == null && viewFindViewById != null) {
            this.nn.addView(this.o0o, 1, viewFindViewById.getLayoutParams());
        }
    }

    public HalfScreenTUView(Context context, oom oomVar, ooo oooVar, String str, int i, int i2) {
        super(context, oomVar, oooVar, str, i, i2);
        this.mom = 1;
        this.mon = 2;
        this.mm0 = 3;
        setId(o00.o(getContext(), "myoffer_half_screen_view_id", "id"));
    }

    @Override // com.thinkup.core.common.inner.ui.BaseScreenTUView
    public boolean o(int i) {
        if (this.m00.oo()) {
            return false;
        }
        return (i == 7 && this.onn.oo0.o0o() == 0) ? false : true;
    }
}
