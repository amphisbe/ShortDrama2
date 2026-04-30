package com.lzx.starrysky.service;

import android.app.Notification;
import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import androidx.work.Data;
import androidx.work.ForegroundInfo;
import androidx.work.ListenableWorker;
import androidx.work.OneTimeWorkRequest;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.utils.futures.SettableFuture;
import com.google.common.util.concurrent.lL;
import com.lzx.starrysky.StarrySky;
import com.lzx.starrysky.notification.INotification;
import com.lzx.starrysky.notification.utils.NotificationUtils;
import com.lzx.starrysky.playback.Playback;
import com.lzx.starrysky.utils.CommExtKt;
import com.lzx.starrysky.utils.MainLooper;
import com.lzx.starrysky.utils.TimerTaskManager;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.greenrobot.osgi.framework.ServicePermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\"\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0016\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001bH\u0002J\b\u0010#\u001a\u00020\u0015H\u0002J\u001e\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0011J\b\u0010(\u001a\u00020\u0015H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0018\u00010\u000bR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/lzx/starrysky/service/MusicService;", "Landroid/app/Service;", "<init>", "()V", "binder", "Lcom/lzx/starrysky/service/MusicServiceBinder;", "getBinder", "()Lcom/lzx/starrysky/service/MusicServiceBinder;", "setBinder", "(Lcom/lzx/starrysky/service/MusicServiceBinder;)V", "noisyReceiver", "Lcom/lzx/starrysky/service/MusicService$BecomingNoisyReceiver;", "timerTaskManager", "Lcom/lzx/starrysky/utils/TimerTaskManager;", "timedOffDuration", "", "isPauseByTimedOff", "", "timedOffFinishCurrSong", "mustShowNotification", "onCreate", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "customStartForeground", "id", "notification", "Landroid/app/Notification;", "startForegroundByWorkManager", "initPlayerService", "onStopByTimedOffImpl", "time", "isPause", "finishCurrSong", "onDestroy", "BecomingNoisyReceiver", "UploadWorker", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMusicService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusicService.kt\ncom/lzx/starrysky/service/MusicService\n+ 2 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n+ 3 Data.kt\nandroidx/work/DataKt\n*L\n1#1,244:1\n29#2:245\n31#3,5:246\n*S KotlinDebug\n*F\n+ 1 MusicService.kt\ncom/lzx/starrysky/service/MusicService\n*L\n84#1:245\n86#1:246,5\n*E\n"})
public final class MusicService extends Service {

    @Nullable
    private MusicServiceBinder binder;
    private boolean mustShowNotification;

    @Nullable
    private BecomingNoisyReceiver noisyReceiver;
    private boolean timedOffFinishCurrSong;

    @Nullable
    private TimerTaskManager timerTaskManager;
    private long timedOffDuration = -1;
    private boolean isPauseByTimedOff = true;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u001c\u0010\u0013\u001a\u00020\u00112\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lzx/starrysky/service/MusicService$BecomingNoisyReceiver;", "Landroid/content/BroadcastReceiver;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Lcom/lzx/starrysky/service/MusicService;Landroid/content/Context;)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "setBluetoothAdapter", "(Landroid/bluetooth/BluetoothAdapter;)V", "intentFilter", "Landroid/content/IntentFilter;", "registered", "", ServicePermission.REGISTER, "", "unregister", "onReceive", "intent", "Landroid/content/Intent;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class BecomingNoisyReceiver extends BroadcastReceiver {

        @Nullable
        private BluetoothAdapter bluetoothAdapter;

        @NotNull
        private final Context context;

        @Nullable
        private IntentFilter intentFilter;
        private boolean registered;
        final /* synthetic */ MusicService this$0;

        public BecomingNoisyReceiver(@NotNull MusicService musicService, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = musicService;
            this.context = context;
            this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
            IntentFilter intentFilter = new IntentFilter();
            this.intentFilter = intentFilter;
            intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
            IntentFilter intentFilter2 = this.intentFilter;
            if (intentFilter2 != null) {
                intentFilter2.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            }
        }

        @Nullable
        public final BluetoothAdapter getBluetoothAdapter() {
            return this.bluetoothAdapter;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            MusicServiceBinder binder;
            Playback player;
            MusicServiceBinder binder2;
            Playback player2;
            Playback player3;
            MusicServiceBinder binder3 = this.this$0.getBinder();
            boolean zOrDef$default = CommExtKt.orDef$default((binder3 == null || (player3 = binder3.getPlayer()) == null) ? null : Boolean.valueOf(player3.isPlaying()), false, 1, (Object) null);
            String action = intent != null ? intent.getAction() : null;
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode == -549244379) {
                    if (action.equals("android.media.AUDIO_BECOMING_NOISY")) {
                        StarrySky.INSTANCE.log$starrysky_release("有线耳机插拔状态改变");
                        if (!zOrDef$default || (binder = this.this$0.getBinder()) == null || (player = binder.getPlayer()) == null) {
                            return;
                        }
                        player.pause();
                        return;
                    }
                    return;
                }
                if (iHashCode == 545516589 && action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    StarrySky.INSTANCE.log$starrysky_release("蓝牙耳机插拔状态改变");
                    BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
                    Integer numValueOf = bluetoothAdapter != null ? Integer.valueOf(bluetoothAdapter.getProfileConnectionState(1)) : null;
                    if (numValueOf == null || numValueOf.intValue() != 0 || !zOrDef$default || (binder2 = this.this$0.getBinder()) == null || (player2 = binder2.getPlayer()) == null) {
                        return;
                    }
                    player2.pause();
                }
            }
        }

        public final void register() {
            if (this.registered) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                this.context.registerReceiver(this, this.intentFilter, 4);
            } else {
                this.context.registerReceiver(this, this.intentFilter);
            }
            this.registered = true;
        }

        public final void setBluetoothAdapter(@Nullable BluetoothAdapter bluetoothAdapter) {
            this.bluetoothAdapter = bluetoothAdapter;
        }

        public final void unregister() {
            if (this.registered) {
                this.context.unregisterReceiver(this);
                this.registered = false;
            }
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/lzx/starrysky/service/MusicService$UploadWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "", "id", "Landroidx/work/ForegroundInfo;", "getForegroundInfo", "(I)Landroidx/work/ForegroundInfo;", "Landroidx/work/ListenableWorker$Result;", "doWork", "()Landroidx/work/ListenableWorker$Result;", "Lcom/google/common/util/concurrent/丨lL;", "getForegroundInfoAsync", "()Lcom/google/common/util/concurrent/丨lL;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMusicService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusicService.kt\ncom/lzx/starrysky/service/MusicService$UploadWorker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
    public static final class UploadWorker extends Worker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UploadWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParams) {
            super(appContext, workerParams);
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        }

        private final ForegroundInfo getForegroundInfo(int id) {
            NotificationUtils notificationUtils = NotificationUtils.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return new ForegroundInfo(id, notificationUtils.createNoCrashNotification(applicationContext));
        }

        @Override // androidx.work.Worker
        @NotNull
        public ListenableWorker.Result doWork() {
            int i = getInputData().getInt("id", 1000);
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m11159constructorimpl(setForegroundAsync(getForegroundInfo(i)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m11159constructorimpl(ResultKt.createFailure(th));
            }
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
            return resultSuccess;
        }

        @Override // androidx.work.ListenableWorker
        @NotNull
        public lL getForegroundInfoAsync() {
            SettableFuture settableFutureCreate = SettableFuture.create();
            settableFutureCreate.set(getForegroundInfo(getInputData().getInt("id", 1000)));
            Intrinsics.checkNotNull(settableFutureCreate);
            return settableFutureCreate;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        if (intent != null) {
            this.mustShowNotification = intent.getBooleanExtra("flag_must_to_show_notification", false);
        } else {
            this.mustShowNotification = false;
        }
        initPlayerService();
        return 1;
    }

    private final void initPlayerService() {
        if (this.noisyReceiver == null) {
            BecomingNoisyReceiver becomingNoisyReceiver = new BecomingNoisyReceiver(this, this);
            this.noisyReceiver = becomingNoisyReceiver;
            becomingNoisyReceiver.register();
        }
        if (this.timerTaskManager == null) {
            TimerTaskManager timerTaskManager = new TimerTaskManager();
            this.timerTaskManager = timerTaskManager;
            timerTaskManager.setUpdateProgressTask(new Runnable() { // from class: com.lzx.starrysky.service.IL1Iii
                @Override // java.lang.Runnable
                public final void run() {
                    MusicService.initPlayerService$lambda$0(this.f8395ill);
                }
            });
        }
        final Notification notificationCreateNoCrashNotification = NotificationUtils.INSTANCE.createNoCrashNotification(this);
        if (getApplicationInfo().targetSdkVersion < 26 || !this.mustShowNotification) {
            return;
        }
        MainLooper.INSTANCE.getInstance().postDelayed(new Runnable() { // from class: com.lzx.starrysky.service.ILil
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                MusicService.initPlayerService$lambda$1(this.f8396ill, notificationCreateNoCrashNotification);
            }
        }, 3500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initPlayerService$lambda$0(MusicService musicService) {
        Playback player;
        Playback player2;
        long j = musicService.timedOffDuration - ((long) 1000);
        musicService.timedOffDuration = j;
        if (j <= 0) {
            TimerTaskManager timerTaskManager = musicService.timerTaskManager;
            if (timerTaskManager != null) {
                timerTaskManager.stopToUpdateProgress();
            }
            if (musicService.timedOffFinishCurrSong) {
                return;
            }
            if (musicService.isPauseByTimedOff) {
                MusicServiceBinder musicServiceBinder = musicService.binder;
                if (musicServiceBinder != null && (player2 = musicServiceBinder.getPlayer()) != null) {
                    player2.pause();
                }
            } else {
                MusicServiceBinder musicServiceBinder2 = musicService.binder;
                if (musicServiceBinder2 != null && (player = musicServiceBinder2.getPlayer()) != null) {
                    player.stop();
                }
            }
            musicService.timedOffDuration = -1L;
            musicService.timedOffFinishCurrSong = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initPlayerService$lambda$1(MusicService musicService, Notification notification) throws Throwable {
        MusicServiceBinder musicServiceBinder = musicService.binder;
        if ((musicServiceBinder != null ? musicServiceBinder.getNotification() : null) == null) {
            try {
                musicService.customStartForeground(10000, notification);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private final void startForegroundByWorkManager(int id) throws Throwable {
        OneTimeWorkRequest.Builder expedited = new OneTimeWorkRequest.Builder(UploadWorker.class).setExpedited(OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST);
        Pair[] pairArr = {TuplesKt.to("id", Integer.valueOf(id))};
        Data.Builder builder = new Data.Builder();
        Pair pair = pairArr[0];
        builder.put((String) pair.getFirst(), pair.getSecond());
        Data dataBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dataBuild, "dataBuilder.build()");
        OneTimeWorkRequest oneTimeWorkRequestBuild = expedited.setInputData(dataBuild).build();
        Intrinsics.checkNotNullExpressionValue(oneTimeWorkRequestBuild, "build(...)");
        WorkManager.getInstance(this).enqueue(oneTimeWorkRequestBuild);
    }

    public final void customStartForeground(int id, @NotNull Notification notification) throws Throwable {
        MusicServiceBinder musicServiceBinder;
        Intrinsics.checkNotNullParameter(notification, "notification");
        if (Build.VERSION.SDK_INT < 31 || (musicServiceBinder = this.binder) == null || !musicServiceBinder.getIsStartForegroundByWorkManager()) {
            startForeground(id, notification);
        } else {
            startForegroundByWorkManager(id);
        }
    }

    @Nullable
    public final MusicServiceBinder getBinder() {
        return this.binder;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        MusicServiceBinder musicServiceBinder = new MusicServiceBinder(this);
        this.binder = musicServiceBinder;
        return musicServiceBinder;
    }

    public final void onStopByTimedOffImpl(long time, boolean isPause, boolean finishCurrSong) {
        if (time == 0) {
            TimerTaskManager timerTaskManager = this.timerTaskManager;
            if (timerTaskManager != null) {
                timerTaskManager.stopToUpdateProgress();
            }
            this.timedOffDuration = -1L;
            this.timedOffFinishCurrSong = false;
            return;
        }
        this.timedOffDuration = time;
        this.isPauseByTimedOff = isPause;
        this.timedOffFinishCurrSong = finishCurrSong;
        TimerTaskManager timerTaskManager2 = this.timerTaskManager;
        if (timerTaskManager2 != null) {
            TimerTaskManager.startToUpdateProgress$default(timerTaskManager2, 0L, 1, null);
        }
    }

    public final void setBinder(@Nullable MusicServiceBinder musicServiceBinder) {
        this.binder = musicServiceBinder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        initPlayerService();
    }

    @Override // android.app.Service
    public void onDestroy() {
        INotification notification;
        Playback player;
        Playback player2;
        super.onDestroy();
        TimerTaskManager timerTaskManager = this.timerTaskManager;
        if (timerTaskManager != null) {
            timerTaskManager.removeUpdateProgressTask();
        }
        BecomingNoisyReceiver becomingNoisyReceiver = this.noisyReceiver;
        if (becomingNoisyReceiver != null) {
            becomingNoisyReceiver.unregister();
        }
        MusicServiceBinder musicServiceBinder = this.binder;
        if (musicServiceBinder != null && (player2 = musicServiceBinder.getPlayer()) != null) {
            player2.stop();
        }
        MusicServiceBinder musicServiceBinder2 = this.binder;
        if (musicServiceBinder2 != null && (player = musicServiceBinder2.getPlayer()) != null) {
            player.setCallback(null);
        }
        MusicServiceBinder musicServiceBinder3 = this.binder;
        if (musicServiceBinder3 != null && (notification = musicServiceBinder3.getNotification()) != null) {
            notification.stopNotification();
        }
    }
}
