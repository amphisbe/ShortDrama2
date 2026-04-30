package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.ads.mediation.inmobi.IL1Iii;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.google.ads.mediation.inmobi.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class llL1ii extends UnifiedNativeAdMapper {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f4944L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final lI1I1.I1I f4945LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Lil f4946ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final boolean f4947;

    /* JADX INFO: renamed from: com.google.ads.mediation.inmobi.ll丨L1ii$IL1Iii */
    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Context f4949ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ RelativeLayout f4950;

        public IL1Iii(Context context, RelativeLayout relativeLayout) {
            this.f4949ill = context;
            this.f4950 = relativeLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            Lil lil = llL1ii.this.f4946ill;
            Context context = this.f4949ill;
            RelativeLayout relativeLayout = this.f4950;
            View viewM4498IiL = lil.m4498IiL(context, null, relativeLayout, Integer.valueOf(relativeLayout.getWidth()));
            if (viewM4498IiL == null) {
                return;
            }
            this.f4950.addView(viewM4498IiL);
            int i = viewM4498IiL.getLayoutParams().height;
            if (i > 0) {
                llL1ii.this.setMediaContentAspectRatio(viewM4498IiL.getLayoutParams().width / i);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.ads.mediation.inmobi.ll丨L1ii$ILil */
    public class ILil implements IL1Iii.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Uri f25193IL1Iii;

        public ILil(Uri uri) {
            this.f25193IL1Iii = uri;
        }

        @Override // com.google.ads.mediation.inmobi.IL1Iii.ILil
        public void IL1Iii(HashMap map) {
            Drawable drawable = (Drawable) map.get("icon_key");
            llL1ii.this.setIcon(new C1883ILl(drawable, this.f25193IL1Iii, 1.0d));
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C1883ILl(new ColorDrawable(0), null, 1.0d));
            llL1ii.this.setImages(arrayList);
            if (drawable != null && llL1ii.this.f4944L11 != null) {
                llL1ii.this.f4945LlIl.f16871LlIl = (MediationNativeAdCallback) llL1ii.this.f4944L11.onSuccess(llL1ii.this);
            } else {
                AdError adErrorIL1Iii = IiL.IL1Iii(109, "InMobi SDK failed to download native ad image assets.");
                String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
                adErrorIL1Iii.toString();
                llL1ii.this.f4944L11.onFailure(adErrorIL1Iii);
            }
        }

        @Override // com.google.ads.mediation.inmobi.IL1Iii.ILil
        public void ILil() {
            AdError adErrorIL1Iii = IiL.IL1Iii(109, "InMobi SDK failed to download native ad image assets.");
            String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
            adErrorIL1Iii.toString();
            llL1ii.this.f4944L11.onFailure(adErrorIL1Iii);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m4510IL(Context context) {
        if (!IL.m4491IiL(this.f4946ill)) {
            AdError adErrorIL1Iii = IiL.IL1Iii(107, "InMobi native ad returned with a missing asset.");
            String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
            adErrorIL1Iii.toString();
            this.f4944L11.onFailure(adErrorIL1Iii);
            return;
        }
        setHeadline(this.f4946ill.m4503lLi1LL());
        setBody(this.f4946ill.I1I());
        setCallToAction(this.f4946ill.ILil());
        try {
            URL url = new URL(this.f4946ill.m4497IL());
            Uri uri = Uri.parse(url.toURI().toString());
            HashMap map = new HashMap();
            String strIlil = this.f4946ill.Ilil();
            Bundle bundle = new Bundle();
            bundle.putString("landingURL", strIlil);
            setExtras(bundle);
            if (this.f4947) {
                setIcon(new C1883ILl(null, uri, 1.0d));
                List<NativeAd.Image> arrayList = new ArrayList<>();
                arrayList.add(new C1883ILl(new ColorDrawable(0), null, 1.0d));
                setImages(arrayList);
            } else {
                map.put("icon_key", url);
            }
            if (this.f4946ill.m4501iILLL1() != null) {
                JSONObject jSONObjectM4501iILLL1 = this.f4946ill.m4501iILLL1();
                try {
                    if (jSONObjectM4501iILLL1.has("rating")) {
                        setStarRating(Double.valueOf(Double.parseDouble(jSONObjectM4501iILLL1.getString("rating"))));
                    }
                    if (jSONObjectM4501iILLL1.has("price")) {
                        setPrice(jSONObjectM4501iILLL1.getString("price"));
                    }
                } catch (JSONException unused) {
                    String str2 = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
                }
                if (jSONObjectM4501iILLL1.has("package_name")) {
                    setStore("Google Play");
                } else {
                    setStore("Others");
                }
            }
            ClickInterceptorRelativeLayout clickInterceptorRelativeLayout = new ClickInterceptorRelativeLayout(context);
            clickInterceptorRelativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            clickInterceptorRelativeLayout.setGravity(17);
            clickInterceptorRelativeLayout.post(new IL1Iii(context, clickInterceptorRelativeLayout));
            setMediaView(clickInterceptorRelativeLayout);
            setHasVideoContent(this.f4946ill.m4500L11I() == null ? false : this.f4946ill.m4500L11I().booleanValue());
            if (!this.f4947) {
                new com.google.ads.mediation.inmobi.IL1Iii(new ILil(uri)).execute(map);
                return;
            }
            MediationAdLoadCallback mediationAdLoadCallback = this.f4944L11;
            if (mediationAdLoadCallback != null) {
                this.f4945LlIl.f16871LlIl = (MediationNativeAdCallback) mediationAdLoadCallback.onSuccess(this);
            }
        } catch (MalformedURLException | URISyntaxException e) {
            AdError adErrorIL1Iii2 = IiL.IL1Iii(108, e.getLocalizedMessage());
            String str3 = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
            adErrorIL1Iii2.toString();
            this.f4944L11.onFailure(adErrorIL1Iii2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void handleClick(View view) {
        this.f4946ill.m4499Ll1();
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void trackViews(View view, Map map, Map map2) {
        this.f4946ill.m4502lIiI();
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void untrackView(View view) {
        this.f4946ill.IL1Iii();
    }

    public llL1ii(Lil lil, Boolean bool, MediationAdLoadCallback mediationAdLoadCallback, lI1I1.I1I i1i) {
        this.f4946ill = lil;
        this.f4947 = bool.booleanValue();
        this.f4944L11 = mediationAdLoadCallback;
        this.f4945LlIl = i1i;
        setOverrideImpressionRecording(true);
    }
}
