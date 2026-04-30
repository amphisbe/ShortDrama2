package LiL1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import java.net.HttpURLConnection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static Liil1L1l.ILil f22914I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static ILil f22915IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static ConcurrentHashMap f22916ILil;

    /* JADX INFO: renamed from: LiL1.ILil$ILil, reason: collision with other inner class name */
    public static class C0061ILil extends BroadcastReceiver {
        public C0061ILil() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            CompletableFuture completableFutureIL1Iii;
            try {
                JSONObject jSONObject = new JSONObject(intent.getStringExtra("returnPayload"));
                String string = jSONObject.getString("requestID");
                if (!ILil.f22916ILil.containsKey(string) || (completableFutureIL1Iii = I1I.IL1Iii(ILil.f22916ILil.remove(string))) == null) {
                    return;
                }
                completableFutureIL1Iii.complete(ILil.m2306L11I(jSONObject, string));
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public synchronized ConcurrentHashMap m2309IiL() {
        return f22916ILil;
    }

    public static GraphResponse I1I(String str) {
        return m2305IL(new FacebookRequestError(20, "UNSUPPORTED_FORMAT", "The response format is invalid."), str);
    }

    public static GraphResponse Ilil(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
        return jSONObjectOptJSONObject != null ? m2305IL(new FacebookRequestError(jSONObjectOptJSONObject.optInt("code"), jSONObjectOptJSONObject.optString("type"), jSONObjectOptJSONObject.optString("message")), str) : I1I(str);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static GraphResponse m2305IL(FacebookRequestError facebookRequestError, String str) {
        f22914I1I.m2378lLi1LL(facebookRequestError, str);
        return new GraphResponse(new GraphRequest(), null, facebookRequestError);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static GraphResponse m2306L11I(JSONObject jSONObject, String str) {
        return !jSONObject.isNull("success") ? m2308lLi1LL(jSONObject, str) : !jSONObject.isNull("error") ? Ilil(jSONObject, str) : I1I(str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static synchronized ILil m2307iILLL1(Context context) {
        try {
            if (f22915IL1Iii == null) {
                f22915IL1Iii = new ILil(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f22915IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static GraphResponse m2308lLi1LL(JSONObject jSONObject, String str) {
        if (jSONObject.optJSONObject("success") != null) {
            f22914I1I.m2377iILLL1(str);
            return new GraphResponse(new GraphRequest(), (HttpURLConnection) null, "", jSONObject.optJSONObject("success"));
        }
        if (jSONObject.optJSONArray("success") == null) {
            return I1I(str);
        }
        f22914I1I.m2377iILLL1(str);
        return new GraphResponse(new GraphRequest(), (HttpURLConnection) null, "", jSONObject.optJSONArray("success"));
    }

    public ILil(Context context) {
        IntentFilter intentFilter = new IntentFilter("com.facebook.gamingservices.DAEMON_RESPONSE");
        HandlerThread handlerThread = new HandlerThread("com.facebook.gamingservices.DAEMON_RESPONSE_HANDLER");
        handlerThread.start();
        context.registerReceiver(new C0061ILil(), intentFilter, null, new Handler(handlerThread.getLooper()));
        f22916ILil = new ConcurrentHashMap();
        f22914I1I = Liil1L1l.ILil.ILil(context);
    }
}
