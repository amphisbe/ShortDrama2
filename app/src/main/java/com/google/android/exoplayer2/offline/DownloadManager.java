package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.offline.Downloader;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class DownloadManager {
    public static final int DEFAULT_MAX_PARALLEL_DOWNLOADS = 3;
    public static final int DEFAULT_MIN_RETRY_COUNT = 5;
    public static final Requirements DEFAULT_REQUIREMENTS = new Requirements(1);
    private static final int MSG_ADD_DOWNLOAD = 6;
    private static final int MSG_CONTENT_LENGTH_CHANGED = 10;
    private static final int MSG_DOWNLOAD_UPDATE = 2;
    private static final int MSG_INITIALIZE = 0;
    private static final int MSG_INITIALIZED = 0;
    private static final int MSG_PROCESSED = 1;
    private static final int MSG_RELEASE = 12;
    private static final int MSG_REMOVE_ALL_DOWNLOADS = 8;
    private static final int MSG_REMOVE_DOWNLOAD = 7;
    private static final int MSG_SET_DOWNLOADS_PAUSED = 1;
    private static final int MSG_SET_MAX_PARALLEL_DOWNLOADS = 4;
    private static final int MSG_SET_MIN_RETRY_COUNT = 5;
    private static final int MSG_SET_NOT_MET_REQUIREMENTS = 2;
    private static final int MSG_SET_STOP_REASON = 3;
    private static final int MSG_TASK_STOPPED = 9;
    private static final int MSG_UPDATE_PROGRESS = 11;
    private static final String TAG = "DownloadManager";
    private int activeTaskCount;
    private final Handler applicationHandler;
    private final Context context;
    private final WritableDownloadIndex downloadIndex;
    private List<Download> downloads;
    private boolean downloadsPaused;
    private boolean initialized;
    private final I1I internalHandler;
    private final CopyOnWriteArraySet<Listener> listeners;
    private int maxParallelDownloads;
    private int minRetryCount;
    private int notMetRequirements;
    private int pendingMessages;
    private final RequirementsWatcher.Listener requirementsListener;
    private RequirementsWatcher requirementsWatcher;
    private boolean waitingForRequirements;

    public static final class I1I extends Handler {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final WritableDownloadIndex f25849I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f25850IL1Iii;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public int f25851ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final HandlerThread f25852ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final Handler f25853Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final DownloaderFactory f5465IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public int f5466IiL;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public int f5467Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean f5468L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final HashMap f5469iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final ArrayList f5470lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public int f5471il;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final Download m5017ILl(Download download, int i, int i2) {
            Assertions.checkState((i == 3 || i == 4) ? false : true);
            return m5023lIiI(Ilil(download, i, i2));
        }

        public final void LL1IL() {
            for (int i = 0; i < this.f5470lLi1LL.size(); i++) {
                Download download = (Download) this.f5470lLi1LL.get(i);
                if (download.state == 2) {
                    try {
                        this.f25849I1I.putDownload(download);
                    } catch (IOException e) {
                        Log.e(DownloadManager.TAG, "Failed to update index.", e);
                    }
                }
            }
            sendEmptyMessageDelayed(11, 5000L);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final int m5022iILLL1(String str) {
            for (int i = 0; i < this.f5470lLi1LL.size(); i++) {
                if (((Download) this.f5470lLi1LL.get(i)).request.id.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
        public final void m5024lIII() {
            int i = 0;
            for (int i2 = 0; i2 < this.f5470lLi1LL.size(); i2++) {
                Download download = (Download) this.f5470lLi1LL.get(i2);
                IL ilM5030l = (IL) this.f5469iILLL1.get(download.request.id);
                int i3 = download.state;
                if (i3 == 0) {
                    ilM5030l = m5030l(ilM5030l, download);
                } else if (i3 == 1) {
                    m5021LlLLL(ilM5030l);
                } else if (i3 == 2) {
                    Assertions.checkNotNull(ilM5030l);
                    llliI(ilM5030l, download, i);
                } else {
                    if (i3 != 5 && i3 != 7) {
                        throw new IllegalStateException();
                    }
                    m50311(ilM5030l, download);
                }
                if (ilM5030l != null && !ilM5030l.f5476LlIl) {
                    i++;
                }
            }
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final void m5026llL1ii(String str) {
            Download downloadM5027lLi1LL = m5027lLi1LL(str, true);
            if (downloadM5027lLi1LL == null) {
                String strValueOf = String.valueOf(str);
                Log.e(DownloadManager.TAG, strValueOf.length() != 0 ? "Failed to remove nonexistent download: ".concat(strValueOf) : new String("Failed to remove nonexistent download: "));
            } else {
                m5017ILl(downloadM5027lLi1LL, 5, 0);
                m5024lIII();
            }
        }

        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public final void m5029lL(Download download, int i) {
            if (i == 0) {
                if (download.state == 1) {
                    m5017ILl(download, 0, 0);
                }
            } else if (i != download.stopReason) {
                int i2 = download.state;
                if (i2 == 0 || i2 == 2) {
                    i2 = 1;
                }
                m5023lIiI(new Download(download.request, i2, download.startTimeMs, System.currentTimeMillis(), download.contentLength, i, 0, download.progress));
            }
        }

        /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
        public final IL m5030l(IL il2, Download download) {
            if (il2 != null) {
                Assertions.checkState(!il2.f5476LlIl);
                il2.Ilil(false);
                return il2;
            }
            if (!I1I() || this.f5467Ll1 >= this.f5471il) {
                return null;
            }
            Download downloadM5017ILl = m5017ILl(download, 2, 0);
            IL il3 = new IL(downloadM5017ILl.request, this.f5465IL.createDownloader(downloadM5017ILl.request), downloadM5017ILl.progress, false, this.f25851ILL, this);
            this.f5469iILLL1.put(downloadM5017ILl.request.id, il3);
            int i = this.f5467Ll1;
            this.f5467Ll1 = i + 1;
            if (i == 0) {
                sendEmptyMessageDelayed(11, 5000L);
            }
            il3.start();
            return il3;
        }

        public static Download Ilil(Download download, int i, int i2) {
            return new Download(download.request, i, download.startTimeMs, System.currentTimeMillis(), download.contentLength, i2, 0, download.progress);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static int m5016IL(Download download, Download download2) {
            return Util.compareLong(download.startTimeMs, download2.startTimeMs);
        }

        public final void I11L(String str, int i) {
            if (str == null) {
                for (int i2 = 0; i2 < this.f5470lLi1LL.size(); i2++) {
                    m5029lL((Download) this.f5470lLi1LL.get(i2), i);
                }
                try {
                    this.f25849I1I.setStopReason(i);
                } catch (IOException e) {
                    Log.e(DownloadManager.TAG, "Failed to set manual stop reason", e);
                }
            } else {
                Download downloadM5027lLi1LL = m5027lLi1LL(str, false);
                if (downloadM5027lLi1LL != null) {
                    m5029lL(downloadM5027lLi1LL, i);
                } else {
                    try {
                        this.f25849I1I.setStopReason(str, i);
                    } catch (IOException e2) {
                        Log.e(DownloadManager.TAG, str.length() != 0 ? "Failed to set manual stop reason: ".concat(str) : new String("Failed to set manual stop reason: "), e2);
                    }
                }
            }
            m5024lIII();
        }

        public final void I11li1(int i) {
            this.f5466IiL = i;
            m5024lIII();
        }

        public final boolean I1I() {
            return !this.f5468L11I && this.f5466IiL == 0;
        }

        public final void ILL(Download download) {
            if (download.state == 7) {
                int i = download.stopReason;
                m5017ILl(download, i == 0 ? 0 : 1, i);
                m5024lIII();
            } else {
                this.f5470lLi1LL.remove(m5022iILLL1(download.request.id));
                try {
                    this.f25849I1I.removeDownload(download.request.id);
                } catch (IOException unused) {
                    Log.e(DownloadManager.TAG, "Failed to remove from database");
                }
                this.f25853Ilil.obtainMessage(2, new ILil(download, true, new ArrayList(this.f5470lLi1LL), null)).sendToTarget();
            }
        }

        public final void ILil(DownloadRequest downloadRequest, int i) {
            Download downloadM5027lLi1LL = m5027lLi1LL(downloadRequest.id, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (downloadM5027lLi1LL != null) {
                m5023lIiI(DownloadManager.mergeRequest(downloadM5027lLi1LL, downloadRequest, i, jCurrentTimeMillis));
            } else {
                m5023lIiI(new Download(downloadRequest, i == 0 ? 0 : 1, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i, 0));
            }
            m5024lIII();
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m5018IiL(int i) {
            this.f5466IiL = i;
            DownloadCursor downloads = null;
            try {
                try {
                    this.f25849I1I.setDownloadingStatesToQueued();
                    downloads = this.f25849I1I.getDownloads(0, 1, 2, 5, 7);
                    while (downloads.moveToNext()) {
                        this.f5470lLi1LL.add(downloads.getDownload());
                    }
                } catch (IOException e) {
                    Log.e(DownloadManager.TAG, "Failed to load index.", e);
                    this.f5470lLi1LL.clear();
                }
                this.f25853Ilil.obtainMessage(0, new ArrayList(this.f5470lLi1LL)).sendToTarget();
                m5024lIII();
            } finally {
                Util.closeQuietly(downloads);
            }
        }

        public final void Lil() {
            Iterator it = this.f5469iILLL1.values().iterator();
            while (it.hasNext()) {
                ((IL) it.next()).Ilil(true);
            }
            try {
                this.f25849I1I.setDownloadingStatesToQueued();
            } catch (IOException e) {
                Log.e(DownloadManager.TAG, "Failed to update index.", e);
            }
            this.f5470lLi1LL.clear();
            this.f25852ILil.quit();
            synchronized (this) {
                this.f25850IL1Iii = true;
                notifyAll();
            }
        }

        public final void LlLI1() {
            ArrayList arrayList = new ArrayList();
            try {
                DownloadCursor downloads = this.f25849I1I.getDownloads(3, 4);
                while (downloads.moveToNext()) {
                    try {
                        arrayList.add(downloads.getDownload());
                    } finally {
                    }
                }
                downloads.close();
            } catch (IOException unused) {
                Log.e(DownloadManager.TAG, "Failed to load downloads.");
            }
            for (int i = 0; i < this.f5470lLi1LL.size(); i++) {
                ArrayList arrayList2 = this.f5470lLi1LL;
                arrayList2.set(i, Ilil((Download) arrayList2.get(i), 5, 0));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.f5470lLi1LL.add(Ilil((Download) arrayList.get(i2), 5, 0));
            }
            Collections.sort(this.f5470lLi1LL, new lIiI());
            try {
                this.f25849I1I.setStatesToRemoving();
            } catch (IOException e) {
                Log.e(DownloadManager.TAG, "Failed to update index.", e);
            }
            ArrayList arrayList3 = new ArrayList(this.f5470lLi1LL);
            for (int i3 = 0; i3 < this.f5470lLi1LL.size(); i3++) {
                this.f25853Ilil.obtainMessage(2, new ILil((Download) this.f5470lLi1LL.get(i3), false, arrayList3, null)).sendToTarget();
            }
            m5024lIII();
        }

        /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
        public final void m5021LlLLL(IL il2) {
            if (il2 != null) {
                Assertions.checkState(!il2.f5476LlIl);
                il2.Ilil(false);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = 0;
            switch (message.what) {
                case 0:
                    m5018IiL(message.arg1);
                    i = 1;
                    this.f25853Ilil.obtainMessage(1, i, this.f5469iILLL1.size()).sendToTarget();
                    return;
                case 1:
                    m5025lIlii(message.arg1 != 0);
                    i = 1;
                    this.f25853Ilil.obtainMessage(1, i, this.f5469iILLL1.size()).sendToTarget();
                    return;
                case 2:
                    I11li1(message.arg1);
                    i = 1;
                    this.f25853Ilil.obtainMessage(1, i, this.f5469iILLL1.size()).sendToTarget();
                    return;
                case 3:
                    I11L((String) message.obj, message.arg1);
                    i = 1;
                    this.f25853Ilil.obtainMessage(1, i, this.f5469iILLL1.size()).sendToTarget();
                    return;
                case 4:
                    iIi1(message.arg1);
                    i = 1;
                    this.f25853Ilil.obtainMessage(1, i, this.f5469iILLL1.size()).sendToTarget();
                    return;
                case 5:
                    iIlLiL(message.arg1);
                    i = 1;
                    this.f25853Ilil.obtainMessage(1, i, this.f5469iILLL1.size()).sendToTarget();
                    return;
                case 6:
                    ILil((DownloadRequest) message.obj, message.arg1);
                    i = 1;
                    this.f25853Ilil.obtainMessage(1, i, this.f5469iILLL1.size()).sendToTarget();
                    return;
                case 7:
                    m5026llL1ii((String) message.obj);
                    i = 1;
                    this.f25853Ilil.obtainMessage(1, i, this.f5469iILLL1.size()).sendToTarget();
                    return;
                case 8:
                    LlLI1();
                    i = 1;
                    this.f25853Ilil.obtainMessage(1, i, this.f5469iILLL1.size()).sendToTarget();
                    return;
                case 9:
                    m5019Ll1((IL) message.obj);
                    this.f25853Ilil.obtainMessage(1, i, this.f5469iILLL1.size()).sendToTarget();
                    return;
                case 10:
                    m5020L11I((IL) message.obj, Util.toLong(message.arg1, message.arg2));
                    return;
                case 11:
                    LL1IL();
                    return;
                case 12:
                    Lil();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }

        public final void iIi1(int i) {
            this.f5471il = i;
            m5024lIII();
        }

        public final void iIlLiL(int i) {
            this.f25851ILL = i;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public final Download m5023lIiI(Download download) {
            int i = download.state;
            Assertions.checkState((i == 3 || i == 4) ? false : true);
            int iM5022iILLL1 = m5022iILLL1(download.request.id);
            if (iM5022iILLL1 == -1) {
                this.f5470lLi1LL.add(download);
                Collections.sort(this.f5470lLi1LL, new lIiI());
            } else {
                boolean z = download.startTimeMs != ((Download) this.f5470lLi1LL.get(iM5022iILLL1)).startTimeMs;
                this.f5470lLi1LL.set(iM5022iILLL1, download);
                if (z) {
                    Collections.sort(this.f5470lLi1LL, new lIiI());
                }
            }
            try {
                this.f25849I1I.putDownload(download);
            } catch (IOException e) {
                Log.e(DownloadManager.TAG, "Failed to update index.", e);
            }
            this.f25853Ilil.obtainMessage(2, new ILil(download, false, new ArrayList(this.f5470lLi1LL), null)).sendToTarget();
            return download;
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public final void m5025lIlii(boolean z) {
            this.f5468L11I = z;
            m5024lIII();
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final void m5028il(Download download, Exception exc) {
            Download download2 = new Download(download.request, exc == null ? 3 : 4, download.startTimeMs, System.currentTimeMillis(), download.contentLength, download.stopReason, exc == null ? 0 : 1, download.progress);
            this.f5470lLi1LL.remove(m5022iILLL1(download2.request.id));
            try {
                this.f25849I1I.putDownload(download2);
            } catch (IOException e) {
                Log.e(DownloadManager.TAG, "Failed to update index.", e);
            }
            this.f25853Ilil.obtainMessage(2, new ILil(download2, false, new ArrayList(this.f5470lLi1LL), exc)).sendToTarget();
        }

        /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public final void m50311(IL il2, Download download) {
            if (il2 != null) {
                if (il2.f5476LlIl) {
                    return;
                }
                il2.Ilil(false);
            } else {
                IL il3 = new IL(download.request, this.f5465IL.createDownloader(download.request), download.progress, true, this.f25851ILL, this);
                this.f5469iILLL1.put(download.request.id, il3);
                il3.start();
            }
        }

        public I1I(HandlerThread handlerThread, WritableDownloadIndex writableDownloadIndex, DownloaderFactory downloaderFactory, Handler handler, int i, int i2, boolean z) {
            super(handlerThread.getLooper());
            this.f25852ILil = handlerThread;
            this.f25849I1I = writableDownloadIndex;
            this.f5465IL = downloaderFactory;
            this.f25853Ilil = handler;
            this.f5471il = i;
            this.f25851ILL = i2;
            this.f5468L11I = z;
            this.f5470lLi1LL = new ArrayList();
            this.f5469iILLL1 = new HashMap();
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final void m5019Ll1(IL il2) {
            String str = il2.f5478ill.id;
            this.f5469iILLL1.remove(str);
            boolean z = il2.f5476LlIl;
            if (!z) {
                int i = this.f5467Ll1 - 1;
                this.f5467Ll1 = i;
                if (i == 0) {
                    removeMessages(11);
                }
            }
            if (!il2.f25857LLL) {
                Exception exc = il2.f5477iI1iI;
                if (exc != null) {
                    String strValueOf = String.valueOf(il2.f5478ill);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
                    sb.append("Task failed: ");
                    sb.append(strValueOf);
                    sb.append(", ");
                    sb.append(z);
                    Log.e(DownloadManager.TAG, sb.toString(), exc);
                }
                Download download = (Download) Assertions.checkNotNull(m5027lLi1LL(str, false));
                int i2 = download.state;
                if (i2 != 2) {
                    if (i2 != 5 && i2 != 7) {
                        throw new IllegalStateException();
                    }
                    Assertions.checkState(z);
                    ILL(download);
                } else {
                    Assertions.checkState(!z);
                    m5028il(download, exc);
                }
                m5024lIII();
                return;
            }
            m5024lIII();
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final void m5020L11I(IL il2, long j) {
            Download download = (Download) Assertions.checkNotNull(m5027lLi1LL(il2.f5478ill.id, false));
            if (j != download.contentLength && j != -1) {
                m5023lIiI(new Download(download.request, download.state, download.startTimeMs, System.currentTimeMillis(), j, download.stopReason, download.failureReason, download.progress));
            }
        }

        public final void llliI(IL il2, Download download, int i) {
            Assertions.checkState(!il2.f5476LlIl);
            if (I1I() && i < this.f5471il) {
                return;
            }
            m5017ILl(download, 0, 0);
            il2.Ilil(false);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final Download m5027lLi1LL(String str, boolean z) {
            String str2;
            int iM5022iILLL1 = m5022iILLL1(str);
            if (iM5022iILLL1 != -1) {
                return (Download) this.f5470lLi1LL.get(iM5022iILLL1);
            }
            if (z) {
                try {
                    return this.f25849I1I.getDownload(str);
                } catch (IOException e) {
                    String strValueOf = String.valueOf(str);
                    if (strValueOf.length() != 0) {
                        str2 = "Failed to load download: ".concat(strValueOf);
                    } else {
                        str2 = new String("Failed to load download: ");
                    }
                    Log.e(DownloadManager.TAG, str2, e);
                    return null;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.offline.DownloadManager$I丨L, reason: invalid class name */
    public static class IL extends Thread implements Downloader.ProgressListener {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public long f5473I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final int f5474IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final DownloadProgress f5475L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public volatile boolean f25857LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final boolean f5476LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public Exception f5477iI1iI;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final DownloadRequest f5478ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public volatile I1I f5479lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Downloader f5480;

        public IL(DownloadRequest downloadRequest, Downloader downloader, DownloadProgress downloadProgress, boolean z, int i, I1I i1i) {
            this.f5478ill = downloadRequest;
            this.f5480 = downloader;
            this.f5475L11 = downloadProgress;
            this.f5476LlIl = z;
            this.f5474IIiI = i;
            this.f5479lliiI1 = i1i;
            this.f5473I1L11L = -1L;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static int m5033lLi1LL(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }

        public void Ilil(boolean z) {
            if (z) {
                this.f5479lliiI1 = null;
            }
            if (this.f25857LLL) {
                return;
            }
            this.f25857LLL = true;
            this.f5480.cancel();
            interrupt();
        }

        @Override // com.google.android.exoplayer2.offline.Downloader.ProgressListener
        public void onProgress(long j, long j2, float f) {
            this.f5475L11.bytesDownloaded = j2;
            this.f5475L11.percentDownloaded = f;
            if (j != this.f5473I1L11L) {
                this.f5473I1L11L = j;
                I1I i1i = this.f5479lliiI1;
                if (i1i != null) {
                    i1i.obtainMessage(10, (int) (j >> 32), (int) j, this).sendToTarget();
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.f5476LlIl) {
                    this.f5480.remove();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!this.f25857LLL) {
                        try {
                            this.f5480.download(this);
                            break;
                        } catch (IOException e) {
                            if (!this.f25857LLL) {
                                long j2 = this.f5475L11.bytesDownloaded;
                                if (j2 != j) {
                                    i = 0;
                                    j = j2;
                                }
                                i++;
                                if (i > this.f5474IIiI) {
                                    throw e;
                                }
                                Thread.sleep(m5033lLi1LL(i));
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e2) {
                this.f5477iI1iI = e2;
            }
            I1I i1i = this.f5479lliiI1;
            if (i1i != null) {
                i1i.obtainMessage(9, this).sendToTarget();
            }
        }
    }

    public interface Listener {
        void onDownloadChanged(DownloadManager downloadManager, Download download, @Nullable Exception exc);

        void onDownloadRemoved(DownloadManager downloadManager, Download download);

        void onDownloadsPausedChanged(DownloadManager downloadManager, boolean z);

        void onIdle(DownloadManager downloadManager);

        void onInitialized(DownloadManager downloadManager);

        void onRequirementsStateChanged(DownloadManager downloadManager, Requirements requirements, int i);

        void onWaitingForRequirementsChanged(DownloadManager downloadManager, boolean z);
    }

    @Deprecated
    public DownloadManager(Context context, DatabaseProvider databaseProvider, Cache cache, DataSource.Factory factory) {
        this(context, databaseProvider, cache, factory, new androidx.credentials.IL1Iii());
    }

    private void onInitialized(List<Download> list) {
        this.initialized = true;
        this.downloads = Collections.unmodifiableList(list);
        boolean zUpdateWaitingForRequirements = updateWaitingForRequirements();
        Iterator<Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onInitialized(this);
        }
        if (zUpdateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    public void addDownload(DownloadRequest downloadRequest) {
        addDownload(downloadRequest, 0);
    }

    public void pauseDownloads() {
        setDownloadsPaused(true);
    }

    public void resumeDownloads() {
        setDownloadsPaused(false);
    }

    public void setMaxParallelDownloads(@IntRange(from = 1) int i) {
        Assertions.checkArgument(i > 0);
        if (this.maxParallelDownloads == i) {
            return;
        }
        this.maxParallelDownloads = i;
        this.pendingMessages++;
        this.internalHandler.obtainMessage(4, i, 0).sendToTarget();
    }

    public void setMinRetryCount(int i) {
        Assertions.checkArgument(i >= 0);
        if (this.minRetryCount == i) {
            return;
        }
        this.minRetryCount = i;
        this.pendingMessages++;
        this.internalHandler.obtainMessage(5, i, 0).sendToTarget();
    }

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final List f25854I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Download f25855IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean f25856ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Exception f5472IL;

        public ILil(Download download, boolean z, List list, Exception exc) {
            this.f25855IL1Iii = download;
            this.f25856ILil = z;
            this.f25854I1I = list;
            this.f5472IL = exc;
        }
    }

    public DownloadManager(Context context, DatabaseProvider databaseProvider, Cache cache, DataSource.Factory factory, Executor executor) {
        this(context, new DefaultDownloadIndex(databaseProvider), new DefaultDownloaderFactory(new CacheDataSource.Factory().setCache(cache).setUpstreamDataSourceFactory(factory), executor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleMainMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            onInitialized((List) message.obj);
        } else if (i == 1) {
            onMessageProcessed(message.arg1, message.arg2);
        } else {
            if (i != 2) {
                throw new IllegalStateException();
            }
            onDownloadUpdate((ILil) message.obj);
        }
        return true;
    }

    public static Download mergeRequest(Download download, DownloadRequest downloadRequest, int i, long j) {
        int i2 = download.state;
        long j2 = (i2 == 5 || download.isTerminalState()) ? j : download.startTimeMs;
        int i3 = 7;
        if (i2 != 5 && i2 != 7) {
            i3 = i != 0 ? 1 : 0;
        }
        return new Download(download.request.copyWithMergedRequest(downloadRequest), i3, j2, j, -1L, i, 0);
    }

    private void notifyWaitingForRequirementsChanged() {
        Iterator<Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onWaitingForRequirementsChanged(this, this.waitingForRequirements);
        }
    }

    private void onDownloadUpdate(ILil iLil) {
        this.downloads = Collections.unmodifiableList(iLil.f25854I1I);
        Download download = iLil.f25855IL1Iii;
        boolean zUpdateWaitingForRequirements = updateWaitingForRequirements();
        if (iLil.f25856ILil) {
            Iterator<Listener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDownloadRemoved(this, download);
            }
        } else {
            Iterator<Listener> it2 = this.listeners.iterator();
            while (it2.hasNext()) {
                it2.next().onDownloadChanged(this, download, iLil.f5472IL);
            }
        }
        if (zUpdateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    private void onMessageProcessed(int i, int i2) {
        this.pendingMessages -= i;
        this.activeTaskCount = i2;
        if (isIdle()) {
            Iterator<Listener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onIdle(this);
            }
        }
    }

    private void setDownloadsPaused(boolean z) {
        if (this.downloadsPaused == z) {
            return;
        }
        this.downloadsPaused = z;
        this.pendingMessages++;
        this.internalHandler.obtainMessage(1, z ? 1 : 0, 0).sendToTarget();
        boolean zUpdateWaitingForRequirements = updateWaitingForRequirements();
        Iterator<Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onDownloadsPausedChanged(this, z);
        }
        if (zUpdateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    private boolean updateWaitingForRequirements() {
        boolean z;
        if (this.downloadsPaused || this.notMetRequirements == 0) {
            z = false;
        } else {
            for (int i = 0; i < this.downloads.size(); i++) {
                if (this.downloads.get(i).state == 0) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        boolean z2 = this.waitingForRequirements != z;
        this.waitingForRequirements = z;
        return z2;
    }

    public void addDownload(DownloadRequest downloadRequest, int i) {
        this.pendingMessages++;
        this.internalHandler.obtainMessage(6, i, 0, downloadRequest).sendToTarget();
    }

    public Looper getApplicationLooper() {
        return this.applicationHandler.getLooper();
    }

    public List<Download> getCurrentDownloads() {
        return this.downloads;
    }

    public DownloadIndex getDownloadIndex() {
        return this.downloadIndex;
    }

    public boolean getDownloadsPaused() {
        return this.downloadsPaused;
    }

    public int getMaxParallelDownloads() {
        return this.maxParallelDownloads;
    }

    public int getMinRetryCount() {
        return this.minRetryCount;
    }

    public int getNotMetRequirements() {
        return this.notMetRequirements;
    }

    public Requirements getRequirements() {
        return this.requirementsWatcher.getRequirements();
    }

    public boolean isIdle() {
        return this.activeTaskCount == 0 && this.pendingMessages == 0;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public boolean isWaitingForRequirements() {
        return this.waitingForRequirements;
    }

    public void release() {
        synchronized (this.internalHandler) {
            try {
                I1I i1i = this.internalHandler;
                if (i1i.f25850IL1Iii) {
                    return;
                }
                i1i.sendEmptyMessage(12);
                boolean z = false;
                while (true) {
                    I1I i1i2 = this.internalHandler;
                    if (i1i2.f25850IL1Iii) {
                        break;
                    }
                    try {
                        i1i2.wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
                this.applicationHandler.removeCallbacksAndMessages(null);
                this.downloads = Collections.EMPTY_LIST;
                this.pendingMessages = 0;
                this.activeTaskCount = 0;
                this.initialized = false;
                this.notMetRequirements = 0;
                this.waitingForRequirements = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeAllDownloads() {
        this.pendingMessages++;
        this.internalHandler.obtainMessage(8).sendToTarget();
    }

    public void removeDownload(String str) {
        this.pendingMessages++;
        this.internalHandler.obtainMessage(7, str).sendToTarget();
    }

    public void removeListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public void setRequirements(Requirements requirements) {
        if (requirements.equals(this.requirementsWatcher.getRequirements())) {
            return;
        }
        this.requirementsWatcher.stop();
        RequirementsWatcher requirementsWatcher = new RequirementsWatcher(this.context, this.requirementsListener, requirements);
        this.requirementsWatcher = requirementsWatcher;
        onRequirementsStateChanged(this.requirementsWatcher, requirementsWatcher.start());
    }

    public void setStopReason(@Nullable String str, int i) {
        this.pendingMessages++;
        this.internalHandler.obtainMessage(3, i, 0, str).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i) {
        Requirements requirements = requirementsWatcher.getRequirements();
        if (this.notMetRequirements != i) {
            this.notMetRequirements = i;
            this.pendingMessages++;
            this.internalHandler.obtainMessage(2, i, 0).sendToTarget();
        }
        boolean zUpdateWaitingForRequirements = updateWaitingForRequirements();
        Iterator<Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onRequirementsStateChanged(this, requirements, i);
        }
        if (zUpdateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    public void addListener(Listener listener) {
        Assertions.checkNotNull(listener);
        this.listeners.add(listener);
    }

    public DownloadManager(Context context, WritableDownloadIndex writableDownloadIndex, DownloaderFactory downloaderFactory) {
        this.context = context.getApplicationContext();
        this.downloadIndex = writableDownloadIndex;
        this.maxParallelDownloads = 3;
        this.minRetryCount = 5;
        this.downloadsPaused = true;
        this.downloads = Collections.EMPTY_LIST;
        this.listeners = new CopyOnWriteArraySet<>();
        Handler handlerCreateHandlerForCurrentOrMainLooper = Util.createHandlerForCurrentOrMainLooper(new Handler.Callback() { // from class: com.google.android.exoplayer2.offline.ILL
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f5486ill.handleMainMessage(message);
            }
        });
        this.applicationHandler = handlerCreateHandlerForCurrentOrMainLooper;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        I1I i1i = new I1I(handlerThread, writableDownloadIndex, downloaderFactory, handlerCreateHandlerForCurrentOrMainLooper, this.maxParallelDownloads, this.minRetryCount, this.downloadsPaused);
        this.internalHandler = i1i;
        RequirementsWatcher.Listener listener = new RequirementsWatcher.Listener() { // from class: com.google.android.exoplayer2.offline.Ll丨1
            @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener
            public final void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i) {
                this.f25867IL1Iii.onRequirementsStateChanged(requirementsWatcher, i);
            }
        };
        this.requirementsListener = listener;
        RequirementsWatcher requirementsWatcher = new RequirementsWatcher(context, listener, DEFAULT_REQUIREMENTS);
        this.requirementsWatcher = requirementsWatcher;
        int iStart = requirementsWatcher.start();
        this.notMetRequirements = iStart;
        this.pendingMessages = 1;
        i1i.obtainMessage(0, iStart, 0).sendToTarget();
    }
}
