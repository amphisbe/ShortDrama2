package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.google.android.exoplayer2.util.Util;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.exoplayer2.ui.l丨liiI1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class lliiI1 extends FrameLayout implements SubtitleView.IL1Iii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float f6101IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public List f6102L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f26282LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public CaptionStyleCompat f6103LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final com.google.android.exoplayer2.ui.ILil f6104ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f6105lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final WebView f6106;

    public lliiI1(Context context) {
        this(context, null);
    }

    public static int ILil(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m5405IL(CaptionStyleCompat captionStyleCompat) {
        int i = captionStyleCompat.edgeType;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "unset" : Util.formatInvariant("-0.05em -0.05em 0.15em %s", iILLL1.ILil(captionStyleCompat.edgeColor)) : Util.formatInvariant("0.06em 0.08em 0.15em %s", iILLL1.ILil(captionStyleCompat.edgeColor)) : Util.formatInvariant("0.1em 0.12em 0.15em %s", iILLL1.ILil(captionStyleCompat.edgeColor)) : Util.formatInvariant("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", iILLL1.ILil(captionStyleCompat.edgeColor));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m5406IiL(Cue cue) {
        float f = cue.shearDegrees;
        if (f == 0.0f) {
            return "";
        }
        int i = cue.verticalType;
        return Util.formatInvariant("%s(%.2fdeg)", (i == 2 || i == 1) ? "skewY" : "skewX", Float.valueOf(f));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m5407lLi1LL(int i) {
        return i != 1 ? i != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.google.android.exoplayer", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.l丨liiI1$IL1Iii */
    public class IL1Iii extends WebView {
        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent me) {
            DetectTouchUtils.viewOnTouch("com.google.android.exoplayer", this, me);
            return super.dispatchTouchEvent(me);
        }

        @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (1 == 0) {
                setMeasuredDimension(0, 0);
            } else {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            }
        }

        public IL1Iii(lliiI1 lliii1, Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.l丨liiI1$ILil */
    public static /* synthetic */ class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f26283IL1Iii;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f26283IL1Iii = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26283IL1Iii[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26283IL1Iii[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public lliiI1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6102L11 = Collections.EMPTY_LIST;
        this.f6103LlIl = CaptionStyleCompat.DEFAULT;
        this.f6101IIiI = 0.0533f;
        this.f6105lliiI1 = 0;
        this.f26282LLL = 0.08f;
        com.google.android.exoplayer2.ui.ILil iLil = new com.google.android.exoplayer2.ui.ILil(context, attributeSet);
        this.f6104ill = iLil;
        IL1Iii iL1Iii = new IL1Iii(this, context, attributeSet);
        this.f6106 = iL1Iii;
        iL1Iii.setBackgroundColor(0);
        addView(iLil);
        addView(iL1Iii);
    }

    public static String I1I(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = ILil.f26283IL1Iii[alignment.ordinal()];
        return i != 1 ? i != 2 ? "center" : "end" : "start";
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.IL1Iii
    public void IL1Iii(List list, CaptionStyleCompat captionStyleCompat, float f, int i, float f2) {
        this.f6103LlIl = captionStyleCompat;
        this.f6101IIiI = f;
        this.f6105lliiI1 = i;
        this.f26282LLL = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Cue cue = (Cue) list.get(i2);
            if (cue.bitmap != null) {
                arrayList.add(cue);
            } else {
                arrayList2.add(cue);
            }
        }
        if (!this.f6102L11.isEmpty() || !arrayList2.isEmpty()) {
            this.f6102L11 = arrayList2;
            m5408L11I();
        }
        this.f6104ill.IL1Iii(arrayList, captionStyleCompat, f, i, f2);
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x024f  */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m5408L11I() {
        /*
            Method dump skipped, instruction units count: 720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.lliiI1.m5408L11I():void");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m5409iILLL1() {
        this.f6106.destroy();
    }

    public final String Ilil(int i, float f) {
        float fM5447lLi1LL = AbstractC0376.m5447lLi1LL(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (fM5447lLi1LL == -3.4028235E38f) {
            return "unset";
        }
        return Util.formatInvariant("%.2fpx", Float.valueOf(fM5447lLi1LL / getContext().getResources().getDisplayMetrics().density));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && !this.f6102L11.isEmpty()) {
            m5408L11I();
        }
    }
}
