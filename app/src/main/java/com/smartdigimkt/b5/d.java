package com.smartdigimkt.b5;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.smartdigimkt.k7.f;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.w6.f;
import com.smartdigimkt.w6.g;
import com.smartdigimkt.w6.l;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class d implements com.smartdigimkt.y4.a {
    protected Context b;
    l c;
    com.smartdigimkt.v6.a d;
    protected boolean e;
    protected com.smartdigimkt.f5.a f;
    boolean g;
    String h;
    protected int i;
    protected int j;
    protected int k;
    JSONArray l;
    protected long m;
    protected boolean n;
    private final String a = d.class.getSimpleName();
    boolean o = false;

    @Override // com.smartdigimkt.y4.a
    public void a(int i, int i2) {
        this.j = i;
        this.k = i2;
    }

    public abstract View b();

    @Override // com.smartdigimkt.y4.a
    public View generateShakeViewContainer() {
        return null;
    }

    @Override // com.smartdigimkt.y4.a
    public long getVideoCurrentPosition() {
        return 0L;
    }

    @Override // com.smartdigimkt.y4.a
    public void pauseVideo() {
    }

    @Override // com.smartdigimkt.y4.a
    public void resumeVideo() {
    }

    @Override // com.smartdigimkt.y4.a
    public void unregisterView() {
    }

    @Override // com.smartdigimkt.y4.a
    public String getAdChoiceIconUrl() {
        l lVar = this.c;
        return lVar != null ? lVar.c() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public int getAdImageHeight() {
        l lVar = this.c;
        if (lVar != null) {
            return lVar.D();
        }
        return 0;
    }

    @Override // com.smartdigimkt.y4.a
    public int getAdImageWidth() {
        l lVar = this.c;
        if (lVar != null) {
            return lVar.F();
        }
        return 0;
    }

    @Override // com.smartdigimkt.y4.a
    public int getAdType() {
        return this.i;
    }

    @Override // com.smartdigimkt.y4.a
    public int getAdVideoHeight() {
        l lVar = this.c;
        if (lVar != null) {
            return lVar.j0();
        }
        return 0;
    }

    @Override // com.smartdigimkt.y4.a
    public int getAdVideoWidth() {
        l lVar = this.c;
        if (lVar != null) {
            return lVar.l0();
        }
        return 0;
    }

    @Override // com.smartdigimkt.y4.a
    public String getAppName() {
        l lVar = this.c;
        return lVar != null ? lVar.z0() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public String getAppVersion() {
        l lVar = this.c;
        return lVar != null ? lVar.h() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public f getBaseAdContent() {
        return this.c;
    }

    @Override // com.smartdigimkt.y4.a
    public String getCallToAction() {
        l lVar = this.c;
        return lVar != null ? lVar.n() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public String getDescription() {
        l lVar = this.c;
        return lVar != null ? lVar.r() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public int getDownloadStatus() {
        l lVar;
        if (this.e || (lVar = this.c) == null) {
            return 0;
        }
        return lVar.g();
    }

    @Override // com.smartdigimkt.y4.a
    public String getFunctionUrl() {
        l lVar = this.c;
        return lVar != null ? lVar.u() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public String getIcon() {
        l lVar = this.c;
        return lVar != null ? lVar.w() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public int getInteractionType() {
        l lVar = this.c;
        if (lVar != null) {
            return lVar.j();
        }
        return 0;
    }

    @Override // com.smartdigimkt.y4.a
    public String getMainImageUrl() {
        l lVar = this.c;
        return lVar != null ? lVar.s() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public String getPermissionUrl() {
        l lVar = this.c;
        return lVar != null ? lVar.W() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public String getPrivacyUrl() {
        l lVar = this.c;
        return lVar != null ? lVar.Z() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public String getPublisher() {
        l lVar = this.c;
        return lVar != null ? lVar.b0() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public String getTitle() {
        l lVar = this.c;
        return lVar != null ? lVar.g0() : "";
    }

    @Override // com.smartdigimkt.y4.a
    public long getVideoDuration() {
        l lVar = this.c;
        if (lVar != null) {
            return lVar.i0();
        }
        return 0L;
    }

    @Override // com.smartdigimkt.y4.a
    public boolean isDownloadApp() {
        l lVar = this.c;
        if (lVar != null) {
            return (TextUtils.isEmpty(lVar.b0()) && TextUtils.isEmpty(this.c.z0()) && TextUtils.isEmpty(this.c.W()) && TextUtils.isEmpty(this.c.Z()) && TextUtils.isEmpty(this.c.u()) && TextUtils.isEmpty(this.c.h())) ? false : true;
        }
        return false;
    }

    @Override // com.smartdigimkt.y4.a
    public boolean isTemplateAd() {
        return this.e;
    }

    @Override // com.smartdigimkt.y4.a
    public void setAutoPlay(String str) {
        this.h = str;
    }

    @Override // com.smartdigimkt.y4.a
    public void setMute(boolean z) {
        this.g = z;
    }

    public d(Context context, l lVar, com.smartdigimkt.v6.a aVar, boolean z) {
        g gVar;
        this.i = 1;
        this.b = context.getApplicationContext();
        this.c = lVar;
        this.d = aVar;
        this.e = z;
        if (aVar != null && (gVar = aVar.t) != null) {
            this.n = gVar.t0() == 0;
        }
        this.i = i.g(this.c, this.d) ? 1 : 2;
    }

    @Override // com.smartdigimkt.y4.a
    public void a(JSONArray jSONArray) {
        this.l = jSONArray;
    }

    @Override // com.smartdigimkt.y4.a
    public void destroy() {
        unregisterView();
        this.f = null;
    }

    @Override // com.smartdigimkt.y4.a
    public void onPause() {
        pauseVideo();
    }

    @Override // com.smartdigimkt.y4.a
    public void onResume() {
        resumeVideo();
    }

    @Override // com.smartdigimkt.y4.a
    public void a(com.smartdigimkt.f5.a aVar) {
        this.f = aVar;
    }

    @Override // com.smartdigimkt.y4.a
    public boolean a(boolean z, boolean z2) {
        if (this.c.I() != 67) {
            return false;
        }
        if (!z2) {
            if (this.o) {
                return false;
            }
            this.o = true;
        }
        return this.c.a(z, z2);
    }

    public com.smartdigimkt.v3.l a() {
        com.smartdigimkt.v3.l lVar = new com.smartdigimkt.v3.l(this.d, "");
        View viewB = b();
        if (viewB != null) {
            lVar.g = viewB.getWidth();
            lVar.h = viewB.getHeight();
            try {
                int[] iArr = new int[2];
                viewB.getLocationOnScreen(iArr);
                lVar.n = iArr[0];
                lVar.o = iArr[1];
            } catch (Throwable unused) {
            }
            lVar.p = f.c.a(viewB);
            long j = this.m;
            if (j > 0) {
                lVar.q = j;
            }
        }
        return lVar;
    }
}
