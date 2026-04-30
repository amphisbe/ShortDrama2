package com.facebook.gamingservices.internal;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.FacebookSdk;
import com.facebook.share.internal.ShareConstants;
import com.smartdigimkt.m6.a;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J-\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0002\b\u000bJ%\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/gamingservices/internal/TournamentJoinDialogURIBuilder;", "", "()V", "baseUriBuilder", "Landroid/net/Uri$Builder;", TJAdUnitConstants.String.BUNDLE, "Landroid/os/Bundle;", "appID", "", "tournamentID", "payload", "bundle$facebook_gamingservices_release", ShareConstants.MEDIA_URI, "Landroid/net/Uri;", "uri$facebook_gamingservices_release", "facebook-gamingservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTournamentJoinDialogURIBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TournamentJoinDialogURIBuilder.kt\ncom/facebook/gamingservices/internal/TournamentJoinDialogURIBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class TournamentJoinDialogURIBuilder {

    @NotNull
    public static final TournamentJoinDialogURIBuilder INSTANCE = new TournamentJoinDialogURIBuilder();

    private final Uri.Builder baseUriBuilder() {
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority(FacebookSdk.getFacebookGamingDomain()).appendPath("dialog").appendPath("join_tournament");
        Intrinsics.checkNotNullExpressionValue(builderAppendPath, "Builder()\n              …ndPath(\"join_tournament\")");
        return builderAppendPath;
    }

    public static /* synthetic */ Bundle bundle$facebook_gamingservices_release$default(TournamentJoinDialogURIBuilder tournamentJoinDialogURIBuilder, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return tournamentJoinDialogURIBuilder.bundle$facebook_gamingservices_release(str, str2, str3);
    }

    public static /* synthetic */ Uri uri$facebook_gamingservices_release$default(TournamentJoinDialogURIBuilder tournamentJoinDialogURIBuilder, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return tournamentJoinDialogURIBuilder.uri$facebook_gamingservices_release(str, str2);
    }

    @NotNull
    public final Bundle bundle$facebook_gamingservices_release(@NotNull String appID, @Nullable String tournamentID, @Nullable String payload) {
        Intrinsics.checkNotNullParameter(appID, "appID");
        Bundle bundle = new Bundle();
        bundle.putString(a.r.j, "INSTANT_TOURNAMENT");
        bundle.putString("app_id", appID);
        if (tournamentID != null) {
            bundle.putString("tournament_id", tournamentID);
        }
        if (payload != null) {
            bundle.putString("payload", payload);
        }
        return bundle;
    }

    private TournamentJoinDialogURIBuilder() {
    }

    @NotNull
    public final Uri uri$facebook_gamingservices_release(@Nullable String tournamentID, @Nullable String payload) {
        Uri.Builder builderBaseUriBuilder = baseUriBuilder();
        if (tournamentID != null) {
            builderBaseUriBuilder.appendQueryParameter("tournament_id", tournamentID);
        }
        if (payload != null) {
            builderBaseUriBuilder.appendQueryParameter("payload", payload);
        }
        Uri uriBuild = builderBaseUriBuilder.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "builder.build()");
        return uriBuild;
    }
}
