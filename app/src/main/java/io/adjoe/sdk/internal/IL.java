package io.adjoe.sdk.internal;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.browser.trusted.IiL;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.facebook.bolts.AppLinks;
import com.google.android.gms.ads.AdError;
import com.google.android.material.snackbar.Snackbar;
import com.smartdigimkt.y4.g;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.AbstractC3404il;
import io.adjoe.sdk.internal.C3403lIII;
import io.adjoe.sdk.internal.IL;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p034Il.IIi;
import p034Il.L11;
import p034Il.L1li1;
import p034Il.Liil1L1l;
import p034Il.iIlL1;
import p139il1Li.I1L11L;
import p139il1Li.InterfaceC3512il;
import p139il1Li.L111;
import p139il1Li.L1iI1;
import p139il1Li.LIl;
import p139il1Li.LLL;
import p139il1Li.ili11;
import p139il1Li.l;
import p139il1Li.lLi1LL;
import p139il1Li.li11;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final llI f30579I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final WeakReference f30580IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final WeakReference f30581ILil;

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.I丨L$IL1Iii */
    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ AdjoeActivity f15913ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ String f15914;

        public IL1Iii(AdjoeActivity adjoeActivity, String str) {
            this.f15913ill = adjoeActivity;
            this.f15914 = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f15913ill.m10788L1l(lLi1LL.IL1Iii(L111.IL1Iii("onSnackbarClick("), this.f15914, ");"));
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.I丨L$ILil */
    public class ILil implements AbstractC3404il.I1I {
        public ILil() {
        }

        public /* synthetic */ ILil(IL il2, IL1Iii iL1Iii) {
            this();
        }

        @Override // io.adjoe.sdk.internal.AbstractC3404il.I1I
        public final void a(String str) {
            AdjoeActivity adjoeActivityIlil = IL.this.Ilil();
            if (adjoeActivityIlil == null) {
                return;
            }
            adjoeActivityIlil.runOnUiThread(new IiL(str, adjoeActivityIlil));
        }

        @Override // io.adjoe.sdk.internal.AbstractC3404il.I1I
        public final void onSuccess(String str) {
            AdjoeActivity adjoeActivityIlil = IL.this.Ilil();
            if (adjoeActivityIlil == null) {
                return;
            }
            adjoeActivityIlil.runOnUiThread(new IiL(str, adjoeActivityIlil));
        }
    }

    public final AdjoeActivity Ilil() {
        try {
            AdjoeActivity adjoeActivity = (AdjoeActivity) this.f30580IL1Iii.get();
            if (adjoeActivity != null && !adjoeActivity.isFinishing()) {
                if (adjoeActivity.isDestroyed()) {
                    return null;
                }
                return adjoeActivity;
            }
            return null;
        } catch (Throwable th) {
            iIlL1.m1231il("AdjoeJSI", "Error in retrieving AdjoeActivity", th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.core.app.NotificationCompat.Builder m10859IL(java.lang.String r18, java.lang.String r19, java.lang.String r20, boolean r21, int r22, boolean r23, long r24, java.lang.String r26, int r27, boolean r28, java.lang.String r29, java.lang.String r30, boolean r31, java.lang.String r32, boolean r33, int r34, boolean r35, boolean r36, long r37, boolean r39, int r40, int r41, int r42, java.lang.String r43) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.IL.m10859IL(java.lang.String, java.lang.String, java.lang.String, boolean, int, boolean, long, java.lang.String, int, boolean, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, int, boolean, boolean, long, boolean, int, int, int, java.lang.String):androidx.core.app.NotificationCompat$Builder");
    }

    @JavascriptInterface
    public void onClickInstall(final String str, final String str2) {
        iIlL1.m1228L11I("AdjoeJSI", p139il1Li.I1I.IL1Iii("Method onClickInstall is called for", str2));
        final Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null) {
            return;
        }
        l.I1I(new Function0() { // from class: I丨l.I11li1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f769ill.m10860IiL(contextM10861Ll1, str2, str);
            }
        });
    }

    @JavascriptInterface
    public int showNotification(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, boolean z, int i3, boolean z2, long j, String str7, int i4, boolean z3, String str8, String str9, boolean z4, String str10, boolean z5, int i5, boolean z6, boolean z7, long j2, boolean z8, int i6, int i7, int i8, String str11, boolean z9, String str12, String str13, int i9) {
        String str14;
        JSONArray jSONArray;
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null) {
            return -1;
        }
        try {
            NotificationCompat.Builder builderM10859IL = m10859IL(str4, str5, str6, z, i3, z2, j, str7, i4, z3, str8, str9, z4, str10, z5, i5, z6, z7, j2, z8, i6, i7, i8, str11);
            builderM10859IL.setContentText(str);
            if (str2 != null) {
                builderM10859IL.setStyle(new NotificationCompat.BigTextStyle().bigText(str2));
            }
            Intent intent = new Intent(adjoeActivityIlil.getApplicationContext(), (Class<?>) AdjoeActivity.class);
            intent.setFlags(268468224);
            m10863il(intent, str12);
            int i10 = i + 1410155;
            builderM10859IL.setContentIntent(PendingIntent.getActivity(adjoeActivityIlil.getApplicationContext(), i10, intent, IIi.IL1Iii()));
            if (str13 != null) {
                try {
                    jSONArray = new JSONArray(str13);
                    str14 = "AdjoeJI";
                } catch (JSONException e) {
                    str14 = "AdjoeJI";
                    iIlL1.m1231il(str14, "Action arguments passed to showNotification are not a valid JSON array", e);
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i11);
                            try {
                                Intent intent2 = new Intent(adjoeActivityIlil.getApplicationContext(), (Class<?>) AdjoeActivity.class);
                                intent2.setFlags(268468224);
                                m10863il(intent2, jSONObject.getJSONArray(AppLinks.KEY_NAME_EXTRAS).toString());
                                builderM10859IL.addAction(jSONObject.getInt("icon"), jSONObject.getString("title"), PendingIntent.getActivity(adjoeActivityIlil.getApplicationContext(), i10 + i11, intent2, IIi.IL1Iii()));
                            } catch (JSONException unused) {
                                iIlL1.m1227Ll1(str14, "Could not read action " + i11 + ": " + jSONObject);
                            }
                        } catch (JSONException unused2) {
                            iIlL1.m1227Ll1(str14, "Expected a JSON object at index " + i11 + " in action arguments, got " + jSONArray.opt(i11) + " instead");
                        }
                    }
                }
            }
            if (i9 == 0 || i9 == 1 || i9 == 2) {
                builderM10859IL.setBadgeIconType(i9);
            }
            return I1I(i, builderM10859IL.build());
        } catch (Throwable th) {
            iIlL1.m1230lLi1LL("Pokemon", th);
            return -1;
        }
    }

    @JavascriptInterface
    public int showProgressNotification(int i, String str, String str2, String str3, int i2, boolean z, int i3, boolean z2, long j, String str4, int i4, boolean z3, String str5, String str6, boolean z4, String str7, boolean z5, int i5, boolean z6, boolean z7, long j2, boolean z8, int i6, int i7, int i8, String str8, boolean z9, int i9, int i10, boolean z10) {
        try {
            NotificationCompat.Builder builderM10859IL = m10859IL(str, str2, str3, z, i3, z2, j, str4, i4, z3, str5, str6, z4, str7, z5, i5, z6, z7, j2, z8, i6, i7, i8, str8);
            if (builderM10859IL == null) {
                return -1;
            }
            try {
                builderM10859IL.setProgress(i9, i10, z10);
                return I1I(i, builderM10859IL.build());
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        iIlL1.m1230lLi1LL("Pokemon", th);
        return -1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Unit m10857L11I(String str, long j, String str2, String str3, Context context) {
        iIlL1.I1I("AdjoeJSI", "Registering partner app install click for " + str + " at " + j + ", clickUUID = " + str2 + ", viewUUID = " + str3);
        C3403lIII.IL1Iii iL1Iii = C3403lIII.f30629ILil;
        L1li1 l1li1M10900llL1ii = iL1Iii.IL1Iii(context).m10900llL1ii(str);
        if (l1li1M10900llL1ii == null) {
            l1li1M10900llL1ii = new L1li1();
            l1li1M10900llL1ii.I11li1(str);
            l1li1M10900llL1ii.m1188IL("offerwall");
            iIlL1.m1231il("AdjoeJSI", "Phone has no information about partner app campaign (" + str + "). This will cause the reward notification to show null as app name.", new Exception("Phone has no information about partner app campaign."));
        }
        l1li1M10900llL1ii.I1I(j);
        if (str2 != null && !str2.equals(AdError.UNDEFINED_DOMAIN) && !str2.equals(AbstractJsonLexerKt.NULL)) {
            l1li1M10900llL1ii.Lil(str2);
        }
        if (str3 != null && !str3.equals(AdError.UNDEFINED_DOMAIN) && !str3.equals(AbstractJsonLexerKt.NULL)) {
            l1li1M10900llL1ii.m1193LlLLL(str3);
        }
        iL1Iii.IL1Iii(context).LlLI1(Collections.singletonList(l1li1M10900llL1ii));
        return null;
    }

    public final long[] ILL(String str) {
        JSONArray jSONArray;
        if (str != null) {
            try {
                jSONArray = new JSONArray(str);
            } catch (JSONException e) {
                iIlL1.m1231il("AdjoeJI", p139il1Li.I1I.IL1Iii("Cannot parse vibrate pattern as a JSON array: ", str), e);
                jSONArray = null;
            }
            if (jSONArray != null) {
                long[] jArr = new long[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        jArr[i] = jSONArray.getLong(i);
                    } catch (JSONException e2) {
                        iIlL1.m1231il("AdjoeJI", "Cannot parse JSON vibrate pattern " + jSONArray, e2);
                    }
                }
                return jArr;
            }
        }
        return new long[0];
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Unit m10860IiL(Context context, String str, String str2) {
        L1li1 l1li1M10900llL1ii = C3403lIII.f30629ILil.IL1Iii(context).m10900llL1ii(str);
        if (l1li1M10900llL1ii == null) {
            return null;
        }
        onClickInstall(str2, str, l1li1M10900llL1ii.LL1IL(), l1li1M10900llL1ii.m1196lIiI(), l1li1M10900llL1ii.m1200lLi1LL());
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Context m10861Ll1() {
        try {
            return (Context) this.f30581ILil.get();
        } catch (Throwable th) {
            iIlL1.m1231il("AdjoeJSI", "Error in retrieving App Context", th);
            return null;
        }
    }

    @JavascriptInterface
    public void acceptTOS(boolean z) {
        Context contextM10861Ll1;
        if (z && (contextM10861Ll1 = m10861Ll1()) != null) {
            I11L.I11li1(contextM10861Ll1, new PlaytimeParams.Builder().build(), null);
            lLi1LL.f30650IL1Iii.IL1Iii(contextM10861Ll1);
        }
    }

    @JavascriptInterface
    public void downloadCampaignIcons(String str) {
        Context contextM10861Ll1;
        iIlL1.m1228L11I("AdjoeJSI", p139il1Li.I1I.IL1Iii("Method downloadCampaignIcons is called for this campaign icon string: ", str));
        if (I11L.m10813iI1iI(str) || (contextM10861Ll1 = m10861Ll1()) == null) {
            return;
        }
        HashMap map = new HashMap();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString("PackageName");
                    String string2 = jSONObject.getString("IconURL");
                    if (!I11L.m10813iI1iI(string) && !I11L.m10813iI1iI(string2)) {
                        map.put(string, string2);
                    }
                } catch (JSONException unused) {
                }
            }
            if (map.size() > 0) {
                p034Il.llliI.m1232IL(contextM10861Ll1, map);
            }
        } catch (JSONException unused2) {
        }
    }

    @JavascriptInterface
    public void executeAutoClickWithAppID(String str, String str2) {
        iIlL1.m1228L11I("AdjoeJSI", p139il1Li.I1I.IL1Iii("Method executeAutoClickWithAppID is called for ", str2));
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null) {
            return;
        }
        adjoeActivityIlil.m10794l(str, str2, null, null, null, 2, new ILil(this, null));
    }

    @JavascriptInterface
    public String getAppContext() {
        try {
            li11 li11VarM10862iILLL1 = m10862iILLL1(m10861Ll1());
            return li11VarM10862iILLL1 == null ? "unknown" : new LLL(li11VarM10862iILLL1).a().toString();
        } catch (Exception e) {
            iIlL1.m1231il("AdjoeJSI", "Problem while returning the OS context info to the Web Bundle.", e);
            return "unknown";
        }
    }

    @JavascriptInterface
    public String getCarrierPhoneProperties() {
        int iIIilII1;
        String strM10808LlLiLL;
        String strII;
        String strM10816iILilI;
        String strM10799I;
        String strM10829i11i;
        JSONObject jSONObject = new JSONObject();
        try {
            Context contextM10861Ll1 = m10861Ll1();
            if (contextM10861Ll1 != null) {
                strM10808LlLiLL = I11L.m10808LlLiLL(contextM10861Ll1);
                strII = I11L.iI(contextM10861Ll1);
                strM10816iILilI = I11L.m10816iILilI(contextM10861Ll1);
                strM10799I = I11L.m10799I(contextM10861Ll1);
                strM10829i11i = I11L.m10829i11i(contextM10861Ll1);
                iIIilII1 = I11L.iIilII1(contextM10861Ll1);
            } else {
                iIIilII1 = 0;
                strM10808LlLiLL = "unknown";
                strII = "unknown";
                strM10816iILilI = strII;
                strM10799I = strM10816iILilI;
                strM10829i11i = strM10799I;
            }
            jSONObject.put("Adjoe-NetworkOperator", strM10808LlLiLL);
            jSONObject.put("Adjoe-NetworkCountry", strII);
            jSONObject.put("Adjoe-SIMCountry", strM10816iILilI);
            jSONObject.put("Adjoe-PhoneType", strM10799I);
            jSONObject.put("Adjoe-SimOperator", strM10829i11i);
            jSONObject.put("Adjoe-FlightMode", String.valueOf(iIIilII1));
            return jSONObject.toString();
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("AdjoeJSI", e);
            return "{ \"Adjoe-NetworkOperator\":\"unknown\"\"Adjoe-NetworkCountry\":\"unknown\"\"Adjoe-SIMCountry\":\"unknown\"\"Adjoe-PhoneType\":\"unknown\"\"Adjoe-SimOperator\":\"unknown\"\"Adjoe-FlightMode\":\"0\" }";
        }
    }

    @JavascriptInterface
    public String getDeviceContext() {
        try {
            li11 li11VarM10862iILLL1 = m10862iILLL1(m10861Ll1());
            return li11VarM10862iILLL1 == null ? "unknown" : new LIl(li11VarM10862iILLL1).a().toString();
        } catch (Exception e) {
            iIlL1.m1231il("AdjoeJSI", "Problem while returning the Device context info to the Web Bundle.", e);
            return "unknown";
        }
    }

    @JavascriptInterface
    public String getDeviceModel() {
        return Build.MODEL;
    }

    @JavascriptInterface
    public String getLogContext() {
        try {
            li11 li11VarM10862iILLL1 = m10862iILLL1(m10861Ll1());
            return li11VarM10862iILLL1 == null ? "unknown" : new I1L11L(li11VarM10862iILLL1).a().toString();
        } catch (Exception e) {
            iIlL1.m1231il("AdjoeJSI", "Problem while returning the Log context info to the Web Bundle.", e);
            return "unknown";
        }
    }

    @JavascriptInterface
    public String getOSContext() {
        try {
            li11 li11VarM10862iILLL1 = m10862iILLL1(m10861Ll1());
            return li11VarM10862iILLL1 == null ? "unknown" : new L1iI1(li11VarM10862iILLL1).a().toString();
        } catch (Exception e) {
            iIlL1.m1231il("AdjoeJSI", "Problem while returning the OS context info to the Web Bundle.", e);
            return "unknown";
        }
    }

    @JavascriptInterface
    public String getSystemUserAgent() {
        return System.getProperty("http.agent");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final li11 m10862iILLL1(Context context) {
        try {
            InterfaceC3512il interfaceC3512il = (InterfaceC3512il) iIlL1.f21962IL1Iii.get();
            if (interfaceC3512il != null) {
                return interfaceC3512il.a().Ilil();
            }
        } catch (Exception e) {
            iIlL1.m1231il("AdjoeJSI", "Problem while calling the SentryDataProvider.", e);
        }
        try {
            return C1069.IL1Iii(context);
        } catch (Exception e2) {
            iIlL1.m1231il("AdjoeJSI", "Problem while calling the fallbackGetSentryDataProvider.", e2);
            return null;
        }
    }

    @JavascriptInterface
    public void loadViewTrackingLink(String str, String str2) {
        iIlL1.m1228L11I("AdjoeJSI", p139il1Li.I1I.IL1Iii("Method loadViewTrackingLink is called for ", str2));
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null) {
            return;
        }
        adjoeActivityIlil.m10794l(str, str2, null, null, null, 3, new ILil(this, null));
    }

    @JavascriptInterface
    public void savePartnerAppsToDatabase(String str) {
        iIlL1.m1228L11I("AdjoeJSI", "Method savePartnerAppsToDatabase is called.");
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null || I11L.m10813iI1iI(str)) {
            return;
        }
        try {
            I11L.m10810L1l(contextM10861Ll1, new JSONArray(str));
        } catch (JSONException e) {
            iIlL1.m1231il("AdjoeJSI", p139il1Li.I1I.IL1Iii("Could not parse partner apps json array ", str), e);
        }
    }

    @JavascriptInterface
    public void saveRewardConfigsAfterInstall(String str) {
        iIlL1.m1228L11I("AdjoeJSI", "Method saveRewardConfigsAfterInstall is called.");
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null || I11L.m10813iI1iI(str)) {
            return;
        }
        try {
            I11L.llliI(contextM10861Ll1, io.adjoe.sdk.internal.IL1Iii.m10852iILLL1(new JSONObject(str)));
        } catch (JSONException e) {
            iIlL1.m1231il("AdjoeJSI", p139il1Li.I1I.IL1Iii("Could not parse partner apps json array ", str), e);
        }
    }

    @JavascriptInterface
    public void startApp(String str) {
        iIlL1.m1228L11I("AdjoeJSI", p139il1Li.I1I.IL1Iii("Method startApp is called for ", str));
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null || str == null) {
            return;
        }
        try {
            I11L.m10838(adjoeActivityIlil, str);
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m10863il(Intent intent, String str) {
        JSONArray jSONArray;
        try {
            if (str == null) {
                return;
            }
            try {
                jSONArray = new JSONArray(str);
            } catch (JSONException e) {
                iIlL1.m1231il("AdjoeJI", "Cannot add extras from JSON array " + str, e);
                jSONArray = null;
            }
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String next = jSONObject.keys().next();
                        try {
                            intent.putExtra(next, jSONObject.getString(next));
                        } catch (JSONException unused) {
                            iIlL1.m1227Ll1("AdjoeJI", "Could not read extra " + i + ": " + jSONObject);
                        }
                    } catch (JSONException unused2) {
                        iIlL1.m1227Ll1("AdjoeJI", "Expected a JSON object at index " + i + " in extras, got " + jSONArray.opt(i) + " instead");
                    }
                }
            }
        } catch (Throwable th) {
            iIlL1.m1230lLi1LL("Pokemon", th);
        }
    }

    public IL(AdjoeActivity adjoeActivity, Context context) {
        this.f30580IL1Iii = new WeakReference(adjoeActivity);
        this.f30581ILil = new WeakReference(context);
        this.f30579I1I = llI.I1I(context);
    }

    public final int I1I(int i, Notification notification) {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null) {
            return -1;
        }
        try {
            NotificationManagerCompat.from(adjoeActivityIlil).notify(i, notification);
            return i;
        } catch (Throwable th) {
            iIlL1.m1230lLi1LL("Pokemon", th);
            return -1;
        }
    }

    @JavascriptInterface
    public void cancelNotification(int i) {
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 != null) {
            try {
                NotificationManagerCompat.from(contextM10861Ll1).cancel(i);
            } catch (Throwable th) {
                iIlL1.m1230lLi1LL("Pokemon", th);
            }
        }
    }

    @JavascriptInterface
    public void close() {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil != null) {
            adjoeActivityIlil.finish();
            adjoeActivityIlil.m10780IIiI();
        }
    }

    @JavascriptInterface
    public void createNotificationChannel(String str, String str2, String str3, int i, boolean z, String str4, String str5, int i2, boolean z2, String str6) {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil != null) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    androidx.media3.common.util.LlLI1.IL1Iii();
                    NotificationChannel notificationChannelIL1Iii = IiL.IL1Iii(str, str2, i);
                    if (str3 != null) {
                        notificationChannelIL1Iii.setDescription(str3);
                    }
                    notificationChannelIL1Iii.setBypassDnd(z);
                    if (str4 != null) {
                        notificationChannelIL1Iii.setGroup(str4);
                    }
                    if (str5 != null) {
                        try {
                            notificationChannelIL1Iii.setLightColor(Color.parseColor(str5));
                        } catch (Exception e) {
                            iIlL1.m1231il("AdjoeJI", "Cannot parse light color " + str5, e);
                        }
                    }
                    if (i2 == -1 || i2 == 0 || i2 == 1) {
                        notificationChannelIL1Iii.setLockscreenVisibility(i2);
                    }
                    notificationChannelIL1Iii.setShowBadge(z2);
                    if (str6 != null) {
                        notificationChannelIL1Iii.setVibrationPattern(ILL(str6));
                    }
                    ((NotificationManager) adjoeActivityIlil.getSystemService("notification")).createNotificationChannel(notificationChannelIL1Iii);
                }
            } catch (Throwable th) {
                iIlL1.m1230lLi1LL("Pokemon", th);
            }
        }
    }

    @JavascriptInterface
    public void deleteNotificationChannel(String str) {
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 != null) {
            try {
                if (Build.VERSION.SDK_INT >= 26 && str != null) {
                    ((NotificationManager) contextM10861Ll1.getSystemService("notification")).deleteNotificationChannel(str);
                }
            } catch (Throwable th) {
                iIlL1.m1230lLi1LL("Pokemon", th);
            }
        }
    }

    @JavascriptInterface
    public void executeAutoClick(String str) {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null) {
            return;
        }
        adjoeActivityIlil.m10794l(str, null, null, null, null, 2, new ILil(this, null));
    }

    @JavascriptInterface
    public String getAppIcon(String str) {
        Drawable applicationIcon;
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null) {
            return "";
        }
        if (str != null) {
            try {
                if (str.isEmpty()) {
                    str = contextM10861Ll1.getPackageName();
                }
            } catch (Exception e) {
                iIlL1.m1230lLi1LL("Pokemon", e);
                return "";
            }
        } else {
            str = contextM10861Ll1.getPackageName();
        }
        try {
            applicationIcon = contextM10861Ll1.getPackageManager().getApplicationIcon(str);
        } catch (PackageManager.NameNotFoundException e2) {
            try {
                applicationIcon = contextM10861Ll1.getPackageManager().getApplicationIcon(contextM10861Ll1.getPackageName());
            } catch (PackageManager.NameNotFoundException unused) {
                iIlL1.m1230lLi1LL("AdjoeJSI", e2);
                return "";
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        applicationIcon.draw(canvas);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
    }

    @JavascriptInterface
    public String getCarrierFlightMode() {
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null) {
            return String.valueOf(0);
        }
        return String.valueOf(I11L.iIilII1(contextM10861Ll1));
    }

    @JavascriptInterface
    public String getCarrierNetworkCountry() {
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null) {
            return "unknown";
        }
        return I11L.iI(contextM10861Ll1);
    }

    @JavascriptInterface
    public String getCarrierNetworkOperator() {
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null) {
            return "unknown";
        }
        return I11L.m10808LlLiLL(contextM10861Ll1);
    }

    @JavascriptInterface
    public String getCarrierPhoneType() {
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null) {
            return "unknown";
        }
        return I11L.m10799I(contextM10861Ll1);
    }

    @JavascriptInterface
    public String getCarrierSIMCountry() {
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null) {
            return "unknown";
        }
        return I11L.m10816iILilI(contextM10861Ll1);
    }

    @JavascriptInterface
    public String getCarrierSimOperator() {
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null) {
            return "unknown";
        }
        return I11L.m10829i11i(contextM10861Ll1);
    }

    @JavascriptInterface
    public boolean getConfigBoolean(String str, boolean z) {
        if (m10861Ll1() == null) {
            return z;
        }
        return ((Boolean) this.f30579I1I.m10913IL(p139il1Li.I1I.IL1Iii("config_", str), Boolean.class, Boolean.valueOf(z))).booleanValue();
    }

    @JavascriptInterface
    public float getConfigFloat(String str, float f) {
        if (m10861Ll1() == null) {
            return f;
        }
        return ((Float) this.f30579I1I.m10913IL(p139il1Li.I1I.IL1Iii("config_", str), Float.class, Float.valueOf(f))).floatValue();
    }

    @JavascriptInterface
    public int getConfigInt(String str, int i) {
        if (m10861Ll1() == null) {
            return i;
        }
        return ((Integer) this.f30579I1I.m10913IL(p139il1Li.I1I.IL1Iii("config_", str), Integer.class, Integer.valueOf(i))).intValue();
    }

    @JavascriptInterface
    public long getConfigLong(String str, long j) {
        if (m10861Ll1() == null) {
            return j;
        }
        return ((Long) this.f30579I1I.m10913IL(p139il1Li.I1I.IL1Iii("config_", str), Long.class, Long.valueOf(j))).longValue();
    }

    @JavascriptInterface
    public String getConfigString(String str, String str2) {
        if (m10861Ll1() == null) {
            return str2;
        }
        return (String) this.f30579I1I.m10913IL("config_" + str, String.class, str2);
    }

    @JavascriptInterface
    public String getCountryCode() {
        return I11L.m10803L11(m10861Ll1());
    }

    @JavascriptInterface
    public String getDisplayResolution() {
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null) {
            return "";
        }
        Point pointI1 = I11L.I1(contextM10861Ll1);
        return pointI1.x + "X" + pointI1.y;
    }

    @JavascriptInterface
    public String getExternalUserID() {
        if (m10861Ll1() == null) {
            return null;
        }
        return (String) this.f30579I1I.m10913IL(g.p, String.class, null);
    }

    @JavascriptInterface
    public String getLanguage() {
        return Locale.getDefault().getLanguage();
    }

    @JavascriptInterface
    public String getNetworkConnectionType() {
        Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 == null) {
            return null;
        }
        return I11L.m10818ili11(contextM10861Ll1);
    }

    @JavascriptInterface
    public String getPlacement() {
        if (m10861Ll1() == null) {
            return "";
        }
        return (String) this.f30579I1I.m10913IL("aop", String.class, "");
    }

    @JavascriptInterface
    public boolean getSharedPreferencesBoolean(String str, boolean z) {
        if (m10861Ll1() == null) {
            return z;
        }
        return ((Boolean) this.f30579I1I.m10913IL(str, Boolean.class, Boolean.valueOf(z))).booleanValue();
    }

    @JavascriptInterface
    public float getSharedPreferencesFloat(String str, float f) {
        if (m10861Ll1() == null) {
            return f;
        }
        return ((Float) this.f30579I1I.m10913IL(str, Float.class, Float.valueOf(f))).floatValue();
    }

    @JavascriptInterface
    public int getSharedPreferencesInt(String str, int i) {
        if (m10861Ll1() == null) {
            return i;
        }
        return ((Integer) this.f30579I1I.m10913IL(str, Integer.class, Integer.valueOf(i))).intValue();
    }

    @JavascriptInterface
    public long getSharedPreferencesLong(String str, long j) {
        if (m10861Ll1() == null) {
            return j;
        }
        return ((Long) this.f30579I1I.m10913IL(str, Long.class, Long.valueOf(j))).longValue();
    }

    @JavascriptInterface
    public String getSharedPreferencesString(String str, String str2) {
        if (m10861Ll1() == null) {
            return str2;
        }
        return (String) this.f30579I1I.m10913IL(str, String.class, str2);
    }

    @JavascriptInterface
    public String getUserUUID() {
        if (m10861Ll1() == null) {
            return null;
        }
        return (String) this.f30579I1I.m10913IL("f", String.class, null);
    }

    @JavascriptInterface
    public boolean isFraudBlocked() {
        if (m10861Ll1() == null || ili11.IL1Iii(((Integer) this.f30579I1I.m10913IL("m", Integer.class, 0)).intValue()) != 2) {
            return false;
        }
        return true;
    }

    @JavascriptInterface
    public void logP(String str) {
        iIlL1.ILil(str);
    }

    @JavascriptInterface
    public void refreshPage() {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null) {
            return;
        }
        adjoeActivityIlil.m10789iI1iI();
    }

    @JavascriptInterface
    public void registerPartnerAppInstallClick(final String str, final long j, final String str2, final String str3) {
        final Context contextM10861Ll1 = m10861Ll1();
        if (contextM10861Ll1 != null) {
            try {
                l.I1I(new Function0() { // from class: I丨l.iIlLiL
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return IL.m10857L11I(str, j, str2, str3, contextM10861Ll1);
                    }
                });
            } catch (Exception e) {
                iIlL1.m1230lLi1LL("Pokemon", e);
            }
        }
    }

    @JavascriptInterface
    public void setSharedPreferencesBoolean(String str, boolean z) {
        if (m10861Ll1() == null) {
            return;
        }
        this.f30579I1I.m10916lLi1LL(str, Boolean.valueOf(z));
    }

    @JavascriptInterface
    public void setSharedPreferencesFloat(String str, float f) {
        if (m10861Ll1() == null) {
            return;
        }
        this.f30579I1I.m10916lLi1LL(str, Float.valueOf(f));
    }

    @JavascriptInterface
    public void setSharedPreferencesInt(String str, int i) {
        if (m10861Ll1() == null) {
            return;
        }
        this.f30579I1I.m10916lLi1LL(str, Integer.valueOf(i));
    }

    @JavascriptInterface
    public void setSharedPreferencesLong(String str, long j) {
        if (m10861Ll1() == null) {
            return;
        }
        this.f30579I1I.m10916lLi1LL(str, Long.valueOf(j));
    }

    @JavascriptInterface
    public void setSharedPreferencesString(String str, String str2) {
        if (m10861Ll1() == null) {
            return;
        }
        this.f30579I1I.m10916lLi1LL(str, str2);
    }

    @JavascriptInterface
    public boolean shouldAskTOS() {
        if (m10861Ll1() == null) {
            return false;
        }
        return !((Boolean) this.f30579I1I.m10913IL("i", Boolean.class, Boolean.FALSE)).booleanValue();
    }

    @JavascriptInterface
    public boolean shouldAskUsagePermission() {
        if (m10861Ll1() == null) {
            return true;
        }
        return !I11L.m10830i11LL(r0);
    }

    @JavascriptInterface
    public void showAdvancedSnackbar(String str, boolean z, String str2, String str3, String str4) {
        int i;
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil != null) {
            try {
                WebView webView = adjoeActivityIlil.f15897;
                if (z) {
                    i = 0;
                } else {
                    i = -1;
                }
                Snackbar snackbarMake = Snackbar.make(webView, str, i);
                if (str2 != null) {
                    snackbarMake.setAction(str2, new IL1Iii(adjoeActivityIlil, str4));
                }
                if (str3 != null) {
                    try {
                        snackbarMake.setActionTextColor(Color.parseColor(str3));
                    } catch (Exception e) {
                        iIlL1.m1231il("AdjoeJI", "Cannot parse action text color " + str3, e);
                    }
                }
                snackbarMake.show();
            } catch (Throwable th) {
                iIlL1.m1230lLi1LL("Pokemon", th);
            }
        }
    }

    @JavascriptInterface
    public void showAdvancedToast(String str, boolean z, int i, int i2, int i3, float f, float f2) {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil != null) {
            try {
                Toast toastMakeText = Toast.makeText(adjoeActivityIlil, str, z ? 1 : 0);
                toastMakeText.setGravity(i, i2, i3);
                toastMakeText.setMargin(f, f2);
                toastMakeText.show();
            } catch (Throwable th) {
                iIlL1.m1230lLi1LL("Pokemon", th);
            }
        }
    }

    @JavascriptInterface
    public int showSimpleNotification(int i, String str, String str2, String str3, String str4) {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null) {
            return -1;
        }
        try {
            NotificationCompat.Builder builder = new NotificationCompat.Builder(adjoeActivityIlil, str);
            Intent intent = new Intent(adjoeActivityIlil.getApplicationContext(), (Class<?>) AdjoeActivity.class);
            intent.setFlags(268468224);
            m10863il(intent, str4);
            builder.setSmallIcon(adjoeActivityIlil.getApplicationInfo().icon).setContentTitle(str2).setContentText(str3).setDefaults(-1).setContentIntent(PendingIntent.getActivity(adjoeActivityIlil.getApplicationContext(), 1410155 + i, intent, IIi.IL1Iii()));
            return I1I(i, builder.build());
        } catch (Throwable th) {
            iIlL1.m1230lLi1LL("Pokemon", th);
            return -1;
        }
    }

    @JavascriptInterface
    public void showSnackbar(String str, boolean z) {
        int i;
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil != null) {
            try {
                WebView webView = adjoeActivityIlil.f15897;
                if (z) {
                    i = 0;
                } else {
                    i = -1;
                }
                Snackbar.make(webView, str, i).show();
            } catch (Throwable th) {
                iIlL1.m1230lLi1LL("Pokemon", th);
            }
        }
    }

    @JavascriptInterface
    public void showToast(String str, boolean z) {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil != null) {
            try {
                Toast.makeText(adjoeActivityIlil, str, z ? 1 : 0).show();
            } catch (Throwable th) {
                iIlL1.m1230lLi1LL("Pokemon", th);
            }
        }
    }

    @JavascriptInterface
    public void showUsagePermissionScreen() {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null) {
            return;
        }
        new L11().m1186IL(adjoeActivityIlil);
    }

    @JavascriptInterface
    public void trackEvent(String str) {
        if (m10861Ll1() == null) {
            return;
        }
        C3402ILl.Ilil().Ilil(str);
    }

    @JavascriptInterface
    public void trackS2SClick(String str, String str2, String str3) {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil != null) {
            try {
                DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
                Liil1L1l.ILil(adjoeActivityIlil, str, str2, I11L.m10822lIiI(System.currentTimeMillis()), new p034Il.ILL(adjoeActivityIlil, str3, str, str2));
            } catch (Exception e) {
                adjoeActivityIlil.llliI(str, str2, str3, e);
            }
        }
    }

    @JavascriptInterface
    public void trackS2SView(String str, String str2, String str3) {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null) {
            return;
        }
        adjoeActivityIlil.I11L(str, str2, str3);
    }

    @JavascriptInterface
    public void onClickInstall(String str, String str2, String str3, String str4, String str5) {
        AdjoeActivity adjoeActivityIlil = Ilil();
        if (adjoeActivityIlil == null) {
            return;
        }
        adjoeActivityIlil.m10794l(str, str2, str3, str4, str5, 1, new ILil(this, null));
    }
}
