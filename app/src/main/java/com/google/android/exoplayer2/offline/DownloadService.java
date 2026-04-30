package com.google.android.exoplayer2.offline;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.Scheduler;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.Util;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class DownloadService extends Service {
    public static final String ACTION_ADD_DOWNLOAD = "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD";
    public static final String ACTION_INIT = "com.google.android.exoplayer.downloadService.action.INIT";
    public static final String ACTION_PAUSE_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS";
    public static final String ACTION_REMOVE_ALL_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS";
    public static final String ACTION_REMOVE_DOWNLOAD = "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD";
    private static final String ACTION_RESTART = "com.google.android.exoplayer.downloadService.action.RESTART";
    public static final String ACTION_RESUME_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS";
    public static final String ACTION_SET_REQUIREMENTS = "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS";
    public static final String ACTION_SET_STOP_REASON = "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON";
    public static final long DEFAULT_FOREGROUND_NOTIFICATION_UPDATE_INTERVAL = 1000;
    public static final int FOREGROUND_NOTIFICATION_ID_NONE = 0;
    public static final String KEY_CONTENT_ID = "content_id";
    public static final String KEY_DOWNLOAD_REQUEST = "download_request";
    public static final String KEY_FOREGROUND = "foreground";
    public static final String KEY_REQUIREMENTS = "requirements";
    public static final String KEY_STOP_REASON = "stop_reason";
    private static final String TAG = "DownloadService";
    private static final HashMap<Class<? extends DownloadService>, ILil> downloadManagerHelpers = new HashMap<>();

    @StringRes
    private final int channelDescriptionResourceId;

    @Nullable
    private final String channelId;

    @StringRes
    private final int channelNameResourceId;
    private ILil downloadManagerHelper;

    @Nullable
    private final I1I foregroundNotificationUpdater;
    private boolean isDestroyed;
    private boolean isStopped;
    private int lastStartId;
    private boolean startedInForeground;
    private boolean taskRemoved;

    public final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Handler f25858I1I = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f25859IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f25860ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f25861Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f5481IL;

        public void Ilil() {
            this.f5481IL = false;
            this.f25858I1I.removeCallbacksAndMessages(null);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m5034IL() {
            this.f5481IL = true;
            m5035lLi1LL();
        }

        public I1I(int i, long j) {
            this.f25859IL1Iii = i;
            this.f25860ILil = j;
        }

        public void I1I() {
            if (this.f25861Ilil) {
                return;
            }
            m5035lLi1LL();
        }

        public void ILil() {
            if (this.f25861Ilil) {
                m5035lLi1LL();
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m5035lLi1LL() {
            DownloadManager downloadManager = ((ILil) Assertions.checkNotNull(DownloadService.this.downloadManagerHelper)).f25864ILil;
            Notification foregroundNotification = DownloadService.this.getForegroundNotification(downloadManager.getCurrentDownloads(), downloadManager.getNotMetRequirements());
            if (this.f25861Ilil) {
                ((NotificationManager) DownloadService.this.getSystemService("notification")).notify(this.f25859IL1Iii, foregroundNotification);
            } else {
                DownloadService.this.startForeground(this.f25859IL1Iii, foregroundNotification);
                this.f25861Ilil = true;
            }
            if (this.f5481IL) {
                this.f25858I1I.removeCallbacksAndMessages(null);
                this.f25858I1I.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.offline.LlLI1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5491ill.m5035lLi1LL();
                    }
                }, this.f25860ILil);
            }
        }
    }

    public static final class ILil implements DownloadManager.Listener {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final boolean f25862I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f25863IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final DownloadManager f25864ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final Class f25865Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Scheduler f5483IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public Requirements f5484iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public DownloadService f5485lLi1LL;

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public /* synthetic */ void onDownloadsPausedChanged(DownloadManager downloadManager, boolean z) {
            AbstractC1908ILl.I1I(this, downloadManager, z);
        }

        public ILil(Context context, DownloadManager downloadManager, boolean z, Scheduler scheduler, Class cls) {
            this.f25863IL1Iii = context;
            this.f25864ILil = downloadManager;
            this.f25862I1I = z;
            this.f5483IL = scheduler;
            this.f25865Ilil = cls;
            downloadManager.addListener(this);
            m5038L11I();
        }

        public void I1I(final DownloadService downloadService) {
            Assertions.checkState(this.f5485lLi1LL == null);
            this.f5485lLi1LL = downloadService;
            if (this.f25864ILil.isInitialized()) {
                Util.createHandlerForCurrentOrMainLooper().postAtFrontOfQueue(new Runnable() { // from class: com.google.android.exoplayer2.offline.Lil
                    @Override // java.lang.Runnable
                    public final void run() {
                        downloadService.notifyDownloads(this.f5489ill.f25864ILil.getCurrentDownloads());
                    }
                });
            }
        }

        public void Ilil(DownloadService downloadService) {
            Assertions.checkState(this.f5485lLi1LL == downloadService);
            this.f5485lLi1LL = null;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m5036IL() {
            Requirements requirements = new Requirements(0);
            if (m5039iILLL1(requirements)) {
                this.f5483IL.cancel();
                this.f5484iILLL1 = requirements;
            }
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final boolean m5037IiL() {
            DownloadService downloadService = this.f5485lLi1LL;
            return downloadService == null || downloadService.isStopped();
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean m5038L11I() {
            boolean zIsWaitingForRequirements = this.f25864ILil.isWaitingForRequirements();
            if (this.f5483IL == null) {
                return !zIsWaitingForRequirements;
            }
            if (!zIsWaitingForRequirements) {
                m5036IL();
                return true;
            }
            Requirements requirements = this.f25864ILil.getRequirements();
            if (!this.f5483IL.getSupportedRequirements(requirements).equals(requirements)) {
                m5036IL();
                return false;
            }
            if (!m5039iILLL1(requirements)) {
                return true;
            }
            if (this.f5483IL.schedule(requirements, this.f25863IL1Iii.getPackageName(), DownloadService.ACTION_RESTART)) {
                this.f5484iILLL1 = requirements;
                return true;
            }
            Log.w(DownloadService.TAG, "Failed to schedule restart");
            m5036IL();
            return false;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final boolean m5039iILLL1(Requirements requirements) {
            return !Util.areEqual(this.f5484iILLL1, requirements);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m5040lLi1LL() {
            if (this.f25862I1I) {
                try {
                    Util.startForegroundService(this.f25863IL1Iii, DownloadService.getIntent(this.f25863IL1Iii, this.f25865Ilil, DownloadService.ACTION_RESTART));
                    return;
                } catch (IllegalStateException unused) {
                    Log.w(DownloadService.TAG, "Failed to restart (foreground launch restriction)");
                    return;
                }
            }
            try {
                this.f25863IL1Iii.startService(DownloadService.getIntent(this.f25863IL1Iii, this.f25865Ilil, "com.google.android.exoplayer.downloadService.action.INIT"));
            } catch (IllegalStateException unused2) {
                Log.w(DownloadService.TAG, "Failed to restart (process is idle)");
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onDownloadChanged(DownloadManager downloadManager, Download download, Exception exc) {
            DownloadService downloadService = this.f5485lLi1LL;
            if (downloadService != null) {
                downloadService.notifyDownloadChanged(download);
            }
            if (m5037IiL() && DownloadService.needsStartedService(download.state)) {
                Log.w(DownloadService.TAG, "DownloadService wasn't running. Restarting.");
                m5040lLi1LL();
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onDownloadRemoved(DownloadManager downloadManager, Download download) {
            DownloadService downloadService = this.f5485lLi1LL;
            if (downloadService != null) {
                downloadService.notifyDownloadRemoved();
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public final void onIdle(DownloadManager downloadManager) {
            DownloadService downloadService = this.f5485lLi1LL;
            if (downloadService != null) {
                downloadService.onIdle();
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onInitialized(DownloadManager downloadManager) {
            DownloadService downloadService = this.f5485lLi1LL;
            if (downloadService != null) {
                downloadService.notifyDownloads(downloadManager.getCurrentDownloads());
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onWaitingForRequirementsChanged(DownloadManager downloadManager, boolean z) {
            if (z || downloadManager.getDownloadsPaused() || !m5037IiL()) {
                return;
            }
            List<Download> currentDownloads = downloadManager.getCurrentDownloads();
            for (int i = 0; i < currentDownloads.size(); i++) {
                if (currentDownloads.get(i).state == 0) {
                    m5040lLi1LL();
                    return;
                }
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onRequirementsStateChanged(DownloadManager downloadManager, Requirements requirements, int i) {
            m5038L11I();
        }
    }

    public DownloadService(int i) {
        this(i, 1000L);
    }

    public static Intent buildAddDownloadIntent(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z) {
        return buildAddDownloadIntent(context, cls, downloadRequest, 0, z);
    }

    private static Intent getIntent(Context context, Class<? extends DownloadService> cls, String str, boolean z) {
        return getIntent(context, cls, str).putExtra("foreground", z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean needsStartedService(int i) {
        return i == 2 || i == 5 || i == 7;
    }

    public static void sendAddDownload(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z) {
        startService(context, buildAddDownloadIntent(context, cls, downloadRequest, z), z);
    }

    public abstract DownloadManager getDownloadManager();

    public abstract Notification getForegroundNotification(List<Download> list, int i);

    @Nullable
    public abstract Scheduler getScheduler();

    @Override // android.app.Service
    public void onDestroy() {
        this.isDestroyed = true;
        ((ILil) Assertions.checkNotNull(this.downloadManagerHelper)).Ilil(this);
        I1I i1i = this.foregroundNotificationUpdater;
        if (i1i != null) {
            i1i.Ilil();
        }
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.taskRemoved = true;
    }

    public DownloadService(int i, long j) {
        this(i, j, null, 0, 0);
    }

    public static Intent buildAddDownloadIntent(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i, boolean z) {
        return getIntent(context, cls, ACTION_ADD_DOWNLOAD, z).putExtra("download_request", downloadRequest).putExtra("stop_reason", i);
    }

    public static Intent buildPauseDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z) {
        return getIntent(context, cls, ACTION_PAUSE_DOWNLOADS, z);
    }

    public static Intent buildRemoveAllDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z) {
        return getIntent(context, cls, ACTION_REMOVE_ALL_DOWNLOADS, z);
    }

    public static Intent buildRemoveDownloadIntent(Context context, Class<? extends DownloadService> cls, String str, boolean z) {
        return getIntent(context, cls, ACTION_REMOVE_DOWNLOAD, z).putExtra("content_id", str);
    }

    public static Intent buildResumeDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z) {
        return getIntent(context, cls, ACTION_RESUME_DOWNLOADS, z);
    }

    public static Intent buildSetRequirementsIntent(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z) {
        return getIntent(context, cls, ACTION_SET_REQUIREMENTS, z).putExtra("requirements", requirements);
    }

    public static Intent buildSetStopReasonIntent(Context context, Class<? extends DownloadService> cls, @Nullable String str, int i, boolean z) {
        return getIntent(context, cls, ACTION_SET_STOP_REASON, z).putExtra("content_id", str).putExtra("stop_reason", i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Intent getIntent(Context context, Class<? extends DownloadService> cls, String str) {
        return new Intent(context, cls).setAction(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isStopped() {
        return this.isStopped;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDownloadChanged(Download download) {
        if (this.foregroundNotificationUpdater != null) {
            if (needsStartedService(download.state)) {
                this.foregroundNotificationUpdater.m5034IL();
            } else {
                this.foregroundNotificationUpdater.ILil();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDownloadRemoved() {
        I1I i1i = this.foregroundNotificationUpdater;
        if (i1i != null) {
            i1i.ILil();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDownloads(List<Download> list) {
        if (this.foregroundNotificationUpdater != null) {
            for (int i = 0; i < list.size(); i++) {
                if (needsStartedService(list.get(i).state)) {
                    this.foregroundNotificationUpdater.m5034IL();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onIdle() {
        I1I i1i = this.foregroundNotificationUpdater;
        if (i1i != null) {
            i1i.Ilil();
        }
        if (((ILil) Assertions.checkNotNull(this.downloadManagerHelper)).m5038L11I()) {
            if (Util.SDK_INT >= 28 || !this.taskRemoved) {
                this.isStopped |= stopSelfResult(this.lastStartId);
            } else {
                stopSelf();
                this.isStopped = true;
            }
        }
    }

    public static void start(Context context, Class<? extends DownloadService> cls) {
        context.startService(getIntent(context, cls, "com.google.android.exoplayer.downloadService.action.INIT"));
    }

    public static void startForeground(Context context, Class<? extends DownloadService> cls) {
        Util.startForegroundService(context, getIntent(context, cls, "com.google.android.exoplayer.downloadService.action.INIT", true));
    }

    private static void startService(Context context, Intent intent, boolean z) {
        if (z) {
            Util.startForegroundService(context, intent);
        } else {
            context.startService(intent);
        }
    }

    public final void invalidateForegroundNotification() {
        I1I i1i = this.foregroundNotificationUpdater;
        if (i1i == null || this.isDestroyed) {
            return;
        }
        i1i.ILil();
    }

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.channelId;
        if (str != null) {
            NotificationUtil.createNotificationChannel(this, str, this.channelNameResourceId, this.channelDescriptionResourceId, 2);
        }
        Class<?> cls = getClass();
        HashMap<Class<? extends DownloadService>, ILil> map = downloadManagerHelpers;
        ILil iLil = map.get(cls);
        if (iLil == null) {
            boolean z = this.foregroundNotificationUpdater != null;
            Scheduler scheduler = (z && (Util.SDK_INT < 31)) ? getScheduler() : null;
            DownloadManager downloadManager = getDownloadManager();
            downloadManager.resumeDownloads();
            ILil iLil2 = new ILil(getApplicationContext(), downloadManager, z, scheduler, cls);
            map.put((Class<? extends DownloadService>) cls, iLil2);
            iLil = iLil2;
        }
        this.downloadManagerHelper = iLil;
        iLil.I1I(this);
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        String action;
        String stringExtra;
        DownloadManager downloadManager;
        I1I i1i;
        this.lastStartId = i2;
        this.taskRemoved = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra("content_id");
            this.startedInForeground |= intent.getBooleanExtra("foreground", false) || ACTION_RESTART.equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = "com.google.android.exoplayer.downloadService.action.INIT";
        }
        downloadManager = ((ILil) Assertions.checkNotNull(this.downloadManagerHelper)).f25864ILil;
        switch (action) {
            case "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD":
                DownloadRequest downloadRequest = (DownloadRequest) ((Intent) Assertions.checkNotNull(intent)).getParcelableExtra("download_request");
                if (downloadRequest != null) {
                    downloadManager.addDownload(downloadRequest, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    Log.e(TAG, "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                downloadManager.resumeDownloads();
                break;
            case "com.google.android.exoplayer.downloadService.action.RESTART":
            case "com.google.android.exoplayer.downloadService.action.INIT":
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                downloadManager.removeAllDownloads();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS":
                Requirements requirements = (Requirements) ((Intent) Assertions.checkNotNull(intent)).getParcelableExtra("requirements");
                if (requirements != null) {
                    downloadManager.setRequirements(requirements);
                    break;
                } else {
                    Log.e(TAG, "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                downloadManager.pauseDownloads();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) Assertions.checkNotNull(intent)).hasExtra("stop_reason")) {
                    Log.e(TAG, "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    downloadManager.setStopReason(stringExtra, intent.getIntExtra("stop_reason", 0));
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    downloadManager.removeDownload(stringExtra);
                    break;
                } else {
                    Log.e(TAG, "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
                break;
            default:
                Log.e(TAG, action.length() != 0 ? "Ignored unrecognized action: ".concat(action) : new String("Ignored unrecognized action: "));
                break;
        }
        if (Util.SDK_INT >= 26 && this.startedInForeground && (i1i = this.foregroundNotificationUpdater) != null) {
            i1i.I1I();
        }
        this.isStopped = false;
        if (downloadManager.isIdle()) {
            onIdle();
        }
        return 1;
    }

    @Deprecated
    public DownloadService(int i, long j, @Nullable String str, @StringRes int i2) {
        this(i, j, str, i2, 0);
    }

    public static void sendAddDownload(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i, boolean z) {
        startService(context, buildAddDownloadIntent(context, cls, downloadRequest, i, z), z);
    }

    public static void sendPauseDownloads(Context context, Class<? extends DownloadService> cls, boolean z) {
        startService(context, buildPauseDownloadsIntent(context, cls, z), z);
    }

    public static void sendRemoveAllDownloads(Context context, Class<? extends DownloadService> cls, boolean z) {
        startService(context, buildRemoveAllDownloadsIntent(context, cls, z), z);
    }

    public static void sendRemoveDownload(Context context, Class<? extends DownloadService> cls, String str, boolean z) {
        startService(context, buildRemoveDownloadIntent(context, cls, str, z), z);
    }

    public static void sendResumeDownloads(Context context, Class<? extends DownloadService> cls, boolean z) {
        startService(context, buildResumeDownloadsIntent(context, cls, z), z);
    }

    public static void sendSetRequirements(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z) {
        startService(context, buildSetRequirementsIntent(context, cls, requirements, z), z);
    }

    public static void sendSetStopReason(Context context, Class<? extends DownloadService> cls, @Nullable String str, int i, boolean z) {
        startService(context, buildSetStopReasonIntent(context, cls, str, i, z), z);
    }

    public DownloadService(int i, long j, @Nullable String str, @StringRes int i2, @StringRes int i3) {
        if (i == 0) {
            this.foregroundNotificationUpdater = null;
            this.channelId = null;
            this.channelNameResourceId = 0;
            this.channelDescriptionResourceId = 0;
            return;
        }
        this.foregroundNotificationUpdater = new I1I(i, j);
        this.channelId = str;
        this.channelNameResourceId = i2;
        this.channelDescriptionResourceId = i3;
    }
}
