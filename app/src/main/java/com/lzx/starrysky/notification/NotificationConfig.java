package com.lzx.starrysky.notification;

import android.app.PendingIntent;
import android.os.Bundle;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u0000 ;2\u00020\u0001:\u0002;<BÑ\u0001\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0012\u0012\u0006\u0010\u001b\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001dB\u0011\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b\u001c\u0010 R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0011\u0010\u0015\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0011\u0010\u0018\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b7\u00101R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\u0011\u0010\u001a\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b9\u00101R\u0011\u0010\u001b\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b:\u00101¨\u0006="}, d2 = {"Lcom/lzx/starrysky/notification/NotificationConfig;", "", "targetClass", "", "targetClassBundle", "Landroid/os/Bundle;", "nextIntent", "Landroid/app/PendingIntent;", "preIntent", "closeIntent", "favoriteIntent", "lyricsIntent", "playIntent", "pauseIntent", "playOrPauseIntent", "stopIntent", "downloadIntent", "pendingIntentMode", "", "skipPreviousDrawableRes", "skipPreviousTitle", "skipNextDrawableRes", "skipNextTitle", "labelPause", "pauseDrawableRes", "labelPlay", "playDrawableRes", "smallIconRes", "<init>", "(Ljava/lang/String;Landroid/os/Bundle;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;II)V", "builder", "Lcom/lzx/starrysky/notification/NotificationConfig$Builder;", "(Lcom/lzx/starrysky/notification/NotificationConfig$Builder;)V", "getTargetClass", "()Ljava/lang/String;", "getTargetClassBundle", "()Landroid/os/Bundle;", "getNextIntent", "()Landroid/app/PendingIntent;", "getPreIntent", "getCloseIntent", "getFavoriteIntent", "getLyricsIntent", "getPlayIntent", "getPauseIntent", "getPlayOrPauseIntent", "getStopIntent", "getDownloadIntent", "getPendingIntentMode", "()I", "getSkipPreviousDrawableRes", "getSkipPreviousTitle", "getSkipNextDrawableRes", "getSkipNextTitle", "getLabelPause", "getPauseDrawableRes", "getLabelPlay", "getPlayDrawableRes", "getSmallIconRes", "Companion", "Builder", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int MODE_ACTIVITY = 0;
    public static final int MODE_BROADCAST = 1;
    public static final int MODE_SERVICE = 2;

    @Nullable
    private final PendingIntent closeIntent;

    @Nullable
    private final PendingIntent downloadIntent;

    @Nullable
    private final PendingIntent favoriteIntent;

    @NotNull
    private final String labelPause;

    @NotNull
    private final String labelPlay;

    @Nullable
    private final PendingIntent lyricsIntent;

    @Nullable
    private final PendingIntent nextIntent;
    private final int pauseDrawableRes;

    @Nullable
    private final PendingIntent pauseIntent;
    private final int pendingIntentMode;
    private final int playDrawableRes;

    @Nullable
    private final PendingIntent playIntent;

    @Nullable
    private final PendingIntent playOrPauseIntent;

    @Nullable
    private final PendingIntent preIntent;
    private final int skipNextDrawableRes;

    @NotNull
    private final String skipNextTitle;
    private final int skipPreviousDrawableRes;

    @NotNull
    private final String skipPreviousTitle;
    private final int smallIconRes;

    @Nullable
    private final PendingIntent stopIntent;

    @Nullable
    private final String targetClass;

    @Nullable
    private final Bundle targetClassBundle;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\"\b\u0016\u0012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0002\u0010\bJ!\u0010\t\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005¢\u0006\u0002\b\u0007J!\u0010\u000f\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0005¢\u0006\u0002\b\u0007J!\u0010\u0015\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0005¢\u0006\u0002\b\u0007J!\u0010\u001b\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0005¢\u0006\u0002\b\u0007J!\u0010\u001e\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0005¢\u0006\u0002\b\u0007J!\u0010!\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0005¢\u0006\u0002\b\u0007J!\u0010$\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0005¢\u0006\u0002\b\u0007J!\u0010'\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0005¢\u0006\u0002\b\u0007J!\u0010*\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0005¢\u0006\u0002\b\u0007J!\u0010-\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0005¢\u0006\u0002\b\u0007J!\u00100\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0005¢\u0006\u0002\b\u0007J!\u00103\u001a\u00020\u00002\u0019\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0005¢\u0006\u0002\b\u0007J\u001f\u00106\u001a\u00020\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002070\u0005¢\u0006\u0002\b\u0007J\u001f\u0010<\u001a\u00020\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002070\u0005¢\u0006\u0002\b\u0007J\u001f\u0010?\u001a\u00020\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\b\u0007J\u001f\u0010B\u001a\u00020\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002070\u0005¢\u0006\u0002\b\u0007J\u001f\u0010E\u001a\u00020\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\b\u0007J\u001f\u0010H\u001a\u00020\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\b\u0007J\u001f\u0010K\u001a\u00020\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002070\u0005¢\u0006\u0002\b\u0007J\u001f\u0010N\u001a\u00020\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\b\u0007J\u001f\u0010Q\u001a\u00020\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002070\u0005¢\u0006\u0002\b\u0007J\u001f\u0010T\u001a\u00020\u00002\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002070\u0005¢\u0006\u0002\b\u0007J\u0006\u0010W\u001a\u00020XR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001c\u0010!\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR\u001c\u0010$\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\u001c\u0010'\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010\u001aR\u001c\u0010*\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR\u001c\u0010-\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0018\"\u0004\b/\u0010\u001aR\u001c\u00100\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001aR\u001c\u00103\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0018\"\u0004\b5\u0010\u001aR\u001a\u00106\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R\u001a\u0010?\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010\u000eR\u001a\u0010B\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u00109\"\u0004\bD\u0010;R\u001a\u0010E\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\f\"\u0004\bG\u0010\u000eR\u001a\u0010H\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\f\"\u0004\bJ\u0010\u000eR\u001a\u0010K\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00109\"\u0004\bM\u0010;R\u001a\u0010N\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\f\"\u0004\bP\u0010\u000eR\u001a\u0010Q\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u00109\"\u0004\bS\u0010;R\u001a\u0010T\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u00109\"\u0004\bV\u0010;¨\u0006Y"}, d2 = {"Lcom/lzx/starrysky/notification/NotificationConfig$Builder;", "", "<init>", "()V", "init", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)V", "targetClass", "", "getTargetClass", "()Ljava/lang/String;", "setTargetClass", "(Ljava/lang/String;)V", "targetClassBundle", "Landroid/os/Bundle;", "getTargetClassBundle", "()Landroid/os/Bundle;", "setTargetClassBundle", "(Landroid/os/Bundle;)V", "nextIntent", "Landroid/app/PendingIntent;", "getNextIntent", "()Landroid/app/PendingIntent;", "setNextIntent", "(Landroid/app/PendingIntent;)V", "preIntent", "getPreIntent", "setPreIntent", "closeIntent", "getCloseIntent", "setCloseIntent", "favoriteIntent", "getFavoriteIntent", "setFavoriteIntent", "lyricsIntent", "getLyricsIntent", "setLyricsIntent", "playIntent", "getPlayIntent", "setPlayIntent", "pauseIntent", "getPauseIntent", "setPauseIntent", "playOrPauseIntent", "getPlayOrPauseIntent", "setPlayOrPauseIntent", "stopIntent", "getStopIntent", "setStopIntent", "downloadIntent", "getDownloadIntent", "setDownloadIntent", "pendingIntentMode", "", "getPendingIntentMode", "()I", "setPendingIntentMode", "(I)V", "skipPreviousDrawableRes", "getSkipPreviousDrawableRes", "setSkipPreviousDrawableRes", "skipPreviousTitle", "getSkipPreviousTitle", "setSkipPreviousTitle", "skipNextDrawableRes", "getSkipNextDrawableRes", "setSkipNextDrawableRes", "skipNextTitle", "getSkipNextTitle", "setSkipNextTitle", "labelPause", "getLabelPause", "setLabelPause", "pauseDrawableRes", "getPauseDrawableRes", "setPauseDrawableRes", "labelPlay", "getLabelPlay", "setLabelPlay", "playDrawableRes", "getPlayDrawableRes", "setPlayDrawableRes", "smallIconRes", "getSmallIconRes", "setSmallIconRes", InAppPurchaseConstants.METHOD_BUILD, "Lcom/lzx/starrysky/notification/NotificationConfig;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private PendingIntent closeIntent;

        @Nullable
        private PendingIntent downloadIntent;

        @Nullable
        private PendingIntent favoriteIntent;

        @NotNull
        private String labelPause;

        @NotNull
        private String labelPlay;

        @Nullable
        private PendingIntent lyricsIntent;

        @Nullable
        private PendingIntent nextIntent;
        private int pauseDrawableRes;

        @Nullable
        private PendingIntent pauseIntent;
        private int pendingIntentMode;
        private int playDrawableRes;

        @Nullable
        private PendingIntent playIntent;

        @Nullable
        private PendingIntent playOrPauseIntent;

        @Nullable
        private PendingIntent preIntent;
        private int skipNextDrawableRes;

        @NotNull
        private String skipNextTitle;
        private int skipPreviousDrawableRes;

        @NotNull
        private String skipPreviousTitle;
        private int smallIconRes;

        @Nullable
        private PendingIntent stopIntent;

        @Nullable
        private String targetClass;

        @Nullable
        private Bundle targetClassBundle;

        public Builder() {
            this.pendingIntentMode = -1;
            this.skipPreviousDrawableRes = -1;
            this.skipPreviousTitle = "";
            this.skipNextDrawableRes = -1;
            this.skipNextTitle = "";
            this.labelPause = "";
            this.pauseDrawableRes = -1;
            this.labelPlay = "";
            this.playDrawableRes = -1;
            this.smallIconRes = -1;
        }

        @NotNull
        public final NotificationConfig build() {
            return new NotificationConfig(this);
        }

        @NotNull
        public final Builder closeIntent(@NotNull Function1<? super Builder, PendingIntent> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.closeIntent = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder downloadIntent(@NotNull Function1<? super Builder, PendingIntent> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.downloadIntent = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder favoriteIntent(@NotNull Function1<? super Builder, PendingIntent> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.favoriteIntent = init.invoke(this);
            return this;
        }

        @Nullable
        public final PendingIntent getCloseIntent() {
            return this.closeIntent;
        }

        @Nullable
        public final PendingIntent getDownloadIntent() {
            return this.downloadIntent;
        }

        @Nullable
        public final PendingIntent getFavoriteIntent() {
            return this.favoriteIntent;
        }

        @NotNull
        public final String getLabelPause() {
            return this.labelPause;
        }

        @NotNull
        public final String getLabelPlay() {
            return this.labelPlay;
        }

        @Nullable
        public final PendingIntent getLyricsIntent() {
            return this.lyricsIntent;
        }

        @Nullable
        public final PendingIntent getNextIntent() {
            return this.nextIntent;
        }

        public final int getPauseDrawableRes() {
            return this.pauseDrawableRes;
        }

        @Nullable
        public final PendingIntent getPauseIntent() {
            return this.pauseIntent;
        }

        public final int getPendingIntentMode() {
            return this.pendingIntentMode;
        }

        public final int getPlayDrawableRes() {
            return this.playDrawableRes;
        }

        @Nullable
        public final PendingIntent getPlayIntent() {
            return this.playIntent;
        }

        @Nullable
        public final PendingIntent getPlayOrPauseIntent() {
            return this.playOrPauseIntent;
        }

        @Nullable
        public final PendingIntent getPreIntent() {
            return this.preIntent;
        }

        public final int getSkipNextDrawableRes() {
            return this.skipNextDrawableRes;
        }

        @NotNull
        public final String getSkipNextTitle() {
            return this.skipNextTitle;
        }

        public final int getSkipPreviousDrawableRes() {
            return this.skipPreviousDrawableRes;
        }

        @NotNull
        public final String getSkipPreviousTitle() {
            return this.skipPreviousTitle;
        }

        public final int getSmallIconRes() {
            return this.smallIconRes;
        }

        @Nullable
        public final PendingIntent getStopIntent() {
            return this.stopIntent;
        }

        @Nullable
        public final String getTargetClass() {
            return this.targetClass;
        }

        @Nullable
        public final Bundle getTargetClassBundle() {
            return this.targetClassBundle;
        }

        @NotNull
        public final Builder labelPause(@NotNull Function1<? super Builder, String> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.labelPause = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder labelPlay(@NotNull Function1<? super Builder, String> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.labelPlay = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder lyricsIntent(@NotNull Function1<? super Builder, PendingIntent> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.lyricsIntent = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder nextIntent(@NotNull Function1<? super Builder, PendingIntent> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.nextIntent = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder pauseDrawableRes(@NotNull Function1<? super Builder, Integer> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.pauseDrawableRes = init.invoke(this).intValue();
            return this;
        }

        @NotNull
        public final Builder pauseIntent(@NotNull Function1<? super Builder, PendingIntent> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.pauseIntent = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder pendingIntentMode(@NotNull Function1<? super Builder, Integer> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.pendingIntentMode = init.invoke(this).intValue();
            return this;
        }

        @NotNull
        public final Builder playDrawableRes(@NotNull Function1<? super Builder, Integer> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.playDrawableRes = init.invoke(this).intValue();
            return this;
        }

        @NotNull
        public final Builder playIntent(@NotNull Function1<? super Builder, PendingIntent> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.playIntent = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder playOrPauseIntent(@NotNull Function1<? super Builder, PendingIntent> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.playOrPauseIntent = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder preIntent(@NotNull Function1<? super Builder, PendingIntent> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.preIntent = init.invoke(this);
            return this;
        }

        public final void setCloseIntent(@Nullable PendingIntent pendingIntent) {
            this.closeIntent = pendingIntent;
        }

        public final void setDownloadIntent(@Nullable PendingIntent pendingIntent) {
            this.downloadIntent = pendingIntent;
        }

        public final void setFavoriteIntent(@Nullable PendingIntent pendingIntent) {
            this.favoriteIntent = pendingIntent;
        }

        public final void setLabelPause(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.labelPause = str;
        }

        public final void setLabelPlay(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.labelPlay = str;
        }

        public final void setLyricsIntent(@Nullable PendingIntent pendingIntent) {
            this.lyricsIntent = pendingIntent;
        }

        public final void setNextIntent(@Nullable PendingIntent pendingIntent) {
            this.nextIntent = pendingIntent;
        }

        public final void setPauseDrawableRes(int i) {
            this.pauseDrawableRes = i;
        }

        public final void setPauseIntent(@Nullable PendingIntent pendingIntent) {
            this.pauseIntent = pendingIntent;
        }

        public final void setPendingIntentMode(int i) {
            this.pendingIntentMode = i;
        }

        public final void setPlayDrawableRes(int i) {
            this.playDrawableRes = i;
        }

        public final void setPlayIntent(@Nullable PendingIntent pendingIntent) {
            this.playIntent = pendingIntent;
        }

        public final void setPlayOrPauseIntent(@Nullable PendingIntent pendingIntent) {
            this.playOrPauseIntent = pendingIntent;
        }

        public final void setPreIntent(@Nullable PendingIntent pendingIntent) {
            this.preIntent = pendingIntent;
        }

        public final void setSkipNextDrawableRes(int i) {
            this.skipNextDrawableRes = i;
        }

        public final void setSkipNextTitle(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.skipNextTitle = str;
        }

        public final void setSkipPreviousDrawableRes(int i) {
            this.skipPreviousDrawableRes = i;
        }

        public final void setSkipPreviousTitle(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.skipPreviousTitle = str;
        }

        public final void setSmallIconRes(int i) {
            this.smallIconRes = i;
        }

        public final void setStopIntent(@Nullable PendingIntent pendingIntent) {
            this.stopIntent = pendingIntent;
        }

        public final void setTargetClass(@Nullable String str) {
            this.targetClass = str;
        }

        public final void setTargetClassBundle(@Nullable Bundle bundle) {
            this.targetClassBundle = bundle;
        }

        @NotNull
        public final Builder skipNextDrawableRes(@NotNull Function1<? super Builder, Integer> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.skipNextDrawableRes = init.invoke(this).intValue();
            return this;
        }

        @NotNull
        public final Builder skipNextTitle(@NotNull Function1<? super Builder, String> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.skipNextTitle = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder skipPreviousDrawableRes(@NotNull Function1<? super Builder, Integer> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.skipPreviousDrawableRes = init.invoke(this).intValue();
            return this;
        }

        @NotNull
        public final Builder skipPreviousTitle(@NotNull Function1<? super Builder, String> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.skipPreviousTitle = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder smallIconRes(@NotNull Function1<? super Builder, Integer> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.smallIconRes = init.invoke(this).intValue();
            return this;
        }

        @NotNull
        public final Builder stopIntent(@NotNull Function1<? super Builder, PendingIntent> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.stopIntent = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder targetClass(@NotNull Function1<? super Builder, String> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.targetClass = init.invoke(this);
            return this;
        }

        @NotNull
        public final Builder targetClassBundle(@NotNull Function1<? super Builder, Bundle> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            this.targetClassBundle = init.invoke(this);
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Function1<? super Builder, Unit> init) {
            this();
            Intrinsics.checkNotNullParameter(init, "init");
            init.invoke(this);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/lzx/starrysky/notification/NotificationConfig$Companion;", "", "<init>", "()V", "MODE_ACTIVITY", "", "MODE_BROADCAST", "MODE_SERVICE", "create", "Lcom/lzx/starrysky/notification/NotificationConfig;", "init", "Lkotlin/Function1;", "Lcom/lzx/starrysky/notification/NotificationConfig$Builder;", "Lkotlin/ExtensionFunctionType;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final NotificationConfig create(@NotNull Function1<? super Builder, Builder> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            Builder builder = new Builder();
            init.invoke(builder);
            return builder.build();
        }
    }

    private NotificationConfig(String str, Bundle bundle, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, PendingIntent pendingIntent5, PendingIntent pendingIntent6, PendingIntent pendingIntent7, PendingIntent pendingIntent8, PendingIntent pendingIntent9, PendingIntent pendingIntent10, int i, int i2, String str2, int i3, String str3, String str4, int i4, String str5, int i5, int i6) {
        this.targetClass = str;
        this.targetClassBundle = bundle;
        this.nextIntent = pendingIntent;
        this.preIntent = pendingIntent2;
        this.closeIntent = pendingIntent3;
        this.favoriteIntent = pendingIntent4;
        this.lyricsIntent = pendingIntent5;
        this.playIntent = pendingIntent6;
        this.pauseIntent = pendingIntent7;
        this.playOrPauseIntent = pendingIntent8;
        this.stopIntent = pendingIntent9;
        this.downloadIntent = pendingIntent10;
        this.pendingIntentMode = i;
        this.skipPreviousDrawableRes = i2;
        this.skipPreviousTitle = str2;
        this.skipNextDrawableRes = i3;
        this.skipNextTitle = str3;
        this.labelPause = str4;
        this.pauseDrawableRes = i4;
        this.labelPlay = str5;
        this.playDrawableRes = i5;
        this.smallIconRes = i6;
    }

    @JvmStatic
    @NotNull
    public static final NotificationConfig create(@NotNull Function1<? super Builder, Builder> function1) {
        return INSTANCE.create(function1);
    }

    @Nullable
    public final PendingIntent getCloseIntent() {
        return this.closeIntent;
    }

    @Nullable
    public final PendingIntent getDownloadIntent() {
        return this.downloadIntent;
    }

    @Nullable
    public final PendingIntent getFavoriteIntent() {
        return this.favoriteIntent;
    }

    @NotNull
    public final String getLabelPause() {
        return this.labelPause;
    }

    @NotNull
    public final String getLabelPlay() {
        return this.labelPlay;
    }

    @Nullable
    public final PendingIntent getLyricsIntent() {
        return this.lyricsIntent;
    }

    @Nullable
    public final PendingIntent getNextIntent() {
        return this.nextIntent;
    }

    public final int getPauseDrawableRes() {
        return this.pauseDrawableRes;
    }

    @Nullable
    public final PendingIntent getPauseIntent() {
        return this.pauseIntent;
    }

    public final int getPendingIntentMode() {
        return this.pendingIntentMode;
    }

    public final int getPlayDrawableRes() {
        return this.playDrawableRes;
    }

    @Nullable
    public final PendingIntent getPlayIntent() {
        return this.playIntent;
    }

    @Nullable
    public final PendingIntent getPlayOrPauseIntent() {
        return this.playOrPauseIntent;
    }

    @Nullable
    public final PendingIntent getPreIntent() {
        return this.preIntent;
    }

    public final int getSkipNextDrawableRes() {
        return this.skipNextDrawableRes;
    }

    @NotNull
    public final String getSkipNextTitle() {
        return this.skipNextTitle;
    }

    public final int getSkipPreviousDrawableRes() {
        return this.skipPreviousDrawableRes;
    }

    @NotNull
    public final String getSkipPreviousTitle() {
        return this.skipPreviousTitle;
    }

    public final int getSmallIconRes() {
        return this.smallIconRes;
    }

    @Nullable
    public final PendingIntent getStopIntent() {
        return this.stopIntent;
    }

    @Nullable
    public final String getTargetClass() {
        return this.targetClass;
    }

    @Nullable
    public final Bundle getTargetClassBundle() {
        return this.targetClassBundle;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NotificationConfig(@NotNull Builder builder) {
        this(builder.getTargetClass(), builder.getTargetClassBundle(), builder.getNextIntent(), builder.getPreIntent(), builder.getCloseIntent(), builder.getFavoriteIntent(), builder.getLyricsIntent(), builder.getPlayIntent(), builder.getPauseIntent(), builder.getPlayOrPauseIntent(), builder.getStopIntent(), builder.getDownloadIntent(), builder.getPendingIntentMode(), builder.getSkipPreviousDrawableRes(), builder.getSkipPreviousTitle(), builder.getSkipNextDrawableRes(), builder.getSkipNextTitle(), builder.getLabelPause(), builder.getPauseDrawableRes(), builder.getLabelPlay(), builder.getPlayDrawableRes(), builder.getSmallIconRes());
        Intrinsics.checkNotNullParameter(builder, "builder");
    }
}
