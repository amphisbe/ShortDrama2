package Liil1L1l;

import android.content.Context;
import android.os.Bundle;
import com.facebook.FacebookRequestError;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ILil f1881lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final InternalAppEventsLogger f23034IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f23035ILil = null;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f23033I1I = null;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f1882IL = null;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public ConcurrentHashMap f23036Ilil = new ConcurrentHashMap();

    public static synchronized ILil ILil(Context context) {
        try {
            if (f1881lLi1LL == null) {
                f1881lLi1LL = new ILil(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1881lLi1LL;
    }

    public final Bundle IL1Iii() {
        Bundle bundle = new Bundle();
        String str = this.f23035ILil;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = this.f1882IL;
        if (str2 != null) {
            bundle.putString("session_id", str2);
        }
        return bundle;
    }

    public ILil(Context context) {
        this.f23034IL1Iii = new InternalAppEventsLogger(context);
    }

    public final Bundle I1I(String str) {
        Bundle bundleIL1Iii = IL1Iii();
        if (str != null) {
            String str2 = (String) this.f23036Ilil.getOrDefault(str, null);
            bundleIL1Iii.putString("request_id", str);
            if (str2 != null) {
                bundleIL1Iii.putString("function_type", str2);
                this.f23036Ilil.remove(str);
            }
        }
        return bundleIL1Iii;
    }

    public void Ilil(String str, String str2, JSONObject jSONObject) {
        Bundle bundleM2375IL = m2375IL(str2, str);
        bundleM2375IL.putString("payload", jSONObject.toString());
        this.f23034IL1Iii.logEventImplicitly("cloud_games_preparing_request", bundleM2375IL);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Bundle m2375IL(String str, String str2) {
        Bundle bundleIL1Iii = IL1Iii();
        bundleIL1Iii.putString("request_id", str);
        bundleIL1Iii.putString("function_type", str2);
        return bundleIL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m2376IiL(String str, String str2, JSONObject jSONObject) {
        Bundle bundleM2375IL = m2375IL(str2, str);
        this.f23036Ilil.put(str2, str);
        bundleM2375IL.putString("payload", jSONObject.toString());
        this.f23034IL1Iii.logEventImplicitly("cloud_games_sent_request", bundleM2375IL);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2377iILLL1(String str) {
        this.f23034IL1Iii.logEventImplicitly("cloud_games_sending_success_response", I1I(str));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2378lLi1LL(FacebookRequestError facebookRequestError, String str) {
        Bundle bundleI1I = I1I(str);
        bundleI1I.putString(NativeProtocol.BRIDGE_ARG_ERROR_CODE, Integer.toString(facebookRequestError.getErrorCode()));
        bundleI1I.putString(NativeProtocol.BRIDGE_ARG_ERROR_TYPE, facebookRequestError.getErrorType());
        bundleI1I.putString(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, facebookRequestError.getErrorMessage());
        this.f23034IL1Iii.logEventImplicitly("cloud_games_sending_error_response", bundleI1I);
    }
}
