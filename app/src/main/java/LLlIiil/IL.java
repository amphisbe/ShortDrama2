package LLlIiil;

import android.net.Uri;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p086firebaseauthapi.zzap;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: LLlIiil.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final zzap f1669iILLL1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f22838I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f22839IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f22840ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f22841Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f1670IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f1671lLi1LL;

    static {
        HashMap map = new HashMap();
        map.put("recoverEmail", 2);
        map.put("resetPassword", 0);
        map.put("signIn", 4);
        map.put("verifyEmail", 1);
        map.put("verifyBeforeChangeEmail", 5);
        map.put("revertSecondFactorAddition", 6);
        f1669iILLL1 = zzap.zza(map);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m2289IL(String str, String str2) {
        Uri uri = Uri.parse(str);
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames.contains(str2)) {
                return uri.getQueryParameter(str2);
            }
            if (queryParameterNames.contains("link")) {
                return Uri.parse(Preconditions.checkNotEmpty(uri.getQueryParameter("link"))).getQueryParameter(str2);
            }
            return null;
        } catch (NullPointerException | UnsupportedOperationException unused) {
            return null;
        }
    }

    public final String I1I() {
        return this.f1671lLi1LL;
    }

    public String IL1Iii() {
        return this.f22840ILil;
    }

    public IL(String str) {
        String strM2289IL = m2289IL(str, "apiKey");
        String strM2289IL2 = m2289IL(str, "oobCode");
        String strM2289IL3 = m2289IL(str, "mode");
        if (strM2289IL != null && strM2289IL2 != null && strM2289IL3 != null) {
            this.f22839IL1Iii = Preconditions.checkNotEmpty(strM2289IL);
            this.f22840ILil = Preconditions.checkNotEmpty(strM2289IL2);
            this.f22838I1I = Preconditions.checkNotEmpty(strM2289IL3);
            this.f1670IL = m2289IL(str, "continueUrl");
            this.f22841Ilil = m2289IL(str, "languageCode");
            this.f1671lLi1LL = m2289IL(str, "tenantId");
            return;
        }
        throw new IllegalArgumentException(String.format("%s, %s and %s are required in a valid action code URL", "apiKey", "oobCode", "mode"));
    }

    public static IL ILil(String str) {
        Preconditions.checkNotEmpty(str);
        try {
            return new IL(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
