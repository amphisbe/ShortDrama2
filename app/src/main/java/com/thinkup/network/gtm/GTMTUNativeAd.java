package com.thinkup.network.gtm;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.MBBidNativeHandler;
import com.mbridge.msdk.out.MBNativeHandler;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.widget.MBAdChoice;
import com.thinkup.nativead.api.TUNativePrepareInfo;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class GTMTUNativeAd extends CustomNativeAd {
    MBNativeHandler m;
    boolean m0;
    MBBidNativeHandler n;
    Context o;
    Campaign o0;
    MBMediaView om;
    String oo;
    private final String mo = GTMTUNativeAd.class.getSimpleName();
    Boolean on = null;

    private void o(boolean z) {
        this.m0 = z;
    }

    private void o(String str) {
        this.oo = str;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void clear(View view) {
        MBNativeHandler mBNativeHandler = this.m;
        if (mBNativeHandler != null) {
            mBNativeHandler.unregisterView(view, this.o0);
        }
        MBBidNativeHandler mBBidNativeHandler = this.n;
        if (mBBidNativeHandler != null) {
            mBBidNativeHandler.unregisterView(view, this.o0);
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void destroy() {
        MBMediaView mBMediaView = this.om;
        if (mBMediaView != null) {
            mBMediaView.destory();
            this.om = null;
        }
        MBNativeHandler mBNativeHandler = this.m;
        if (mBNativeHandler != null) {
            mBNativeHandler.setAdListener(null);
            this.m.clearVideoCache();
            this.m.release();
            this.m = null;
        }
        MBBidNativeHandler mBBidNativeHandler = this.n;
        if (mBBidNativeHandler != null) {
            mBBidNativeHandler.setAdListener(null);
            this.n.clearVideoCache();
            this.n.bidRelease();
            this.n = null;
        }
        this.o = null;
        this.o0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0070 A[Catch: Exception -> 0x0028, TryCatch #0 {Exception -> 0x0028, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x001d, B:31:0x0075, B:9:0x002a, B:11:0x002e, B:12:0x0039, B:14:0x0041, B:29:0x006a, B:30:0x0070, B:19:0x0050, B:22:0x005a, B:32:0x007f), top: B:36:0x0000 }] */
    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getAdMediaView(java.lang.Object... r5) {
        /*
            r4 = this;
            com.mbridge.msdk.nativex.view.MBMediaView r5 = r4.om     // Catch: java.lang.Exception -> L28
            if (r5 != 0) goto L7f
            com.mbridge.msdk.nativex.view.MBMediaView r5 = new com.mbridge.msdk.nativex.view.MBMediaView     // Catch: java.lang.Exception -> L28
            android.content.Context r0 = r4.o     // Catch: java.lang.Exception -> L28
            r5.<init>(r0)     // Catch: java.lang.Exception -> L28
            r4.om = r5     // Catch: java.lang.Exception -> L28
            r0 = 1
            r5.setIsAllowFullScreen(r0)     // Catch: java.lang.Exception -> L28
            com.mbridge.msdk.nativex.view.MBMediaView r5 = r4.om     // Catch: java.lang.Exception -> L28
            com.mbridge.msdk.out.Campaign r1 = r4.o0     // Catch: java.lang.Exception -> L28
            r5.setNativeAd(r1)     // Catch: java.lang.Exception -> L28
            java.lang.Boolean r5 = r4.on     // Catch: java.lang.Exception -> L28
            r1 = 0
            if (r5 == 0) goto L2a
            com.mbridge.msdk.nativex.view.MBMediaView r1 = r4.om     // Catch: java.lang.Exception -> L28
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Exception -> L28
            r5 = r5 ^ r0
            r1.setVideoSoundOnOff(r5)     // Catch: java.lang.Exception -> L28
            goto L75
        L28:
            r5 = move-exception
            goto L82
        L2a:
            java.lang.Boolean r5 = com.thinkup.core.api.TUSDKGlobalSetting.isGlobalMute     // Catch: java.lang.Exception -> L28
            if (r5 == 0) goto L39
            com.mbridge.msdk.nativex.view.MBMediaView r1 = r4.om     // Catch: java.lang.Exception -> L28
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Exception -> L28
            r5 = r5 ^ r0
            r1.setVideoSoundOnOff(r5)     // Catch: java.lang.Exception -> L28
            goto L75
        L39:
            java.lang.String r5 = r4.oo     // Catch: java.lang.Exception -> L28
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L28
            if (r5 != 0) goto L75
            java.lang.String r5 = r4.oo     // Catch: java.lang.Exception -> L28
            int r2 = r5.hashCode()     // Catch: java.lang.Exception -> L28
            r3 = 48
            if (r2 == r3) goto L5a
            r3 = 49
            if (r2 == r3) goto L50
            goto L64
        L50:
            java.lang.String r2 = "1"
            boolean r5 = r5.equals(r2)     // Catch: java.lang.Exception -> L28
            if (r5 == 0) goto L64
            r5 = r0
            goto L65
        L5a:
            java.lang.String r2 = "0"
            boolean r5 = r5.equals(r2)     // Catch: java.lang.Exception -> L28
            if (r5 == 0) goto L64
            r5 = r1
            goto L65
        L64:
            r5 = -1
        L65:
            if (r5 == 0) goto L70
            if (r5 == r0) goto L6a
            goto L75
        L6a:
            com.mbridge.msdk.nativex.view.MBMediaView r5 = r4.om     // Catch: java.lang.Exception -> L28
            r5.setVideoSoundOnOff(r0)     // Catch: java.lang.Exception -> L28
            goto L75
        L70:
            com.mbridge.msdk.nativex.view.MBMediaView r5 = r4.om     // Catch: java.lang.Exception -> L28
            r5.setVideoSoundOnOff(r1)     // Catch: java.lang.Exception -> L28
        L75:
            com.mbridge.msdk.nativex.view.MBMediaView r5 = r4.om     // Catch: java.lang.Exception -> L28
            com.thinkup.network.gtm.GTMTUNativeAd$3 r0 = new com.thinkup.network.gtm.GTMTUNativeAd$3     // Catch: java.lang.Exception -> L28
            r0.<init>()     // Catch: java.lang.Exception -> L28
            r5.setOnMediaViewListener(r0)     // Catch: java.lang.Exception -> L28
        L7f:
            com.mbridge.msdk.nativex.view.MBMediaView r5 = r4.om     // Catch: java.lang.Exception -> L28
            return r5
        L82:
            r5.printStackTrace()
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.gtm.GTMTUNativeAd.getAdMediaView(java.lang.Object[]):android.view.View");
    }

    public void setAdData() {
        setTitle(this.o0.getAppName());
        setDescriptionText(this.o0.getAppDesc());
        setIconImageUrl(this.o0.getIconUrl());
        setCallToActionText(this.o0.getAdCall());
        setMainImageUrl(this.o0.getImageUrl());
        setStarRating(Double.valueOf(this.o0.getRating()));
        setVideoDuration(this.o0.getVideoLength());
        MBAdChoice mBAdChoice = new MBAdChoice(this.o);
        mBAdChoice.setCampaign(this.o0);
        setAdLogoView(mBAdChoice);
        CampaignEx campaignEx = (CampaignEx) this.o0;
        if (campaignEx.getVideoUrlEncode() == null || campaignEx.getVideoUrlEncode().length() <= 0) {
            this.mAdSourceType = "2";
        } else {
            this.mAdSourceType = "1";
        }
    }

    public GTMTUNativeAd(Context context, String str, String str2, Campaign campaign, boolean z) {
        Map<String, Object> nativeProperties;
        this.o = context.getApplicationContext();
        if (z) {
            nativeProperties = MBBidNativeHandler.getNativeProperties(str, str2);
        } else {
            nativeProperties = MBNativeHandler.getNativeProperties(str, str2);
        }
        this.o0 = campaign;
        if (z) {
            MBBidNativeHandler mBBidNativeHandler = new MBBidNativeHandler(nativeProperties, context);
            this.n = mBBidNativeHandler;
            mBBidNativeHandler.setAdListener(new NativeListener.NativeAdListener() { // from class: com.thinkup.network.gtm.GTMTUNativeAd.1
                @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
                public final void onAdFramesLoaded(List<Frame> list) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
                public final void onAdLoadError(String str3) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
                public final void onAdLoaded(List<Campaign> list, int i) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
                public final void onAdClick(Campaign campaign2) {
                    GTMTUNativeAd.this.notifyAdClicked();
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
                public final void onLoggingImpression(int i) {
                    try {
                        GTMTUInitManager.getInstance().o(GTMTUNativeAd.this.getShowId(), new WeakReference(GTMTUNativeAd.this.o0));
                    } catch (Throwable unused) {
                    }
                    GTMTUNativeAd.this.notifyAdImpression();
                }
            });
        } else {
            MBNativeHandler mBNativeHandler = new MBNativeHandler(nativeProperties, context);
            this.m = mBNativeHandler;
            mBNativeHandler.setAdListener(new NativeListener.NativeAdListener() { // from class: com.thinkup.network.gtm.GTMTUNativeAd.2
                @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
                public final void onAdFramesLoaded(List<Frame> list) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
                public final void onAdLoadError(String str3) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
                public final void onAdLoaded(List<Campaign> list, int i) {
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
                public final void onAdClick(Campaign campaign2) {
                    GTMTUNativeAd.this.notifyAdClicked();
                }

                @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
                public final void onLoggingImpression(int i) {
                    try {
                        GTMTUInitManager.getInstance().o(GTMTUNativeAd.this.getShowId(), new WeakReference(GTMTUNativeAd.this.o0));
                    } catch (Throwable unused) {
                    }
                    GTMTUNativeAd.this.notifyAdImpression();
                }
            });
        }
        setAdData();
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void prepare(View view, TUNativePrepareInfo tUNativePrepareInfo) {
        List<View> clickViewList = tUNativePrepareInfo.getClickViewList();
        if (clickViewList != null) {
            MBNativeHandler mBNativeHandler = this.m;
            if (mBNativeHandler != null) {
                mBNativeHandler.registerView(view, clickViewList, this.o0);
            }
            MBBidNativeHandler mBBidNativeHandler = this.n;
            if (mBBidNativeHandler != null) {
                mBBidNativeHandler.registerView(view, clickViewList, this.o0);
            }
            if (clickViewList.size() > 0) {
                view.setOnClickListener(null);
                return;
            }
            return;
        }
        MBNativeHandler mBNativeHandler2 = this.m;
        if (mBNativeHandler2 != null) {
            mBNativeHandler2.registerView(view, this.o0);
        }
        MBBidNativeHandler mBBidNativeHandler2 = this.n;
        if (mBBidNativeHandler2 != null) {
            mBBidNativeHandler2.registerView(view, this.o0);
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void setVideoMute(boolean z) {
        this.on = Boolean.valueOf(z);
        MBMediaView mBMediaView = this.om;
        if (mBMediaView != null) {
            mBMediaView.setVideoSoundOnOff(!z);
        }
    }
}
