package com.thinkup.core.common.inner.mixad.oo;

import com.thinkup.core.api.TUAdAppInfo;
import com.thinkup.core.common.mn.on.o0;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class o extends ooo implements Serializable {
    final String o = o.class.getSimpleName();

    @Override // com.thinkup.core.common.on.ooo
    public final int o() {
        return 10;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final boolean onn() {
        return true;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final List<String> m(oon oonVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(nm());
        return arrayList;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final String m0() {
        return "";
    }

    @Override // com.thinkup.core.common.on.ooo
    public final List<String> n(oon oonVar) {
        return new ArrayList();
    }

    public String toString() {
        return "ThirdPartyAdContent{, offerId='" + this.no + "', creativeId='" + this.nm + "', title='" + this.nn + "', desc='" + this.o00 + "', iconUrl='" + this.o0o + "', mainImageUrl='" + this.o0m + "', endCardImageUrl='" + this.o0n + "', adChoiceUrl='" + this.oo0 + "', ctaText='" + this.ooo + "', videoUrl='" + this.oom + "', previewUrl='" + this.oon + "', deeplinkUrl='" + this.om0 + "', clickUrl='" + this.omo + "', pkgName='" + this.omm + "', unitType=" + this.omn + ", clickType=" + this.onm + ", rating=" + this.onn + ", adLogoTitle='" + this.m00 + "', offerNetworkFirmId=" + this.m0o + ", jumpUrl='" + this.m0m + "', publisher='" + this.m0n + "', appVersion='" + this.mo0 + "', privacyUrl='" + this.moo + "', permissionUrl='" + this.mom + "', functionUrl='" + this.mon + "', templateVersion='" + this.mm0 + "', adLogo=" + this.mmo + ", baseAdSetting=" + this.mmm + ", requestId='" + this.mmn + "', webControlObject='" + this.mn0 + "', protocolType=" + this.mno + ", offerHtml='" + this.mnm + "', offerUrl='" + this.mnn + "', wxUserName='" + this.n00 + "', wxPath='" + this.n0o + "', offerWidth=" + this.n0m + ", offerHeight=" + this.n0n + ", mApkDownloadStatus=" + this.no0 + ", mNativeMainImageWidth=" + this.noo + ", mNativeMainImageHeight=" + this.nom + ", mVideoWidth=" + this.non + ", mVideoHeight=" + this.nm0 + ", mVideoDuration=" + this.nmo + ", deeplinkPackageInstallState=" + this.nmm + ", mraidJSUrl='" + this.nn0 + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public o(o0 o0Var) {
        nm(o0Var.getIconImageUrl());
        Double starRating = o0Var.getStarRating();
        if (starRating != null) {
            mo(starRating.intValue());
        }
        o00(o0Var.getMainImageUrl());
        n0(o0Var.getTitle());
        o0m(o0Var.getCallToActionText());
        no(o0Var.getDescriptionText());
        o0o(o0Var.getAdChoiceIconUrl());
        o(o0Var.getAdLogo());
        onn(o0Var.getAdFrom());
        onm(o0Var.getWarning());
        ono(o0Var.getDomain());
        TUAdAppInfo adAppInfo = o0Var.getAdAppInfo();
        if (adAppInfo != null) {
            if (o0n.m().m0o()) {
                o0Var.getAdAppInfo().toString();
            }
            om0(adAppInfo.getPublisher());
            omo(adAppInfo.getAppVersion());
            omm(adAppInfo.getAppPrivacyUrl());
            omn(adAppInfo.getAppPermissonUrl());
            n(adAppInfo.getFunctionUrl());
        }
        o(new n(o0Var));
    }
}
