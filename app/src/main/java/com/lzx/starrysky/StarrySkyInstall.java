package com.lzx.starrysky;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import com.lzx.starrysky.cache.ICache;
import com.lzx.starrysky.control.VoiceEffect;
import com.lzx.starrysky.intercept.InterceptorThread;
import com.lzx.starrysky.intercept.StarrySkyInterceptor;
import com.lzx.starrysky.notification.NotificationConfig;
import com.lzx.starrysky.notification.NotificationManager;
import com.lzx.starrysky.notification.imageloader.DefaultImageLoader;
import com.lzx.starrysky.notification.imageloader.ImageLoader;
import com.lzx.starrysky.notification.imageloader.ImageLoaderStrategy;
import com.lzx.starrysky.playback.Playback;
import com.lzx.starrysky.service.MusicService;
import com.lzx.starrysky.service.MusicServiceBinder;
import com.lzx.starrysky.utils.CommExtKt;
import com.lzx.starrysky.utils.KtPreferences;
import com.lzx.starrysky.utils.StarrySkyConstant;
import com.smartdigimkt.q0.b;
import com.smartdigimkt.w7.a;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0002\n\u0000\n\u0002\b\u0007*\u0002\u0096\u0001\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u009b\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010v\u001a\u00020\u00002\u0006\u0010w\u001a\u00020\u000bH\u0007J\u000e\u0010x\u001a\u00020\u00002\u0006\u0010y\u001a\u00020\u0005J\u000e\u0010z\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010{\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0018\u0010|\u001a\u00020\u00002\u0006\u0010}\u001a\u00020<2\b\b\u0002\u0010~\u001a\u00020=J\u000e\u0010\u007f\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0005J\u000f\u0010\u0080\u0001\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0011J\u0010\u0010\u0081\u0001\u001a\u00020\u00002\u0007\u0010\u0082\u0001\u001a\u00020&J\u0010\u0010\u0083\u0001\u001a\u00020\u00002\u0007\u0010\u0084\u0001\u001a\u00020,J\u0010\u0010\u0085\u0001\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u000202J\u0010\u0010\u0087\u0001\u001a\u00020\u00002\u0007\u0010\u0088\u0001\u001a\u00020\u0005J\u0010\u0010\u0089\u0001\u001a\u00020\u00002\u0007\u0010\u008a\u0001\u001a\u00020UJ\u000f\u0010\u008b\u0001\u001a\u00020\u00002\u0006\u0010I\u001a\u00020=J\u000f\u0010\u008c\u0001\u001a\u00020\u00002\u0006\u0010N\u001a\u00020OJ\u000f\u0010\u008d\u0001\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\u0005J\u000f\u0010\u008e\u0001\u001a\u00020\u00002\u0006\u0010]\u001a\u00020^J\u0010\u0010\u008f\u0001\u001a\u00020\u00002\u0007\u0010\u0090\u0001\u001a\u00020jJ\u0010\u0010\u0091\u0001\u001a\u00020\u00002\u0007\u0010\u0092\u0001\u001a\u00020\u0005J\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001J\n\u0010\u0098\u0001\u001a\u00030\u0094\u0001H\u0007J\n\u0010\u0099\u0001\u001a\u00030\u0094\u0001H\u0007J\n\u0010\u009a\u0001\u001a\u00030\u0094\u0001H\u0007R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR\u001a\u0010 \u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R \u00103\u001a\u0004\u0018\u0001048\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R&\u00109\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=0;0:X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R \u0010@\u001a\u0004\u0018\u00010A8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR\u001a\u0010I\u001a\u00020=X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010N\u001a\u00020OX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001c\u0010T\u001a\u0004\u0018\u00010UX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001a\u0010Z\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0007\"\u0004\b\\\u0010\tR\u001c\u0010]\u001a\u0004\u0018\u00010^X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001e\u0010c\u001a\u00020d8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u001c\u0010i\u001a\u0004\u0018\u00010jX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001a\u0010o\u001a\u00020pX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u000e\u0010u\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0095\u0001\u001a\u00030\u0096\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0097\u0001¨\u0006\u009c\u0001"}, d2 = {"Lcom/lzx/starrysky/StarrySkyInstall;", "", "<init>", "()V", "isDebug", "", "isDebug$starrysky_release", "()Z", "setDebug$starrysky_release", "(Z)V", "globalContext", "Landroid/app/Application;", "getGlobalContext$starrysky_release", "()Landroid/app/Application;", "setGlobalContext$starrysky_release", "(Landroid/app/Application;)V", "retryLineService", "", "isConnectionService", "isStartService", "onlyStartService", "connection", "Landroid/content/ServiceConnection;", "isBindService", "connectionMap", "Ljava/util/WeakHashMap;", "Landroid/content/Context;", "serviceToken", "Lcom/lzx/starrysky/StarrySkyInstall$ServiceToken;", "isOpenNotification", "isOpenNotification$starrysky_release", "setOpenNotification$starrysky_release", "notificationType", "getNotificationType$starrysky_release", "()I", "setNotificationType$starrysky_release", "(I)V", "notificationConfig", "Lcom/lzx/starrysky/notification/NotificationConfig;", "getNotificationConfig$starrysky_release", "()Lcom/lzx/starrysky/notification/NotificationConfig;", "setNotificationConfig$starrysky_release", "(Lcom/lzx/starrysky/notification/NotificationConfig;)V", "notificationFactory", "Lcom/lzx/starrysky/notification/NotificationManager$NotificationFactory;", "getNotificationFactory$starrysky_release", "()Lcom/lzx/starrysky/notification/NotificationManager$NotificationFactory;", "setNotificationFactory$starrysky_release", "(Lcom/lzx/starrysky/notification/NotificationManager$NotificationFactory;)V", "imageStrategy", "Lcom/lzx/starrysky/notification/imageloader/ImageLoaderStrategy;", "imageLoader", "Lcom/lzx/starrysky/notification/imageloader/ImageLoader;", "getImageLoader$starrysky_release", "()Lcom/lzx/starrysky/notification/imageloader/ImageLoader;", "setImageLoader$starrysky_release", "(Lcom/lzx/starrysky/notification/imageloader/ImageLoader;)V", "interceptors", "", "Lkotlin/Pair;", "Lcom/lzx/starrysky/intercept/StarrySkyInterceptor;", "", "getInterceptors$starrysky_release", "()Ljava/util/List;", "binder", "Lcom/lzx/starrysky/service/MusicServiceBinder;", "getBinder$starrysky_release", "()Lcom/lzx/starrysky/service/MusicServiceBinder;", "setBinder$starrysky_release", "(Lcom/lzx/starrysky/service/MusicServiceBinder;)V", "isOpenCache", "isOpenCache$starrysky_release", "setOpenCache$starrysky_release", "cacheDestFileDir", "getCacheDestFileDir$starrysky_release", "()Ljava/lang/String;", "setCacheDestFileDir$starrysky_release", "(Ljava/lang/String;)V", "cacheMaxBytes", "", "getCacheMaxBytes$starrysky_release", "()J", "setCacheMaxBytes$starrysky_release", "(J)V", "playerCache", "Lcom/lzx/starrysky/cache/ICache;", "getPlayerCache$starrysky_release", "()Lcom/lzx/starrysky/cache/ICache;", "setPlayerCache$starrysky_release", "(Lcom/lzx/starrysky/cache/ICache;)V", "isAutoManagerFocus", "isAutoManagerFocus$starrysky_release", "setAutoManagerFocus$starrysky_release", "playback", "Lcom/lzx/starrysky/playback/Playback;", "getPlayback$starrysky_release", "()Lcom/lzx/starrysky/playback/Playback;", "setPlayback$starrysky_release", "(Lcom/lzx/starrysky/playback/Playback;)V", "appLifecycleCallback", "Lcom/lzx/starrysky/AppLifecycleCallback;", "getAppLifecycleCallback$starrysky_release", "()Lcom/lzx/starrysky/AppLifecycleCallback;", "setAppLifecycleCallback$starrysky_release", "(Lcom/lzx/starrysky/AppLifecycleCallback;)V", "globalPlaybackStageListener", "Lcom/lzx/starrysky/GlobalPlaybackStageListener;", "getGlobalPlaybackStageListener$starrysky_release", "()Lcom/lzx/starrysky/GlobalPlaybackStageListener;", "setGlobalPlaybackStageListener$starrysky_release", "(Lcom/lzx/starrysky/GlobalPlaybackStageListener;)V", "voiceEffect", "Lcom/lzx/starrysky/control/VoiceEffect;", "getVoiceEffect$starrysky_release", "()Lcom/lzx/starrysky/control/VoiceEffect;", "setVoiceEffect$starrysky_release", "(Lcom/lzx/starrysky/control/VoiceEffect;)V", "isStartForegroundByWorkManager", "init", "application", "setDebug", a.y0, "connService", "connServiceListener", "addInterceptor", "interceptor", "thread", "setNotificationSwitch", "setNotificationType", "setNotificationConfig", b.i0, "setNotificationFactory", "factory", "setImageLoader", "loader", "setOpenCache", "open", "setCache", b.O, "setCacheDestFileDir", "setCacheMaxBytes", "setAutoManagerFocus", "setPlayback", "setGlobalPlaybackStageListener", "listener", "startForegroundByWorkManager", "value", "apply", "", "serviceConnection", "com/lzx/starrysky/StarrySkyInstall$serviceConnection$1", "Lcom/lzx/starrysky/StarrySkyInstall$serviceConnection$1;", "bindService", "unBindService", "release", "ServiceToken", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StarrySkyInstall {

    @Nullable
    private static MusicServiceBinder binder;

    @Nullable
    private static ServiceConnection connection;

    @Nullable
    private static Application globalContext;

    @Nullable
    private static GlobalPlaybackStageListener globalPlaybackStageListener;

    @Nullable
    private static ImageLoader imageLoader;

    @Nullable
    private static ImageLoaderStrategy imageStrategy;
    private static volatile boolean isBindService;
    private static boolean isOpenCache;
    private static boolean isOpenNotification;
    private static boolean isStartForegroundByWorkManager;
    private static boolean isStartService;

    @Nullable
    private static NotificationConfig notificationConfig;

    @Nullable
    private static NotificationManager.NotificationFactory notificationFactory;

    @Nullable
    private static Playback playback;

    @Nullable
    private static ICache playerCache;
    private static int retryLineService;

    @Nullable
    private static ServiceToken serviceToken;

    @NotNull
    public static final StarrySkyInstall INSTANCE = new StarrySkyInstall();
    private static boolean isDebug = true;
    private static boolean isConnectionService = true;
    private static boolean onlyStartService = true;

    @NotNull
    private static final WeakHashMap<Context, ServiceConnection> connectionMap = new WeakHashMap<>();
    private static int notificationType = 1;

    @NotNull
    private static final List<Pair<StarrySkyInterceptor, String>> interceptors = new ArrayList();

    @NotNull
    private static String cacheDestFileDir = "";
    private static long cacheMaxBytes = 536870912;
    private static boolean isAutoManagerFocus = true;

    @NotNull
    private static AppLifecycleCallback appLifecycleCallback = new AppLifecycleCallback();

    @NotNull
    private static VoiceEffect voiceEffect = new VoiceEffect();

    @NotNull
    private static final StarrySkyInstall$serviceConnection$1 serviceConnection = new ServiceConnection() { // from class: com.lzx.starrysky.StarrySkyInstall$serviceConnection$1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            StarrySkyInstall.isBindService = false;
            ServiceConnection serviceConnection2 = StarrySkyInstall.connection;
            if (serviceConnection2 != null) {
                serviceConnection2.onServiceDisconnected(name);
            }
            if (StarrySkyInstall.retryLineService < 3) {
                StarrySkyInstall.retryLineService++;
                StarrySkyInstall.bindService();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            try {
                if (service instanceof MusicServiceBinder) {
                    StarrySkyInstall.retryLineService = 0;
                    StarrySkyInstall starrySkyInstall = StarrySkyInstall.INSTANCE;
                    starrySkyInstall.setBinder$starrysky_release((MusicServiceBinder) service);
                    MusicServiceBinder binder$starrysky_release = starrySkyInstall.getBinder$starrysky_release();
                    if (binder$starrysky_release != null) {
                        binder$starrysky_release.startForegroundByWorkManager(StarrySkyInstall.isStartForegroundByWorkManager);
                    }
                    MusicServiceBinder binder$starrysky_release2 = starrySkyInstall.getBinder$starrysky_release();
                    if (binder$starrysky_release2 != null) {
                        binder$starrysky_release2.setNotificationConfig(starrySkyInstall.isOpenNotification$starrysky_release(), starrySkyInstall.getNotificationType$starrysky_release(), starrySkyInstall.getNotificationConfig$starrysky_release(), starrySkyInstall.getNotificationFactory$starrysky_release());
                    }
                    MusicServiceBinder binder$starrysky_release3 = starrySkyInstall.getBinder$starrysky_release();
                    if (binder$starrysky_release3 != null) {
                        binder$starrysky_release3.setPlayerCache(starrySkyInstall.getPlayerCache$starrysky_release(), starrySkyInstall.getCacheDestFileDir$starrysky_release(), starrySkyInstall.getCacheMaxBytes$starrysky_release());
                    }
                    MusicServiceBinder binder$starrysky_release4 = starrySkyInstall.getBinder$starrysky_release();
                    if (binder$starrysky_release4 != null) {
                        binder$starrysky_release4.setAutoManagerFocus(starrySkyInstall.isAutoManagerFocus$starrysky_release());
                    }
                    MusicServiceBinder binder$starrysky_release5 = starrySkyInstall.getBinder$starrysky_release();
                    if (binder$starrysky_release5 != null) {
                        binder$starrysky_release5.initPlaybackManager(starrySkyInstall.getPlayback$starrysky_release());
                    }
                    StarrySkyInstall.isBindService = true;
                    ServiceConnection serviceConnection2 = StarrySkyInstall.connection;
                    if (serviceConnection2 != null) {
                        serviceConnection2.onServiceConnected(name, service);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/lzx/starrysky/StarrySkyInstall$ServiceToken;", "", "wrappedContext", "Landroid/content/ContextWrapper;", "<init>", "(Landroid/content/ContextWrapper;)V", "getWrappedContext", "()Landroid/content/ContextWrapper;", "setWrappedContext", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ServiceToken {

        @NotNull
        private ContextWrapper wrappedContext;

        public ServiceToken(@NotNull ContextWrapper wrappedContext) {
            Intrinsics.checkNotNullParameter(wrappedContext, "wrappedContext");
            this.wrappedContext = wrappedContext;
        }

        @NotNull
        public final ContextWrapper getWrappedContext() {
            return this.wrappedContext;
        }

        public final void setWrappedContext(@NotNull ContextWrapper contextWrapper) {
            Intrinsics.checkNotNullParameter(contextWrapper, "<set-?>");
            this.wrappedContext = contextWrapper;
        }
    }

    public static /* synthetic */ StarrySkyInstall addInterceptor$default(StarrySkyInstall starrySkyInstall, StarrySkyInterceptor starrySkyInterceptor, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = InterceptorThread.UI;
        }
        return starrySkyInstall.addInterceptor(starrySkyInterceptor, str);
    }

    @JvmStatic
    public static final void bindService() {
        try {
            if (!isBindService && globalContext != null) {
                ContextWrapper contextWrapper = new ContextWrapper(globalContext);
                Intent intent = new Intent(contextWrapper, (Class<?>) MusicService.class);
                if (isStartService) {
                    Application application = globalContext;
                    Intrinsics.checkNotNull(application);
                    if (application.getApplicationInfo().targetSdkVersion < 26 || Build.VERSION.SDK_INT < 26) {
                        contextWrapper.startService(intent);
                    } else {
                        try {
                            contextWrapper.startService(intent);
                        } catch (Exception e) {
                            if (!onlyStartService) {
                                intent.putExtra("flag_must_to_show_notification", true);
                                contextWrapper.startForegroundService(intent);
                            }
                            e.printStackTrace();
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
                StarrySkyInstall$serviceConnection$1 starrySkyInstall$serviceConnection$1 = serviceConnection;
                if (contextWrapper.bindService(intent, starrySkyInstall$serviceConnection$1, 1)) {
                    connectionMap.put(contextWrapper, starrySkyInstall$serviceConnection$1);
                    serviceToken = new ServiceToken(contextWrapper);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @JvmStatic
    @NotNull
    public static final StarrySkyInstall init(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        StarrySkyInstall starrySkyInstall = INSTANCE;
        globalContext = application;
        return starrySkyInstall;
    }

    @JvmStatic
    public static final void release() {
        Application application = globalContext;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(appLifecycleCallback);
        }
        unBindService();
        notificationConfig = null;
        notificationFactory = null;
        imageStrategy = null;
        imageLoader = null;
        playerCache = null;
        playback = null;
        connection = null;
        serviceToken = null;
        binder = null;
        globalContext = null;
        globalPlaybackStageListener = null;
        interceptors.clear();
        connectionMap.clear();
    }

    @JvmStatic
    public static final void unBindService() {
        try {
            if (serviceToken != null && isBindService) {
                ServiceToken serviceToken2 = serviceToken;
                ContextWrapper wrappedContext = serviceToken2 != null ? serviceToken2.getWrappedContext() : null;
                WeakHashMap<Context, ServiceConnection> weakHashMap = connectionMap;
                ServiceConnection orDefault = weakHashMap.getOrDefault(wrappedContext, null);
                if (orDefault != null) {
                    if (wrappedContext != null) {
                        wrappedContext.unbindService(orDefault);
                    }
                    if (isStartService) {
                        Intent intent = new Intent(wrappedContext, (Class<?>) MusicService.class);
                        if (wrappedContext != null) {
                            wrappedContext.stopService(intent);
                        }
                    }
                    isBindService = false;
                    if (weakHashMap.isEmpty()) {
                        binder = null;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final StarrySkyInstall addInterceptor(@NotNull StarrySkyInterceptor interceptor, @NotNull String thread) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(thread, "thread");
        interceptors.add(new Pair<>(interceptor, thread));
        return this;
    }

    public final void apply() {
        Application application = globalContext;
        if (application == null) {
            throw new NullPointerException(com.smartdigimkt.d0.b.a);
        }
        Intrinsics.checkNotNull(application);
        if (CommExtKt.isMainProcess(application)) {
            Application application2 = globalContext;
            Intrinsics.checkNotNull(application2);
            application2.registerActivityLifecycleCallbacks(appLifecycleCallback);
            KtPreferences.INSTANCE.init(globalContext);
            StarrySkyConstant.INSTANCE.setKEY_CACHE_SWITCH(isOpenCache);
            ImageLoader imageLoader2 = new ImageLoader(globalContext);
            imageLoader = imageLoader2;
            ImageLoaderStrategy imageLoaderStrategy = imageStrategy;
            if (imageLoaderStrategy == null) {
                imageLoader2.init(new DefaultImageLoader());
            } else {
                Intrinsics.checkNotNull(imageLoaderStrategy);
                imageLoader2.init(imageLoaderStrategy);
            }
            if (isConnectionService) {
                bindService();
                return;
            }
            Application application3 = globalContext;
            Intrinsics.checkNotNull(application3);
            MusicServiceBinder musicServiceBinder = new MusicServiceBinder(application3);
            binder = musicServiceBinder;
            musicServiceBinder.startForegroundByWorkManager(isStartForegroundByWorkManager);
            MusicServiceBinder musicServiceBinder2 = binder;
            if (musicServiceBinder2 != null) {
                musicServiceBinder2.setPlayerCache(playerCache, cacheDestFileDir, cacheMaxBytes);
            }
            MusicServiceBinder musicServiceBinder3 = binder;
            if (musicServiceBinder3 != null) {
                musicServiceBinder3.setAutoManagerFocus(isAutoManagerFocus);
            }
            MusicServiceBinder musicServiceBinder4 = binder;
            if (musicServiceBinder4 != null) {
                musicServiceBinder4.initPlaybackManager(playback);
            }
        }
    }

    @NotNull
    public final StarrySkyInstall connService(boolean isConnectionService2) {
        isConnectionService = isConnectionService2;
        return this;
    }

    @NotNull
    public final StarrySkyInstall connServiceListener(@Nullable ServiceConnection connection2) {
        connection = connection2;
        return this;
    }

    @NotNull
    public final AppLifecycleCallback getAppLifecycleCallback$starrysky_release() {
        return appLifecycleCallback;
    }

    @Nullable
    public final MusicServiceBinder getBinder$starrysky_release() {
        return binder;
    }

    @NotNull
    public final String getCacheDestFileDir$starrysky_release() {
        return cacheDestFileDir;
    }

    public final long getCacheMaxBytes$starrysky_release() {
        return cacheMaxBytes;
    }

    @Nullable
    public final Application getGlobalContext$starrysky_release() {
        return globalContext;
    }

    @Nullable
    public final GlobalPlaybackStageListener getGlobalPlaybackStageListener$starrysky_release() {
        return globalPlaybackStageListener;
    }

    @Nullable
    public final ImageLoader getImageLoader$starrysky_release() {
        return imageLoader;
    }

    @NotNull
    public final List<Pair<StarrySkyInterceptor, String>> getInterceptors$starrysky_release() {
        return interceptors;
    }

    @Nullable
    public final NotificationConfig getNotificationConfig$starrysky_release() {
        return notificationConfig;
    }

    @Nullable
    public final NotificationManager.NotificationFactory getNotificationFactory$starrysky_release() {
        return notificationFactory;
    }

    public final int getNotificationType$starrysky_release() {
        return notificationType;
    }

    @Nullable
    public final Playback getPlayback$starrysky_release() {
        return playback;
    }

    @Nullable
    public final ICache getPlayerCache$starrysky_release() {
        return playerCache;
    }

    @NotNull
    public final VoiceEffect getVoiceEffect$starrysky_release() {
        return voiceEffect;
    }

    public final boolean isAutoManagerFocus$starrysky_release() {
        return isAutoManagerFocus;
    }

    public final boolean isDebug$starrysky_release() {
        return isDebug;
    }

    public final boolean isOpenCache$starrysky_release() {
        return isOpenCache;
    }

    public final boolean isOpenNotification$starrysky_release() {
        return isOpenNotification;
    }

    @NotNull
    public final StarrySkyInstall isStartService(boolean isStartService2) {
        isStartService = isStartService2;
        return this;
    }

    @NotNull
    public final StarrySkyInstall onlyStartService(boolean onlyStartService2) {
        onlyStartService = onlyStartService2;
        return this;
    }

    public final void setAppLifecycleCallback$starrysky_release(@NotNull AppLifecycleCallback appLifecycleCallback2) {
        Intrinsics.checkNotNullParameter(appLifecycleCallback2, "<set-?>");
        appLifecycleCallback = appLifecycleCallback2;
    }

    @NotNull
    public final StarrySkyInstall setAutoManagerFocus(boolean isAutoManagerFocus2) {
        isAutoManagerFocus = isAutoManagerFocus2;
        return this;
    }

    public final void setAutoManagerFocus$starrysky_release(boolean z) {
        isAutoManagerFocus = z;
    }

    public final void setBinder$starrysky_release(@Nullable MusicServiceBinder musicServiceBinder) {
        binder = musicServiceBinder;
    }

    @NotNull
    public final StarrySkyInstall setCache(@NotNull ICache cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        playerCache = cache;
        return this;
    }

    @NotNull
    public final StarrySkyInstall setCacheDestFileDir(@NotNull String cacheDestFileDir2) {
        Intrinsics.checkNotNullParameter(cacheDestFileDir2, "cacheDestFileDir");
        cacheDestFileDir = cacheDestFileDir2;
        return this;
    }

    public final void setCacheDestFileDir$starrysky_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        cacheDestFileDir = str;
    }

    @NotNull
    public final StarrySkyInstall setCacheMaxBytes(long cacheMaxBytes2) {
        cacheMaxBytes = cacheMaxBytes2;
        return this;
    }

    public final void setCacheMaxBytes$starrysky_release(long j) {
        cacheMaxBytes = j;
    }

    @NotNull
    public final StarrySkyInstall setDebug(boolean debug) {
        isDebug = debug;
        return this;
    }

    public final void setDebug$starrysky_release(boolean z) {
        isDebug = z;
    }

    public final void setGlobalContext$starrysky_release(@Nullable Application application) {
        globalContext = application;
    }

    @NotNull
    public final StarrySkyInstall setGlobalPlaybackStageListener(@NotNull GlobalPlaybackStageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        globalPlaybackStageListener = listener;
        return this;
    }

    public final void setGlobalPlaybackStageListener$starrysky_release(@Nullable GlobalPlaybackStageListener globalPlaybackStageListener2) {
        globalPlaybackStageListener = globalPlaybackStageListener2;
    }

    @NotNull
    public final StarrySkyInstall setImageLoader(@NotNull ImageLoaderStrategy loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        imageStrategy = loader;
        return this;
    }

    public final void setImageLoader$starrysky_release(@Nullable ImageLoader imageLoader2) {
        imageLoader = imageLoader2;
    }

    @NotNull
    public final StarrySkyInstall setNotificationConfig(@NotNull NotificationConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        notificationConfig = config;
        return this;
    }

    public final void setNotificationConfig$starrysky_release(@Nullable NotificationConfig notificationConfig2) {
        notificationConfig = notificationConfig2;
    }

    @NotNull
    public final StarrySkyInstall setNotificationFactory(@NotNull NotificationManager.NotificationFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        notificationFactory = factory;
        return this;
    }

    public final void setNotificationFactory$starrysky_release(@Nullable NotificationManager.NotificationFactory notificationFactory2) {
        notificationFactory = notificationFactory2;
    }

    @NotNull
    public final StarrySkyInstall setNotificationSwitch(boolean isOpenNotification2) {
        isOpenNotification = isOpenNotification2;
        return this;
    }

    @NotNull
    public final StarrySkyInstall setNotificationType(int notificationType2) {
        notificationType = notificationType2;
        return this;
    }

    public final void setNotificationType$starrysky_release(int i) {
        notificationType = i;
    }

    @NotNull
    public final StarrySkyInstall setOpenCache(boolean open) {
        isOpenCache = open;
        return this;
    }

    public final void setOpenCache$starrysky_release(boolean z) {
        isOpenCache = z;
    }

    public final void setOpenNotification$starrysky_release(boolean z) {
        isOpenNotification = z;
    }

    @NotNull
    public final StarrySkyInstall setPlayback(@NotNull Playback playback2) {
        Intrinsics.checkNotNullParameter(playback2, "playback");
        playback = playback2;
        return this;
    }

    public final void setPlayback$starrysky_release(@Nullable Playback playback2) {
        playback = playback2;
    }

    public final void setPlayerCache$starrysky_release(@Nullable ICache iCache) {
        playerCache = iCache;
    }

    public final void setVoiceEffect$starrysky_release(@NotNull VoiceEffect voiceEffect2) {
        Intrinsics.checkNotNullParameter(voiceEffect2, "<set-?>");
        voiceEffect = voiceEffect2;
    }

    @NotNull
    public final StarrySkyInstall startForegroundByWorkManager(boolean value) {
        isStartForegroundByWorkManager = value;
        return this;
    }

    private StarrySkyInstall() {
    }
}
