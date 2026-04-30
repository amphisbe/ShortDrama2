package LiL1;

import android.content.Context;
import android.content.Intent;
import com.facebook.FacebookRequestError;
import com.facebook.GraphResponse;
import com.facebook.appevents.gps.topics.IL;
import com.facebook.gamingservices.cloudgaming.internal.SDKMessageEnum;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: LiL1.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public I1I f22917I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f22918IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public JSONObject f22919ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Liil1L1l.ILil f22920Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ConcurrentHashMap f1747IL;

    /* JADX INFO: renamed from: LiL1.I丨iL$I1I */
    public interface I1I {
        void onCompleted(GraphResponse graphResponse);
    }

    /* JADX INFO: renamed from: LiL1.I丨iL$IL1Iii */
    public class IL1Iii implements Consumer {
        public IL1Iii() {
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void accept(GraphResponse graphResponse) {
            if (IiL.this.f22917I1I != null) {
                IiL.this.f22917I1I.onCompleted(graphResponse);
            }
        }
    }

    /* JADX INFO: renamed from: LiL1.I丨iL$ILil */
    public class ILil implements Supplier {
        public ILil() {
        }

        @Override // java.util.function.Supplier
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public GraphResponse get() {
            String string = UUID.randomUUID().toString();
            try {
                IiL.this.f22919ILil.put("requestID", string);
                Intent intent = new Intent();
                String string2 = IiL.this.f22919ILil.getString("type");
                IiL.this.f22920Ilil.Ilil(string2, string, IiL.this.f22919ILil);
                if (!string2.equals(SDKMessageEnum.GET_ACCESS_TOKEN.toString()) && !string2.equals(SDKMessageEnum.IS_ENV_READY.toString())) {
                    String string3 = IiL.this.f22918IL1Iii.getSharedPreferences("com.facebook.gamingservices.cloudgaming:preferences", 0).getString("daemonPackageName", null);
                    if (string3 == null) {
                        return LiL1.ILil.m2305IL(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request with a secure connection"), string);
                    }
                    intent.setPackage(string3);
                }
                intent.setAction("com.facebook.gamingservices.DAEMON_REQUEST");
                Iterator<String> itKeys = IiL.this.f22919ILil.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    intent.putExtra(next, IiL.this.f22919ILil.getString(next));
                }
                IL.IL1Iii();
                CompletableFuture completableFutureIL1Iii = com.facebook.appevents.gps.topics.I1I.IL1Iii();
                IiL.this.f1747IL.put(string, completableFutureIL1Iii);
                IiL.this.f22918IL1Iii.sendBroadcast(intent);
                IiL.this.f22920Ilil.m2376IiL(string2, string, IiL.this.f22919ILil);
                return (GraphResponse) completableFutureIL1Iii.get();
            } catch (InterruptedException | ExecutionException | JSONException unused) {
                return LiL1.ILil.m2305IL(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), string);
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static GraphResponse m2311IiL(Context context, JSONObject jSONObject, SDKMessageEnum sDKMessageEnum, int i) {
        try {
            return new IiL(context, jSONObject == null ? new JSONObject().put("type", sDKMessageEnum.toString()) : jSONObject.put("type", sDKMessageEnum.toString()), null).m2314iILLL1(i);
        } catch (InterruptedException | ExecutionException | TimeoutException | JSONException unused) {
            return LiL1.ILil.m2305IL(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), null);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m2312il(Context context, JSONObject jSONObject, I1I i1i, SDKMessageEnum sDKMessageEnum) {
        try {
            new IiL(context, jSONObject == null ? new JSONObject().put("type", sDKMessageEnum.toString()) : jSONObject.put("type", sDKMessageEnum.toString()), i1i).m2313L11I();
        } catch (InterruptedException | ExecutionException | JSONException unused) {
            if (i1i != null) {
                i1i.onCompleted(LiL1.ILil.m2305IL(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), null));
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final CompletableFuture m2315lLi1LL() {
        return CompletableFuture.supplyAsync(new ILil());
    }

    public IiL(Context context, JSONObject jSONObject, I1I i1i) {
        this.f22918IL1Iii = context;
        this.f22919ILil = jSONObject;
        this.f22917I1I = i1i;
        this.f1747IL = LiL1.ILil.m2307iILLL1(context).m2309IiL();
        this.f22920Ilil = Liil1L1l.ILil.ILil(context);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m2313L11I() {
        m2315lLi1LL().thenAccept((Consumer) new IL1Iii());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final GraphResponse m2314iILLL1(int i) {
        return (GraphResponse) m2315lLi1LL().get(i, TimeUnit.SECONDS);
    }
}
