package com.facebook.applinks;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.AppEventsLoggerImpl;
import com.facebook.internal.AttributionIdentifiers;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.share.internal.ShareConstants;
import com.smartdigimkt.x.g;
import com.tapjoy.TJAdUnitConstants;
import java.util.Iterator;
import org.greenrobot.osgi.framework.AdminPermission;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final String f4826iILLL1 = "com.facebook.applinks.IL1Iii";

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public JSONObject f25065I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f25066IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Uri f25067ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String f25068Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Bundle f4827IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public JSONObject f4828lLi1LL;

    /* JADX INFO: renamed from: com.facebook.applinks.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class RunnableC0356IL1Iii implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ ILil f4829L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Context f4830ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ String f4831;

        public RunnableC0356IL1Iii(Context context, String str, ILil iLil) {
            this.f4830ill = context;
            this.f4831 = str;
            this.f4829L11 = iLil;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                try {
                    IL1Iii.Ilil(this.f4830ill, this.f4831, this.f4829L11);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                }
            }
        }
    }

    public interface ILil {
        void IL1Iii(@Nullable IL1Iii iL1Iii);
    }

    public static void I1I(Context context, ILil iLil) {
        m4455IL(context, null, iLil);
    }

    public static IL1Iii ILil(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("version");
            if (jSONObject.getJSONObject(ServerProtocol.FALLBACK_DIALOG_PARAM_BRIDGE_ARGS).getString(TJAdUnitConstants.String.METHOD).equals("applink") && string.equals("2")) {
                IL1Iii iL1Iii = new IL1Iii();
                JSONObject jSONObject2 = jSONObject.getJSONObject(ServerProtocol.FALLBACK_DIALOG_PARAM_METHOD_ARGS);
                iL1Iii.f25065I1I = jSONObject2;
                if (jSONObject2.has("ref")) {
                    iL1Iii.f25066IL1Iii = iL1Iii.f25065I1I.getString("ref");
                } else if (iL1Iii.f25065I1I.has("referer_data")) {
                    JSONObject jSONObject3 = iL1Iii.f25065I1I.getJSONObject("referer_data");
                    if (jSONObject3.has("fb_ref")) {
                        iL1Iii.f25066IL1Iii = jSONObject3.getString("fb_ref");
                    }
                }
                if (iL1Iii.f25065I1I.has("target_url")) {
                    Uri uri = Uri.parse(iL1Iii.f25065I1I.getString("target_url"));
                    iL1Iii.f25067ILil = uri;
                    iL1Iii.f4828lLi1LL = m4457lLi1LL(uri);
                }
                if (iL1Iii.f25065I1I.has(com.facebook.bolts.AppLinks.KEY_NAME_EXTRAS)) {
                    JSONObject jSONObject4 = iL1Iii.f25065I1I.getJSONObject(com.facebook.bolts.AppLinks.KEY_NAME_EXTRAS);
                    if (jSONObject4.has(ShareConstants.DEEPLINK_CONTEXT)) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject(ShareConstants.DEEPLINK_CONTEXT);
                        if (jSONObject5.has(ShareConstants.PROMO_CODE)) {
                            iL1Iii.f25068Ilil = jSONObject5.getString(ShareConstants.PROMO_CODE);
                        }
                    }
                }
                iL1Iii.f4827IL = m4456IiL(iL1Iii.f25065I1I);
                return iL1Iii;
            }
        } catch (FacebookException e) {
            Utility.logd(f4826iILLL1, "Unable to parse AppLink JSON", e);
        } catch (JSONException e2) {
            Utility.logd(f4826iILLL1, "Unable to parse AppLink JSON", e2);
        }
        return null;
    }

    public static void Ilil(Context context, String str, ILil iLil) {
        String installReferrerBlocking;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event", "DEFERRED_APP_LINK");
            Utility.setAppEventAttributionParameters(jSONObject, AttributionIdentifiers.getAttributionIdentifiers(context), AppEventsLogger.getAnonymousAppDeviceGUID(context), FacebookSdk.getLimitEventAndDataUsage(context), context);
            Utility.setAppEventExtendedDeviceInfoParameters(jSONObject, FacebookSdk.getApplicationContext());
            jSONObject.put("application_package_name", context.getPackageName());
            if (FeatureManager.isEnabled(FeatureManager.Feature.ReferrerForDeepLink) && (installReferrerBlocking = AppEventsLoggerImpl.getInstallReferrerBlocking()) != null) {
                jSONObject.put("install_referrer", installReferrerBlocking);
            }
            Object[] objArr = {str};
            IL1Iii iL1IiiILil = null;
            try {
                JSONObject graphObject = GraphRequest.newPostRequest(null, String.format("%s/activities", objArr), jSONObject, null).executeAndWait().getGraphObject();
                if (graphObject != null) {
                    String strOptString = graphObject.optString("applink_args");
                    long jOptLong = graphObject.optLong(g.K, -1L);
                    String strOptString2 = graphObject.optString("applink_class");
                    String strOptString3 = graphObject.optString("applink_url");
                    if (!TextUtils.isEmpty(strOptString) && (iL1IiiILil = ILil(strOptString)) != null) {
                        if (jOptLong != -1) {
                            try {
                                JSONObject jSONObject2 = iL1IiiILil.f25065I1I;
                                if (jSONObject2 != null) {
                                    jSONObject2.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", jOptLong);
                                }
                                Bundle bundle = iL1IiiILil.f4827IL;
                                if (bundle != null) {
                                    bundle.putString("com.facebook.platform.APPLINK_TAP_TIME_UTC", Long.toString(jOptLong));
                                }
                            } catch (JSONException unused) {
                                Utility.logd(f4826iILLL1, "Unable to put tap time in AppLinkData.arguments");
                            }
                        }
                        if (strOptString2 != null) {
                            try {
                                JSONObject jSONObject3 = iL1IiiILil.f25065I1I;
                                if (jSONObject3 != null) {
                                    jSONObject3.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                }
                                Bundle bundle2 = iL1IiiILil.f4827IL;
                                if (bundle2 != null) {
                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                }
                            } catch (JSONException unused2) {
                                Utility.logd(f4826iILLL1, "Unable to put app link class name in AppLinkData.arguments");
                            }
                        }
                        if (strOptString3 != null) {
                            try {
                                JSONObject jSONObject4 = iL1IiiILil.f25065I1I;
                                if (jSONObject4 != null) {
                                    jSONObject4.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                                Bundle bundle3 = iL1IiiILil.f4827IL;
                                if (bundle3 != null) {
                                    bundle3.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                            } catch (JSONException unused3) {
                                Utility.logd(f4826iILLL1, "Unable to put app link URL in AppLinkData.arguments");
                            }
                        }
                    }
                }
            } catch (Exception unused4) {
                Utility.logd(f4826iILLL1, "Unable to fetch deferred applink from server");
            }
            iLil.IL1Iii(iL1IiiILil);
        } catch (JSONException e) {
            throw new FacebookException("An error occurred while preparing deferred app link", e);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m4455IL(Context context, String str, ILil iLil) {
        Validate.notNull(context, AdminPermission.CONTEXT);
        Validate.notNull(iLil, "completionHandler");
        if (str == null) {
            str = Utility.getMetadataApplicationId(context);
        }
        Validate.notNull(str, "applicationId");
        FacebookSdk.getExecutor().execute(new RunnableC0356IL1Iii(context.getApplicationContext(), str, iLil));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Bundle m4456IiL(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, m4456IiL((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i < jSONArray.length()) {
                            bundleArr[i] = m4456IiL(jSONArray.getJSONObject(i));
                            i++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            throw new FacebookException("Nested arrays are not supported.");
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i < jSONArray.length()) {
                            strArr[i] = jSONArray.get(i).toString();
                            i++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static JSONObject m4457lLi1LL(Uri uri) {
        if (CrashShieldHandler.isObjectCrashing(IL1Iii.class) || uri == null) {
            return null;
        }
        try {
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter);
            } catch (JSONException unused) {
                return null;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, IL1Iii.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Bundle m4458iILLL1() {
        return this.f4827IL;
    }
}
