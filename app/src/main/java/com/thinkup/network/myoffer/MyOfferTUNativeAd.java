package com.thinkup.network.myoffer;

import android.content.Context;
import android.view.View;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.thinkup.nativead.api.TUNativePrepareExInfo;
import com.thinkup.nativead.api.TUNativePrepareInfo;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class MyOfferTUNativeAd extends CustomNativeAd {
    Context m;
    View n;
    SDMNativeAd o;

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void clear(View view) {
        SDMNativeAd sDMNativeAd = this.o;
        if (sDMNativeAd != null) {
            sDMNativeAd.unregisterView();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void destroy() {
        SDMNativeAd sDMNativeAd = this.o;
        if (sDMNativeAd != null) {
            sDMNativeAd.setListener(null);
            this.o.destroy();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.n == null) {
            this.n = this.o.getMediaView(this.m, null);
        }
        return this.n;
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

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void prepare(View view, TUNativePrepareInfo tUNativePrepareInfo) {
        if (this.o != null) {
            this.o.registerAdView(view, tUNativePrepareInfo.getClickViewList(), tUNativePrepareInfo instanceof TUNativePrepareExInfo ? ((TUNativePrepareExInfo) tUNativePrepareInfo).getCreativeClickViewList() : null, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MyOfferTUNativeAd(android.content.Context r3, com.smartdigimkt.sdk.api.format.SDMNativeAd r4) {
        /*
            r2 = this;
            r2.<init>()
            android.content.Context r3 = r3.getApplicationContext()
            r2.m = r3
            r2.o = r4
            com.thinkup.network.myoffer.MyOfferTUNativeAd$1 r3 = new com.thinkup.network.myoffer.MyOfferTUNativeAd$1
            r3.<init>()
            r4.setListener(r3)
            com.smartdigimkt.sdk.api.format.SDMNativeAd r3 = r2.o
            java.lang.String r3 = r3.getAdChoiceIconUrl()
            r2.setAdChoiceIconUrl(r3)
            com.smartdigimkt.sdk.api.format.SDMNativeAd r3 = r2.o
            java.lang.String r3 = r3.getTitle()
            r2.setTitle(r3)
            com.smartdigimkt.sdk.api.format.SDMNativeAd r3 = r2.o
            java.lang.String r3 = r3.getDescription()
            r2.setDescriptionText(r3)
            com.smartdigimkt.sdk.api.format.SDMNativeAd r3 = r2.o
            java.lang.String r3 = r3.getIcon()
            r2.setIconImageUrl(r3)
            com.smartdigimkt.sdk.api.format.SDMNativeAd r3 = r2.o
            java.lang.String r3 = r3.getMainImageUrl()
            r2.setMainImageUrl(r3)
            com.smartdigimkt.sdk.api.format.SDMNativeAd r3 = r2.o
            java.lang.String r3 = r3.getCallToAction()
            r2.setCallToActionText(r3)
            int r3 = r4.getInteractionType()
            r4 = 1
            if (r3 == r4) goto L68
            r0 = 2
            if (r3 == r0) goto L64
            r1 = 3
            if (r3 == r1) goto L64
            r0 = 4
            if (r3 == r0) goto L68
            r4 = 6
            if (r3 == r4) goto L60
            r4 = 7
            if (r3 == r4) goto L60
            goto L6b
        L60:
            r2.setNativeInteractionType(r1)
            goto L6b
        L64:
            r2.setNativeInteractionType(r0)
            goto L6b
        L68:
            r2.setNativeInteractionType(r4)
        L6b:
            com.smartdigimkt.sdk.api.format.SDMNativeAd r3 = r2.o
            int r3 = r3.getAdImageWidth()
            r2.setMainImageWidth(r3)
            com.smartdigimkt.sdk.api.format.SDMNativeAd r3 = r2.o
            int r3 = r3.getAdImageHeight()
            r2.setMainImageHeight(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.myoffer.MyOfferTUNativeAd.<init>(android.content.Context, com.smartdigimkt.sdk.api.format.SDMNativeAd):void");
    }
}
