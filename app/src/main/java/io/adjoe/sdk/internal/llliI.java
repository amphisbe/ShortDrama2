package io.adjoe.sdk.internal;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.safedk.android.analytics.brandsafety.m;
import com.smartdigimkt.d0.b;
import com.smartdigimkt.d2.a;
import com.smartdigimkt.y4.g;
import io.adjoe.core.net.k0;
import io.adjoe.core.net.x;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeUserProfile;
import io.adjoe.sdk.internal.AdjoeActivity;
import io.adjoe.sdk.internal.I11L;
import io.adjoe.sdk.internal.L11I;
import io.adjoe.sdk.internal.iIlLiL;
import io.adjoe.sdk.internal.lL;
import io.adjoe.sdk.internal.llL1ii;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p034Il.AbstractC0028;
import p034Il.AbstractC1215lL;
import p034Il.AbstractC1217LLlI1;
import p034Il.C1;
import p034Il.C1210lIII;
import p034Il.C1214ili;
import p034Il.ILI1Ll;
import p034Il.IillIi;
import p034Il.L1l;
import p034Il.L1li1;
import p034Il.LLL;
import p034Il.LiL1;
import p034Il.LlIl;
import p034Il.iI1LI;
import p034Il.iIl1il;
import p034Il.iIlL1;
import p034Il.iLiLI;
import p034Il.iliiL;
import p034Il.ill1LI1l;
import p034Il.lLIL1;
import p034Il.lliiI1;
import p139il1Li.AbstractC1073;
import p139il1Li.C3510ill;
import p139il1Li.I;
import p139il1Li.IIi;
import p139il1Li.L111;
import p139il1Li.LlLiLL;
import p139il1Li.iILLl;
import p139il1Li.ili11;
import p139il1Li.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class llliI {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static llliI f15980IiL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f30636I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public PlaytimeOptions f30637IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f30638ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final HashMap f30639Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f15981IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final llI f15982iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f15983lLi1LL;

    public class I1I implements p139il1Li.llI {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f30640IL1Iii;

        public I1I(Context context) {
            this.f30640IL1Iii = context;
        }

        @Override // p139il1Li.llI
        public final void a(int i, int i2) {
            Intent intent = new Intent();
            intent.setAction("io.adjoe.sdk.DOWNLOAD_PROGRESS");
            intent.putExtra("total", i2);
            intent.putExtra("progress", i);
            if (i2 == i) {
                llliI.this.f15982iILLL1.m10916lLi1LL("ba", Boolean.FALSE);
            }
            this.f30640IL1Iii.sendBroadcast(intent);
        }
    }

    public class IL1Iii extends iliiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ iliiL f30642IL1Iii;

        public IL1Iii(iliiL iliil) {
            this.f30642IL1Iii = iliil;
        }

        @Override // p034Il.iliiL
        public final void IL1Iii(x xVar) {
            this.f30642IL1Iii.IL1Iii(xVar);
        }

        @Override // p034Il.iliiL
        /* JADX INFO: renamed from: I丨L */
        public final void mo1182IL(JSONObject jSONObject) {
            this.f30642IL1Iii.mo1182IL(jSONObject);
        }
    }

    public class ILil extends iliiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ iliiL f30643IL1Iii;

        public ILil(iliiL iliil) {
            this.f30643IL1Iii = iliil;
        }

        @Override // p034Il.iliiL
        public final void IL1Iii(x xVar) {
            this.f30643IL1Iii.IL1Iii(xVar);
        }

        @Override // p034Il.iliiL
        /* JADX INFO: renamed from: I丨L */
        public final void mo1182IL(JSONObject jSONObject) {
            this.f30643IL1Iii.mo1182IL(jSONObject);
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.llliI$I丨L, reason: invalid class name */
    public class IL implements AdjoeProtectionLibrary.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ I f30644IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ iILLL1 f30645ILil;

        public IL(I i, iILLL1 iilll1) {
            this.f30644IL1Iii = i;
            this.f30645ILil = iilll1;
        }

        @Override // io.adjoe.protection.AdjoeProtectionLibrary.ILil
        public final void onError(Exception exc) {
            StringBuilder sbIL1Iii = L111.IL1Iii("Unable to add token to header");
            sbIL1Iii.append(exc.getMessage());
            iIlL1.m1228L11I("AdjoeBackend", sbIL1Iii.toString());
            iILLL1 iilll1 = this.f30645ILil;
            I i = this.f30644IL1Iii;
            LL1IL ll1il = (LL1IL) iilll1;
            ll1il.getClass();
            try {
                ll1il.f30585I1I.m10932l(i, ll1il.f30586IL1Iii, ll1il.f30587ILil);
            } catch (Exception e) {
                throw new C1214ili(807, "response == null", e);
            }
        }

        @Override // io.adjoe.protection.AdjoeProtectionLibrary.ILil
        public final void onSuccess(String str) {
            iIlL1.m1228L11I("AdjoeBackend", p139il1Li.I1I.IL1Iii("Add token to header", str));
            this.f30644IL1Iii.ILil(str);
            iILLL1 iilll1 = this.f30645ILil;
            I i = this.f30644IL1Iii;
            LL1IL ll1il = (LL1IL) iilll1;
            ll1il.getClass();
            try {
                ll1il.f30585I1I.m10932l(i, ll1il.f30586IL1Iii, ll1il.f30587ILil);
            } catch (Exception e) {
                throw new C1214ili(807, "response == null", e);
            }
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.llliI$iI丨LLL1, reason: invalid class name */
    public static abstract class iILLL1 {
        public iILLL1() {
        }

        public /* synthetic */ iILLL1(lLi1LL lli1ll) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.llliI$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends iliiL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ IillIi f30646I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f30647IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ PlaytimeOptions f30648ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ lL f15984IL;

        public lLi1LL(Context context, PlaytimeOptions playtimeOptions, IillIi iillIi, lL lLVar) {
            this.f30647IL1Iii = context;
            this.f30648ILil = playtimeOptions;
            this.f30646I1I = iillIi;
            this.f15984IL = lLVar;
        }

        @Override // p034Il.iliiL
        public final void IL1Iii(x xVar) {
            if (xVar.a == 406) {
                try {
                    llliI.LlLI1(llliI.this, this.f30647IL1Iii, new C1(new JSONObject(xVar.b)), 2, true, this.f30648ILil.getWrapper());
                } catch (Exception e) {
                    iIlL1.m1231il("AdjoeBackend", "Exception while handling init response", e);
                }
            }
            if (this.f15984IL != null) {
                iIlL1.m1229iILLL1("AdjoeActivity", "Error on sending options");
            }
            super.IL1Iii(xVar);
            throw null;
        }

        @Override // p034Il.iliiL
        /* JADX INFO: renamed from: I丨L */
        public final void mo1182IL(JSONObject jSONObject) {
            C1 c1 = new C1(jSONObject);
            llliI.LlLI1(llliI.this, this.f30647IL1Iii, c1, 1, false, this.f30648ILil.getWrapper());
            llliI.Lil(llliI.this, this.f30647IL1Iii, c1);
            this.f30646I1I.m1241lLi1LL(this.f30647IL1Iii);
            lL lLVar = this.f15984IL;
            if (lLVar != null) {
                ((AdjoeActivity.ILil) lLVar).ILil();
            }
        }
    }

    public final void I11L(Context context, iliiL iliil) {
        try {
            Ilil(context);
            iIlLiL(new I(ShareTarget.METHOD_GET, L1l.IL1Iii("/v1/user/%s/device/%s/sdk/%s/usage", (String) this.f15982iILLL1.m10913IL("f", String.class, null), this.f30636I1I, this.f30638ILil), m10921L111(context), (Map) null), false, iliil);
        } catch (d1 e) {
            iliil.IL1Iii(new x(e));
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m10920IiL(Context context, p139il1Li.LL1IL ll1il) {
        String str;
        Context applicationContext = context.getApplicationContext();
        String str2 = this.f30638ILil;
        if (str2 == null || str2.isEmpty() || (str = (String) this.f15982iILLL1.m10913IL("f", String.class, null)) == null) {
            return;
        }
        Map mapI1I = AbstractC0028.I1I(applicationContext, ll1il.Ilil());
        Map mapILil = ll1il.ILil();
        Map mapI1I2 = ll1il.I1I();
        try {
            LLL lll2 = new LLL(ll1il.m11090IL(), ll1il.IL1Iii().toString().toLowerCase(), this.f15983lLi1LL, I11L.m10803L11(applicationContext), applicationContext.getPackageName());
            lll2.ILil(mapILil);
            lll2.I1I(mapI1I2);
            try {
                m10932l(new I(L1l.IL1Iii("/v1/user/%s/device/%s/sdk/%s/event", str, ((Boolean) this.f15982iILLL1.m10913IL("i", Boolean.class, Boolean.FALSE)).booleanValue() ? this.f30636I1I : this.f15981IL, this.f30638ILil), m10921L111(applicationContext), mapI1I, lll2.IL1Iii().toString()), true, new iliiL());
            } catch (Exception e) {
                iIlL1.m1226IiL("AdjoeBackend", "Event Error", e);
            }
        } catch (JSONException e2) {
            throw new C1214ili(810, "Failed to build the request body", e2);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m10922Ll1(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        try {
            Ilil(context);
            try {
                m10932l(new I(L1l.IL1Iii("/v1/failed-campaign-click/targeting-group/%s/user/%s/device/%s/sdk/%s", str, (String) this.f15982iILLL1.m10913IL("f", String.class, null), this.f30636I1I, this.f30638ILil), m10921L111(context), (Map) null, new ill1LI1l(str2, str3, str4, str5, str6, str7).IL1Iii().toString()), true, new iliiL());
            } catch (JSONException e) {
                throw new C1214ili(819, "Failed to build request body", e);
            }
        } catch (d1 e2) {
            iIlL1.m1231il("AdjoeBackend", "Cannot make backend request.", e2);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10929lLi1LL(Context context, iliiL iliil) {
        try {
            Ilil(context);
            iIlLiL(new I(ShareTarget.METHOD_GET, L1l.IL1Iii("/v1/reward/offerwall/sdk/%s/user/%s/device/%s", this.f30638ILil, (String) this.f15982iILLL1.m10913IL("f", String.class, null), this.f30636I1I), m10921L111(context), (Map) null), false, iliil);
        } catch (d1 e) {
            iliil.IL1Iii(new x(e));
            throw null;
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m10931lL(Context context) {
        try {
            Ilil(context);
            if (!((Boolean) this.f15982iILLL1.m10913IL(CmcdConfiguration.KEY_BUFFER_LENGTH, Boolean.class, Boolean.FALSE)).booleanValue()) {
                iIlL1.m1228L11I("AdjoeBackend", "Skipping PIR Engagement Suppression Check, PIR Disabled for SDK");
            } else {
                iIlLiL(new I(ShareTarget.METHOD_GET, L1l.IL1Iii("/v2/reward/advance/sdk/%s/user/%s/device/%s/engagement", this.f30638ILil, (String) this.f15982iILLL1.m10913IL("f", String.class, null), this.f30636I1I), m10921L111(context), (Map) null), true, new lLIL1(context));
            }
        } catch (d1 e) {
            iIlL1.m1231il("AdjoeBackend", "Exception when getting PIR Engagement Suppression list", e);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m109331(Context context) {
        try {
            Ilil(context);
            iIlLiL(new I(ShareTarget.METHOD_GET, L1l.IL1Iii("/v2/reward/advance/sdk/%s/user/%s/device/%s/progress", this.f30638ILil, (String) this.f15982iILLL1.m10913IL("f", String.class, null), this.f30636I1I), m10921L111(context), (Map) null), true, new L111(this, context));
        } catch (d1 e) {
            iIlL1.m1231il("AdjoeBackend", "Exception when getting PIR Rewards", e);
        }
    }

    public static synchronized llliI ILil(llI lli2, iILLl iilll) {
        try {
            try {
                if (f15980IiL == null) {
                    f15980IiL = new llliI(lli2, iilll);
                }
            } catch (IllegalStateException e) {
                iIlL1.m1226IiL("AdjoeBackend", "Error while instantiating Backend API helper.", e);
                throw new PlaytimeException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f15980IiL;
    }

    public static void Lil(llliI lllii, Context context, C1 c1) {
        boolean zBooleanValue = ((Boolean) lllii.f15982iILLL1.m10913IL("config_UseHostedBundle", Boolean.class, Boolean.FALSE)).booleanValue();
        if (!c1.f908li11.isEmpty() && zBooleanValue) {
            lllii.f15982iILLL1.m10916lLi1LL("al", c1.f908li11);
            C3402ILl.Ilil().ILil(context, new p139il1Li.LL1IL("used_hosted_bundle", k0.b));
            return;
        }
        if (!c1.f904iI1iI || c1.f903LlLiLL.isEmpty()) {
            iIlL1.m1227Ll1("AdjoeBackend", "No bundles in SDK init response");
            return;
        }
        for (C1210lIII c1210lIII : c1.f903LlLiLL) {
            if (!c1210lIII.f884ill.isEmpty()) {
                try {
                    lllii.m10930il(context, c1210lIII.f884ill, c1210lIII.f885, c1210lIII.f883L11);
                    C3402ILl.Ilil().ILil(context, new p139il1Li.LL1IL("used_downloaded_bundle", k0.b));
                } catch (Exception e) {
                    iIlL1.m1231il("AdjoeBackend", "Exception while downloading JS Bundle", e);
                    throw new C1214ili(822, "Exception while downloading JS Bundle", e);
                }
            }
        }
    }

    public static void LlLI1(llliI lllii, Context context, C1 c1, int i, boolean z, String str) {
        int i2;
        String string;
        lllii.getClass();
        iIlL1.I1I("AdjoeBackend", "init response " + c1);
        lllii.f15982iILLL1.m10916lLi1LL("w", Boolean.FALSE);
        StringBuilder sb = new StringBuilder();
        sb.append("Comparing the External User Id between saved id (");
        sb.append((String) lllii.f15982iILLL1.m10913IL(g.p, String.class, null));
        sb.append(") and init response (");
        iIlL1.m1228L11I("AdjoeBackend", p139il1Li.lLi1LL.IL1Iii(sb, c1.f906ill, ")"));
        if (!AbstractC1215lL.I1I(c1.f906ill)) {
            lllii.f15982iILLL1.m10916lLi1LL(g.p, c1.f906ill);
        }
        StringBuilder sbIL1Iii = L111.IL1Iii("Comparing the userUUID between saved id (");
        sbIL1Iii.append((String) lllii.f15982iILLL1.m10913IL("f", String.class, null));
        sbIL1Iii.append(") and init response (");
        iIlL1.m1228L11I("AdjoeBackend", p139il1Li.lLi1LL.IL1Iii(sbIL1Iii, c1.f909, ")"));
        if (!AbstractC1215lL.I1I(c1.f909)) {
            lllii.f15982iILLL1.m10916lLi1LL("f", c1.f909);
        }
        if (c1.f900L11) {
            iIlL1.m1228L11I("AdjoeBackend", "This user is a new user");
        }
        if (c1.f21972i1) {
            iIlL1.m1228L11I("AdjoeBackend", "This user supports pir rewards");
        }
        if (!AbstractC1215lL.I1I(c1.f905ili11)) {
            iIlL1.f21962IL1Iii.set(new C3510ill(C1069.IL1Iii(context), c1.f905ili11, str));
        }
        lllii.f15982iILLL1.m10916lLi1LL(CmcdConfiguration.KEY_BUFFER_LENGTH, Boolean.valueOf(c1.f21972i1));
        lllii.f15982iILLL1.m10916lLi1LL("ad", Boolean.valueOf(c1.f900L11));
        lllii.f15982iILLL1.m10916lLi1LL("ao", Boolean.valueOf(c1.f902LlIl));
        lllii.f15982iILLL1.m10916lLi1LL("bm", Boolean.valueOf(c1.f898IIiI));
        lllii.f15982iILLL1.m10916lLi1LL("am", Boolean.valueOf(c1.f907lliiI1));
        lllii.f15982iILLL1.m10916lLi1LL("bb", c1.f897I1L11L);
        lllii.f15982iILLL1.m10916lLi1LL("bc", c1.f899ILLIi);
        lllii.f15982iILLL1.m10916lLi1LL("aucce", Boolean.valueOf(c1.f901LIl));
        lllii.I11li1("config_", c1.f21971LLL);
        String str2 = (String) lllii.f15982iILLL1.m10913IL("config_EventsTrackingMap", String.class, "");
        try {
            if (!str2.isEmpty()) {
                JSONArray jSONArray = new JSONArray(str2);
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i3);
                    String strOptString = jSONObject.optString("adjoeEvent", "");
                    String strOptString2 = jSONObject.optString("publisherEvent", "");
                    if (!strOptString.isEmpty() && !strOptString2.isEmpty()) {
                        C3402ILl.Ilil().m10840lLi1LL(strOptString, strOptString2);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!z) {
            try {
                JSONObject jSONObject2 = c1.f21973iI;
                if (jSONObject2 == null) {
                    throw new C1214ili(a.s, "Permission is not provided");
                }
                boolean z2 = jSONObject2.getBoolean("Accepted");
                if (z2) {
                    string = jSONObject2.getString("AcceptanceDate");
                    i2 = jSONObject2.getInt("AcceptanceVersion");
                } else {
                    i2 = 0;
                    string = null;
                }
                if (!z2) {
                    lllii.f15982iILLL1.m10916lLi1LL("i", Boolean.FALSE);
                }
                AdjoeProtectionLibrary.iIlLiL(context, z2);
                if (z2) {
                    lllii.f15982iILLL1.m10916lLi1LL("j", string);
                    lllii.f15982iILLL1.m10916lLi1LL("k", Integer.valueOf(i2));
                }
                if (z2 && I11L.m10830i11LL(context)) {
                    lllii.f15982iILLL1.m10916lLi1LL(com.smartdigimkt.b0.a.P, 303020);
                    lllii.f15982iILLL1.m10916lLi1LL("be", 0);
                }
            } catch (JSONException e2) {
                throw new C1214ili(804, e2);
            }
        }
        llI lli2 = lllii.f15982iILLL1;
        if (i == 0) {
            throw null;
        }
        lli2.m10916lLi1LL("m", Integer.valueOf(i - 1));
        JSONArray jSONArray2 = c1.f21974iIilII1;
        if (jSONArray2 == null) {
            iIlL1.m1227Ll1("AdjoeBackend", "No bundle configs in SDK init response");
            return;
        }
        lllii.I11li1("config_bundle_", jSONArray2);
        String str3 = (String) lllii.f15982iILLL1.m10913IL("config_bundle_overwriteTexts", String.class, "");
        try {
            if (str3.isEmpty()) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(str3);
            Iterator<String> itKeys = jSONObject3.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject4 = jSONObject3.getJSONObject(next);
                if (jSONObject4.has("playtime_reward_notification")) {
                    String string2 = jSONObject4.getString("playtime_reward_notification");
                    lllii.f15982iILLL1.m10916lLi1LL(next + "_playtime_reward_notification", string2);
                }
                if (jSONObject4.has("advance_reward_notification")) {
                    String string3 = jSONObject4.getString("advance_reward_notification");
                    lllii.f15982iILLL1.m10916lLi1LL(next + "_advance_reward_notification", string3);
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public final void I11li1(String str, JSONArray jSONArray) {
        try {
            for (String str2 : this.f15982iILLL1.m10915iILLL1()) {
                if (str2.startsWith(str)) {
                    this.f15982iILLL1.Ilil(str2);
                }
            }
            if (jSONArray != null && jSONArray.length() != 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString("Name");
                    Object obj = jSONObject.get("Value");
                    String str3 = str + string;
                    if (obj instanceof Integer) {
                        this.f15982iILLL1.m10916lLi1LL(str3, obj);
                    } else if (obj instanceof Long) {
                        this.f15982iILLL1.m10916lLi1LL(str3, obj);
                    } else if (obj instanceof Double) {
                        this.f15982iILLL1.m10916lLi1LL(str3, obj);
                    } else if (obj instanceof String) {
                        this.f15982iILLL1.m10916lLi1LL(str3, obj);
                    } else if (obj instanceof Boolean) {
                        this.f15982iILLL1.m10916lLi1LL(str3, obj);
                    }
                }
            }
        } catch (JSONException e) {
            iIlL1.m1230lLi1LL("AdjoeBackend", e);
        }
    }

    public final void ILL(Context context, String str, iliiL iliil) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("adjoe_icon_");
            DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
            sb.append(System.currentTimeMillis());
            sb.append(".png");
            String string = sb.toString();
            String absolutePath = context.getCacheDir().getAbsolutePath();
            byte[] bArr = null;
            I i = new I(ShareTarget.METHOD_GET, str, this.f30639Ilil, (Map) null);
            i.m11086L11I();
            IIi iIiILil = AbstractC1073.ILil(i, absolutePath, string, null);
            if (!iIiILil.m11089IL()) {
                iIlL1.m1231il("AdjoeBackend", "Icon onError: ", iIiILil.ILil());
                iliil.IL1Iii(iIiILil.ILil());
                return;
            }
            File file = new File(context.getCacheDir(), string);
            if (!file.exists()) {
                iliil.IL1Iii(new x("No downloaded file found.", 704));
                return;
            }
            try {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
                if (bitmapDecodeFile != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmapDecodeFile.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        if (byteArray.length != 0) {
                            bArr = byteArray;
                        }
                    } catch (Exception unused) {
                    }
                }
                if (!file.delete()) {
                    iIlL1.m1227Ll1("AdjoeBackend", "Icon onDownloadComplete: Could not delete downloaded image");
                }
                iliil.Ilil(bArr);
            } catch (Exception e) {
                iIlL1.m1231il("AdjoeBackend", "Icon onDownloadComplete: ", e);
                iliil.IL1Iii(new x("Icon is not accessible.", e, TypedValues.TransitionType.TYPE_INTERPOLATOR));
            }
        } catch (Exception e2) {
            iIlL1.m1231il("AdjoeBackend", "unhandled error in doDownloadIconData", e2);
            iliil.IL1Iii(new x("An error occurred while downloading the icon.", e2, 704));
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m10918ILl(Context context, Set set, iliiL iliil) {
        String str;
        DefaultConstructorMarker defaultConstructorMarker = null;
        try {
            Ilil(context);
            if (set.isEmpty()) {
                iliil.IL1Iii(new x("Usage argument is empty", 821));
                throw null;
            }
            Map mapLL1IL = C3403lIII.f30629ILil.IL1Iii(context).LL1IL();
            HashMap map = new HashMap();
            for (L1li1 l1li1 : mapLL1IL.values()) {
                map.put(l1li1.m12061(), Boolean.valueOf(l1li1.m1195l1IIi1()));
            }
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = set.iterator();
                while (true) {
                    str = "usage-collection";
                    if (!it.hasNext()) {
                        break;
                    }
                    LlIl llIl2 = (LlIl) it.next();
                    if (llIl2.ILL() == llIl2.m1211Ll1()) {
                        Intrinsics.checkNotNullParameter("usage-collection", "category");
                        new iIi1(str, defaultConstructorMarker).ILil("Found app usage with start == stop").m10882IL("UsageStart", llIl2.ILL()).m10882IL("UsageStop", llIl2.m1211Ll1()).Ilil("UsagePackage", llIl2.m1212L11I()).m10885lLi1LL("UsageIsPartnerApp", llIl2.Lil()).Ilil("AllUsage", set.toString()).m10883IiL();
                    } else {
                        arrayList.add(new lL.IL1Iii(llIl2.m1212L11I(), I11L.m10822lIiI(llIl2.ILL()), I11L.m10822lIiI(llIl2.m1211Ll1()), map.containsKey(llIl2.m1212L11I()) && !I11L.m10823lIII(map.get(llIl2.m1212L11I()))));
                    }
                }
                if (arrayList.isEmpty()) {
                    Intrinsics.checkNotNullParameter("usage-collection", "category");
                    new iIi1(str, defaultConstructorMarker).ILil("aborted (empty) usage request.").m10883IiL();
                    return;
                }
                JSONObject jSONObjectIL1Iii = new lL(arrayList).IL1Iii();
                String strIL1Iii = L1l.IL1Iii("/v1/user/%s/device/%s/sdk/%s/usage", (String) this.f15982iILLL1.m10913IL("f", String.class, null), this.f30636I1I, this.f30638ILil);
                C3402ILl.Ilil().ILil(context, new p139il1Li.LL1IL("send_usage", k0.c));
                I i = new I(strIL1Iii, m10921L111(context), (Map) null, jSONObjectIL1Iii.toString());
                if (((Boolean) this.f15982iILLL1.m10913IL("config_SendPlayIntegrityToken", Boolean.class, Boolean.FALSE)).booleanValue()) {
                    m10923L11I(context, i, new LL1IL(this, iliil));
                } else {
                    m10932l(i, true, iliil);
                }
            } catch (JSONException e) {
                throw new C1214ili(813, "Failed to build request body", e);
            }
        } catch (d1 e2) {
            iliil.IL1Iii(new x(e2));
            throw null;
        }
    }

    public final void Ilil(Context context) throws d1 {
        if (context == null) {
            throw new d1(b.a);
        }
        String str = this.f30638ILil;
        if (str == null || str.isEmpty()) {
            throw new d1("invalid SDK hash");
        }
        if (ili11.IL1Iii(((Integer) this.f15982iILLL1.m10913IL("m", Integer.class, 0)).intValue()) == 2) {
            throw new d1("not available for this user");
        }
        llI lli2 = this.f15982iILLL1;
        Boolean bool = Boolean.FALSE;
        if (!((Boolean) lli2.m10913IL("i", Boolean.class, bool)).booleanValue()) {
            throw new d1("user has not accepted TOS");
        }
        if (!I11L.m10830i11LL(context) && !((Boolean) this.f15982iILLL1.m10913IL(CmcdConfiguration.KEY_BUFFER_LENGTH, Boolean.class, bool)).booleanValue()) {
            throw new d1("user has not accepted usage permission");
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m10919IL(long j) {
        try {
            m10932l(new I(L1l.IL1Iii("/v1/frontend-metric/android", new Object[0]), m10921L111(C3402ILl.IL1Iii()), (Map) null, new iIl1il(j).IL1Iii().toString()), true, new iliiL());
        } catch (Exception unused) {
        }
    }

    public final void LL1IL(Context context) throws d1 {
        ApplicationInfo appInfo;
        try {
            Ilil(context);
            String str = (String) this.f15982iILLL1.m10913IL("f", String.class, null);
            if (I11L.m10830i11LL(context) && ((Integer) this.f15982iILLL1.m10913IL("l", Integer.class, 0)).intValue() == 0) {
                try {
                    UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
                    PackageManager packageManager = context.getPackageManager();
                    if (usageStatsManager == null) {
                        throw new d1("usage permission is not accepted");
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Map<String, UsageStats> mapQueryAndAggregateUsageStats = usageStatsManager.queryAndAggregateUsageStats(jCurrentTimeMillis - 31536000000L, jCurrentTimeMillis);
                    if (mapQueryAndAggregateUsageStats == null) {
                        throw new d1("usage permission is not accepted");
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, UsageStats> entry : mapQueryAndAggregateUsageStats.entrySet()) {
                        try {
                            appInfo = packageManager.getApplicationInfo(entry.getKey(), 0);
                            Intrinsics.checkNotNullParameter(appInfo, "appInfo");
                        } catch (Exception unused) {
                        }
                        boolean z = (appInfo.flags & 1) != 0;
                        arrayList.add(new llL1ii.IL1Iii(entry.getKey(), entry.getValue().getTotalTimeInForeground() / 1000, z));
                    }
                    m10932l(new I(L1l.IL1Iii("/v1/user/%s/device/%s/sdk/%s/usage_history", str, this.f30636I1I, this.f30638ILil), m10921L111(context), (Map) null, new llL1ii(arrayList).IL1Iii().toString()), true, new iI1LI(this));
                } catch (JSONException e) {
                    throw new C1214ili(811, "Failed to build request body", e);
                }
            }
        } catch (d1 e2) {
            iIlL1.m1231il("AdjoeBackend", "Cannot make backend request.", e2);
            throw e2;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m10923L11I(Context context, I i, iILLL1 iilll1) {
        StringBuilder sb = new StringBuilder();
        sb.append(i.m11087iILLL1());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        String strIL1Iii = "";
        sb.append(i.Ilil().replaceFirst("https://prod.adjoe.zone", ""));
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(i.m11085IiL());
        for (Map.Entry entry : treeMap.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append(m.ae);
            sb.append((String) entry.getValue());
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        TreeMap treeMap2 = new TreeMap(comparator);
        treeMap2.putAll(i.m11088lLi1LL());
        for (Map.Entry entry2 : treeMap2.entrySet()) {
            if (((String) entry2.getKey()).startsWith("Adjoe-") && entry2.getValue() != null) {
                sb.append(((String) entry2.getKey()).toLowerCase());
                sb.append(": ");
                sb.append(((String) entry2.getValue()).toLowerCase());
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(i.I1I());
        try {
            strIL1Iii = AbstractC1217LLlI1.IL1Iii(AbstractC1217LLlI1.I1I(sb.toString()));
        } catch (NoSuchAlgorithmException e) {
            StringBuilder sbIL1Iii = L111.IL1Iii("getRequestHash ");
            sbIL1Iii.append(e.getMessage());
            iIlL1.m1228L11I("AdjoeBackend", sbIL1Iii.toString());
        }
        AdjoeProtectionLibrary.m10727lIlii(context, strIL1Iii, new IL(i, iilll1));
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m10924LlLLL(Context context, String str, String str2, iliiL iliil) {
        m10932l(new I(str, m10921L111(context), (Map) null, str2), true, new ILil(iliil));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m10925iILLL1(Context context, PlaytimeOptions playtimeOptions, boolean z, p139il1Li.lL lLVar, boolean z2) {
        ?? r6;
        Integer num;
        Class cls;
        String strIL1Iii;
        Point pointI1 = I11L.I1(context);
        boolean zBooleanValue = ((Boolean) this.f15982iILLL1.m10913IL("i", Boolean.class, Boolean.FALSE)).booleanValue();
        String str = (String) this.f15982iILLL1.m10913IL("j", String.class, null);
        int iIntValue = ((Integer) this.f15982iILLL1.m10913IL("k", Integer.class, 0)).intValue();
        String str2 = (String) this.f15982iILLL1.m10913IL(g.p, String.class, null);
        String str3 = (String) this.f15982iILLL1.m10913IL("f", String.class, null);
        boolean z3 = z | ((((Integer) this.f15982iILLL1.m10913IL(com.smartdigimkt.b0.a.P, Integer.class, -1)).intValue() == 303020 && ((Integer) this.f15982iILLL1.m10913IL("be", Integer.class, -1)).intValue() == 0) ? false : true);
        IillIi iillIi = new IillIi();
        if (AbstractC1215lL.m1243IL(this.f30636I1I, this.f30638ILil) || "error_reading".equals(this.f30636I1I)) {
            throw new C1214ili(801, "Device Error.");
        }
        try {
            String str4 = pointI1.x + "x" + pointI1.y;
            String userId = playtimeOptions.getUserId();
            String strILil = AbstractC1215lL.ILil(userId, str2);
            if (!AbstractC1215lL.I1I(userId) && !userId.equals(str2)) {
                this.f15982iILLL1.m10916lLi1LL(g.p, userId);
            }
            LiL1 liL1 = new LiL1(context, this.f30638ILil, str4, this.f15981IL, this.f30636I1I, strILil, zBooleanValue);
            liL1.ILil(playtimeOptions.getExtensions());
            PlaytimeUserProfile userProfile = playtimeOptions.getUserProfile();
            if (userProfile != null) {
                Date birthday = userProfile.getBirthday();
                String strM10822lIiI = "0001-01-01T00:00:00Z";
                if (birthday != null) {
                    long time = birthday.getTime();
                    if (time > 0) {
                        strM10822lIiI = I11L.m10822lIiI(time);
                    }
                }
                liL1.I1I(userProfile.getBackendGender(), strM10822lIiI);
            }
            if (zBooleanValue) {
                iillIi.m1239IL(context, z3);
            }
            if (zBooleanValue) {
                num = 0;
                cls = Integer.class;
                r6 = 0;
                liL1.m1207IL(this.f30636I1I, str, iIntValue, iillIi.m1240iILLL1(context), z3);
            } else {
                r6 = 0;
                num = 0;
                cls = Integer.class;
            }
            JSONObject jSONObjectIL1Iii = liL1.IL1Iii();
            if (str3 != null) {
                if (zBooleanValue) {
                    String str5 = this.f30638ILil;
                    String str6 = this.f30636I1I;
                    Object[] objArr = new Object[3];
                    objArr[r6] = str5;
                    objArr[1] = str3;
                    objArr[2] = str6;
                    strIL1Iii = L1l.IL1Iii("/v2/sdk/%s/user/%s/device/%s", objArr);
                } else {
                    String str7 = this.f30638ILil;
                    String str8 = this.f15981IL;
                    Object[] objArr2 = new Object[3];
                    objArr2[r6] = str7;
                    objArr2[1] = str3;
                    objArr2[2] = str8;
                    strIL1Iii = L1l.IL1Iii("/v1/sdk/%s/user/%s/devicehash/%s", objArr2);
                }
            } else if (zBooleanValue) {
                String str9 = this.f30638ILil;
                String str10 = this.f30636I1I;
                Object[] objArr3 = new Object[2];
                objArr3[r6] = str9;
                objArr3[1] = str10;
                strIL1Iii = L1l.IL1Iii("/v1/sdk/%s/device/%s", objArr3);
            } else {
                String str11 = this.f30638ILil;
                String str12 = this.f15981IL;
                Object[] objArr4 = new Object[2];
                objArr4[r6] = str11;
                objArr4[1] = str12;
                strIL1Iii = L1l.IL1Iii("/v1/sdk/%s/devicehash/%s", objArr4);
            }
            Map mapI1I = AbstractC0028.I1I(context, playtimeOptions.getParams());
            String strValueOf = String.valueOf(((Integer) llI.f30634ILil.IL1Iii(context).m10913IL("n", cls, num)).intValue());
            HashMap map = (HashMap) mapI1I;
            map.put("bundle-version", strValueOf);
            map.put("sdk-version", String.valueOf(Playtime.getVersion()));
            Map mapM10921L111 = m10921L111(context);
            ((HashMap) mapM10921L111).put("Adjoe-AutoInit", String.valueOf(z2));
            I i = new I(strIL1Iii, mapM10921L111, mapI1I, jSONObjectIL1Iii.toString());
            if (zBooleanValue) {
                i.IL1Iii();
            }
            m10932l(i, r6, new lLi1LL(context, playtimeOptions, iillIi, lLVar));
        } catch (JSONException e) {
            throw new C1214ili(804, "Failed to build the request body", e);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m10926lIiI(Context context, Collection collection, iliiL iliil) {
        boolean z;
        L1li1 l1li1;
        try {
            Ilil(context);
            if (collection.isEmpty()) {
                iIlL1.ILL("AdjoeBackend", p139il1Li.I1I.IL1Iii("Not sending app list: ", "list of installed apps is empty"));
                iliil.IL1Iii(new x("list of installed apps is empty", 823));
                throw null;
            }
            String str = (String) this.f15982iILLL1.m10913IL("f", String.class, null);
            try {
                PackageManager packageManager = context.getPackageManager();
                Map mapLL1IL = C3403lIII.f30629ILil.IL1Iii(context).LL1IL();
                iIlL1.m1228L11I("AdjoeBackend", "Found partner apps: " + mapLL1IL.size());
                ArrayList arrayList = new ArrayList();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    lliiI1 lliii1 = (lliiI1) it.next();
                    String strM1235L11I = lliii1.m1235L11I();
                    long jM1237lLi1LL = lliii1.m1237lLi1LL();
                    String strM10822lIiI = I11L.m10822lIiI(jM1237lLi1LL);
                    String strI1 = I11L.i1();
                    if (!AbstractC1215lL.m1243IL(strM1235L11I, strM10822lIiI) && AbstractC1215lL.m1246lLi1LL(strM1235L11I)) {
                        iIlLiL.IL1Iii iL1Iii = new iIlLiL.IL1Iii(strM1235L11I, strM10822lIiI, jM1237lLi1LL, strI1);
                        if (!mapLL1IL.containsKey(strM1235L11I) || (l1li1 = (L1li1) mapLL1IL.get(strM1235L11I)) == null) {
                            z = false;
                        } else {
                            z = false;
                            iL1Iii.I1I(l1li1.m1196lIiI(), l1li1.m1204());
                        }
                        try {
                            boolean z2 = packageManager.getLaunchIntentForPackage(strM1235L11I) != null ? true : z;
                            iL1Iii.m10886IL(z2);
                            iL1Iii.ILil(z2 ? I11L.m10798ILl(packageManager, strM1235L11I) : "unknown");
                            iL1Iii.Ilil(z2 ? I11L.llI(packageManager, strM1235L11I) : "unknown");
                        } catch (IllegalArgumentException unused) {
                            iIlL1.ILL("AdjoeBackend", "Package not found: " + strM1235L11I);
                        }
                        iL1Iii.m10887lLi1LL((lliii1.IL1Iii() & 4) != 0 ? true : z);
                        arrayList.add(iL1Iii);
                    }
                }
                if (arrayList.isEmpty()) {
                    iIlL1.ILL("AdjoeBackend", "Not sending app list: no apps remaining after filtering");
                    iliil.IL1Iii(new x("list of installed apps is empty", 823));
                    throw null;
                }
                JSONObject jSONObjectIL1Iii = new iIlLiL(arrayList).IL1Iii();
                String strIL1Iii = L1l.IL1Iii("/v1/user/%s/device/%s/sdk/%s/applist", str, this.f30636I1I, this.f30638ILil);
                C3402ILl.Ilil().ILil(context, new p139il1Li.LL1IL("send_device_apps", k0.c));
                I i = new I(strIL1Iii, m10921L111(context), (Map) null, jSONObjectIL1Iii.toString());
                i.IL1Iii();
                m10932l(i, false, new ILI1Ll(iliil, context, collection));
            } catch (JSONException e) {
                throw new C1214ili(812, "Failed to build the request body", e);
            }
        } catch (d1 e2) {
            iIlL1.m1231il("AdjoeBackend", "Cannot make backend request.", e2);
            iliil.IL1Iii(new x(e2));
            throw null;
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m10927lIII(I i, boolean z, iliiL iliil) {
        new L11I(i, z, iliil).m10870lLi1LL(new L11I.ILil() { // from class: I丨l.I1IILIIL
            @Override // io.adjoe.sdk.internal.L11I.ILil
            public final void IL1Iii(IIi iIi, iliiL iliil2) {
                this.f21922IL1Iii.m10928lIlii(iIi, iliil2);
            }
        });
    }

    public final void llliI(Context context, String str, String str2, iliiL iliil) {
        m10932l(new I(str, m10921L111(context), (Map) null, str2), true, new IL1Iii(iliil));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m10930il(Context context, String str, int i, String str2) {
        try {
            I i2 = new I(ShareTarget.METHOD_GET, str, m10921L111(context), (Map) null);
            i2.m11086L11I();
            String strIL1Iii = I11L.lLi1LL.IL1Iii(context);
            I1I i1i = new I1I(context);
            this.f15982iILLL1.m10916lLi1LL("ba", Boolean.TRUE);
            IIi iIiILil = AbstractC1073.ILil(i2, strIL1Iii, "ow.zip", i1i);
            if (iIiILil.m11089IL()) {
                iIlL1.I1I("AdjoeBackend", "Bundle download complete. Unzipping now.");
                C1.IL1Iii(context, str2, i);
                this.f15982iILLL1.m10916lLi1LL("ba", Boolean.FALSE);
                return;
            }
            x xVarILil = iIiILil.ILil();
            iIlL1.m1231il("AdjoeBackend", "Received error: " + iIiILil.IL1Iii() + "  " + xVarILil.getMessage(), xVarILil);
            throw new C1214ili(822, "Exception while downloading JS Bundle", xVarILil);
        } catch (Exception e) {
            StringBuilder sbIL1Iii = L111.IL1Iii("Received error: ");
            sbIL1Iii.append(e.getMessage());
            iIlL1.m1226IiL("AdjoeBackend", sbIL1Iii.toString(), e);
            this.f15982iILLL1.m10916lLi1LL("ba", Boolean.FALSE);
            throw new C1214ili(822, "Exception while downloading JS Bundle", e);
        }
    }

    public llliI(llI lli2, iILLl iilll) {
        this.f15982iILLL1 = lli2;
        this.f30638ILil = (String) lli2.m10913IL("h", String.class, null);
        String str = (String) lli2.m10913IL("c", String.class, null);
        this.f30636I1I = str;
        String str2 = (String) lli2.m10913IL("aj", String.class, null);
        this.f15983lLi1LL = str2;
        boolean zBooleanValue = ((Boolean) lli2.m10913IL("ilate", Boolean.class, Boolean.FALSE)).booleanValue();
        if (!zBooleanValue && str != null && AbstractC1215lL.m1244IiL(str)) {
            I11L.m10812LlLLL(str);
        }
        if (!AbstractC1215lL.m1243IL(this.f30638ILil, str, str2) && !"error_reading".equals(str)) {
            String strM10819ill = I11L.m10819ill(str);
            this.f15981IL = strM10819ill;
            Point pointM11103IL = iilll.m11103IL();
            String str3 = pointM11103IL.x + "X" + pointM11103IL.y;
            HashMap map = new HashMap();
            this.f30639Ilil = map;
            StringBuilder sbIL1Iii = L111.IL1Iii("Adjoe SDK v");
            sbIL1Iii.append(Playtime.getVersionName());
            sbIL1Iii.append(" (");
            sbIL1Iii.append(Playtime.getVersion());
            sbIL1Iii.append(") Android ");
            int i = Build.VERSION.SDK_INT;
            sbIL1Iii.append(i);
            map.put("Adjoe-SDK-UserAgent", sbIL1Iii.toString());
            map.put("Adjoe-SDKHash", this.f30638ILil);
            map.put("Adjoe-SDKVersion", String.valueOf(Playtime.getVersion()));
            map.put("Adjoe-SDKPreReleaseVersion", String.valueOf(Playtime.getPreReleaseVersion()));
            map.put("Adjoe-DeviceID-Hashed", strM10819ill);
            map.put("Adjoe-AppVersion", String.valueOf(iilll.ILil()));
            map.put("Adjoe-AppID", iilll.IL1Iii());
            map.put("Adjoe-DeviceType", iilll.I1I());
            map.put("Adjoe-DeviceName", Build.DEVICE);
            map.put("Adjoe-ApiLevel", String.valueOf(i));
            map.put("Adjoe-TestGroup", String.valueOf(I11L.m10804L111(str)));
            map.put("Adjoe-TargetSDKVersion", String.valueOf(iilll.Ilil()));
            map.put("Adjoe-SystemUserAgent", String.valueOf(System.getProperty("http.agent")));
            map.put("Adjoe-DeviceModel", Build.MODEL);
            map.put("Adjoe-DisplayResolution", str3);
            map.put("Adjoe-SDKFeatures", "PostInstallRewards");
            map.put("Adjoe-SessionID", str2);
            map.put("Adjoe-IsLimitAdTrackingEnabled", String.valueOf(zBooleanValue));
            map.put("Accept-Encoding", com.smartdigimkt.o0.b.d);
            return;
        }
        throw new IllegalStateException("Preference Values not Ready.");
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final Map m10921L111(Context context) {
        String str;
        Context applicationContext = context.getApplicationContext();
        HashMap map = new HashMap(this.f30639Ilil);
        String str2 = (String) this.f15982iILLL1.m10913IL("f", String.class, null);
        String str3 = (String) this.f15982iILLL1.m10913IL(g.p, String.class, null);
        boolean zBooleanValue = ((Boolean) this.f15982iILLL1.m10913IL("i", Boolean.class, Boolean.FALSE)).booleanValue();
        String str4 = (String) this.f15982iILLL1.m10913IL("bb", String.class, null);
        String str5 = (String) this.f15982iILLL1.m10913IL("bc", String.class, null);
        String strIL1Iii = iLiLI.IL1Iii(applicationContext);
        map.put("Adjoe-Request-ID", UUID.randomUUID().toString());
        if (zBooleanValue && (str = this.f30636I1I) != null) {
            map.put("Adjoe-DeviceID", str);
        }
        if (str2 != null) {
            map.put("Adjoe-UserUUID", str2);
        }
        if (str3 != null) {
            map.put("Adjoe-ExternalUserID", str3);
        }
        if (str4 != null) {
            map.put("Adjoe-Gender", str4);
        }
        if (str5 != null) {
            map.put("Adjoe-DayOfBirth", str5);
        }
        map.put("Adjoe-ConnectionType", I11L.m10818ili11(applicationContext));
        map.put("Adjoe-Locale", I11L.m10835(applicationContext));
        map.put("Adjoe-DeviceMarketingName", Build.BRAND + " " + Build.MODEL);
        if (!TextUtils.isEmpty(strIL1Iii)) {
            map.put("Adjoe-SDKWrapper", strIL1Iii);
        }
        String str6 = (String) this.f15982iILLL1.m10913IL("AJDOE_BROWSER_USER_AGENT", String.class, null);
        if (str6 != null && !str6.isEmpty()) {
            map.put("Adjoe-BrowserUserAgent", str6);
        }
        map.put("Adjoe-IntegrationType", I11L.Liil1L1l(applicationContext));
        String str7 = (String) this.f15982iILLL1.m10913IL("ADJOE_APP_SET_IO", String.class, null);
        if (str7 != null && !str7.isEmpty()) {
            map.put("Adjoe-AppSetID", str7);
        }
        String str8 = (String) this.f15982iILLL1.m10913IL("ADJOE_APP_SET_SCOPE", String.class, null);
        if (str8 != null && !str8.isEmpty()) {
            map.put("Adjoe-AppSetScope", str8);
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str9 = (String) entry.getValue();
            if (str9 == null || str9.isEmpty()) {
                it.remove();
                iIlL1.m1227Ll1("AdjoeBackend", "getRequestHeaders: Found Null/Empty Request Header: " + ((String) entry.getKey()));
            }
        }
        String strM10808LlLiLL = I11L.m10808LlLiLL(applicationContext);
        String strII = I11L.iI(applicationContext);
        String strM10816iILilI = I11L.m10816iILilI(applicationContext);
        String strM10799I = I11L.m10799I(applicationContext);
        String strM10829i11i = I11L.m10829i11i(applicationContext);
        int iIIilII1 = I11L.iIilII1(applicationContext);
        map.put("Adjoe-NetworkOperator", strM10808LlLiLL);
        map.put("Adjoe-NetworkCountry", strII);
        map.put("Adjoe-SIMCountry", strM10816iILilI);
        map.put("Adjoe-PhoneType", strM10799I);
        map.put("Adjoe-SimOperator", strM10829i11i);
        map.put("Adjoe-FlightMode", String.valueOf(iIIilII1));
        return map;
    }

    public final void iIi1(LlLiLL llLiLL) {
        try {
            m10932l(new I("/v1/frontend-error/sentry", m10921L111(C3402ILl.IL1Iii()), (Map) null, llLiLL.a().toString()), true, new iliiL());
        } catch (Exception unused) {
            iIlL1.m1229iILLL1("AdjoeBackend", "Failed to send Sentry event");
        }
    }

    public final void iIlLiL(I i, boolean z, iliiL iliil) {
        if (!i.Ilil().startsWith("http")) {
            StringBuilder sbIL1Iii = L111.IL1Iii("https://prod.adjoe.zone");
            sbIL1Iii.append(i.Ilil());
            i.m11084IL(sbIL1Iii.toString());
        }
        StringBuilder sbIL1Iii2 = L111.IL1Iii("HTTP GET ");
        sbIL1Iii2.append(i.Ilil());
        sbIL1Iii2.append(" with query params ");
        sbIL1Iii2.append(i.m11085IiL());
        iIlL1.I1I("AdjoeBackend", sbIL1Iii2.toString());
        m10927lIII(i, z, iliil);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m10928lIlii(IIi iIi, iliiL iliil) {
        int i;
        if (iIi.m11089IL()) {
            String strI1I = iIi.I1I();
            if (strI1I == null) {
                x xVarILil = iIi.ILil();
                if (xVarILil != null) {
                    i = xVarILil.a;
                } else {
                    i = 0;
                }
                iliil.IL1Iii(xVarILil);
                throw new C1214ili(i, "result == null", xVarILil);
            }
            try {
                if (strI1I.startsWith("{")) {
                    iliil.mo1182IL(new JSONObject(strI1I));
                    return;
                } else if (strI1I.startsWith("[")) {
                    iliil.I1I(new JSONArray(strI1I));
                    return;
                } else {
                    iliil.ILil(strI1I);
                    return;
                }
            } catch (JSONException e) {
                x xVar = new x(p139il1Li.I1I.IL1Iii("Error parsing JSON response ", strI1I), e, 805);
                iliil.IL1Iii(xVar);
                throw new C1214ili(805, xVar);
            }
        }
        iliil.IL1Iii(iIi.ILil());
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m10932l(I i, boolean z, iliiL iliil) {
        if (!i.Ilil().startsWith("http")) {
            StringBuilder sbIL1Iii = L111.IL1Iii("https://prod.adjoe.zone");
            sbIL1Iii.append(i.Ilil());
            i.m11084IL(sbIL1Iii.toString());
        }
        StringBuilder sbIL1Iii2 = L111.IL1Iii("HTTP POST ");
        sbIL1Iii2.append(i.Ilil());
        sbIL1Iii2.append(" with JSON body ");
        sbIL1Iii2.append(i.I1I());
        iIlL1.I1I("AdjoeBackend", sbIL1Iii2.toString());
        i.m11088lLi1LL().put("Content-Type", "application/json");
        m10927lIII(i, z, iliil);
    }
}
