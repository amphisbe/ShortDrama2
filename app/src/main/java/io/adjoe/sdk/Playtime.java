package io.adjoe.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import io.adjoe.sdk.internal.C3402ILl;
import io.adjoe.sdk.internal.Lil;
import io.adjoe.sdk.internal.lIlii;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p139il1Li.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Playtime {
    public static final int EVENT_TEASER_SHOWN = 14;

    @NotNull
    public static final String TAG = "Playtime";

    @NotNull
    public static final Playtime INSTANCE = new Playtime();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final lIlii f30533IL1Iii = new lIlii();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CampaignType {
        public static final CampaignType AFFILIATE;
        public static final CampaignType INCENT;
        public static final CampaignType NETWORK;
        public static final CampaignType NONE;
        public static final CampaignType ORGANIC;
        private static final /* synthetic */ CampaignType[] a;
        private static final /* synthetic */ EnumEntries b;

        @NotNull
        public static EnumEntries<CampaignType> getEntries() {
            return b;
        }

        public static CampaignType valueOf(String str) {
            return (CampaignType) Enum.valueOf(CampaignType.class, str);
        }

        public static CampaignType[] values() {
            return (CampaignType[]) a.clone();
        }

        static {
            CampaignType campaignType = new CampaignType("ORGANIC", 0);
            ORGANIC = campaignType;
            CampaignType campaignType2 = new CampaignType("AFFILIATE", 1);
            AFFILIATE = campaignType2;
            CampaignType campaignType3 = new CampaignType("INCENT", 2);
            INCENT = campaignType3;
            CampaignType campaignType4 = new CampaignType("NETWORK", 3);
            NETWORK = campaignType4;
            CampaignType campaignType5 = new CampaignType("NONE", 4);
            NONE = campaignType5;
            CampaignType[] campaignTypeArr = {campaignType, campaignType2, campaignType3, campaignType4, campaignType5};
            a = campaignTypeArr;
            b = EnumEntriesKt.enumEntries(campaignTypeArr);
        }

        private CampaignType(String str, int i) {
        }
    }

    private Playtime() {
    }

    @JvmStatic
    @NotNull
    public static final Intent getCatalogIntent(@NotNull Context context) throws PlaytimeException {
        Intrinsics.checkNotNullParameter(context, "context");
        f30533IL1Iii.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        return getCatalogIntent(context, null);
    }

    public static final int getPreReleaseVersion() {
        return 0;
    }

    @JvmStatic
    public static /* synthetic */ void getPreReleaseVersion$annotations() {
    }

    public static final int getVersion() {
        return 303020;
    }

    @JvmStatic
    public static /* synthetic */ void getVersion$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getVersionName$annotations() {
    }

    @JvmStatic
    public static final void init(@NotNull Context context, @NotNull String sdkHash) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        f30533IL1Iii.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Lil.IL1Iii(context, sdkHash, null, null, 28);
    }

    @JvmStatic
    public static final void sendUserEvent(@NotNull Context context, int i, @Nullable String str) throws PlaytimeNotInitializedException {
        Intrinsics.checkNotNullParameter(context, "context");
        f30533IL1Iii.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        sendUserEvent(context, i, str, null);
    }

    @JvmStatic
    public static final void a(boolean z) {
        f30533IL1Iii.m10909iILLL1(z);
    }

    @JvmStatic
    public static final void addEventListener(@NotNull PlaytimeEventListener playtimeEventListener) {
        Intrinsics.checkNotNullParameter(playtimeEventListener, "eventListener");
        f30533IL1Iii.getClass();
        Intrinsics.checkNotNullParameter(playtimeEventListener, "playtimeEventListener");
        C3402ILl.Ilil().I1I(playtimeEventListener);
    }

    @JvmStatic
    @Nullable
    public static final PlaytimeCatalogListener getCatalogListener() {
        return f30533IL1Iii.ILil();
    }

    @JvmStatic
    @Nullable
    public static final String getUserId(@NotNull Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return f30533IL1Iii.I1I(ctx);
    }

    @NotNull
    public static final String getVersionName() {
        return "3.3.2";
    }

    @JvmStatic
    public static final boolean hasAcceptedTOS(@NotNull Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return f30533IL1Iii.m10911il(ctx);
    }

    @JvmStatic
    public static final boolean hasAcceptedUsagePermission(@NotNull Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return f30533IL1Iii.ILL(ctx);
    }

    @JvmStatic
    public static final boolean isInitialized() {
        f30533IL1Iii.getClass();
        return IL1Iii.f30775IL1Iii.m11079IL();
    }

    @JvmStatic
    public static final void removeCatalogListener() {
        f30533IL1Iii.m10907IiL();
    }

    @JvmStatic
    public static final void removeEventListener() {
        f30533IL1Iii.getClass();
        C3402ILl.Ilil().I1I(null);
    }

    @JvmStatic
    public static final void setCatalogListener(@NotNull PlaytimeCatalogListener catalogListener) {
        Intrinsics.checkNotNullParameter(catalogListener, "catalogListener");
        f30533IL1Iii.m10910lLi1LL(catalogListener);
    }

    @JvmStatic
    public static final void setUAParams(@NotNull Context context, @NotNull PlaytimeParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        f30533IL1Iii.m10908L11I(context, params);
    }

    @JvmStatic
    public static final void showCatalog(@NotNull Activity activity, @NotNull PlaytimeOptions options) throws PlaytimeException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(options, "options");
        f30533IL1Iii.m10906IL(activity, options);
    }

    @JvmStatic
    @NotNull
    public static final Intent getCatalogIntent(@NotNull Context ctx, @Nullable PlaytimeParams playtimeParams) throws PlaytimeException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return f30533IL1Iii.IL1Iii(ctx, playtimeParams);
    }

    @JvmStatic
    public static final void init(@NotNull Context context, @NotNull String sdkHash, @NotNull PlaytimeInitialisationListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(listener, "listener");
        f30533IL1Iii.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lil.IL1Iii(context, sdkHash, null, listener, 20);
    }

    @JvmStatic
    public static final void sendUserEvent(@NotNull Context ctx, int i, @Nullable String str, @Nullable PlaytimeParams playtimeParams) throws PlaytimeNotInitializedException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        f30533IL1Iii.Ilil(ctx, i, str, playtimeParams);
    }

    @JvmStatic
    public static final void init(@NotNull Context context, @NotNull String sdkHash, @NotNull PlaytimeOptions options) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(options, "options");
        f30533IL1Iii.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(options, "options");
        Lil.IL1Iii(context, sdkHash, options, null, 24);
    }

    @JvmStatic
    public static final void init(@NotNull Context context, @NotNull String sdkHash, @NotNull PlaytimeOptions options, @NotNull PlaytimeInitialisationListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(listener, "listener");
        f30533IL1Iii.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lil.IL1Iii(context, sdkHash, options, listener, 16);
    }
}
