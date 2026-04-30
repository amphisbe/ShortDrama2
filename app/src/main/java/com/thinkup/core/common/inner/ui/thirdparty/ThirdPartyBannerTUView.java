package com.thinkup.core.common.inner.ui.thirdparty;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.common.inner.mixad.om.m;
import com.thinkup.core.common.inner.ui.BaseBannerTUView;
import com.thinkup.core.common.inner.ui.BaseTUView;
import com.thinkup.core.common.inner.ui.CloseImageView;
import com.thinkup.core.common.inner.ui.ScanningAnimButton;
import com.thinkup.core.common.mn.oo.o.o0;
import com.thinkup.core.common.ooo.moo;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ThirdPartyBannerTUView extends BaseBannerTUView implements o0 {
    private LinearLayout m0;
    private TextView mm;
    private ScanningAnimButton mn;
    private TextView mo;
    private RoundImageView n0;
    private View nm;
    private List<Integer> nn;
    private View no;
    private ViewGroup o0;
    private boolean o00;
    private String o0m;
    private com.thinkup.core.common.inner.mixad.om.m o0n;
    private TextView o0o;
    private FrameLayout om;
    private FrameLayout on;
    private com.thinkup.core.common.mn.on.o0 oo;
    private Context oo0;

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.ui.thirdparty.ThirdPartyBannerTUView$1, reason: invalid class name */
    public class AnonymousClass1 implements m.o {
        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(((BaseTUView) ThirdPartyBannerTUView.this).m00.no(), str)) {
                ThirdPartyBannerTUView.this.n0.setImageBitmap(bitmap);
            }
        }
    }

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.ui.thirdparty.ThirdPartyBannerTUView$2, reason: invalid class name */
    public class AnonymousClass2 implements m.o {
        final /* synthetic */ RoundImageView m;
        final /* synthetic */ String o;

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        public AnonymousClass2(String str, RoundImageView roundImageView) {
            this.o = str;
            this.m = roundImageView;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(this.o, str)) {
                this.m.setImageBitmap(bitmap);
            }
        }
    }

    public ThirdPartyBannerTUView(Context context) {
        super(context);
        this.o00 = false;
        this.o0m = "";
        this.oo0 = context;
    }

    private void mo() {
        this.om = (FrameLayout) findViewById(o00.o(getContext(), "myoffer_main_resouce_container", "id"));
        this.on = (FrameLayout) findViewById(o00.o(getContext(), "myoffer_banner_icon_container", "id"));
        this.m0 = (LinearLayout) findViewById(o00.o(getContext(), "ll_title_desc", "id"));
        this.n0 = (RoundImageView) findViewById(o00.o(getContext(), "myoffer_banner_icon", "id"));
        this.mo = (TextView) findViewById(o00.o(getContext(), "myoffer_banner_ad_title", "id"));
        this.mm = (TextView) findViewById(o00.o(getContext(), "myoffer_banner_desc", "id"));
        this.mn = (ScanningAnimButton) findViewById(o00.o(getContext(), "myoffer_banner_ad_install_btn", "id"));
        this.o0o = (TextView) findViewById(o00.o(getContext(), "myoffer_banner_ad_from", "id"));
        CloseImageView closeImageView = (CloseImageView) findViewById(o00.o(getContext(), "myoffer_banner_close", "id"));
        this.m = closeImageView;
        o(this.o0o, this.oo.getAdFrom());
        if (closeImageView != null) {
            if (this.o00) {
                closeImageView.setVisibility(0);
            } else {
                closeImageView.setVisibility(8);
            }
        }
        View adIconView = this.oo.getAdIconView();
        this.no = adIconView;
        if (adIconView != null) {
            if (adIconView.getParent() != null && (this.no.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.no.getParent()).removeView(this.no);
            }
            this.on.removeAllViews();
            this.on.addView(this.no, new FrameLayout.LayoutParams(-1, -1));
        } else if (TextUtils.isEmpty(this.m00.no()) || this.n0 == null) {
            FrameLayout frameLayout = this.on;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        } else {
            this.on.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.on.getLayoutParams();
            this.n0.setRadiusInDip(6);
            this.n0.setNeedRadiu(true);
            com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.m00.no()), layoutParams.width, layoutParams.height, new AnonymousClass1());
        }
        o(this.mo, this.m00.mn());
        String strO00 = this.m00.o00();
        o(this.mn, strO00);
        if (TextUtils.isEmpty(strO00)) {
            ScanningAnimButton scanningAnimButton = this.mn;
            if (scanningAnimButton != null) {
                scanningAnimButton.setVisibility(8);
            }
        } else {
            ScanningAnimButton scanningAnimButton2 = this.mn;
            if (scanningAnimButton2 != null) {
                scanningAnimButton2.setVisibility(0);
            }
        }
        o(this.mm, this.m00.n0());
        if (this.om != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 17;
            this.nm = this.oo.getAdMediaView(this.om);
            String mainImageUrl = this.oo.getMainImageUrl();
            if (this.nm != null) {
                this.om.setVisibility(0);
                if (this.nm.getParent() != null) {
                    ((ViewGroup) this.nm.getParent()).removeView(this.nm);
                }
                this.om.addView(this.nm, layoutParams2);
            } else if (TextUtils.isEmpty(mainImageUrl)) {
                this.om.setVisibility(8);
            } else {
                this.om.setVisibility(0);
                RoundImageView roundImageView = new RoundImageView(getContext());
                this.om.addView(roundImageView, layoutParams2);
                com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, mainImageUrl), new AnonymousClass2(mainImageUrl, roundImageView));
            }
        }
        View adLogoView = this.oo.getAdLogoView();
        com.thinkup.core.common.inner.ui.oo.o oVar = new com.thinkup.core.common.inner.ui.oo.o(this.m00, this.onn);
        this.n = oVar;
        oVar.o(adLogoView);
        this.n.m(this);
    }

    private void on() {
        String str;
        this.o0 = new FrameLayout(this.oo0);
        String str2 = this.o0m;
        str2.getClass();
        switch (str2) {
            case "300x250":
                str = "myoffer_banner_native_ad_layout_300x250";
                break;
            case "320x90":
                com.thinkup.core.common.mn.on.o0 o0Var = this.oo;
                if (o0Var.getAdMediaView(this) != null || !TextUtils.isEmpty(o0Var.getMainImageUrl())) {
                    str = "myoffer_banner_native_ad_layout_320x90";
                    break;
                } else {
                    str = "myoffer_banner_native_ad_layout_no_main_res_320x90";
                    break;
                }
                break;
            case "728x90":
                str = "myoffer_banner_native_ad_layout_728x90";
                break;
            default:
                str = "myoffer_banner_native_ad_layout_320x50";
                break;
        }
        this.o0.addView((ViewGroup) LayoutInflater.from(this.oo0).inflate(o00.o(getContext(), str, "layout"), (ViewGroup) this, false));
        addView(this.o0);
    }

    @Override // com.thinkup.core.common.inner.ui.BaseTUView
    public final void o() {
    }

    private void m(View view) {
        if (view != null) {
            this.m0n.add(view);
        }
    }

    private void mm() {
        ArrayList arrayList = new ArrayList();
        if (this.on != null) {
            arrayList.add(this.om);
        }
        FrameLayout frameLayout = this.on;
        if (frameLayout != null) {
            arrayList.add(frameLayout);
        }
        this.o0n = new m.o().o(arrayList).o(this.mo).m(this.mm).n(this.mn).o();
    }

    private boolean mn() {
        return this.oo.isNativeExpress();
    }

    private void o0() {
        this.o00 = this.oo.o0o();
        this.nn = new ArrayList();
        if (!this.oo.isNativeExpress()) {
            for (int i : this.oo.mo()) {
                this.nn.add(Integer.valueOf(i));
            }
        }
        this.o0m = this.oo.nn();
    }

    private void om() {
        int iO;
        int iO2;
        this.o0 = (ViewGroup) LayoutInflater.from(this.oo0).inflate(o00.o(getContext(), "myoffer_banner_ad_layout_template", "layout"), (ViewGroup) this, false);
        iO = o00.o(getContext(), 320.0f);
        iO2 = o00.o(getContext(), 50.0f);
        String str = this.o0m;
        str.getClass();
        switch (str) {
            case "300x250":
                iO = o00.o(getContext(), 300.0f);
                iO2 = o00.o(getContext(), 250.0f);
                break;
            case "320x50":
                iO = o00.o(getContext(), 320.0f);
                iO2 = o00.o(getContext(), 50.0f);
                break;
            case "320x90":
                iO = o00.o(getContext(), 320.0f);
                iO2 = o00.o(getContext(), 90.0f);
                break;
            case "728x90":
                iO = o00.o(getContext(), 720.0f);
                iO2 = o00.o(getContext(), 90.0f);
                break;
        }
        this.o0.setLayoutParams(new ViewGroup.LayoutParams(Math.min(iO, getResources().getDisplayMetrics().widthPixels), iO2));
        addView(this.o0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0055  */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void oo() {
        /*
            Method dump skipped, instruction units count: 1338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.inner.ui.thirdparty.ThirdPartyBannerTUView.oo():void");
    }

    @Override // com.thinkup.core.common.mn.oo.o.o0
    public void destroyNativeAd() {
        com.thinkup.core.common.mn.on.o0 o0Var = this.oo;
        if (o0Var != null) {
            o0Var.clear(this.o0);
            this.oo.destroy();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.thinkup.core.common.inner.mixad.om.m mVar = this.o0n;
        if (mVar != null) {
            mVar.o(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getClickedArea() {
        com.thinkup.core.common.inner.mixad.om.m mVar = this.o0n;
        return mVar != null ? mVar.o() : com.thinkup.core.common.inner.mixad.om.m.o;
    }

    private int m(Context context) {
        float f;
        String str = this.o0m;
        str.getClass();
        f = 50.0f;
        switch (str) {
            case "300x250":
                f = 250.0f;
                break;
            case "320x90":
            case "728x90":
                f = 90.0f;
                break;
        }
        return o00.o(context, f);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void m0() {
        FrameLayout frameLayout = (FrameLayout) findViewById(o00.o(getContext(), "myoffer_banner_template_view", "id"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        View adMediaView = this.oo.getAdMediaView(frameLayout);
        this.nm = adMediaView;
        if (adMediaView != null) {
            if (adMediaView.getParent() != null) {
                ((ViewGroup) this.nm.getParent()).removeView(this.nm);
            }
            frameLayout.addView(this.nm, layoutParams);
        }
        CloseImageView closeImageView = (CloseImageView) findViewById(o00.o(getContext(), "myoffer_banner_close", "id"));
        this.m = closeImageView;
        if (closeImageView != null) {
            if (this.o00) {
                closeImageView.setVisibility(0);
            } else {
                closeImageView.setVisibility(8);
            }
        }
    }

    private static void o(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01bc  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ThirdPartyBannerTUView(android.content.Context r17, com.thinkup.core.api.BaseAd r18, com.thinkup.core.common.on.oom r19, com.thinkup.core.common.on.ooo<?> r20, com.thinkup.core.common.inner.oo.o r21) {
        /*
            Method dump skipped, instruction units count: 1492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.inner.ui.thirdparty.ThirdPartyBannerTUView.<init>(android.content.Context, com.thinkup.core.api.BaseAd, com.thinkup.core.common.on.oom, com.thinkup.core.common.on.ooo, com.thinkup.core.common.inner.oo.o):void");
    }

    private void o(View view) {
        RoundImageView roundImageView;
        int i = this.onn.mm;
        FrameLayout.LayoutParams layoutParamsO = com.thinkup.core.common.inner.mixad.om.o.o(i, o(32.0f), o(8.0f));
        com.thinkup.core.basead.m.o0 o0Var = new com.thinkup.core.basead.m.o0();
        int[] iArrMo = this.oo.mo();
        if (iArrMo == null) {
            m((View) this);
        } else {
            for (int i2 : iArrMo) {
                if (i2 == 1) {
                    View view2 = this.no;
                    if (view2 != null) {
                        m(view2);
                        o0Var.m(this.no);
                    } else if (!TextUtils.isEmpty(this.oo.getIconImageUrl()) && (roundImageView = this.n0) != null) {
                        m(roundImageView);
                        o0Var.m(this.n0);
                    }
                    m(this.nm);
                    View view3 = this.nm;
                    if (view3 != null) {
                        o0Var.n(view3);
                    }
                } else if (i2 == 2) {
                    m(this.mo);
                    o0Var.o(this.mo);
                } else if (i2 == 3) {
                    m(this.mm);
                    o0Var.o0(this.mm);
                } else if (i2 == 4) {
                    m(this.mn);
                    o0Var.oo(this.mn);
                } else if (i2 == 5) {
                    m((View) this);
                }
            }
        }
        CloseImageView closeImageView = this.m;
        if (closeImageView != null) {
            o0Var.mo(closeImageView);
        }
        if (this.n != null && i == 34) {
            o0Var.om(this.o0o);
            this.n.o(this.oo, o0Var, false);
        }
        com.thinkup.core.common.mn.on.o0 o0Var2 = this.oo;
        if (o0Var2 != null) {
            o0Var2.registerListener(view, this.m0n, layoutParamsO, o0Var);
        }
    }

    private int o(float f) {
        return o00.o(getContext(), f);
    }

    private static boolean o(float f, float f2, View view) {
        if (view == null) {
            return false;
        }
        float x = view.getX();
        float y = view.getY();
        return f >= x && f <= ((float) view.getWidth()) + x && f2 >= y && f2 <= ((float) view.getHeight()) + y;
    }

    private void o(BaseAd baseAd) {
        float f;
        float f2;
        ViewGroup.LayoutParams layoutParams;
        if (this.o0 == null) {
            return;
        }
        Context context = getContext();
        String str = this.o0m;
        str.getClass();
        f = 320.0f;
        switch (str) {
            case "300x250":
                f = 300.0f;
                break;
            case "728x90":
                f = 728.0f;
                break;
        }
        int iO = o00.o(context, f);
        String str2 = this.o0m;
        str2.getClass();
        f2 = 50.0f;
        switch (str2) {
            case "300x250":
                f2 = 250.0f;
                break;
            case "320x90":
            case "728x90":
                f2 = 90.0f;
                break;
        }
        int iO2 = o00.o(context, f2);
        int i = getResources().getDisplayMetrics().widthPixels;
        if (iO > i) {
            iO = i;
        }
        ViewGroup customAdContainer = baseAd != null ? baseAd.getCustomAdContainer() : null;
        if (customAdContainer != null) {
            ViewGroup.LayoutParams layoutParams2 = customAdContainer.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(iO, iO2);
            } else {
                layoutParams2.width = iO;
                layoutParams2.height = iO2;
            }
            customAdContainer.setLayoutParams(layoutParams2);
            removeAllViews();
            if (customAdContainer instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iO, iO2);
                layoutParams3.gravity = 17;
                layoutParams = layoutParams3;
            } else {
                layoutParams = new ViewGroup.LayoutParams(iO, iO2);
            }
            this.o0.setLayoutParams(layoutParams);
            moo.o((View) customAdContainer);
            customAdContainer.addView(this.o0);
            if (customAdContainer.getParent() != null) {
                ((ViewGroup) customAdContainer.getParent()).removeView(customAdContainer);
            }
            addView(customAdContainer);
        }
        o(this.o0);
    }

    private int o(Context context) {
        float f;
        String str = this.o0m;
        str.getClass();
        f = 320.0f;
        switch (str) {
            case "300x250":
                f = 300.0f;
                break;
            case "728x90":
                f = 728.0f;
                break;
        }
        return o00.o(context, f);
    }
}
