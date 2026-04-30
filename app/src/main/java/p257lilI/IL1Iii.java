package p257lilI;

import android.content.SharedPreferences;
import android.util.Base64;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.stats.CodePackage;
import com.google.firebase.lLi1LL;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final String[] f33730I1I = {ProxyConfig.MATCH_ALL_SCHEMES, "FCM", CodePackage.GCM, ""};

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final SharedPreferences f33731IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f33732ILil;

    public final String IL1Iii(String str, String str2) {
        return "|T|" + str + "|" + str2;
    }

    public final PublicKey Ilil(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            e.toString();
            return null;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String m16499IL(String str) {
        try {
            return new JSONObject(str).getString(BidResponsed.KEY_TOKEN);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String m16500IiL() {
        synchronized (this.f33731IL1Iii) {
            try {
                String string = this.f33731IL1Iii.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyIlil = Ilil(string);
                if (publicKeyIlil == null) {
                    return null;
                }
                return I1I(publicKeyIlil);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String m16501L11I() {
        synchronized (this.f33731IL1Iii) {
            try {
                for (String str : f33730I1I) {
                    String string = this.f33731IL1Iii.getString(IL1Iii(this.f33732ILil, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = m16499IL(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String m16502iILLL1() {
        String string;
        synchronized (this.f33731IL1Iii) {
            string = this.f33731IL1Iii.getString("|S|id", null);
        }
        return string;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m16503lLi1LL() {
        synchronized (this.f33731IL1Iii) {
            try {
                String strM16502iILLL1 = m16502iILLL1();
                if (strM16502iILLL1 != null) {
                    return strM16502iILLL1;
                }
                return m16500IiL();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public IL1Iii(lLi1LL lli1ll) {
        this.f33731IL1Iii = lli1ll.m6751Ll1().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f33732ILil = ILil(lli1ll);
    }

    public static String I1I(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static String ILil(lLi1LL lli1ll) {
        String strM6430IL = lli1ll.LlLI1().m6430IL();
        if (strM6430IL != null) {
            return strM6430IL;
        }
        String strI1I = lli1ll.LlLI1().I1I();
        if (!strI1I.startsWith("1:") && !strI1I.startsWith("2:")) {
            return strI1I;
        }
        String[] strArrSplit = strI1I.split(":");
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }
}
