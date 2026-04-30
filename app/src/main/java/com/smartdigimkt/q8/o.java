package com.smartdigimkt.q8;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMAd;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeAdListener;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.api.format.SDMWinInfo;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class o implements SDMNativeAd {
    com.smartdigimkt.y4.f Y;
    com.smartdigimkt.y4.a Z;
    private WeakReference<View> f0;
    private final d X = new com.smartdigimkt.q8.a();
    boolean e0 = false;

    public class a implements SDMNativeAdMediaViewListener {
        final /* synthetic */ SDMNativeAdMediaViewListener a;

        public a(SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
            this.a = sDMNativeAdMediaViewListener;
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

    public class b implements com.smartdigimkt.f5.h {
        final /* synthetic */ SDMNativeAdListener a;

        public b(SDMNativeAdListener sDMNativeAdListener) {
            this.a = sDMNativeAdListener;
        }

        @Override // com.smartdigimkt.f5.h
        public void a(int i) {
            if (o.this.Y.g() != null && o.this.Y.g().O() == 2 && (o.this.Y.g() instanceof com.smartdigimkt.w6.l)) {
                com.smartdigimkt.i7.d.a(o.this.Y.f(), ((com.smartdigimkt.w6.l) o.this.Y.g()).I0(), o.this.Y.g().L(), i);
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onAdClick(com.smartdigimkt.f5.j jVar) {
            o.this.a("click", "success", "");
            if (o.this.Z.getBaseAdContent().I() == 67) {
                if (o.this.Z.a(true, false)) {
                    com.smartdigimkt.q6.c.a(com.smartdigimkt.m6.b.p().k()).a(o.this.Z.getBaseAdContent().L(), 1, 0);
                }
                if (o.this.Z.a(false, false)) {
                    com.smartdigimkt.q6.b.a(com.smartdigimkt.m6.b.p().k()).a(o.this.Z.getBaseAdContent().L(), 1, 0);
                }
            }
            SDMNativeAdListener sDMNativeAdListener = this.a;
            if (sDMNativeAdListener != null) {
                sDMNativeAdListener.onAdClick();
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onAdClosed() {
            o.this.a("close", "success", "");
            SDMNativeAdListener sDMNativeAdListener = this.a;
            if (sDMNativeAdListener != null) {
                sDMNativeAdListener.onAdClosed();
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onAdShow(com.smartdigimkt.f5.j jVar) {
            o.this.a("impression", "success", "");
            if (o.this.Y.g().I() == 67) {
                if (o.this.Z.a(true, true)) {
                    com.smartdigimkt.q6.c.a(com.smartdigimkt.m6.b.p().k()).a(o.this.Z.getBaseAdContent().L(), 0, 1);
                }
                if (o.this.Z.a(false, true)) {
                    com.smartdigimkt.q6.b.a(com.smartdigimkt.m6.b.p().k()).a(o.this.Z.getBaseAdContent().L(), 0, 1);
                }
            }
            SDMNativeAdListener sDMNativeAdListener = this.a;
            if (sDMNativeAdListener != null) {
                sDMNativeAdListener.onAdShow();
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onDeeplinkCallback(boolean z) {
            o.this.a(a.r.j, z ? "success" : a.r.o, "");
            SDMNativeAdListener sDMNativeAdListener = this.a;
            if (sDMNativeAdListener != null) {
                sDMNativeAdListener.onDeeplinkCallback(z);
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onShowFailed(com.smartdigimkt.v3.h hVar) {
            String strB = hVar != null ? hVar.b() : "";
            o.this.a(a.r.l, a.r.o, hVar != null ? hVar.c() : "", new com.smartdigimkt.v7.a(hVar != null ? hVar.a() : "", strB));
            SDMNativeAdListener sDMNativeAdListener = this.a;
            if (sDMNativeAdListener != null) {
                if (hVar != null) {
                    sDMNativeAdListener.onShowFailed(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l, hVar.b()));
                } else {
                    sDMNativeAdListener.onShowFailed(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.smartdigimkt.y4.c r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = ""
            r1 = 0
            if (r6 == 0) goto L14
            com.smartdigimkt.v6.a r2 = r6.h()
            if (r2 == 0) goto Le
            java.lang.String r3 = r2.a
            goto Lf
        Le:
            r3 = r0
        Lf:
            if (r2 == 0) goto L15
            int r2 = r2.b
            goto L16
        L14:
            r3 = r0
        L15:
            r2 = r1
        L16:
            java.lang.String r4 = "isready"
            if (r7 == 0) goto L2b
            java.lang.String r7 = java.lang.String.valueOf(r2)
            java.lang.String r7 = com.smartdigimkt.n8.f.a(r7)
            r1 = 1
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.smartdigimkt.n8.n.a(r3, r7, r4, r1, r0)
            goto L3a
        L2b:
            java.lang.String r7 = java.lang.String.valueOf(r2)
            java.lang.String r7 = com.smartdigimkt.n8.f.a(r7)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.smartdigimkt.n8.n.a(r3, r7, r4, r1, r0)
        L3a:
            java.lang.String r7 = "isAdReady"
            com.smartdigimkt.n8.d.a(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.q8.o.a(com.smartdigimkt.y4.c, boolean):void");
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public void destroy() {
        this.Z.destroy();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public View generateShakeViewContainer() {
        return this.Z.generateShakeViewContainer();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getAdChoiceIconUrl() {
        return this.Z.getAdChoiceIconUrl();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public int getAdImageHeight() {
        return this.Z.getAdImageHeight();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public int getAdImageWidth() {
        return this.Z.getAdImageWidth();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public int getAdType() {
        return this.Z.getAdType();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public int getAdVideoHeight() {
        return this.Z.getAdVideoHeight();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public int getAdVideoWidth() {
        return this.Z.getAdVideoWidth();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getAppName() {
        return this.Z.getAppName();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getAppVersion() {
        return this.Z.getAppVersion();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getCallToAction() {
        return this.Z.getCallToAction();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public ViewGroup getCustomAdContainer() {
        return this.Z.getCustomAdContainer();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getDescription() {
        return this.Z.getDescription();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public int getDownloadStatus() {
        return this.Z.getDownloadStatus();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getFunctionUrl() {
        return this.Z.getFunctionUrl();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getIcon() {
        return this.Z.getIcon();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public int getInteractionType() {
        return this.Z.getInteractionType();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getMainImageUrl() {
        return this.Z.getMainImageUrl();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public View getMediaView(Context context, SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        View mediaView = this.Z.getMediaView(context, new a(sDMNativeAdMediaViewListener));
        this.f0 = new WeakReference<>(mediaView);
        return mediaView;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getPermissionUrl() {
        return this.Z.getPermissionUrl();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getPrivacyUrl() {
        return this.Z.getPrivacyUrl();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getPublisher() {
        return this.Z.getPublisher();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public SDMAd getSDMAd() {
        com.smartdigimkt.y4.f fVar = this.Y;
        if (fVar != null) {
            return g.a(fVar);
        }
        return null;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public String getTitle() {
        return this.Z.getTitle();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public long getVideoCurrentPosition() {
        return this.Z.getVideoCurrentPosition();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public long getVideoDuration() {
        return this.Z.getVideoDuration();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public boolean isDownloadApp() {
        return this.Z.isDownloadApp();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public boolean isTemplateAd() {
        return this.Z.isTemplateAd();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public void notifyLoss(SDMLossInfo sDMLossInfo) {
        p.d(this.Y, sDMLossInfo);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public void notifyWin(SDMWinInfo sDMWinInfo) {
        p.d(this.Y, sDMWinInfo);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public void onPause() {
        this.Z.onPause();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public void onResume() {
        this.Z.onResume();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public void pauseVideo() {
        this.Z.pauseVideo();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public void registerAdView(View view, List<View> list, List<View> list2, FrameLayout.LayoutParams layoutParams, View view2) {
        if (!this.e0) {
            this.e0 = true;
            com.smartdigimkt.y4.f fVar = this.Y;
            if (fVar != null) {
                fVar.o();
            }
            com.smartdigimkt.i7.c.a(com.smartdigimkt.m6.b.p().k()).a(13, this.Y.f());
        }
        this.Z.onResume();
        this.Z.registerAdView(view, list, list2, layoutParams, view2);
        if (isTemplateAd() || this.Y.g() == null || this.Y.g().O() != 2 || !(this.Y.g() instanceof com.smartdigimkt.w6.l)) {
            return;
        }
        WeakReference<View> weakReference = this.f0;
        View view3 = weakReference != null ? weakReference.get() : null;
        com.smartdigimkt.i7.d.a(this.Y.f(), ((com.smartdigimkt.w6.l) this.Y.g()).I0(), this.Y.g().L(), (view3 == null || view3.getParent() == null) ? false : true);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public void resumeVideo() {
        this.Z.resumeVideo();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public void setAutoPlay(String str) {
        this.Z.setAutoPlay(str);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public void setListener(SDMNativeAdListener sDMNativeAdListener) {
        this.Z.a(new com.smartdigimkt.f5.g(this.Y, new b(sDMNativeAdListener)));
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public void setMute(boolean z) {
        this.Z.setMute(z);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public void unregisterView() {
        this.Z.unregisterView();
    }

    public o(com.smartdigimkt.y4.f fVar) {
        this.Y = fVar;
        this.Z = fVar.p();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public boolean isAdReady() {
        boolean zA;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.smartdigimkt.y4.f fVar = this.Y;
        String strY = "";
        if (fVar != null) {
            if (fVar.f() != null) {
                strY = this.Y.f().Y();
            }
            int iK = this.Y.k();
            zA = this.Y.a(iK);
            if (iK == 1) {
                notifyLoss(new SDMLossInfo(SDMLossInfo.LOSS_REASON.LOSS_TO_EXPIRE, 0.0d));
                destroy();
            }
            i = iK;
        } else {
            zA = false;
            i = 0;
        }
        com.smartdigimkt.i7.d.a(zA, strY, this.Y, System.currentTimeMillis() - jCurrentTimeMillis, i);
        a(this.Y, zA);
        return zA;
    }

    public void a(String str, String str2, String str3) {
        a(str, str2, str3, null);
    }

    public void a(String str, String str2, String str3, AdError adError) {
        this.X.a(this.Y);
        com.smartdigimkt.q8.a.a(this.X, str, str2, adError);
        com.smartdigimkt.y4.f fVar = this.Y;
        com.smartdigimkt.n8.n.a(fVar != null ? fVar.f() : null, str, str2, str3);
    }
}
