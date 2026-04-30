package com.thinkup.network.adx;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.thinkup.core.api.TUShakeViewListener;
import com.thinkup.nativead.api.TUNativePrepareExInfo;
import com.thinkup.nativead.api.TUNativePrepareInfo;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class AdxTUNativeAd extends CustomNativeAd {
    Context m;
    boolean n;
    SDMNativeAd o;
    View o0;
    private WeakReference<AdxTUAdapter> om;
    Object oo;

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void clear(View view) {
        SDMNativeAd sDMNativeAd = this.o;
        if (sDMNativeAd != null) {
            sDMNativeAd.unregisterView();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void destroy() {
        AdxTUAdapter adxTUAdapter;
        WeakReference<AdxTUAdapter> weakReference = this.om;
        if (weakReference != null && (adxTUAdapter = weakReference.get()) != null) {
            adxTUAdapter.destory();
            this.om.clear();
        }
        SDMNativeAd sDMNativeAd = this.o;
        if (sDMNativeAd != null) {
            sDMNativeAd.setListener(null);
            this.o.destroy();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.o0 == null) {
            this.o0 = this.o.getMediaView(this.m, new SDMNativeAdMediaViewListener() { // from class: com.thinkup.network.adx.AdxTUNativeAd.2
                @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
                public final void onProgressUpdate(long j, long j2) {
                    if (AdxTUNativeAd.this.getVideoDuration() == 0.0d) {
                        AdxTUNativeAd.this.setVideoDuration(j2 / 1000.0d);
                    }
                    AdxTUNativeAd.this.notifyAdVideoPlayProgress((int) (j / 1000.0d));
                }

                @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
                public final void onVideoAdComplete() {
                    AdxTUNativeAd.this.notifyAdVideoEnd();
                }

                @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
                public final void onVideoAdStartPlay(long j) {
                    AdxTUNativeAd.this.setVideoDuration(j / 1000.0d);
                    AdxTUNativeAd.this.notifyAdVideoStart();
                }

                @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
                public final void onVideoError(String str, String str2) {
                    AdxTUNativeAd.this.notifyAdVideoVideoPlayFail(str, str2);
                }
            });
        }
        return this.o0;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public ViewGroup getCustomAdContainer() {
        return this.o.getCustomAdContainer();
    }

    @Override // com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public int getDownloadStatus() {
        int downloadStatus;
        SDMNativeAd sDMNativeAd = this.o;
        if (sDMNativeAd == null || (downloadStatus = sDMNativeAd.getDownloadStatus()) < 0) {
            return 0;
        }
        return downloadStatus;
    }

    @Override // com.thinkup.nativead.unitgroup.o
    public Object getObject() {
        return this.oo;
    }

    @Override // com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getShakeView(int i, int i2, TUShakeViewListener tUShakeViewListener) {
        return this.o.generateShakeViewContainer();
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.ITUThirdPartyMaterial
    public double getVideoProgress() {
        return this.o != null ? r0.getVideoCurrentPosition() / 1000.0d : super.getVideoProgress();
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public boolean isNativeExpress() {
        return this.o.isTemplateAd();
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void onPause() {
        SDMNativeAd sDMNativeAd = this.o;
        if (sDMNativeAd != null) {
            sDMNativeAd.onPause();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void onResume() {
        SDMNativeAd sDMNativeAd = this.o;
        if (sDMNativeAd != null) {
            sDMNativeAd.onResume();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void pauseVideo() {
        this.o.pauseVideo();
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void prepare(View view, TUNativePrepareInfo tUNativePrepareInfo) {
        SDMNativeAd sDMNativeAd = this.o;
        if (sDMNativeAd != null) {
            sDMNativeAd.onResume();
        }
        if (this.o != null) {
            this.o.registerAdView(view, tUNativePrepareInfo.getClickViewList(), tUNativePrepareInfo instanceof TUNativePrepareExInfo ? ((TUNativePrepareExInfo) tUNativePrepareInfo).getCreativeClickViewList() : null, tUNativePrepareInfo.getChoiceViewLayoutParams(), tUNativePrepareInfo.getCloseView());
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void resumeVideo() {
        this.o.resumeVideo();
    }

    public void setAdObject(Object obj) {
        this.oo = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AdxTUNativeAd(android.content.Context r3, com.smartdigimkt.sdk.api.format.SDMNativeAd r4, com.thinkup.network.adx.AdxTUAdapter r5) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.adx.AdxTUNativeAd.<init>(android.content.Context, com.smartdigimkt.sdk.api.format.SDMNativeAd, com.thinkup.network.adx.AdxTUAdapter):void");
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void setVideoMute(boolean z) {
        super.setVideoMute(z);
        SDMNativeAd sDMNativeAd = this.o;
        if (sDMNativeAd != null) {
            sDMNativeAd.setMute(z);
        }
    }
}
