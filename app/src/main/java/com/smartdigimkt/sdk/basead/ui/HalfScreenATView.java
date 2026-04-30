package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.a6.d;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class HalfScreenATView extends BaseScreenATView {
    public static final String TAG = "HalfScreenATView";
    protected final int A1;
    protected final int B1;
    protected final int C1;
    protected int D1;
    protected View y1;
    protected d z1;

    public class a implements com.smartdigimkt.y5.a {
        public a() {
        }

        @Override // com.smartdigimkt.y5.a
        public void a(int i, int i2) {
            HalfScreenATView.this.a(i, i2);
        }
    }

    public HalfScreenATView(Context context) {
        super(context);
        this.A1 = 1;
        this.B1 = 2;
        this.C1 = 3;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public int getATViewType() {
        return 2;
    }

    public boolean isAttachRoot() {
        return true;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void u() {
    }

    private boolean i0() {
        return this.g0.v0() || this.u1 <= this.v1;
    }

    private boolean j0() {
        return !i.a(this.g0);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void P() {
        BaseEndCardView baseEndCardView;
        PanelView panelView = this.d1;
        if (panelView != null) {
            panelView.notifyHalfScreenEndCardShow();
        }
        BasePlayerView basePlayerViewC = this.r0.c();
        if (this.c1 == null || (baseEndCardView = this.e1) == null || baseEndCardView.getParent() != null || basePlayerViewC == null) {
            return;
        }
        this.c1.addView(this.e1, 1, basePlayerViewC.getLayoutParams());
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public boolean b(int i) {
        if (this.g0.v0()) {
            return false;
        }
        return (i == 7 && this.f0.t.T() == 0) ? false : true;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public void d() {
        int i = this.D1;
        if (i == 1) {
            this.y1 = LayoutInflater.from(getContext()).inflate(h.a(getContext(), "myoffer_half_screen_empty_info", "layout"), this, isAttachRoot());
        } else if (i != 2) {
            this.y1 = LayoutInflater.from(getContext()).inflate(h.a(getContext(), "myoffer_half_screen_horizontal", "layout"), this, isAttachRoot());
        } else {
            this.y1 = LayoutInflater.from(getContext()).inflate(h.a(getContext(), "myoffer_half_screen_vertical", "layout"), this, isAttachRoot());
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public int getPanelViewTypeForShowEndCard() {
        return this.N0;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView, com.smartdigimkt.sdk.basead.ui.BaseATView
    public RelativeLayout.LayoutParams getSpecialNoteViewLayoutParams() {
        RelativeLayout relativeLayout = this.c1;
        if (relativeLayout == null || this.d1 == null) {
            return super.getSpecialNoteViewLayoutParams();
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.d1.getLayoutParams();
        int i = (layoutParams.height * 2) / 3;
        BasePlayerView basePlayerViewC = this.r0.c();
        if (basePlayerViewC != null) {
            i = (((RelativeLayout.LayoutParams) basePlayerViewC.getLayoutParams()).height * 2) / 3;
        } else {
            BaseEndCardView baseEndCardView = this.e1;
            if (baseEndCardView != null) {
                i = (((RelativeLayout.LayoutParams) baseEndCardView.getLayoutParams()).height * 2) / 3;
            }
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        layoutParams3.setMargins(0, i, (this.D1 == 2 && this.D0 == 2) ? layoutParams2.width : 0, 0);
        return layoutParams3;
    }

    public int h0() {
        int i = this.D1;
        if (i != 1) {
            return i != 2 ? 4 : 3;
        }
        return 7;
    }

    public void k0() {
        int i;
        int i2;
        int i3;
        int iA;
        int i4;
        int i5;
        int iA2;
        View viewFindViewById;
        View viewFindViewById2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.d1.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c1.getLayoutParams();
        int i6 = layoutParams2.leftMargin;
        int i7 = layoutParams2.rightMargin;
        int i8 = layoutParams2.topMargin;
        int i9 = layoutParams2.bottomMargin;
        BasePlayerView basePlayerViewC = this.r0.c();
        RelativeLayout.LayoutParams layoutParams3 = basePlayerViewC != null ? (RelativeLayout.LayoutParams) basePlayerViewC.getLayoutParams() : null;
        int iF = h.f(getContext());
        if (iF <= 0) {
            iF = h.a(getContext(), 32.0f);
        }
        int i10 = this.D1;
        if (i10 == 1) {
            if (this.D0 == 2) {
                i2 = (this.F0 - i8) - i9;
                i3 = (int) (i2 * 1.75f);
                iA = h.a(getContext(), 120.0f);
                if (i8 < iF) {
                    layoutParams2.topMargin = (int) (iF * 1.1f);
                }
                layoutParams2.width = i3;
                this.c1.setLayoutParams(layoutParams2);
            } else if (i0()) {
                i3 = (this.E0 - i6) - i7;
                i2 = (int) (i3 / 0.5714286f);
                int i11 = this.F0;
                int i12 = iF * 4;
                if (i11 - i2 < i12) {
                    i2 = i11 - i12;
                }
                iA = h.a(getContext(), 240.0f);
            } else {
                i3 = (this.E0 - i6) - i7;
                i2 = (int) (i3 / 1.032258f);
                iA = h.a(getContext(), 120.0f);
            }
            this.G0 = i3;
            this.H0 = i2;
        } else {
            if (i10 != 2) {
                View viewFindViewById3 = this.d1.findViewById(h.a(getContext(), "myoffer_panel_view_blank", "id"));
                i = viewFindViewById3 != null ? ((RelativeLayout.LayoutParams) viewFindViewById3.getLayoutParams()).topMargin : 0;
                if (this.D0 == 1) {
                    i3 = (this.E0 - i6) - i7;
                    float f = i3;
                    i4 = (int) (f / 1.032258f);
                    this.G0 = i3;
                    int i13 = (int) (f / 2.0f);
                    this.H0 = i13;
                    iA = (i4 - i13) + i;
                } else {
                    if (i8 < iF) {
                        i8 = (int) (iF * 1.1f);
                        layoutParams2.topMargin = i8;
                    }
                    i2 = (this.F0 - i8) - i9;
                    i3 = (int) (i2 * 1.032258f);
                    this.G0 = i3;
                    int i14 = (int) (i3 / 2.0f);
                    this.H0 = i14;
                    iA = (i2 - i14) + i;
                    layoutParams2.width = i3;
                    this.c1.setLayoutParams(layoutParams2);
                }
            } else {
                if (this.D0 != 1) {
                    if (i8 < iF) {
                        i8 = (int) (iF * 1.1f);
                        layoutParams2.topMargin = i8;
                    }
                    i2 = (this.F0 - i8) - i9;
                    i3 = (int) (i2 * 1.6f);
                    if (this.z1 != null && (iA2 = this.E0 - (h.a(getContext(), 116.0f) * 2)) < i3) {
                        i2 = (int) (iA2 / 1.6f);
                        i3 = iA2;
                    }
                    this.H0 = i2;
                    int i15 = (int) (i2 * 0.56f);
                    this.G0 = i15;
                    i5 = i3 - i15;
                    layoutParams2.width = i3;
                    this.c1.setLayoutParams(layoutParams2);
                    iA = i2;
                    layoutParams2.width = i3;
                    layoutParams2.height = i2;
                    this.c1.setLayoutParams(layoutParams2);
                    if (layoutParams3 != null && basePlayerViewC != null) {
                        layoutParams3.width = this.G0;
                        layoutParams3.height = this.H0;
                        basePlayerViewC.setLayoutParams(layoutParams3);
                    }
                    layoutParams.width = i5;
                    layoutParams.height = iA;
                    this.d1.setLayoutParams(layoutParams);
                    if (this.D1 == 2 || this.D0 != 2) {
                        viewFindViewById = findViewById(h.a(getContext(), "myoffer_guide2click_container", "id"));
                        if (viewFindViewById != null && layoutParams3 != null) {
                            viewFindViewById.setLayoutParams(layoutParams3);
                        }
                        viewFindViewById2 = findViewById(h.a(getContext(), "myoffer_guide2click_mask", "id"));
                        if (viewFindViewById2 != null || layoutParams3 == null) {
                        }
                        viewFindViewById2.setLayoutParams(layoutParams3);
                        return;
                    }
                    return;
                }
                View viewFindViewById4 = this.d1.findViewById(h.a(getContext(), "myoffer_panel_view_blank", "id"));
                i = viewFindViewById4 != null ? ((RelativeLayout.LayoutParams) viewFindViewById4.getLayoutParams()).topMargin : 0;
                i3 = (this.E0 - i6) - i7;
                float f2 = i3;
                i4 = (int) (f2 / 0.5714286f);
                int i16 = this.F0;
                int i17 = iF * 4;
                if (i16 - i4 < i17) {
                    i4 = i16 - i17;
                }
                iA = (int) (f2 / 1.8181819f);
                this.G0 = i3;
                this.H0 = (i4 - iA) + i;
            }
            i2 = i4;
        }
        i5 = i3;
        layoutParams2.width = i3;
        layoutParams2.height = i2;
        this.c1.setLayoutParams(layoutParams2);
        if (layoutParams3 != null) {
            layoutParams3.width = this.G0;
            layoutParams3.height = this.H0;
            basePlayerViewC.setLayoutParams(layoutParams3);
        }
        layoutParams.width = i5;
        layoutParams.height = iA;
        this.d1.setLayoutParams(layoutParams);
        if (this.D1 == 2) {
        }
        viewFindViewById = findViewById(h.a(getContext(), "myoffer_guide2click_container", "id"));
        if (viewFindViewById != null) {
            viewFindViewById.setLayoutParams(layoutParams3);
        }
        viewFindViewById2 = findViewById(h.a(getContext(), "myoffer_guide2click_mask", "id"));
        if (viewFindViewById2 != null) {
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void C() {
        super.C();
        this.N0 = h0();
        if (getPanelView() != null) {
            getPanelView().setLayoutType(this.N0);
            if (b(this.N0)) {
                d0();
            } else {
                getPanelView().setVisibility(8);
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void G() {
        super.G();
        try {
            k0();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        d dVar = this.z1;
        if (dVar != null) {
            dVar.a(this.N0).a(new a()).a(getContext(), this.y1);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void K() {
        super.g0();
        super.c(1);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView, com.smartdigimkt.sdk.basead.ui.BaseATView
    public void a() {
        super.a();
        if (!j0() && !this.g0.v0()) {
            if (i0()) {
                this.D1 = 2;
                return;
            } else {
                this.D1 = 3;
                return;
            }
        }
        this.D1 = 1;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void getMaterialRealSize() {
        super.getMaterialRealSize();
        if (this.g0.h0() == 1 && this.g0.l0() > 0 && this.g0.j0() > 0) {
            this.u1 = this.g0.l0();
            this.v1 = this.g0.j0();
        }
    }

    public HalfScreenATView(Context context, com.smartdigimkt.v6.a aVar, f fVar, String str, int i, int i2) {
        super(context, aVar, fVar, str, i, i2);
        this.A1 = 1;
        this.B1 = 2;
        this.C1 = 3;
        setId(h.a(getContext(), "myoffer_half_screen_view_id", "id"));
        if (aVar != null) {
            this.z1 = new d(fVar, aVar.t);
        }
    }
}
