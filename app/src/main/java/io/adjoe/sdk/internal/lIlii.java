package io.adjoe.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.ruite.ad.GoogleADConstant;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.y4.g;
import io.adjoe.sdk.PlaytimeCatalogListener;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import io.adjoe.sdk.PlaytimeParams;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import p034Il.AbstractC0028;
import p034Il.iIlL1;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class lIlii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f30631IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public PlaytimeCatalogListener f30632ILil;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m10907IiL() {
        this.f30632ILil = null;
    }

    public final String I1I(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context contextM10815iILLL1 = I11L.m10815iILLL1(ctx);
        if (contextM10815iILLL1 == null) {
            iIlL1.ILil("Cannot retrieve user because the context is null.");
            return null;
        }
        SharedPreferences sharedPreferencesM10914L11I = llI.f30634ILil.IL1Iii(contextM10815iILLL1).m10914L11I();
        try {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                return sharedPreferencesM10914L11I.getString(g.p, "");
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                return (String) Integer.valueOf(sharedPreferencesM10914L11I.getInt(g.p, -1));
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                return (String) Boolean.valueOf(sharedPreferencesM10914L11I.getBoolean(g.p, false));
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                return (String) Float.valueOf(sharedPreferencesM10914L11I.getFloat(g.p, -1.0f));
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                return (String) Long.valueOf(sharedPreferencesM10914L11I.getLong(g.p, -1L));
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Set.class))) {
                Set<String> setEmptySet = "" instanceof Set ? (Set) "" : null;
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                return (String) new ConcurrentSkipListSet(sharedPreferencesM10914L11I.getStringSet(g.p, setEmptySet));
            }
            throw new IllegalArgumentException("Unsupported type: " + Reflection.getOrCreateKotlinClass(String.class).getSimpleName());
        } catch (ClassCastException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:118|(3:220|119|120)|(7:(2:122|123)(2:127|(1:129)(2:130|(1:132)(2:133|(1:135)(2:136|(1:138)(2:139|(20:141|(1:143)(1:144)|(1:146)|147|151|223|152|153|(2:155|156)(2:160|(1:162)(2:163|(1:165)(2:166|(1:168)(2:169|(1:171)(2:172|(14:174|(1:176)(1:177)|(1:179)|180|227|184|185|(2:187|(2:189|(2:192|193)))|218|194|195|225|196|197)(2:181|182))))))|157|227|184|185|(0)|218|194|195|225|196|197)(2:148|149))))))|218|194|195|225|196|197)|124|151|223|152|153|(0)(0)|157|227|184|185|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(20:7|(4:214|8|9|217)|(1:11)(2:15|(1:17)(2:18|(1:20)(2:21|(1:23)(19:24|224|(2:26|27)(2:30|(4:32|(1:34)(1:35)|(1:37)|38)(2:40|41))|39|45|221|46|47|(1:49)(2:53|(1:55)(2:56|(1:58)(2:59|(1:61)(12:62|222|(2:64|65)(2:68|(4:70|(1:72)(1:73)|(1:75)|76)(2:78|79))|77|81|213|82|83|(1:85)(2:89|(1:91)(2:92|(1:94)(2:95|(1:97)(5:98|216|(2:100|101)(2:104|(4:106|(1:108)(1:109)|(1:111)|112)(2:113|114))|116|(22:118|220|119|120|(2:122|123)(2:127|(1:129)(2:130|(1:132)(2:133|(1:135)(2:136|(1:138)(2:139|(20:141|(1:143)(1:144)|(1:146)|147|151|223|152|153|(2:155|156)(2:160|(1:162)(2:163|(1:165)(2:166|(1:168)(2:169|(1:171)(2:172|(14:174|(1:176)(1:177)|(1:179)|180|227|184|185|(2:187|(2:189|(2:192|193)))|218|194|195|225|196|197)(2:181|182))))))|157|227|184|185|(0)|218|194|195|225|196|197)(2:148|149))))))|124|151|223|152|153|(0)(0)|157|227|184|185|(0)|218|194|195|225|196|197)(2:204|205)))))|86|116|(0)(0)))))|50|77|81|213|82|83|(0)(0)|86|116|(0)(0)))))|12|39|45|221|46|47|(0)(0)|50|77|81|213|82|83|(0)(0)|86|116|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(23:7|214|8|9|217|(1:11)(2:15|(1:17)(2:18|(1:20)(2:21|(1:23)(19:24|224|(2:26|27)(2:30|(4:32|(1:34)(1:35)|(1:37)|38)(2:40|41))|39|45|221|46|47|(1:49)(2:53|(1:55)(2:56|(1:58)(2:59|(1:61)(12:62|222|(2:64|65)(2:68|(4:70|(1:72)(1:73)|(1:75)|76)(2:78|79))|77|81|213|82|83|(1:85)(2:89|(1:91)(2:92|(1:94)(2:95|(1:97)(5:98|216|(2:100|101)(2:104|(4:106|(1:108)(1:109)|(1:111)|112)(2:113|114))|116|(22:118|220|119|120|(2:122|123)(2:127|(1:129)(2:130|(1:132)(2:133|(1:135)(2:136|(1:138)(2:139|(20:141|(1:143)(1:144)|(1:146)|147|151|223|152|153|(2:155|156)(2:160|(1:162)(2:163|(1:165)(2:166|(1:168)(2:169|(1:171)(2:172|(14:174|(1:176)(1:177)|(1:179)|180|227|184|185|(2:187|(2:189|(2:192|193)))|218|194|195|225|196|197)(2:181|182))))))|157|227|184|185|(0)|218|194|195|225|196|197)(2:148|149))))))|124|151|223|152|153|(0)(0)|157|227|184|185|(0)|218|194|195|225|196|197)(2:204|205)))))|86|116|(0)(0)))))|50|77|81|213|82|83|(0)(0)|86|116|(0)(0)))))|12|39|45|221|46|47|(0)(0)|50|77|81|213|82|83|(0)(0)|86|116|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0389, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0428, code lost:
    
        r0.printStackTrace();
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0128, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0129, code lost:
    
        r21 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01f2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f3, code lost:
    
        r22 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x038c A[Catch: ClassCastException -> 0x0389, TryCatch #8 {ClassCastException -> 0x0389, blocks: (B:152:0x036f, B:156:0x0380, B:160:0x038c, B:162:0x0397, B:163:0x03a3, B:165:0x03ad, B:166:0x03b7, B:168:0x03c1, B:169:0x03ce, B:171:0x03d8, B:172:0x03e5, B:174:0x03ef, B:176:0x03f3, B:179:0x03fa, B:180:0x03fe, B:181:0x040b, B:182:0x0427), top: B:223:0x036f }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0120 A[Catch: ClassCastException -> 0x0128, TRY_ENTER, TryCatch #6 {ClassCastException -> 0x0128, blocks: (B:46:0x0110, B:49:0x0120, B:53:0x012d, B:55:0x0137, B:56:0x0143, B:58:0x014d, B:59:0x0159, B:61:0x0163, B:62:0x0170), top: B:221:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012d A[Catch: ClassCastException -> 0x0128, TryCatch #6 {ClassCastException -> 0x0128, blocks: (B:46:0x0110, B:49:0x0120, B:53:0x012d, B:55:0x0137, B:56:0x0143, B:58:0x014d, B:59:0x0159, B:61:0x0163, B:62:0x0170), top: B:221:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e9 A[Catch: ClassCastException -> 0x01f2, TRY_ENTER, TryCatch #0 {ClassCastException -> 0x01f2, blocks: (B:82:0x01d9, B:85:0x01e9, B:89:0x01f7, B:91:0x0201, B:92:0x020d, B:94:0x0217, B:95:0x0223, B:97:0x022d, B:98:0x023a), top: B:213:0x01d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f7 A[Catch: ClassCastException -> 0x01f2, TryCatch #0 {ClassCastException -> 0x01f2, blocks: (B:82:0x01d9, B:85:0x01e9, B:89:0x01f7, B:91:0x0201, B:92:0x020d, B:94:0x0217, B:95:0x0223, B:97:0x022d, B:98:0x023a), top: B:213:0x01d9 }] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.Intent IL1Iii(android.content.Context r26, io.adjoe.sdk.PlaytimeParams r27) throws io.adjoe.sdk.PlaytimeException {
        /*
            Method dump skipped, instruction units count: 1268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.lIlii.IL1Iii(android.content.Context, io.adjoe.sdk.PlaytimeParams):android.content.Intent");
    }

    public final boolean ILL(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context contextM10815iILLL1 = I11L.m10815iILLL1(ctx);
        if (contextM10815iILLL1 == null) {
            return false;
        }
        return I11L.m10830i11LL(contextM10815iILLL1);
    }

    public final PlaytimeCatalogListener ILil() {
        return this.f30632ILil;
    }

    public final void Ilil(Context ctx, int i, String str, PlaytimeParams playtimeParams) {
        String str2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context contextM10815iILLL1 = I11L.m10815iILLL1(ctx);
        if (!p139il1Li.IL1Iii.f30775IL1Iii.m11079IL()) {
            iIlL1.ILil("Cannot send a user event because the SDK is not initialized.");
            throw new PlaytimeNotInitializedException("not initialized");
        }
        if (contextM10815iILLL1 == null) {
            iIlL1.ILil("Cannot send a user event because the context is null.");
            return;
        }
        if (!I11L.I1IILIIL(contextM10815iILLL1) && 14 != i && 12 != i) {
            iIlL1.ILil("Cannot send a user event. Please check with Adjoe team about custom integration.");
            return;
        }
        AbstractC0028.ILil(contextM10815iILLL1, playtimeParams);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            switch (i) {
                case 1:
                    str2 = "agb_shown";
                    break;
                case 2:
                    str2 = "agb_accepted";
                    break;
                case 3:
                    str2 = "agb_declined";
                    break;
                case 4:
                    str2 = "usage_permission_accepted";
                    break;
                case 5:
                    str2 = "usage_permission_denied";
                    break;
                case 6:
                case 11:
                default:
                    return;
                case 7:
                    str2 = "video_play";
                    if (str != null) {
                        linkedHashMap.put("VideoAppId", str);
                    }
                    break;
                case 8:
                    str2 = "video_pause";
                    if (str != null) {
                        linkedHashMap.put("VideoAppId", str);
                    }
                    break;
                case 9:
                    str2 = "video_ended";
                    if (str != null) {
                        linkedHashMap.put("VideoAppId", str);
                    }
                    break;
                case 10:
                    str2 = "campaigns_screen_shown";
                    break;
                case 12:
                    str2 = GoogleADConstant.APP_OPEN;
                    break;
                case 13:
                    str2 = "first_impression";
                    break;
                case 14:
                    str2 = "teaser_shown";
                    break;
            }
            String str3 = str2;
            iIlL1.ILil("Sending user event \"" + str3 + "\".");
            C3402ILl.Ilil().ILil(contextM10815iILLL1, new p139il1Li.LL1IL(str3, null, MapsKt.emptyMap(), linkedHashMap, playtimeParams, 2));
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
            iIlL1.ILil("An error occurred while sending a user event.");
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:80|(3:174|81|82)|(7:(2:84|85)(2:89|(1:91)(2:92|(1:94)(2:95|(1:97)(17:98|186|(2:100|101)(2:104|(4:106|(1:108)(1:109)|(1:111)|112)(2:113|114))|116|179|117|118|(2:120|121)(2:125|(1:127)(2:128|(1:130)(2:131|(1:133)(2:134|(1:136)(2:137|(12:139|(1:141)(1:142)|(1:144)|145|149|(2:151|(2:153|(2:156|157)))|177|158|159|181|160|161)(2:146|147))))))|122|149|(0)|177|158|159|181|160|161))))|177|158|159|181|160|161)|86|116|179|117|118|(0)(0)|122|149|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(13:5|(4:175|6|7|180)|(1:9)(2:13|(1:15)(2:16|(1:18)(2:19|(1:21)(12:22|184|(2:24|25)(2:28|(4:30|(1:32)(1:33)|(1:35)|36)(2:38|39))|37|43|183|44|45|(1:47)(2:51|(1:53)(2:54|(1:56)(2:57|(1:59)(5:60|185|(2:62|63)(2:66|(4:68|(1:70)(1:71)|(1:73)|74)(2:75|76))|78|(20:80|174|81|82|(2:84|85)(2:89|(1:91)(2:92|(1:94)(2:95|(1:97)(17:98|186|(2:100|101)(2:104|(4:106|(1:108)(1:109)|(1:111)|112)(2:113|114))|116|179|117|118|(2:120|121)(2:125|(1:127)(2:128|(1:130)(2:131|(1:133)(2:134|(1:136)(2:137|(12:139|(1:141)(1:142)|(1:144)|145|149|(2:151|(2:153|(2:156|157)))|177|158|159|181|160|161)(2:146|147))))))|122|149|(0)|177|158|159|181|160|161))))|86|116|179|117|118|(0)(0)|122|149|(0)|177|158|159|181|160|161)(2:168|169)))))|48|78|(0)(0)))))|10|37|43|183|44|45|(0)(0)|48|78|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02ca, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0369, code lost:
    
        r0.printStackTrace();
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012d, code lost:
    
        r18 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02cd A[Catch: ClassCastException -> 0x02ca, TryCatch #3 {ClassCastException -> 0x02ca, blocks: (B:117:0x02b0, B:121:0x02c1, B:125:0x02cd, B:127:0x02d8, B:128:0x02e4, B:130:0x02ee, B:131:0x02f8, B:133:0x0302, B:134:0x030f, B:136:0x0319, B:137:0x0326, B:139:0x0330, B:141:0x0334, B:144:0x033b, B:145:0x033f, B:146:0x034c, B:147:0x0368), top: B:179:0x02b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0123 A[Catch: ClassCastException -> 0x012c, TRY_ENTER, TryCatch #6 {ClassCastException -> 0x012c, blocks: (B:44:0x0113, B:47:0x0123, B:51:0x0131, B:53:0x013b, B:54:0x0147, B:56:0x0151, B:57:0x015d, B:59:0x0167, B:60:0x0174), top: B:183:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0131 A[Catch: ClassCastException -> 0x012c, TryCatch #6 {ClassCastException -> 0x012c, blocks: (B:44:0x0113, B:47:0x0123, B:51:0x0131, B:53:0x013b, B:54:0x0147, B:56:0x0151, B:57:0x015d, B:59:0x0167, B:60:0x0174), top: B:183:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e2  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m10906IL(android.app.Activity r22, io.adjoe.sdk.PlaytimeOptions r23) {
        /*
            Method dump skipped, instruction units count: 1028
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.lIlii.m10906IL(android.app.Activity, io.adjoe.sdk.PlaytimeOptions):void");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m10908L11I(Context context, PlaytimeParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        AbstractC0028.ILil(context, params);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m10909iILLL1(boolean z) {
        this.f30631IL1Iii = z;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10910lLi1LL(PlaytimeCatalogListener playtimeCatalogListener) {
        Intrinsics.checkNotNullParameter(playtimeCatalogListener, "playtimeCatalogListener");
        this.f30632ILil = playtimeCatalogListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean m10911il(Context ctx) {
        Boolean bool;
        KClass orCreateKotlinClass;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context contextM10815iILLL1 = I11L.m10815iILLL1(ctx);
        if (contextM10815iILLL1 == null) {
            return false;
        }
        llI lliIL1Iii = llI.f30634ILil.IL1Iii(contextM10815iILLL1);
        Object obj = Boolean.FALSE;
        SharedPreferences sharedPreferencesM10914L11I = lliIL1Iii.m10914L11I();
        try {
            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        } catch (ClassCastException e) {
            e.printStackTrace();
            bool = obj;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            boolValueOf = (Boolean) sharedPreferencesM10914L11I.getString("i", null);
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            boolValueOf = (Boolean) Integer.valueOf(sharedPreferencesM10914L11I.getInt("i", -1));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            boolValueOf = Boolean.valueOf(sharedPreferencesM10914L11I.getBoolean("i", false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            boolValueOf = (Boolean) Float.valueOf(sharedPreferencesM10914L11I.getFloat("i", -1.0f));
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Set.class))) {
                    throw new IllegalArgumentException("Unsupported type: " + Reflection.getOrCreateKotlinClass(Boolean.class).getSimpleName());
                }
                Set<String> setEmptySet = obj instanceof Set ? (Set) obj : null;
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                bool = (Boolean) new ConcurrentSkipListSet(sharedPreferencesM10914L11I.getStringSet("i", setEmptySet));
                Intrinsics.checkNotNull(bool);
                return bool.booleanValue();
            }
            boolValueOf = (Boolean) Long.valueOf(sharedPreferencesM10914L11I.getLong("i", -1L));
        }
        bool = boolValueOf;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }
}
