package p017IiLi;

import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.internal.p086firebaseauthapi.zzx;
import com.google.android.gms.internal.p086firebaseauthapi.zzzh;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.FilenameUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ii丨丨Li.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LlLLL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Logger f21489IL1Iii = new Logger("JSONParser", new String[0]);

    public static Map I1I(JSONObject jSONObject) throws JSONException {
        ArrayMap arrayMap = new ArrayMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objI1I = jSONObject.get(next);
            if (objI1I instanceof JSONArray) {
                objI1I = IL1Iii((JSONArray) objI1I);
            } else if (objI1I instanceof JSONObject) {
                objI1I = I1I((JSONObject) objI1I);
            }
            arrayMap.put(next, objI1I);
        }
        return arrayMap;
    }

    public static List IL1Iii(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objI1I = jSONArray.get(i);
            if (objI1I instanceof JSONArray) {
                objI1I = IL1Iii((JSONArray) objI1I);
            } else if (objI1I instanceof JSONObject) {
                objI1I = I1I((JSONObject) objI1I);
            }
            arrayList.add(objI1I);
        }
        return arrayList;
    }

    public static Map ILil(String str) {
        Preconditions.checkNotEmpty(str);
        List<String> listZza = zzx.zza(FilenameUtils.EXTENSION_SEPARATOR).zza((CharSequence) str);
        if (listZza.size() < 2) {
            f21489IL1Iii.e("Invalid idToken " + str, new Object[0]);
            return new HashMap();
        }
        try {
            Map mapM462IL = m462IL(new String(Base64Utils.decodeUrlSafeNoPadding(listZza.get(1)), "UTF-8"));
            if (mapM462IL == null) {
                return new HashMap();
            }
            return mapM462IL;
        } catch (UnsupportedEncodingException e) {
            f21489IL1Iii.e("Unable to decode token", e, new Object[0]);
            return new HashMap();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Map m462IL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject == JSONObject.NULL) {
                return null;
            }
            return I1I(jSONObject);
        } catch (Exception e) {
            throw new zzzh(e);
        }
    }
}
