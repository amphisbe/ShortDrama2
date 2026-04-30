package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.a6.e;
import com.smartdigimkt.f5.j;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.w6.f;
import com.smartdigimkt.w6.g;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class BaseBannerATView extends BaseATView {
    protected com.smartdigimkt.f5.a C0;
    protected CloseImageView D0;
    private e E0;
    View F0;
    protected com.smartdigimkt.a6.a G0;
    public final String TAG;

    public class a implements com.smartdigimkt.y5.a {
        public a() {
        }

        @Override // com.smartdigimkt.y5.a
        public void a(int i, int i2) {
            BaseBannerATView.this.a(i, i2);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseBannerATView.super.m();
        }
    }

    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            com.smartdigimkt.f5.a aVar;
            if (motionEvent.getAction() == 0 && (aVar = BaseBannerATView.this.C0) != null) {
                aVar.onAdClosed();
                return true;
            }
            return true;
        }
    }

    public BaseBannerATView(Context context) {
        super(context);
        this.TAG = getClass().getSimpleName();
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public int getATViewType() {
        return 4;
    }

    private void a(com.smartdigimkt.v6.a aVar, f fVar) {
        if (aVar != null) {
            if (fVar == null || !fVar.w0()) {
                g gVar = aVar.t;
                if (gVar != null && gVar.e()) {
                    e eVar = new e();
                    this.E0 = eVar;
                    eVar.a(true).a(new a());
                } else {
                    e eVar2 = this.E0;
                    if (eVar2 != null) {
                        eVar2.a(false);
                    }
                }
            }
        }
    }

    private boolean q() {
        if (this.F0 == null) {
            this.F0 = findViewById(h.a(getContext(), "myoffer_guide2click_container", "id"));
        }
        View view = this.F0;
        return view != null && view.getVisibility() == 0;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public void j() {
        com.smartdigimkt.f5.a aVar = this.C0;
        if (aVar != null) {
            aVar.onAdShow(new j());
        }
    }

    public void r() {
        this.D0.setOnTouchListener(new c());
    }

    public void s() {
        a(this.f0.t.i0() < 0 ? 100 : this.f0.t.i0(), new b());
    }

    public BaseBannerATView(Context context, com.smartdigimkt.v6.a aVar, f fVar, com.smartdigimkt.f5.a aVar2) {
        super(context, aVar, fVar);
        this.TAG = getClass().getSimpleName();
        this.C0 = aVar2;
        a(aVar, fVar);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public RelativeLayout.LayoutParams getSpecialNoteViewLayoutParams() {
        int measuredHeight = getMeasuredHeight() - h.a(getContext(), 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.setMargins(0, measuredHeight, 0, 0);
        return layoutParams;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e eVar;
        if (!q() && (eVar = this.E0) != null) {
            return eVar.a(this, motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        e eVar;
        if (!q() && (eVar = this.E0) != null) {
            return eVar.b(this, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (Build.VERSION.SDK_INT >= 24) {
            if (z) {
                a(110);
            } else {
                a(111);
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (Build.VERSION.SDK_INT < 24) {
            if (i == 0) {
                a(110);
            } else {
                a(111);
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            if (z) {
                a(110);
            } else {
                a(111);
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public void a(j jVar) {
        com.smartdigimkt.f5.a aVar = this.C0;
        if (aVar != null) {
            aVar.onAdClick(jVar);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public void a(int i, int i2) {
        super.a(i, i2);
        a((com.smartdigimkt.l5.b) this.D0, true);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public void a(boolean z) {
        com.smartdigimkt.f5.a aVar = this.C0;
        if (aVar != null) {
            aVar.onDeeplinkCallback(z);
        }
    }
}
