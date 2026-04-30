package p017IiLi;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.p086firebaseauthapi.zzagl;
import com.google.android.gms.internal.p086firebaseauthapi.zzzh;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.TotpMultiFactorInfo;
import com.google.firebase.auth.internal.zzad;
import com.google.firebase.auth.internal.zzaf;
import com.google.firebase.auth.internal.zzz;
import com.google.firebase.auth.zzan;
import com.google.firebase.lLi1LL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ii丨丨Li.LlIl丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LlIl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public SharedPreferences f21483I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f21484IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f21485ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Logger f336IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String m459iILLL1(FirebaseUser firebaseUser) {
        JSONObject jSONObject = new JSONObject();
        if (!zzad.class.isAssignableFrom(firebaseUser.getClass())) {
            return null;
        }
        zzad zzadVar = (zzad) firebaseUser;
        try {
            jSONObject.put("cachedTokenState", zzadVar.zze());
            jSONObject.put("applicationName", zzadVar.lL().Lil());
            jSONObject.put("type", "com.google.firebase.auth.internal.DefaultFirebaseUser");
            if (zzadVar.m6519iILiiLl() != null) {
                JSONArray jSONArray = new JSONArray();
                List listM6519iILiiLl = zzadVar.m6519iILiiLl();
                int size = listM6519iILiiLl.size();
                if (listM6519iILiiLl.size() > 30) {
                    this.f336IL.w("Provider user info list size larger than max size, truncating list to %d. Actual list size: %d", 30, Integer.valueOf(listM6519iILiiLl.size()));
                    size = 30;
                }
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    zzz zzzVar = (zzz) listM6519iILiiLl.get(i);
                    if (zzzVar.getProviderId().equals("firebase")) {
                        z = true;
                    }
                    if (i == size - 1 && !z) {
                        break;
                    }
                    jSONArray.put(zzzVar.zzb());
                }
                if (!z) {
                    int i2 = size - 1;
                    while (true) {
                        if (i2 >= listM6519iILiiLl.size() || i2 < 0) {
                            break;
                        }
                        zzz zzzVar2 = (zzz) listM6519iILiiLl.get(i2);
                        if (zzzVar2.getProviderId().equals("firebase")) {
                            jSONArray.put(zzzVar2.zzb());
                            z = true;
                            break;
                        }
                        if (i2 == listM6519iILiiLl.size() - 1) {
                            jSONArray.put(zzzVar2.zzb());
                        }
                        i2++;
                    }
                    if (!z) {
                        this.f336IL.w("Malformed user object! No Firebase Auth provider id found. Provider user info list size: %d, trimmed size: %d", Integer.valueOf(listM6519iILiiLl.size()), Integer.valueOf(size));
                        if (listM6519iILiiLl.size() < 5) {
                            StringBuilder sb = new StringBuilder("Provider user info list:\n");
                            Iterator it = listM6519iILiiLl.iterator();
                            while (it.hasNext()) {
                                sb.append(String.format("Provider - %s\n", ((zzz) it.next()).getProviderId()));
                            }
                            this.f336IL.w(sb.toString(), new Object[0]);
                        }
                    }
                }
                jSONObject.put("userInfos", jSONArray);
            }
            jSONObject.put("anonymous", zzadVar.I1());
            jSONObject.put("version", "2");
            if (zzadVar.mo6482ili11() != null) {
                jSONObject.put("userMetadata", ((zzaf) zzadVar.mo6482ili11()).m6521iILLL1());
            }
            List listIL1Iii = ((C1173il) zzadVar.iI()).IL1Iii();
            if (listIL1Iii != null && !listIL1Iii.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                for (int i3 = 0; i3 < listIL1Iii.size(); i3++) {
                    jSONArray2.put(((MultiFactorInfo) listIL1Iii.get(i3)).toJson());
                }
                jSONObject.put("userMultiFactorInfo", jSONArray2);
            }
            List listLiL1 = zzadVar.LiL1();
            if (listLiL1 != null && !listLiL1.isEmpty()) {
                JSONArray jSONArray3 = new JSONArray();
                for (int i4 = 0; i4 < listLiL1.size(); i4++) {
                    jSONArray3.put(zzan.m6526LlLiLL((zzan) listLiL1.get(i4)));
                }
                jSONObject.put("passkeyInfo", jSONArray3);
            }
            return jSONObject.toString();
        } catch (Exception e) {
            this.f336IL.wtf("Failed to turn object into JSON", e, new Object[0]);
            throw new zzzh(e);
        }
    }

    public final zzad I1I(JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        zzaf zzafVarIlil;
        try {
            String string = jSONObject.getString("cachedTokenState");
            String string2 = jSONObject.getString("applicationName");
            boolean z = jSONObject.getBoolean("anonymous");
            String string3 = jSONObject.getString("version");
            String str = string3 != null ? string3 : "2";
            JSONArray jSONArray3 = jSONObject.getJSONArray("userInfos");
            int length = jSONArray3.length();
            if (length == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(zzz.m6524LlLiLL(jSONArray3.getString(i)));
            }
            zzad zzadVar = new zzad(lLi1LL.m6746ILl(string2), arrayList);
            if (!TextUtils.isEmpty(string)) {
                zzadVar.ill1LI1l(zzagl.zzb(string));
            }
            if (!z) {
                zzadVar.mo6483lIIiIlL();
            }
            zzadVar.Liil1L1l(str);
            if (jSONObject.has("userMetadata") && (zzafVarIlil = zzaf.Ilil(jSONObject.getJSONObject("userMetadata"))) != null) {
                zzadVar.LL(zzafVarIlil);
            }
            if (jSONObject.has("userMultiFactorInfo") && (jSONArray2 = jSONObject.getJSONArray("userMultiFactorInfo")) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject2 = new JSONObject(jSONArray2.getString(i2));
                    String strOptString = jSONObject2.optString("factorIdKey");
                    arrayList2.add("phone".equals(strOptString) ? PhoneMultiFactorInfo.m6504I(jSONObject2) : Objects.equals(strOptString, "totp") ? TotpMultiFactorInfo.m6506I(jSONObject2) : null);
                }
                zzadVar.LI11(arrayList2);
            }
            if (jSONObject.has("passkeyInfo") && (jSONArray = jSONObject.getJSONArray("passkeyInfo")) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    arrayList3.add(zzan.iI(new JSONObject(jSONArray.getString(i3))));
                }
                zzadVar.mo6484i11LL(arrayList3);
            }
            return zzadVar;
        } catch (zzzh e) {
            e = e;
            this.f336IL.wtf(e);
            return null;
        } catch (ArrayIndexOutOfBoundsException e2) {
            e = e2;
            this.f336IL.wtf(e);
            return null;
        } catch (IllegalArgumentException e3) {
            e = e3;
            this.f336IL.wtf(e);
            return null;
        } catch (JSONException e4) {
            e = e4;
            this.f336IL.wtf(e);
            return null;
        }
    }

    public final FirebaseUser ILil() {
        String string = this.f21483I1I.getString("com.google.firebase.auth.FIREBASE_USER", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.has("type") && "com.google.firebase.auth.internal.DefaultFirebaseUser".equalsIgnoreCase(jSONObject.optString("type"))) {
                return I1I(jSONObject);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void Ilil(String str) {
        this.f21483I1I.edit().remove(str).apply();
    }

    public LlIl(Context context, String str) {
        Preconditions.checkNotNull(context);
        this.f21485ILil = Preconditions.checkNotEmpty(str);
        this.f21484IL1Iii = context.getApplicationContext();
        this.f21483I1I = this.f21484IL1Iii.getSharedPreferences(String.format("com.google.firebase.auth.api.Store.%s", this.f21485ILil), 0);
        this.f336IL = new Logger("StorageHelpers", new String[0]);
    }

    public final zzagl IL1Iii(FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(firebaseUser);
        String string = this.f21483I1I.getString(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", firebaseUser.mo6481iiIIi11()), null);
        if (string == null) {
            return null;
        }
        return zzagl.zzb(string);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m458IL(FirebaseUser firebaseUser, zzagl zzaglVar) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzaglVar);
        this.f21483I1I.edit().putString(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", firebaseUser.mo6481iiIIi11()), zzaglVar.zzf()).apply();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m460lLi1LL(FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(firebaseUser);
        String strM459iILLL1 = m459iILLL1(firebaseUser);
        if (!TextUtils.isEmpty(strM459iILLL1)) {
            this.f21483I1I.edit().putString("com.google.firebase.auth.FIREBASE_USER", strM459iILLL1).apply();
        }
    }
}
