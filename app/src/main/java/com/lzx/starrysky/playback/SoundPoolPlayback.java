package com.lzx.starrysky.playback;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.AsyncTask;
import androidx.browser.trusted.sharing.ShareTarget;
import com.lzx.starrysky.utils.CommExtKt;
import com.lzx.starrysky.utils.MainLooper;
import com.smartdigimkt.expressad.advanced.js.NativeAdvancedJsUtils;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00190\u001dJ7\u0010!\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00190\u001dJ7\u0010\"\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020#0\u000b2!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00190\u001dJ7\u0010$\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00190\u001dJ7\u0010%\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00190\u001dJ9\u0010&\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00190\u001dH\u0002J#\u0010'\u001a\n (*\u0004\u0018\u00010\u00070\u00072\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0002¢\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000bH\u0002J\u0016\u0010,\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0016\u0010-\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020#0\u000bH\u0002J\u0016\u0010.\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000bH\u0002J\u0016\u0010/\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000bH\u0002J,\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J@\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\f2\b\b\u0002\u00105\u001a\u00020\u00162\b\b\u0002\u00106\u001a\u00020\u00162\b\b\u0002\u00107\u001a\u00020\f2\b\b\u0002\u00108\u001a\u00020\f2\b\b\u0002\u00109\u001a\u00020\u0016J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\fJ\u000e\u0010<\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\fJ\u000e\u0010=\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\fJ\u0016\u0010>\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\f2\u0006\u00108\u001a\u00020\fJ\u001e\u0010?\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\f2\u0006\u00105\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0016J\u0010\u0010@\u001a\u0004\u0018\u00010\u00112\u0006\u0010;\u001a\u00020\fJ\u0016\u0010A\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\f2\u0006\u00107\u001a\u00020\fJ\u000e\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\fJ\u0006\u0010D\u001a\u00020\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00110\u0010j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/lzx/starrysky/playback/SoundPoolPlayback;", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "soundPool", "Landroid/media/SoundPool;", "isLoaded", "", "songIdList", "", "", "maxSongSize", "hasLoaded", "volumeMap", "Ljava/util/HashMap;", "Lcom/lzx/starrysky/playback/SoundPoolVolume;", "Lkotlin/collections/HashMap;", "am", "Landroid/media/AudioManager;", "maxVolume", "", "currentVolume", "prepareForAssets", "", "list", "", "completionBlock", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "player", "prepareForRaw", "prepareForFile", "Ljava/io/File;", "prepareForPath", "prepareForHttp", "setupSoundPool", "generateSoundPool", "kotlin.jvm.PlatformType", "entity", "(Ljava/util/List;)Landroid/media/SoundPool;", "loadForAssets", "loadForRaw", "loadForFile", "loadForPath", "loadForHttp", "loadForHttpImpl", "voiceUrl", "temp", "playSound", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "leftVolume", "rightVolume", "priority", "loop", "rate", "pause", "streamID", "resume", "stop", "setLoop", NativeAdvancedJsUtils.i, "getVolume", "setPriority", "unload", "soundID", "release", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSoundPoolPlayback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SoundPoolPlayback.kt\ncom/lzx/starrysky/playback/SoundPoolPlayback\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1863#2,2:360\n1863#2,2:362\n774#2:364\n865#2,2:365\n1863#2,2:367\n774#2:369\n865#2,2:370\n1863#2,2:372\n1863#2,2:375\n1#3:374\n*S KotlinDebug\n*F\n+ 1 SoundPoolPlayback.kt\ncom/lzx/starrysky/playback/SoundPoolPlayback\n*L\n165#1:360,2\n180#1:362,2\n195#1:364\n195#1:365,2\n195#1:367,2\n210#1:369\n210#1:370,2\n210#1:372,2\n225#1:375,2\n*E\n"})
public final class SoundPoolPlayback {

    @Nullable
    private final AudioManager am;

    @Nullable
    private final Context context;
    private final float currentVolume;
    private boolean hasLoaded;
    private boolean isLoaded;
    private final float maxVolume;

    @Nullable
    private SoundPool soundPool;

    @NotNull
    private List<Integer> songIdList = new ArrayList();
    private int maxSongSize = 12;

    @NotNull
    private final HashMap<Integer, SoundPoolVolume> volumeMap = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupSoundPool$lambda$5(SoundPoolPlayback soundPoolPlayback, Ref.IntRef intRef, List list, Function1 function1, SoundPool soundPool, int i, int i2) {
        soundPoolPlayback.isLoaded = true;
        intRef.element++;
        soundPoolPlayback.songIdList.add(Integer.valueOf(i));
        if (intRef.element >= list.size()) {
            function1.invoke(soundPoolPlayback);
        }
    }

    @NotNull
    public final SoundPoolPlayback release() {
        this.hasLoaded = false;
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.release();
        }
        this.soundPool = null;
        return this;
    }

    @NotNull
    public final SoundPoolPlayback setVolume(int streamID, float leftVolume, float rightVolume) {
        if (leftVolume >= 0.0f && rightVolume >= 0.0f) {
            SoundPool soundPool = this.soundPool;
            if (soundPool != null) {
                soundPool.setVolume(streamID, leftVolume, rightVolume);
            }
            this.volumeMap.put(Integer.valueOf(streamID), new SoundPoolVolume(leftVolume, rightVolume));
        }
        return this;
    }

    private final SoundPool generateSoundPool(List<Object> entity) {
        return new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).build()).setMaxStreams(RangesKt.coerceAtMost(this.maxSongSize, entity.size())).build();
    }

    private final void loadForAssets(List<String> list) {
        AssetManager assets;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Context context = this.context;
            if (context != null && (assets = context.getAssets()) != null && (assetFileDescriptorOpenFd = assets.openFd(str)) != null) {
                SoundPool soundPool = this.soundPool;
                int iLoad = soundPool != null ? soundPool.load(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength(), 1) : -1;
                if (iLoad > 0) {
                    arrayList.add(Integer.valueOf(iLoad));
                }
            }
        }
        if (arrayList.size() == list.size()) {
            this.hasLoaded = true;
        }
    }

    private final void loadForFile(List<File> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<File> arrayList2 = new ArrayList();
        for (Object obj : list) {
            File file = (File) obj;
            if (file.exists() && file.isFile()) {
                arrayList2.add(obj);
            }
        }
        for (File file2 : arrayList2) {
            FileInputStream fileInputStream = new FileInputStream(file2);
            try {
                SoundPool soundPool = this.soundPool;
                int iLoad = soundPool != null ? soundPool.load(fileInputStream.getFD(), 0L, file2.length(), 1) : -1;
                if (iLoad > 0) {
                    arrayList.add(Integer.valueOf(iLoad));
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileInputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        }
        if (arrayList.size() == list.size()) {
            this.hasLoaded = true;
        }
    }

    private final void loadForHttp(final List<String> list) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: com.lzx.starrysky.playback.丨il
            @Override // java.lang.Runnable
            public final void run() {
                SoundPoolPlayback.loadForHttp$lambda$16(list, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadForHttp$lambda$16(List list, SoundPoolPlayback soundPoolPlayback) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                soundPoolPlayback.loadForHttpImpl((String) it.next(), list, arrayList);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void loadForHttpImpl(String voiceUrl, final List<String> list, final List<Integer> temp) throws IOException {
        File cacheDir;
        Context context = this.context;
        String str = ((context == null || (cacheDir = context.getCacheDir()) == null) ? null : cacheDir.getAbsolutePath()) + "/StarrySky/soundPool/";
        URLConnection uRLConnectionOpenConnection = new URL(voiceUrl).openConnection();
        HttpURLConnection httpURLConnection = uRLConnectionOpenConnection instanceof HttpURLConnection ? (HttpURLConnection) uRLConnectionOpenConnection : null;
        if (httpURLConnection == null) {
            return;
        }
        httpURLConnection.setConnectTimeout(20000);
        httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
        httpURLConnection.connect();
        InputStream inputStream = httpURLConnection.getInputStream();
        try {
            Intrinsics.checkNotNull(inputStream);
            byte[] asBytes = CommExtKt.readAsBytes(inputStream);
            if (asBytes != null) {
                File file = new File(str);
                File file2 = !file.exists() ? file : null;
                if (file2 != null) {
                    file2.mkdirs();
                }
                final File file3 = new File(file.getAbsolutePath() + CommExtKt.md5(voiceUrl) + ".mp3");
                File file4 = !file3.exists() ? file3 : null;
                if (file4 != null) {
                    file4.createNewFile();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                try {
                    fileOutputStream.write(asBytes);
                    Unit unit = Unit.INSTANCE;
                    MainLooper.INSTANCE.getInstance().runOnUiThread(new Runnable() { // from class: com.lzx.starrysky.playback.iI丨LLL1
                        @Override // java.lang.Runnable
                        public final void run() {
                            SoundPoolPlayback.loadForHttpImpl$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(this.f8389ill, file3, temp, list);
                        }
                    });
                    CloseableKt.closeFinally(fileOutputStream, null);
                } finally {
                }
            }
            CloseableKt.closeFinally(inputStream, null);
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadForHttpImpl$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(SoundPoolPlayback soundPoolPlayback, File file, List list, List list2) {
        SoundPool soundPool = soundPoolPlayback.soundPool;
        int iLoad = soundPool != null ? soundPool.load(file.getAbsolutePath(), 1) : -1;
        if (iLoad > 0) {
            list.add(Integer.valueOf(iLoad));
        }
        if (list.size() == list2.size()) {
            soundPoolPlayback.hasLoaded = true;
        }
    }

    private final void loadForPath(List<String> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        for (String str : arrayList2) {
            SoundPool soundPool = this.soundPool;
            int iLoad = soundPool != null ? soundPool.load(str, 1) : -1;
            if (iLoad > 0) {
                arrayList.add(Integer.valueOf(iLoad));
            }
        }
        if (arrayList.size() == list.size()) {
            this.hasLoaded = true;
        }
    }

    private final void loadForRaw(List<Integer> list) {
        Resources resources;
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Context context = this.context;
            if (context != null && (resources = context.getResources()) != null && (assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(iIntValue)) != null) {
                SoundPool soundPool = this.soundPool;
                int iLoad = soundPool != null ? soundPool.load(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength(), 1) : -1;
                if (iLoad > 0) {
                    arrayList.add(Integer.valueOf(iLoad));
                }
            }
        }
        if (arrayList.size() == list.size()) {
            this.hasLoaded = true;
        }
    }

    public static /* synthetic */ int playSound$default(SoundPoolPlayback soundPoolPlayback, int i, float f, float f2, int i2, int i3, float f3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            f = -1.0f;
        }
        if ((i4 & 4) != 0) {
            f2 = -1.0f;
        }
        if ((i4 & 8) != 0) {
            i2 = 1;
        }
        if ((i4 & 16) != 0) {
            i3 = 0;
        }
        if ((i4 & 32) != 0) {
            f3 = 1.0f;
        }
        return soundPoolPlayback.playSound(i, f, f2, i2, i3, f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareForAssets$lambda$0(SoundPoolPlayback soundPoolPlayback, Function1 function1, SoundPoolPlayback it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (soundPoolPlayback.hasLoaded) {
            function1.invoke(soundPoolPlayback);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareForFile$lambda$2(SoundPoolPlayback soundPoolPlayback, Function1 function1, SoundPoolPlayback it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (soundPoolPlayback.hasLoaded) {
            function1.invoke(soundPoolPlayback);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareForHttp$lambda$4(SoundPoolPlayback soundPoolPlayback, Function1 function1, SoundPoolPlayback it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (soundPoolPlayback.hasLoaded) {
            function1.invoke(soundPoolPlayback);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareForPath$lambda$3(SoundPoolPlayback soundPoolPlayback, Function1 function1, SoundPoolPlayback it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (soundPoolPlayback.hasLoaded) {
            function1.invoke(soundPoolPlayback);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareForRaw$lambda$1(SoundPoolPlayback soundPoolPlayback, Function1 function1, SoundPoolPlayback it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (soundPoolPlayback.hasLoaded) {
            function1.invoke(soundPoolPlayback);
        }
        return Unit.INSTANCE;
    }

    private final void setupSoundPool(final List<Object> list, final Function1<? super SoundPoolPlayback, Unit> completionBlock) {
        if (this.soundPool != null) {
            if (this.isLoaded) {
                completionBlock.invoke(this);
                return;
            }
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        this.isLoaded = false;
        this.songIdList.clear();
        SoundPool soundPoolGenerateSoundPool = generateSoundPool(list);
        this.soundPool = soundPoolGenerateSoundPool;
        if (soundPoolGenerateSoundPool != null) {
            soundPoolGenerateSoundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.lzx.starrysky.playback.L丨1丨1丨I
                @Override // android.media.SoundPool.OnLoadCompleteListener
                public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
                    SoundPoolPlayback.setupSoundPool$lambda$5(this.f27775IL1Iii, intRef, list, completionBlock, soundPool, i, i2);
                }
            });
        }
    }

    @Nullable
    public final SoundPoolVolume getVolume(int streamID) {
        return this.volumeMap.get(Integer.valueOf(streamID));
    }

    @NotNull
    public final SoundPoolPlayback pause(int streamID) {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.pause(streamID);
        }
        return this;
    }

    public final int playSound(int index, float leftVolume, float rightVolume, int priority, int loop, float rate) {
        Integer numValueOf;
        if (!this.isLoaded) {
            return 0;
        }
        float f = (leftVolume == -1.0f || rightVolume == -1.0f) ? this.currentVolume / this.maxVolume : 0.0f;
        float f2 = leftVolume == -1.0f ? f : leftVolume;
        float f3 = rightVolume == -1.0f ? f : rightVolume;
        Integer num = (Integer) CollectionsKt.getOrNull(this.songIdList, index);
        if (num != null) {
            int iIntValue = num.intValue();
            this.volumeMap.put(Integer.valueOf(iIntValue), new SoundPoolVolume(f2, f3));
            SoundPool soundPool = this.soundPool;
            numValueOf = Integer.valueOf(CommExtKt.orDef$default(soundPool != null ? Integer.valueOf(soundPool.play(iIntValue, f2, f3, priority, loop, rate)) : null, 0, 1, (Object) null));
        } else {
            numValueOf = null;
        }
        return CommExtKt.orDef$default(numValueOf, 0, 1, (Object) null);
    }

    public final void prepareForAssets(@NotNull List<String> list, @NotNull final Function1<? super SoundPoolPlayback, Unit> completionBlock) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(completionBlock, "completionBlock");
        List<String> list2 = list;
        if (list2.isEmpty()) {
            completionBlock.invoke(this);
            return;
        }
        setupSoundPool(CollectionsKt.toMutableList((Collection) list2), new Function1() { // from class: com.lzx.starrysky.playback.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SoundPoolPlayback.prepareForAssets$lambda$0(this.f8391ill, completionBlock, (SoundPoolPlayback) obj);
            }
        });
        if (this.hasLoaded) {
            return;
        }
        loadForAssets(list);
    }

    public final void prepareForFile(@NotNull List<File> list, @NotNull final Function1<? super SoundPoolPlayback, Unit> completionBlock) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(completionBlock, "completionBlock");
        List<File> list2 = list;
        if (list2.isEmpty()) {
            completionBlock.invoke(this);
            return;
        }
        setupSoundPool(CollectionsKt.toMutableList((Collection) list2), new Function1() { // from class: com.lzx.starrysky.playback.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SoundPoolPlayback.prepareForFile$lambda$2(this.f8382ill, completionBlock, (SoundPoolPlayback) obj);
            }
        });
        if (this.hasLoaded) {
            return;
        }
        loadForFile(list);
    }

    public final void prepareForHttp(@NotNull List<String> list, @NotNull final Function1<? super SoundPoolPlayback, Unit> completionBlock) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(completionBlock, "completionBlock");
        List<String> list2 = list;
        if (list2.isEmpty()) {
            completionBlock.invoke(this);
            return;
        }
        setupSoundPool(CollectionsKt.toMutableList((Collection) list2), new Function1() { // from class: com.lzx.starrysky.playback.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SoundPoolPlayback.prepareForHttp$lambda$4(this.f8380ill, completionBlock, (SoundPoolPlayback) obj);
            }
        });
        if (this.hasLoaded) {
            return;
        }
        loadForHttp(list);
    }

    public final void prepareForPath(@NotNull List<String> list, @NotNull final Function1<? super SoundPoolPlayback, Unit> completionBlock) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(completionBlock, "completionBlock");
        List<String> list2 = list;
        if (list2.isEmpty()) {
            completionBlock.invoke(this);
            return;
        }
        setupSoundPool(CollectionsKt.toMutableList((Collection) list2), new Function1() { // from class: com.lzx.starrysky.playback.I丨iL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SoundPoolPlayback.prepareForPath$lambda$3(this.f8384ill, completionBlock, (SoundPoolPlayback) obj);
            }
        });
        if (this.hasLoaded) {
            return;
        }
        loadForPath(list);
    }

    public final void prepareForRaw(@NotNull List<Integer> list, @NotNull final Function1<? super SoundPoolPlayback, Unit> completionBlock) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(completionBlock, "completionBlock");
        List<Integer> list2 = list;
        if (list2.isEmpty()) {
            completionBlock.invoke(this);
            return;
        }
        setupSoundPool(CollectionsKt.toMutableList((Collection) list2), new Function1() { // from class: com.lzx.starrysky.playback.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SoundPoolPlayback.prepareForRaw$lambda$1(this.f8377ill, completionBlock, (SoundPoolPlayback) obj);
            }
        });
        if (this.hasLoaded) {
            return;
        }
        loadForRaw(list);
    }

    @NotNull
    public final SoundPoolPlayback resume(int streamID) {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.pause(streamID);
        }
        return this;
    }

    @NotNull
    public final SoundPoolPlayback setLoop(int streamID, int loop) {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.setLoop(streamID, loop);
        }
        return this;
    }

    @NotNull
    public final SoundPoolPlayback setPriority(int streamID, int priority) {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.setPriority(streamID, priority);
        }
        return this;
    }

    @NotNull
    public final SoundPoolPlayback stop(int streamID) {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.pause(streamID);
        }
        return this;
    }

    @NotNull
    public final SoundPoolPlayback unload(int soundID) {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.unload(soundID);
        }
        return this;
    }

    public SoundPoolPlayback(@Nullable Context context) {
        Object systemService;
        float streamMaxVolume;
        this.context = context;
        if (context != null) {
            systemService = context.getSystemService("audio");
        } else {
            systemService = null;
        }
        AudioManager audioManager = (AudioManager) systemService;
        this.am = audioManager;
        if (audioManager != null) {
            streamMaxVolume = audioManager.getStreamMaxVolume(3);
        } else {
            streamMaxVolume = 0.0f;
        }
        this.maxVolume = streamMaxVolume;
        this.currentVolume = audioManager != null ? audioManager.getStreamVolume(3) : 0.0f;
    }
}
