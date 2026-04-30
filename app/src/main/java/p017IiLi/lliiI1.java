package p017IiLi;

import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ii丨丨Li.l丨liiI1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class lliiI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Map f21523IL1Iii;

    static {
        HashMap map = new HashMap();
        f21523IL1Iii = map;
        map.put("auth/invalid-provider-id", "INVALID_PROVIDER_ID");
        map.put("auth/invalid-cert-hash", "INVALID_CERT_HASH");
        map.put("auth/network-request-failed", "WEB_NETWORK_REQUEST_FAILED");
        map.put("auth/web-storage-unsupported", "WEB_STORAGE_UNSUPPORTED");
        map.put("auth/operation-not-allowed", "OPERATION_NOT_ALLOWED");
    }

    public static void I1I(Intent intent, Status status) {
        SafeParcelableSerializer.serializeToIntentExtra(status, intent, "com.google.firebase.auth.internal.STATUS");
    }

    public static Status ILil(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("code");
            String string2 = jSONObject.getString("message");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                Map map = f21523IL1Iii;
                if (map.containsKey(string)) {
                    return AbstractC1170Lil.IL1Iii(((String) map.get(string)) + ":" + string2);
                }
            }
            return AbstractC1170Lil.IL1Iii("WEB_INTERNAL_ERROR:" + str);
        } catch (JSONException e) {
            return AbstractC1170Lil.IL1Iii("WEB_INTERNAL_ERROR:" + str + "[ " + e.getLocalizedMessage() + " ]");
        }
    }

    public static Status IL1Iii(Intent intent) {
        Preconditions.checkNotNull(intent);
        Preconditions.checkArgument(m467IL(intent));
        return (Status) SafeParcelableSerializer.deserializeFromIntentExtra(intent, "com.google.firebase.auth.internal.STATUS", Status.CREATOR);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m467IL(Intent intent) {
        Preconditions.checkNotNull(intent);
        return intent.hasExtra("com.google.firebase.auth.internal.STATUS");
    }
}
