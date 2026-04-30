package com.smartdigimkt.b5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.basead.ui.BaseMediaATView;
import com.smartdigimkt.sdk.basead.ui.MediaATView;
import com.smartdigimkt.sdk.basead.ui.MraidMediaView;
import com.smartdigimkt.sdk.basead.ui.OwnNativeATView;
import com.smartdigimkt.w6.l;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class c extends com.smartdigimkt.b5.a {
    BaseMediaATView H;
    List<View> I;

    public class a extends AbstractC0713c {
        final /* synthetic */ SDMNativeAdMediaViewListener a;

        public a(SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
            this.a = sDMNativeAdMediaViewListener;
        }

        @Override // com.smartdigimkt.b5.c.AbstractC0713c
        public void a() {
            com.smartdigimkt.f5.a aVar = c.this.f;
            if (aVar != null) {
                aVar.onAdClosed();
            }
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
        public void onProgressUpdate(long j, long j2) {
            SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.a;
            if (sDMNativeAdMediaViewListener != null) {
                sDMNativeAdMediaViewListener.onProgressUpdate(j, j2);
            }
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
        public void onVideoAdComplete() {
            SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.a;
            if (sDMNativeAdMediaViewListener != null) {
                sDMNativeAdMediaViewListener.onVideoAdComplete();
            }
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
        public void onVideoAdStartPlay(long j) {
            SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.a;
            if (sDMNativeAdMediaViewListener != null) {
                sDMNativeAdMediaViewListener.onVideoAdStartPlay(j);
            }
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
        public void onVideoError(String str, String str2) {
            SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.a;
            if (sDMNativeAdMediaViewListener != null) {
                sDMNativeAdMediaViewListener.onVideoError(str, str2);
            }
        }
    }

    public class b implements MraidMediaView.b {
        @Override // com.smartdigimkt.sdk.basead.ui.MraidMediaView.b
        public void a(String str) {
            l lVar = c.this.c;
            if (lVar != null) {
                lVar.h(str);
            }
            c cVar = c.this;
            cVar.a(cVar.H, 1, 13);
        }

        public b() {
        }

        @Override // com.smartdigimkt.sdk.basead.ui.MraidMediaView.b
        public void a() {
            c cVar = c.this;
            OwnNativeATView ownNativeATView = cVar.s;
            if (ownNativeATView != null) {
                cVar.a(ownNativeATView);
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.b5.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0713c implements SDMNativeAdMediaViewListener {
        public abstract void a();
    }

    @Override // com.smartdigimkt.y4.a
    public ViewGroup getCustomAdContainer() {
        return null;
    }

    private int i() {
        int iZ0 = this.d.t.z0();
        if (iZ0 > 0) {
            return iZ0;
        }
        JSONArray jSONArray = this.l;
        if (jSONArray == null) {
            return 6;
        }
        try {
            int iOptInt = this.l.optInt(new Random().nextInt(jSONArray.length()));
            if (iOptInt <= 0) {
                return 6;
            }
            this.l.toString();
            return iOptInt;
        } catch (Throwable unused) {
            return 6;
        }
    }

    @Override // com.smartdigimkt.b5.a, com.smartdigimkt.b5.d
    public View b() {
        return this.c.v0() ? this.H : super.b();
    }

    @Override // com.smartdigimkt.b5.a
    public void c() {
        BaseMediaATView baseMediaATView = this.H;
        if (baseMediaATView != null) {
            baseMediaATView.changeCloseViewSizeAfterClick();
        }
    }

    @Override // com.smartdigimkt.b5.a
    public View d() {
        OwnNativeATView ownNativeATView = this.s;
        BaseMediaATView baseMediaATView = this.H;
        if (baseMediaATView == null || baseMediaATView.getMonitorClickView() == null) {
            return ownNativeATView;
        }
        View monitorClickView = this.H.getMonitorClickView();
        this.t = new WeakReference<>(monitorClickView);
        return monitorClickView;
    }

    @Override // com.smartdigimkt.b5.a
    public List<View> f() {
        return this.I;
    }

    public c(Context context, l lVar, com.smartdigimkt.v6.a aVar, boolean z) {
        super(context, lVar, aVar, z);
    }

    @Override // com.smartdigimkt.b5.a, com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void destroy() {
        super.destroy();
        BaseMediaATView baseMediaATView = this.H;
        if (baseMediaATView != null) {
            baseMediaATView.destroy();
        }
    }

    @Override // com.smartdigimkt.y4.a
    public View getMediaView(Context context, SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        if (!isTemplateAd()) {
            return null;
        }
        if (this.s == null) {
            this.s = e();
        }
        a aVar = new a(sDMNativeAdMediaViewListener);
        l lVar = this.c;
        if (lVar != null && lVar.v0()) {
            MraidMediaView mraidMediaView = new MraidMediaView(context, this.c, this.d, aVar, this.E);
            this.H = mraidMediaView;
            mraidMediaView.setMraidWebViewListener(new b());
        } else {
            this.H = new MediaATView(context, this.c, this.d, aVar);
        }
        int i = i();
        this.d.t.f0(i);
        this.H.init(this.j, this.k, i);
        ViewParent viewParent = this.H;
        if (viewParent instanceof com.smartdigimkt.l5.a) {
            a((com.smartdigimkt.l5.a) viewParent, sDMNativeAdMediaViewListener);
        }
        this.s.addView(this.H, new FrameLayout.LayoutParams(this.H.getMediaViewWidth(), this.H.getMediaViewHeight()));
        this.I = this.H.getContainerClickViews();
        registerAdView(this.s, this.H.getClickViews(), null, null, null);
        return this.s;
    }

    @Override // com.smartdigimkt.b5.a
    public void h() {
        super.h();
        if (this.g && this.c.v0()) {
            BaseMediaATView baseMediaATView = this.H;
            if (baseMediaATView instanceof MraidMediaView) {
                ((MraidMediaView) baseMediaATView).fireAudioVolumeChange(this.g);
            }
        }
    }
}
