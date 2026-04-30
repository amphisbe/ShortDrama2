package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.lLi1LL;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import iiLl.IL1Iii;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import lLi.lIlii;
import p123iliiL.IL;
import p123iliiL.IiL;
import p123iliiL.InterfaceC3397il;
import p123iliiL.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ILil {
    public static void I11L(Intent intent) {
        m6809LlLLL("_nf", intent.getExtras());
    }

    public static boolean I11li1(Intent intent) {
        return FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT.equals(intent.getAction());
    }

    public static String I1I(Bundle bundle) {
        return bundle.getString("collapse_key");
    }

    public static boolean IL1Iii() {
        Context contextM6751Ll1;
        SharedPreferences sharedPreferences;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            lLi1LL.m6748lIiI();
            contextM6751Ll1 = lLi1LL.m6748lIiI().m6751Ll1();
            sharedPreferences = contextM6751Ll1.getSharedPreferences("com.google.firebase.messaging", 0);
        } catch (PackageManager.NameNotFoundException | IllegalStateException unused) {
        }
        if (sharedPreferences.contains("export_to_big_query")) {
            return sharedPreferences.getBoolean("export_to_big_query", false);
        }
        PackageManager packageManager = contextM6751Ll1.getPackageManager();
        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextM6751Ll1.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
            return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
        }
        return false;
    }

    public static MessagingClientEvent ILil(MessagingClientEvent.Event event, Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }
        MessagingClientEvent.IL1Iii iL1IiiM6842il = MessagingClientEvent.LlLI1().m6834ILl(iIi1(extras)).Ilil(event).m6841lLi1LL(m6815lLi1LL(extras)).m6838L11I(Lil()).m6837Ll1(MessagingClientEvent.SDKPlatform.ANDROID).m6836IiL(m6811lIiI(extras)).m6842il(ILL(extras));
        String strM6805IiL = m6805IiL(extras);
        if (strM6805IiL != null) {
            iL1IiiM6842il.m6839iILLL1(strM6805IiL);
        }
        String strM6813lIlii = m6813lIlii(extras);
        if (strM6813lIlii != null) {
            iL1IiiM6842il.m6840lIiI(strM6813lIlii);
        }
        String strI1I = I1I(extras);
        if (strI1I != null) {
            iL1IiiM6842il.I1I(strI1I);
        }
        String strM6808L11I = m6808L11I(extras);
        if (strM6808L11I != null) {
            iL1IiiM6842il.ILil(strM6808L11I);
        }
        String strIlil = Ilil(extras);
        if (strIlil != null) {
            iL1IiiM6842il.m6835IL(strIlil);
        }
        long jM6814llL1ii = m6814llL1ii(extras);
        if (jM6814llL1ii > 0) {
            iL1IiiM6842il.ILL(jM6814llL1ii);
        }
        return iL1IiiM6842il.IL1Iii();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m6803ILl(Bundle bundle) {
        return (bundle == null || !I1I.iIlLiL(bundle)) ? "data" : "display";
    }

    public static String Ilil(Bundle bundle) {
        return bundle.getString("google.c.a.c_l");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m6804IL(Bundle bundle) {
        return bundle.getString("google.c.a.c_id");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m6805IiL(Bundle bundle) {
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static boolean m6806L111(Intent intent) {
        if (intent == null || I11li1(intent)) {
            return false;
        }
        return m6819LLlI1(intent.getExtras());
    }

    public static boolean LL1IL(Intent intent) {
        if (intent == null || I11li1(intent)) {
            return false;
        }
        return IL1Iii();
    }

    public static int LlLI1(Bundle bundle) {
        String string = bundle.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(bundle.getString("google.priority_reduced"))) {
                return 2;
            }
            string = bundle.getString("google.priority");
        }
        return m6816il(string);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m6807Ll1(Bundle bundle) {
        return bundle.getString("google.c.a.ts");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m6808L11I(Bundle bundle) {
        return bundle.getString("google.c.a.m_l");
    }

    public static int iIi1(Bundle bundle) {
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Objects.toString(obj);
            return 0;
        }
    }

    public static String iIlLiL(Bundle bundle) {
        if (bundle.containsKey("google.c.a.udt")) {
            return bundle.getString("google.c.a.udt");
        }
        return null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m6810iILLL1(Bundle bundle) {
        return bundle.getString("google.c.a.m_c");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static MessagingClientEvent.MessageType m6811lIiI(Bundle bundle) {
        return (bundle == null || !I1I.iIlLiL(bundle)) ? MessagingClientEvent.MessageType.DATA_MESSAGE : MessagingClientEvent.MessageType.DISPLAY_NOTIFICATION;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static void m6812lIII(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (!"1".equals(bundle.getString("google.c.a.tc"))) {
            Log.isLoggable("FirebaseMessaging", 3);
            return;
        }
        lIlii lilii = (lIlii) lLi1LL.m6748lIiI().m6756il(lIlii.class);
        Log.isLoggable("FirebaseMessaging", 3);
        if (lilii != null) {
            String string = bundle.getString("google.c.a.c_id");
            lilii.ILil(AppMeasurement.FCM_ORIGIN, "_ln", string);
            Bundle bundle2 = new Bundle();
            bundle2.putString(ShareConstants.FEED_SOURCE_PARAM, "Firebase");
            bundle2.putString("medium", "notification");
            bundle2.putString(MBInterstitialActivity.INTENT_CAMAPIGN, string);
            lilii.IL1Iii(AppMeasurement.FCM_ORIGIN, "_cmp", bundle2);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static String m6813lIlii(Bundle bundle) {
        String string = bundle.getString(TypedValues.TransitionType.S_FROM);
        if (string == null || !string.startsWith("/topics/")) {
            return null;
        }
        return string;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static long m6814llL1ii(Bundle bundle) {
        if (bundle.containsKey("google.c.sender.id")) {
            try {
                return Long.parseLong(bundle.getString("google.c.sender.id"));
            } catch (NumberFormatException unused) {
            }
        }
        lLi1LL lli1llM6748lIiI = lLi1LL.m6748lIiI();
        String strM6430IL = lli1llM6748lIiI.LlLI1().m6430IL();
        if (strM6430IL != null) {
            try {
                return Long.parseLong(strM6430IL);
            } catch (NumberFormatException unused2) {
            }
        }
        String strI1I = lli1llM6748lIiI.LlLI1().I1I();
        try {
            if (!strI1I.startsWith("1:")) {
                return Long.parseLong(strI1I);
            }
            String[] strArrSplit = strI1I.split(":");
            if (strArrSplit.length < 2) {
                return 0L;
            }
            String str = strArrSplit[1];
            if (str.isEmpty()) {
                return 0L;
            }
            return Long.parseLong(str);
        } catch (NumberFormatException unused3) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m6815lLi1LL(Bundle bundle) {
        String string = bundle.getString("google.to");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            return (String) Tasks.await(com.google.firebase.installations.IL1Iii.m6698llL1ii(lLi1LL.m6748lIiI()).getId());
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m6816il(String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m6817lL(Intent intent) {
        m6809LlLLL("_nd", intent.getExtras());
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static boolean m6819LLlI1(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static void m68201(MessagingClientEvent.Event event, Intent intent, InterfaceC3397il interfaceC3397il) {
        MessagingClientEvent messagingClientEventILil;
        if (interfaceC3397il == null || (messagingClientEventILil = ILil(event, intent)) == null) {
            return;
        }
        try {
            interfaceC3397il.IL1Iii("FCM_CLIENT_EVENT_LOGGING", iiLl.IL1Iii.class, p123iliiL.I1I.ILil("proto"), new IiL() { // from class: liIi.I丨Ii
                @Override // p123iliiL.IiL
                public final Object apply(Object obj) {
                    return ((IL1Iii) obj).I1I();
                }
            }).ILil(IL.m10707IiL(iiLl.IL1Iii.ILil().ILil(messagingClientEventILil).IL1Iii(), iILLL1.ILil(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
        } catch (RuntimeException unused) {
        }
    }

    public static int ILL(Bundle bundle) {
        int iLlLI1 = LlLI1(bundle);
        if (iLlLI1 == 2) {
            return 5;
        }
        if (iLlLI1 == 1) {
            return 10;
        }
        return 0;
    }

    public static String Lil() {
        return lLi1LL.m6748lIiI().m6751Ll1().getPackageName();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static void m6809LlLLL(String str, Bundle bundle) {
        try {
            lLi1LL.m6748lIiI();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String strM6804IL = m6804IL(bundle);
            if (strM6804IL != null) {
                bundle2.putString("_nmid", strM6804IL);
            }
            String strIlil = Ilil(bundle);
            if (strIlil != null) {
                bundle2.putString("_nmn", strIlil);
            }
            String strM6808L11I = m6808L11I(bundle);
            if (!TextUtils.isEmpty(strM6808L11I)) {
                bundle2.putString("label", strM6808L11I);
            }
            String strM6810iILLL1 = m6810iILLL1(bundle);
            if (!TextUtils.isEmpty(strM6810iILLL1)) {
                bundle2.putString("message_channel", strM6810iILLL1);
            }
            String strM6813lIlii = m6813lIlii(bundle);
            if (strM6813lIlii != null) {
                bundle2.putString("_nt", strM6813lIlii);
            }
            String strM6807Ll1 = m6807Ll1(bundle);
            if (strM6807Ll1 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(strM6807Ll1));
                } catch (NumberFormatException unused) {
                }
            }
            String strIIlLiL = iIlLiL(bundle);
            if (strIIlLiL != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(strIIlLiL));
                } catch (NumberFormatException unused2) {
                }
            }
            String strM6803ILl = m6803ILl(bundle);
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", strM6803ILl);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                bundle2.toString();
            }
            lIlii lilii = (lIlii) lLi1LL.m6748lIiI().m6756il(lIlii.class);
            if (lilii != null) {
                lilii.IL1Iii(AppMeasurement.FCM_ORIGIN, str, bundle2);
            }
        } catch (IllegalStateException unused3) {
        }
    }

    public static void llliI(Bundle bundle) {
        m6812lIII(bundle);
        m6809LlLLL("_no", bundle);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static void m6818l(Intent intent) {
        if (m6806L111(intent)) {
            m6809LlLLL("_nr", intent.getExtras());
        }
        if (LL1IL(intent)) {
            m68201(MessagingClientEvent.Event.MESSAGE_DELIVERED, intent, FirebaseMessaging.I11li1());
        }
    }
}
