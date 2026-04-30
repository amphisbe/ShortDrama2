package com.google.android.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import p020IlLLl.ILL;
import p020IlLLl.ILil;
import p020IlLLl.IiL;
import p020IlLLl.iILLL1;
import p020IlLLl.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class SimpleCache implements Cache {
    private static final int SUBDIRECTORY_COUNT = 10;
    private static final String TAG = "SimpleCache";
    private static final String UID_FILE_SUFFIX = ".uid";
    private static final HashSet<File> lockedCacheDirs = new HashSet<>();
    private final File cacheDir;
    private final iILLL1 contentIndex;
    private final CacheEvictor evictor;

    @Nullable
    private final ILil fileIndex;
    private Cache.CacheException initializationException;
    private final HashMap<String, ArrayList<Cache.Listener>> listeners;
    private final Random random;
    private boolean released;
    private long totalSpace;
    private final boolean touchCacheSpans;
    private long uid;

    public class IL1Iii extends Thread {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ConditionVariable f6157ill;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f6157ill = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (SimpleCache.this) {
                this.f6157ill.open();
                SimpleCache.this.initialize();
                SimpleCache.this.evictor.onCacheInitialized();
            }
        }
    }

    @Deprecated
    public SimpleCache(File file, CacheEvictor cacheEvictor) {
        this(file, cacheEvictor, (byte[]) null, false);
    }

    private static long loadUid(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(UID_FILE_SUFFIX)) {
                try {
                    return parseUid(name);
                } catch (NumberFormatException unused) {
                    String strValueOf = String.valueOf(file);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
                    sb.append("Malformed UID file: ");
                    sb.append(strValueOf);
                    Log.e(TAG, sb.toString());
                    file.delete();
                }
            }
        }
        return -1L;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized NavigableSet<CacheSpan> addListener(String str, Cache.Listener listener) {
        try {
            Assertions.checkState(!this.released);
            Assertions.checkNotNull(str);
            Assertions.checkNotNull(listener);
            ArrayList<Cache.Listener> arrayList = this.listeners.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.listeners.put(str, arrayList);
            }
            arrayList.add(listener);
        } catch (Throwable th) {
            throw th;
        }
        return getCachedSpans(str);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void applyContentMetadataMutations(String str, ContentMetadataMutations contentMetadataMutations) throws Cache.CacheException {
        Assertions.checkState(!this.released);
        checkInitialization();
        this.contentIndex.Ilil(str, contentMetadataMutations);
        try {
            this.contentIndex.I11li1();
        } catch (IOException e) {
            throw new Cache.CacheException(e);
        }
    }

    public synchronized void checkInitialization() throws Cache.CacheException {
        Cache.CacheException cacheException = this.initializationException;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void commitFile(File file, long j) throws Cache.CacheException {
        Assertions.checkState(!this.released);
        if (file.exists()) {
            if (j == 0) {
                file.delete();
                return;
            }
            ILL ill = (ILL) Assertions.checkNotNull(ILL.I1I(file, j, this.contentIndex));
            lLi1LL lli1ll = (lLi1LL) Assertions.checkNotNull(this.contentIndex.m1026IiL(ill.key));
            Assertions.checkState(lli1ll.m1042IiL(ill.position, ill.length));
            long jIL1Iii = IiL.IL1Iii(lli1ll.m1041IL());
            if (jIL1Iii != -1) {
                Assertions.checkState(ill.position + ill.length <= jIL1Iii);
            }
            if (this.fileIndex == null) {
                addSpan(ill);
                this.contentIndex.I11li1();
                notifyAll();
                return;
            }
            try {
                this.fileIndex.m1017L11I(file.getName(), ill.length, ill.lastTouchTimestamp);
                addSpan(ill);
                try {
                    this.contentIndex.I11li1();
                    notifyAll();
                    return;
                } catch (IOException e) {
                    throw new Cache.CacheException(e);
                }
            } catch (IOException e2) {
                throw new Cache.CacheException(e2);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getCacheSpace() {
        Assertions.checkState(!this.released);
        return this.totalSpace;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getCachedBytes(String str, long j, long j2) {
        long j3;
        long j4 = j2 == -1 ? Long.MAX_VALUE : j + j2;
        long j5 = j4 >= 0 ? j4 : Long.MAX_VALUE;
        long j6 = j;
        j3 = 0;
        while (j6 < j5) {
            long cachedLength = getCachedLength(str, j6, j5 - j6);
            if (cachedLength > 0) {
                j3 += cachedLength;
            } else {
                cachedLength = -cachedLength;
            }
            j6 += cachedLength;
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getCachedLength(String str, long j, long j2) {
        lLi1LL lli1llM1026IiL;
        Assertions.checkState(!this.released);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        lli1llM1026IiL = this.contentIndex.m1026IiL(str);
        return lli1llM1026IiL != null ? lli1llM1026IiL.I1I(j, j2) : -j2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized NavigableSet<CacheSpan> getCachedSpans(String str) {
        lLi1LL lli1llM1026IiL;
        try {
            Assertions.checkState(!this.released);
            lli1llM1026IiL = this.contentIndex.m1026IiL(str);
        } catch (Throwable th) {
            throw th;
        }
        return (lli1llM1026IiL == null || lli1llM1026IiL.m1045iILLL1()) ? new TreeSet() : new TreeSet((Collection) lli1llM1026IiL.m1047lLi1LL());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized ContentMetadata getContentMetadata(String str) {
        Assertions.checkState(!this.released);
        return this.contentIndex.ILL(str);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized Set<String> getKeys() {
        Assertions.checkState(!this.released);
        return new HashSet(this.contentIndex.m1029lIiI());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getUid() {
        return this.uid;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized boolean isCached(String str, long j, long j2) {
        boolean z;
        z = false;
        Assertions.checkState(!this.released);
        lLi1LL lli1llM1026IiL = this.contentIndex.m1026IiL(str);
        if (lli1llM1026IiL != null) {
            if (lli1llM1026IiL.I1I(j, j2) >= j2) {
                z = true;
            }
        }
        return z;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void release() {
        if (this.released) {
            return;
        }
        this.listeners.clear();
        removeStaleSpans();
        try {
            try {
                this.contentIndex.I11li1();
                unlockFolder(this.cacheDir);
            } catch (Throwable th) {
                unlockFolder(this.cacheDir);
                this.released = true;
                throw th;
            }
        } catch (IOException e) {
            Log.e(TAG, "Storing index file failed", e);
            unlockFolder(this.cacheDir);
        }
        this.released = true;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void releaseHoleSpan(CacheSpan cacheSpan) {
        Assertions.checkState(!this.released);
        lLi1LL lli1ll = (lLi1LL) Assertions.checkNotNull(this.contentIndex.m1026IiL(cacheSpan.key));
        lli1ll.m1046lIiI(cacheSpan.position);
        this.contentIndex.m1030lIlii(lli1ll.f21792ILil);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void removeListener(String str, Cache.Listener listener) {
        if (this.released) {
            return;
        }
        ArrayList<Cache.Listener> arrayList = this.listeners.get(str);
        if (arrayList != null) {
            arrayList.remove(listener);
            if (arrayList.isEmpty()) {
                this.listeners.remove(str);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void removeResource(String str) {
        Assertions.checkState(!this.released);
        Iterator<CacheSpan> it = getCachedSpans(str).iterator();
        while (it.hasNext()) {
            removeSpanInternal(it.next());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void removeSpan(CacheSpan cacheSpan) {
        Assertions.checkState(!this.released);
        removeSpanInternal(cacheSpan);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized File startFile(String str, long j, long j2) throws Throwable {
        Throwable th;
        try {
            try {
                Assertions.checkState(!this.released);
                checkInitialization();
                lLi1LL lli1llM1026IiL = this.contentIndex.m1026IiL(str);
                Assertions.checkNotNull(lli1llM1026IiL);
                Assertions.checkState(lli1llM1026IiL.m1042IiL(j, j2));
                if (!this.cacheDir.exists()) {
                    try {
                        createCacheDirectories(this.cacheDir);
                        removeStaleSpans();
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.evictor.onStartFile(this, str, j, j2);
                File file = new File(this.cacheDir, Integer.toString(this.random.nextInt(10)));
                if (!file.exists()) {
                    createCacheDirectories(file);
                }
                return ILL.m1014lLi1LL(file, lli1llM1026IiL.f21791IL1Iii, j, System.currentTimeMillis());
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:? -> B:10:0x001e). Please report as a decompilation issue!!! */
    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized CacheSpan startReadWrite(String str, long j, long j2) throws Throwable {
        try {
            Assertions.checkState(!this.released);
            checkInitialization();
            while (true) {
                CacheSpan cacheSpanStartReadWriteNonBlocking = startReadWriteNonBlocking(str, j, j2);
                long j3 = j2;
                long j4 = j;
                String str2 = str;
                if (cacheSpanStartReadWriteNonBlocking != null) {
                    return cacheSpanStartReadWriteNonBlocking;
                }
                try {
                    wait();
                    str = str2;
                    j = j4;
                    j2 = j3;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @Nullable
    public synchronized CacheSpan startReadWriteNonBlocking(String str, long j, long j2) throws Throwable {
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            Assertions.checkState(!this.released);
            checkInitialization();
            ILL span = getSpan(str, j, j2);
            if (span.isCached) {
                return touchSpan(str, span);
            }
            if (this.contentIndex.Lil(str).m1048il(j, span.length)) {
                return span;
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Deprecated
    public SimpleCache(File file, CacheEvictor cacheEvictor, @Nullable byte[] bArr) {
        this(file, cacheEvictor, bArr, bArr != null);
    }

    private void addSpan(ILL ill) {
        this.contentIndex.Lil(ill.key).IL1Iii(ill);
        this.totalSpace += ill.length;
        notifySpanAdded(ill);
    }

    private static long createUid(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        String strValueOf = String.valueOf(Long.toString(jAbs, 16));
        File file2 = new File(file, UID_FILE_SUFFIX.length() != 0 ? strValueOf.concat(UID_FILE_SUFFIX) : new String(strValueOf));
        if (file2.createNewFile()) {
            return jAbs;
        }
        String strValueOf2 = String.valueOf(file2);
        StringBuilder sb = new StringBuilder(strValueOf2.length() + 27);
        sb.append("Failed to create UID file: ");
        sb.append(strValueOf2);
        throw new IOException(sb.toString());
    }

    @WorkerThread
    public static void delete(File file, @Nullable DatabaseProvider databaseProvider) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                file.delete();
                return;
            }
            if (databaseProvider != null) {
                long jLoadUid = loadUid(fileArrListFiles);
                if (jLoadUid != -1) {
                    try {
                        ILil.IL1Iii(databaseProvider, jLoadUid);
                    } catch (DatabaseIOException unused) {
                        StringBuilder sb = new StringBuilder(52);
                        sb.append("Failed to delete file metadata: ");
                        sb.append(jLoadUid);
                        Log.w(TAG, sb.toString());
                    }
                    try {
                        iILLL1.m1021iILLL1(databaseProvider, jLoadUid);
                    } catch (DatabaseIOException unused2) {
                        StringBuilder sb2 = new StringBuilder(52);
                        sb2.append("Failed to delete file metadata: ");
                        sb2.append(jLoadUid);
                        Log.w(TAG, sb2.toString());
                    }
                }
            }
            Util.recursiveDelete(file);
        }
    }

    private ILL getSpan(String str, long j, long j2) {
        ILL illIlil;
        lLi1LL lli1llM1026IiL = this.contentIndex.m1026IiL(str);
        if (lli1llM1026IiL == null) {
            return ILL.m1012IL(str, j, j2);
        }
        while (true) {
            illIlil = lli1llM1026IiL.Ilil(j, j2);
            if (!illIlil.isCached || illIlil.file.length() == illIlil.length) {
                break;
            }
            removeStaleSpans();
        }
        return illIlil;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initialize() {
        if (!this.cacheDir.exists()) {
            try {
                createCacheDirectories(this.cacheDir);
            } catch (Cache.CacheException e) {
                this.initializationException = e;
                return;
            }
        }
        File[] fileArrListFiles = this.cacheDir.listFiles();
        if (fileArrListFiles == null) {
            String strValueOf = String.valueOf(this.cacheDir);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 38);
            sb.append("Failed to list cache directory files: ");
            sb.append(strValueOf);
            String string = sb.toString();
            Log.e(TAG, string);
            this.initializationException = new Cache.CacheException(string);
            return;
        }
        long jLoadUid = loadUid(fileArrListFiles);
        this.uid = jLoadUid;
        if (jLoadUid == -1) {
            try {
                this.uid = createUid(this.cacheDir);
            } catch (IOException e2) {
                String strValueOf2 = String.valueOf(this.cacheDir);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 28);
                sb2.append("Failed to create cache UID: ");
                sb2.append(strValueOf2);
                String string2 = sb2.toString();
                Log.e(TAG, string2, e2);
                this.initializationException = new Cache.CacheException(string2, e2);
                return;
            }
        }
        try {
            this.contentIndex.LlLI1(this.uid);
            ILil iLil = this.fileIndex;
            if (iLil != null) {
                iLil.m1019lLi1LL(this.uid);
                Map mapI1I = this.fileIndex.I1I();
                loadDirectory(this.cacheDir, true, fileArrListFiles, mapI1I);
                this.fileIndex.m1016IiL(mapI1I.keySet());
            } else {
                loadDirectory(this.cacheDir, true, fileArrListFiles, null);
            }
            this.contentIndex.iIlLiL();
            try {
                this.contentIndex.I11li1();
            } catch (IOException e3) {
                Log.e(TAG, "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String strValueOf3 = String.valueOf(this.cacheDir);
            StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 36);
            sb3.append("Failed to initialize cache indices: ");
            sb3.append(strValueOf3);
            String string3 = sb3.toString();
            Log.e(TAG, string3, e4);
            this.initializationException = new Cache.CacheException(string3, e4);
        }
    }

    public static synchronized boolean isCacheFolderLocked(File file) {
        return lockedCacheDirs.contains(file.getAbsoluteFile());
    }

    private void loadDirectory(File file, boolean z, @Nullable File[] fileArr, @Nullable Map<String, p020IlLLl.IL1Iii> map) {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                loadDirectory(file2, false, file2.listFiles(), map);
            } else if (!z || (!iILLL1.m1022llL1ii(name) && !name.endsWith(UID_FILE_SUFFIX))) {
                p020IlLLl.IL1Iii iL1IiiRemove = map != null ? map.remove(name) : null;
                if (iL1IiiRemove != null) {
                    j = iL1IiiRemove.f21773IL1Iii;
                    j2 = iL1IiiRemove.f21774ILil;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                ILL illILil = ILL.ILil(file2, j, j2, this.contentIndex);
                if (illILil != null) {
                    addSpan(illILil);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private static synchronized boolean lockFolder(File file) {
        return lockedCacheDirs.add(file.getAbsoluteFile());
    }

    private void notifySpanAdded(ILL ill) {
        ArrayList<Cache.Listener> arrayList = this.listeners.get(ill.key);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onSpanAdded(this, ill);
            }
        }
        this.evictor.onSpanAdded(this, ill);
    }

    private void notifySpanRemoved(CacheSpan cacheSpan) {
        ArrayList<Cache.Listener> arrayList = this.listeners.get(cacheSpan.key);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onSpanRemoved(this, cacheSpan);
            }
        }
        this.evictor.onSpanRemoved(this, cacheSpan);
    }

    private void notifySpanTouched(ILL ill, CacheSpan cacheSpan) {
        ArrayList<Cache.Listener> arrayList = this.listeners.get(ill.key);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onSpanTouched(this, ill, cacheSpan);
            }
        }
        this.evictor.onSpanTouched(this, ill, cacheSpan);
    }

    private static long parseUid(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    private void removeSpanInternal(CacheSpan cacheSpan) {
        lLi1LL lli1llM1026IiL = this.contentIndex.m1026IiL(cacheSpan.key);
        if (lli1llM1026IiL == null || !lli1llM1026IiL.ILL(cacheSpan)) {
            return;
        }
        this.totalSpace -= cacheSpan.length;
        if (this.fileIndex != null) {
            String name = cacheSpan.file.getName();
            try {
                this.fileIndex.m1018iILLL1(name);
            } catch (IOException unused) {
                String strValueOf = String.valueOf(name);
                Log.w(TAG, strValueOf.length() != 0 ? "Failed to remove file index entry for: ".concat(strValueOf) : new String("Failed to remove file index entry for: "));
            }
        }
        this.contentIndex.m1030lIlii(lli1llM1026IiL.f21792ILil);
        notifySpanRemoved(cacheSpan);
    }

    private void removeStaleSpans() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.contentIndex.m1028L11I().iterator();
        while (it.hasNext()) {
            for (CacheSpan cacheSpan : ((lLi1LL) it.next()).m1047lLi1LL()) {
                if (cacheSpan.file.length() != cacheSpan.length) {
                    arrayList.add(cacheSpan);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            removeSpanInternal((CacheSpan) arrayList.get(i));
        }
    }

    private ILL touchSpan(String str, ILL ill) {
        boolean z;
        if (!this.touchCacheSpans) {
            return ill;
        }
        String name = ((File) Assertions.checkNotNull(ill.file)).getName();
        long j = ill.length;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ILil iLil = this.fileIndex;
        if (iLil != null) {
            try {
                iLil.m1017L11I(name, j, jCurrentTimeMillis);
            } catch (IOException unused) {
                Log.w(TAG, "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        ILL illM1043Ll1 = this.contentIndex.m1026IiL(str).m1043Ll1(ill, jCurrentTimeMillis, z);
        notifySpanTouched(ill, illM1043Ll1);
        return illM1043Ll1;
    }

    private static synchronized void unlockFolder(File file) {
        lockedCacheDirs.remove(file.getAbsoluteFile());
    }

    @Deprecated
    public SimpleCache(File file, CacheEvictor cacheEvictor, @Nullable byte[] bArr, boolean z) {
        this(file, cacheEvictor, null, bArr, z, true);
    }

    private static void createCacheDirectories(File file) throws Cache.CacheException {
        if (!file.mkdirs() && !file.isDirectory()) {
            String strValueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 34);
            sb.append("Failed to create cache directory: ");
            sb.append(strValueOf);
            String string = sb.toString();
            Log.e(TAG, string);
            throw new Cache.CacheException(string);
        }
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, DatabaseProvider databaseProvider) {
        this(file, cacheEvictor, databaseProvider, null, false, false);
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, @Nullable DatabaseProvider databaseProvider, @Nullable byte[] bArr, boolean z, boolean z2) {
        this(file, cacheEvictor, new iILLL1(databaseProvider, file, bArr, z, z2), (databaseProvider == null || z2) ? null : new ILil(databaseProvider));
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, iILLL1 iilll1, @Nullable ILil iLil) {
        if (lockFolder(file)) {
            this.cacheDir = file;
            this.evictor = cacheEvictor;
            this.contentIndex = iilll1;
            this.fileIndex = iLil;
            this.listeners = new HashMap<>();
            this.random = new Random();
            this.touchCacheSpans = cacheEvictor.requiresCacheSpanTouches();
            this.uid = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new IL1Iii("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        String strValueOf = String.valueOf(file);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 46);
        sb.append("Another SimpleCache instance uses the folder: ");
        sb.append(strValueOf);
        throw new IllegalStateException(sb.toString());
    }
}
