package com.google.firebase.dynamiclinks.ktx;

import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.dynamiclinks.IL1Iii;
import com.google.firebase.ktx.Firebase;
import com.google.firebase.lLi1LL;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p166lilI1.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a,\u0010\f\u001a\u00020\t*\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a4\u0010\f\u001a\u00020\t*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\f\u0010\u0010\u001a4\u0010\u0013\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000e2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0010\u001a,\u0010\u0015\u001a\u00020\t*\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0015\u0010\r\u001aD\u0010\u0015\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0019\u001a,\u0010\u001b\u001a\u00020\t*\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001b\u0010\r\u001a,\u0010\u001d\u001a\u00020\t*\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001d\u0010\r\u001a,\u0010\u001f\u001a\u00020\t*\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001f\u0010\r\u001a,\u0010!\u001a\u00020 *\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b!\u0010\"\u001a2\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#*\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b%\u0010&\u001a:\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#*\u00020\u00032\u0006\u0010(\u001a\u00020'2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b%\u0010)\u001a\u0016\u0010+\u001a\u0004\u0018\u00010**\u00020$H\u0087\u0002¢\u0006\u0004\b+\u0010,\u001a\u0016\u0010-\u001a\u0004\u0018\u00010**\u00020$H\u0087\u0002¢\u0006\u0004\b-\u0010,\u001a\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.*\u00020$H\u0087\u0002¢\u0006\u0004\b0\u00101\u001a\u0016\u0010+\u001a\u0004\u0018\u00010**\u000202H\u0087\u0002¢\u0006\u0004\b+\u00103\u001a\u0014\u0010-\u001a\u00020'*\u000202H\u0087\u0002¢\u0006\u0004\b-\u00104\u001a\u0014\u00100\u001a\u000205*\u000202H\u0087\u0002¢\u0006\u0004\b0\u00106\"\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/google/firebase/ktx/Firebase;", "Lcom/google/firebase/l丨Li1LL;", "app", "Lcom/google/firebase/dynamiclinks/ILil;", "dynamicLinks", "(Lcom/google/firebase/ktx/Firebase;Lcom/google/firebase/l丨Li1LL;)Lcom/google/firebase/dynamiclinks/ILil;", "Lcom/google/firebase/dynamiclinks/IL1Iii$I1I;", "Lkotlin/Function1;", "Lcom/google/firebase/dynamiclinks/IL1Iii$ILil$IL1Iii;", "", "Lkotlin/ExtensionFunctionType;", "init", "androidParameters", "(Lcom/google/firebase/dynamiclinks/IL1Iii$I1I;Lkotlin/jvm/functions/Function1;)V", "", "packageName", "(Lcom/google/firebase/dynamiclinks/IL1Iii$I1I;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "bundleId", "Lcom/google/firebase/dynamiclinks/IL1Iii$l丨Li1LL$IL1Iii;", "iosParameters", "Lcom/google/firebase/dynamiclinks/IL1Iii$I丨L$IL1Iii;", "googleAnalyticsParameters", ShareConstants.FEED_SOURCE_PARAM, "medium", MBInterstitialActivity.INTENT_CAMAPIGN, "(Lcom/google/firebase/dynamiclinks/IL1Iii$I1I;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/google/firebase/dynamiclinks/IL1Iii$iI丨LLL1$IL1Iii;", "itunesConnectAnalyticsParameters", "Lcom/google/firebase/dynamiclinks/IL1Iii$L丨1丨1丨I$IL1Iii;", "socialMetaTagParameters", "Lcom/google/firebase/dynamiclinks/IL1Iii$I丨iL$IL1Iii;", "navigationInfoParameters", "Lcom/google/firebase/dynamiclinks/IL1Iii;", "dynamicLink", "(Lcom/google/firebase/dynamiclinks/ILil;Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/dynamiclinks/IL1Iii;", "Lcom/google/android/gms/tasks/Task;", "Lli丨lI丨1/ILil;", "shortLinkAsync", "(Lcom/google/firebase/dynamiclinks/ILil;Lkotlin/jvm/functions/Function1;)Lcom/google/android/gms/tasks/Task;", "", "suffix", "(Lcom/google/firebase/dynamiclinks/ILil;ILkotlin/jvm/functions/Function1;)Lcom/google/android/gms/tasks/Task;", "Landroid/net/Uri;", "component1", "(Lli丨lI丨1/ILil;)Landroid/net/Uri;", "component2", "", "", "component3", "(Lli丨lI丨1/ILil;)Ljava/util/List;", "Lli丨lI丨1/IL1Iii;", "(Lli丨lI丨1/IL1Iii;)Landroid/net/Uri;", "(Lli丨lI丨1/IL1Iii;)I", "", "(Lli丨lI丨1/IL1Iii;)J", "getDynamicLinks", "(Lcom/google/firebase/ktx/Firebase;)Lcom/google/firebase/dynamiclinks/ILil;", "com.google.firebase-firebase-dynamic-links"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FirebaseDynamicLinksKt {
    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final void androidParameters(@NotNull IL1Iii.I1I i1i, @NotNull Function1<? super IL1Iii.ILil.C0450IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.ILil.C0450IL1Iii c0450IL1Iii = new IL1Iii.ILil.C0450IL1Iii();
        init.invoke(c0450IL1Iii);
        i1i.m6663IL(c0450IL1Iii.IL1Iii());
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @Nullable
    public static final Uri component1(@NotNull ILil iLil) {
        Intrinsics.checkNotNullParameter(iLil, "<this>");
        return iLil.Ilil();
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @Nullable
    public static final Uri component2(@NotNull ILil iLil) {
        Intrinsics.checkNotNullParameter(iLil, "<this>");
        return iLil.I1I();
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @NotNull
    public static final List<Object> component3(@NotNull ILil iLil) {
        Intrinsics.checkNotNullParameter(iLil, "<this>");
        List<Object> warnings = iLil.mo6675();
        Intrinsics.checkNotNullExpressionValue(warnings, "warnings");
        return warnings;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final void googleAnalyticsParameters(@NotNull IL1Iii.I1I i1i, @NotNull Function1<? super IL1Iii.IL.C0451IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.IL.C0451IL1Iii c0451IL1Iii = new IL1Iii.IL.C0451IL1Iii();
        init.invoke(c0451IL1Iii);
        i1i.m6668lLi1LL(c0451IL1Iii.IL1Iii());
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @NotNull
    public static final Task<ILil> shortLinkAsync(@NotNull com.google.firebase.dynamiclinks.ILil iLil, @NotNull Function1<? super IL1Iii.I1I, Unit> init) {
        Intrinsics.checkNotNullParameter(iLil, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.I1I i1iIL1Iii = com.google.firebase.dynamiclinks.ILil.I1I().IL1Iii();
        Intrinsics.checkNotNullExpressionValue(i1iIL1Iii, "getInstance().createDynamicLink()");
        init.invoke(i1iIL1Iii);
        Task<ILil> taskILil = i1iIL1Iii.ILil();
        Intrinsics.checkNotNullExpressionValue(taskILil, "builder.buildShortDynamicLink()");
        return taskILil;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @Nullable
    public static final Uri component1(@NotNull p166lilI1.IL1Iii iL1Iii) {
        Intrinsics.checkNotNullParameter(iL1Iii, "<this>");
        return iL1Iii.ILil();
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final int component2(@NotNull p166lilI1.IL1Iii iL1Iii) {
        Intrinsics.checkNotNullParameter(iL1Iii, "<this>");
        return iL1Iii.I1I();
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final long component3(@NotNull p166lilI1.IL1Iii iL1Iii) {
        Intrinsics.checkNotNullParameter(iL1Iii, "<this>");
        return iL1Iii.IL1Iii();
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @NotNull
    public static final IL1Iii dynamicLink(@NotNull com.google.firebase.dynamiclinks.ILil iLil, @NotNull Function1<? super IL1Iii.I1I, Unit> init) {
        Intrinsics.checkNotNullParameter(iLil, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.I1I i1iIL1Iii = com.google.firebase.dynamiclinks.ILil.I1I().IL1Iii();
        Intrinsics.checkNotNullExpressionValue(i1iIL1Iii, "getInstance().createDynamicLink()");
        init.invoke(i1iIL1Iii);
        IL1Iii IL1Iii2 = i1iIL1Iii.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(IL1Iii2, "builder.buildDynamicLink()");
        return IL1Iii2;
    }

    @NotNull
    public static final com.google.firebase.dynamiclinks.ILil dynamicLinks(@NotNull Firebase firebase, @NotNull lLi1LL app) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(app, "app");
        com.google.firebase.dynamiclinks.ILil iLilM6670IL = com.google.firebase.dynamiclinks.ILil.m6670IL(app);
        Intrinsics.checkNotNullExpressionValue(iLilM6670IL, "getInstance(app)");
        return iLilM6670IL;
    }

    @NotNull
    public static final com.google.firebase.dynamiclinks.ILil getDynamicLinks(@NotNull Firebase firebase) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        com.google.firebase.dynamiclinks.ILil iLilI1I = com.google.firebase.dynamiclinks.ILil.I1I();
        Intrinsics.checkNotNullExpressionValue(iLilI1I, "getInstance()");
        return iLilI1I;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final void iosParameters(@NotNull IL1Iii.I1I i1i, @NotNull String bundleId, @NotNull Function1<? super IL1Iii.lLi1LL.C0455IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.lLi1LL.C0455IL1Iii c0455IL1Iii = new IL1Iii.lLi1LL.C0455IL1Iii(bundleId);
        init.invoke(c0455IL1Iii);
        i1i.m6667iILLL1(c0455IL1Iii.IL1Iii());
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final void itunesConnectAnalyticsParameters(@NotNull IL1Iii.I1I i1i, @NotNull Function1<? super IL1Iii.iILLL1.C0454IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.iILLL1.C0454IL1Iii c0454IL1Iii = new IL1Iii.iILLL1.C0454IL1Iii();
        init.invoke(c0454IL1Iii);
        i1i.m6664IiL(c0454IL1Iii.IL1Iii());
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final void navigationInfoParameters(@NotNull IL1Iii.I1I i1i, @NotNull Function1<? super IL1Iii.IiL.C0452IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.IiL.C0452IL1Iii c0452IL1Iii = new IL1Iii.IiL.C0452IL1Iii();
        init.invoke(c0452IL1Iii);
        i1i.m6669il(c0452IL1Iii.IL1Iii());
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final void socialMetaTagParameters(@NotNull IL1Iii.I1I i1i, @NotNull Function1<? super IL1Iii.L11I.C0453IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.L11I.C0453IL1Iii c0453IL1Iii = new IL1Iii.L11I.C0453IL1Iii();
        init.invoke(c0453IL1Iii);
        i1i.ILL(c0453IL1Iii.IL1Iii());
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final void androidParameters(@NotNull IL1Iii.I1I i1i, @NotNull String packageName, @NotNull Function1<? super IL1Iii.ILil.C0450IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.ILil.C0450IL1Iii c0450IL1Iii = new IL1Iii.ILil.C0450IL1Iii(packageName);
        init.invoke(c0450IL1Iii);
        i1i.m6663IL(c0450IL1Iii.IL1Iii());
    }

    @Deprecated(message = "com.google.firebase.dynam", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final void googleAnalyticsParameters(@NotNull IL1Iii.I1I i1i, @NotNull String source, @NotNull String medium, @NotNull String campaign, @NotNull Function1<? super IL1Iii.IL.C0451IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(medium, "medium");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.IL.C0451IL1Iii c0451IL1Iii = new IL1Iii.IL.C0451IL1Iii(source, medium, campaign);
        init.invoke(c0451IL1Iii);
        i1i.m6668lLi1LL(c0451IL1Iii.IL1Iii());
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @NotNull
    public static final Task<ILil> shortLinkAsync(@NotNull com.google.firebase.dynamiclinks.ILil iLil, int i, @NotNull Function1<? super IL1Iii.I1I, Unit> init) {
        Intrinsics.checkNotNullParameter(iLil, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.I1I i1iIL1Iii = com.google.firebase.dynamiclinks.ILil.I1I().IL1Iii();
        Intrinsics.checkNotNullExpressionValue(i1iIL1Iii, "getInstance().createDynamicLink()");
        init.invoke(i1iIL1Iii);
        Task<ILil> taskI1I = i1iIL1Iii.I1I(i);
        Intrinsics.checkNotNullExpressionValue(taskI1I, "builder.buildShortDynamicLink(suffix)");
        return taskI1I;
    }
}
