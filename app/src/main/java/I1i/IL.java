package I1i;

import android.text.TextUtils;
import com.facebook.share.internal.ShareConstants;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import ii1.lLi1LL;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import lILi1lLl.iILLL1;
import org.json.JSONObject;
import p116il1L.LlLLL;

/* JADX INFO: renamed from: I1i.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL implements InterfaceC1159ILl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final iILLL1 f21149I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21150IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f21151ILil;

    public IL(String str, lLi1LL lli1ll) {
        this(str, lli1ll, iILLL1.m12885lLi1LL());
    }

    public IL(String str, lLi1LL lli1ll, iILLL1 iilll1) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f21149I1I = iilll1;
        this.f21151ILil = lli1ll;
        this.f21150IL1Iii = str;
    }

    public final void I1I(ii1.IL il2, String str, String str2) {
        if (str2 != null) {
            il2.m10299IL(str, str2);
        }
    }

    public final ii1.IL ILil(ii1.IL il2, lIiI liii) {
        I1I(il2, "X-CRASHLYTICS-GOOGLE-APP-ID", liii.f21159IL1Iii);
        I1I(il2, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        I1I(il2, "X-CRASHLYTICS-API-CLIENT-VERSION", LlLLL.m10574ILl());
        I1I(il2, "Accept", "application/json");
        I1I(il2, "X-CRASHLYTICS-DEVICE-MODEL", liii.f21160ILil);
        I1I(il2, "X-CRASHLYTICS-OS-BUILD-VERSION", liii.f21158I1I);
        I1I(il2, "X-CRASHLYTICS-OS-DISPLAY-VERSION", liii.f131IL);
        I1I(il2, "X-CRASHLYTICS-INSTALLATION-ID", liii.f21161Ilil.IL1Iii().I1I());
        return il2;
    }

    public final JSONObject Ilil(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            this.f21149I1I.m12888Ll1("Failed to parse settings JSON from " + this.f21150IL1Iii, e);
            this.f21149I1I.ILL("Settings response " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ii1.IL m181IL(Map map) {
        return this.f21151ILil.IL1Iii(this.f21150IL1Iii, map).m10299IL("User-Agent", "Crashlytics Android SDK/" + LlLLL.m10574ILl()).m10299IL("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m182IiL(int i) {
        return i == 200 || i == 201 || i == 202 || i == 203;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Map m184lLi1LL(lIiI liii) {
        HashMap map = new HashMap();
        map.put("build_version", liii.f132IiL);
        map.put("display_version", liii.f134iILLL1);
        map.put(ShareConstants.FEED_SOURCE_PARAM, Integer.toString(liii.f133L11I));
        String str = liii.f135lLi1LL;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    @Override // I1i.InterfaceC1159ILl
    public JSONObject IL1Iii(lIiI liii, boolean z) {
        CrashlyticsWorkers.checkBlockingThread();
        if (z) {
            try {
                Map mapM184lLi1LL = m184lLi1LL(liii);
                ii1.IL ilILil = ILil(m181IL(mapM184lLi1LL), liii);
                this.f21149I1I.ILil("Requesting settings from " + this.f21150IL1Iii);
                this.f21149I1I.m12889L11I("Settings query params were: " + mapM184lLi1LL);
                return m183iILLL1(ilILil.I1I());
            } catch (IOException e) {
                this.f21149I1I.Ilil("Settings request failed.", e);
                return null;
            }
        }
        throw new RuntimeException("An invalid data collection token was used.");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public JSONObject m183iILLL1(ii1.iILLL1 iilll1) {
        int iILil = iilll1.ILil();
        this.f21149I1I.m12889L11I("Settings response code was: " + iILil);
        if (m182IiL(iILil)) {
            return Ilil(iilll1.IL1Iii());
        }
        this.f21149I1I.m12886IL("Settings request failed; (status: " + iILil + ") from " + this.f21150IL1Iii);
        return null;
    }
}
