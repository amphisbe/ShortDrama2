package com.bytedance.sdk.openadsdk.core.Rct;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;
import com.iab.omid.library.bytedance2.adsession.Partner;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ofk {
    @NonNull
    public static Czi gb(@NonNull View view, @NonNull Set<LQ> set) {
        AdSession adSessionGb = gb(CreativeType.VIDEO, set, Owner.NATIVE);
        return new id(adSessionGb, AdEvents.createAdEvents(adSessionGb), view, MediaEvents.createMediaEvents(adSessionGb));
    }

    public static Czi gb(WebView webView) {
        Partner partnerGb = jK.gb();
        if (partnerGb != null) {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(partnerGb, webView, "", ""));
            return new Czi(adSessionCreateAdSession, AdEvents.createAdEvents(adSessionCreateAdSession), webView);
        }
        throw new IllegalArgumentException("Parameter 'partner' may not be null.");
    }

    private static AdSession gb(CreativeType creativeType, Set<LQ> set, Owner owner) {
        List<VerificationScriptResource> listGb = gb(set);
        listGb.isEmpty();
        Partner partnerGb = jK.gb();
        if (partnerGb == null) {
            return null;
        }
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, owner, false), AdSessionContext.createNativeAdSessionContext(partnerGb, jK.pFY(), listGb, "", ""));
    }

    private static List<VerificationScriptResource> gb(Set<LQ> set) {
        ArrayList arrayList = new ArrayList();
        for (LQ lq : set) {
            try {
                if (!TextUtils.isEmpty(lq.gb()) && !TextUtils.isEmpty(lq.pFY())) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(lq.gb(), lq.ax(), lq.pFY()));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(lq.ax()));
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }
}
