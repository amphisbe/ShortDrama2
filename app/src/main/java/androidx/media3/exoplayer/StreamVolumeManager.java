package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.media3.common.audio.AudioManagerCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BackgroundThreadStateHandler;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.StreamVolumeManager;
import p016IiL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class StreamVolumeManager {
    private static final String TAG = "StreamVolumeManager";
    private static final String VOLUME_CHANGED_ACTION = "android.media.VOLUME_CHANGED_ACTION";
    private final Context applicationContext;
    private AudioManager audioManager;
    private final Listener listener;

    @Nullable
    private VolumeChangeReceiver receiver;
    private final BackgroundThreadStateHandler<StreamVolumeState> stateHandler;
    private int volumeBeforeMute;

    public interface Listener {
        void onStreamTypeChanged(int i);

        void onStreamVolumeChanged(int i, boolean z);
    }

    public final class VolumeChangeReceiver extends BroadcastReceiver {
        private VolumeChangeReceiver() {
        }

        public static /* synthetic */ void IL1Iii(VolumeChangeReceiver volumeChangeReceiver) {
            if (StreamVolumeManager.this.receiver == null) {
                return;
            }
            StreamVolumeManager.this.stateHandler.setStateInBackground(StreamVolumeManager.this.generateState(((StreamVolumeState) StreamVolumeManager.this.stateHandler.get()).streamType));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            StreamVolumeManager.this.stateHandler.runInBackground(new Runnable() { // from class: androidx.media3.exoplayer.Lii1i丨i
                @Override // java.lang.Runnable
                public final void run() {
                    StreamVolumeManager.VolumeChangeReceiver.IL1Iii(this.f2793ill);
                }
            });
        }
    }

    public static /* synthetic */ StreamVolumeState I1I(StreamVolumeState streamVolumeState) {
        return streamVolumeState;
    }

    public static final class StreamVolumeState {
        public final int maxVolume;
        public final int minVolume;
        public final boolean muted;
        public final int streamType;
        public final int volume;

        public StreamVolumeState(int i, int i2, boolean z, int i3, int i4) {
            this.streamType = i;
            this.volume = i2;
            this.muted = z;
            this.minVolume = i3;
            this.maxVolume = i4;
        }
    }

    public static /* synthetic */ StreamVolumeState ILil(int i, StreamVolumeState streamVolumeState) {
        return new StreamVolumeState(i, streamVolumeState.volume, streamVolumeState.muted, streamVolumeState.minVolume, streamVolumeState.maxVolume);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m3123ILl(StreamVolumeState streamVolumeState) {
        int i = streamVolumeState.streamType;
        int i2 = streamVolumeState.volume;
        int i3 = streamVolumeState.maxVolume;
        return new StreamVolumeState(i, i2 < i3 ? i2 + 1 : i3, false, streamVolumeState.minVolume, i3);
    }

    public static /* synthetic */ StreamVolumeState Ilil(StreamVolumeState streamVolumeState) {
        int i = streamVolumeState.streamType;
        int i2 = streamVolumeState.volume;
        int i3 = streamVolumeState.minVolume;
        return new StreamVolumeState(i, i2 > i3 ? i2 - 1 : i3, i2 <= 1, i3, streamVolumeState.maxVolume);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m3124IL(int i, StreamVolumeState streamVolumeState) {
        int i2 = streamVolumeState.streamType;
        int i3 = streamVolumeState.minVolume;
        return new StreamVolumeState(i2, (i < i3 || i > streamVolumeState.maxVolume) ? streamVolumeState.volume : i, i == 0, i3, streamVolumeState.maxVolume);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m3127L11I(StreamVolumeManager streamVolumeManager, StreamVolumeState streamVolumeState) {
        VolumeChangeReceiver volumeChangeReceiver = streamVolumeManager.receiver;
        if (volumeChangeReceiver != null) {
            try {
                streamVolumeManager.applicationContext.unregisterReceiver(volumeChangeReceiver);
            } catch (RuntimeException e) {
                Log.w(TAG, "Error unregistering stream volume receiver", e);
            }
            streamVolumeManager.receiver = null;
        }
        return streamVolumeState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StreamVolumeState generateState(int i) {
        Assertions.checkNotNull(this.audioManager);
        return new StreamVolumeState(i, AudioManagerCompat.getStreamVolume(this.audioManager, i), AudioManagerCompat.isStreamMute(this.audioManager, i), AudioManagerCompat.getStreamMinVolume(this.audioManager, i), AudioManagerCompat.getStreamMaxVolume(this.audioManager, i));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static /* synthetic */ void m3129lIiI(StreamVolumeManager streamVolumeManager, int i) {
        streamVolumeManager.audioManager = (AudioManager) Assertions.checkStateNotNull((AudioManager) streamVolumeManager.applicationContext.getSystemService("audio"));
        VolumeChangeReceiver volumeChangeReceiver = new VolumeChangeReceiver();
        try {
            streamVolumeManager.applicationContext.registerReceiver(volumeChangeReceiver, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            streamVolumeManager.receiver = volumeChangeReceiver;
        } catch (RuntimeException e) {
            Log.w(TAG, "Error registering stream volume receiver", e);
        }
        streamVolumeManager.stateHandler.setStateInBackground(streamVolumeManager.generateState(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStreamVolumeStateChanged(StreamVolumeState streamVolumeState, StreamVolumeState streamVolumeState2) {
        boolean z = streamVolumeState.muted;
        if (!z && streamVolumeState2.muted) {
            this.volumeBeforeMute = streamVolumeState.volume;
        }
        int i = streamVolumeState.volume;
        int i2 = streamVolumeState2.volume;
        if (i != i2 || z != streamVolumeState2.muted) {
            this.listener.onStreamVolumeChanged(i2, streamVolumeState2.muted);
        }
        int i3 = streamVolumeState.streamType;
        int i4 = streamVolumeState2.streamType;
        if (i3 == i4 && streamVolumeState.minVolume == streamVolumeState2.minVolume && streamVolumeState.maxVolume == streamVolumeState2.maxVolume) {
            return;
        }
        this.listener.onStreamTypeChanged(i4);
    }

    public void decreaseVolume(final int i) {
        this.stateHandler.updateStateAsync(new L11I() { // from class: androidx.media3.exoplayer.Ili
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.Ilil((StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new L11I() { // from class: androidx.media3.exoplayer.IiL丨丨
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.m3130lLi1LL(this.f2753ill, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public int getMaxVolume() {
        return this.stateHandler.get().maxVolume;
    }

    public int getMinVolume() {
        return this.stateHandler.get().minVolume;
    }

    public int getVolume() {
        return this.stateHandler.get().volume;
    }

    public void increaseVolume(final int i) {
        this.stateHandler.updateStateAsync(new L11I() { // from class: androidx.media3.exoplayer.丨丨Ii丨L
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.m3123ILl((StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new L11I() { // from class: androidx.media3.exoplayer.IlIL丨il
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.ILL(this.f2760ill, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public boolean isMuted() {
        return this.stateHandler.get().muted;
    }

    public void release() {
        this.stateHandler.updateStateAsync(new L11I() { // from class: androidx.media3.exoplayer.LI1
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.I1I((StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new L11I() { // from class: androidx.media3.exoplayer.I丨丨iILI
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.m3127L11I(this.f2770ill, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public void setMuted(final boolean z, final int i) {
        this.stateHandler.updateStateAsync(new L11I() { // from class: androidx.media3.exoplayer.丨丨I丨
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.IL1Iii(this.f3133ill, z, (StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new L11I() { // from class: androidx.media3.exoplayer.il
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.m3131il(this.f2927ill, z, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public void setStreamType(final int i) {
        this.stateHandler.updateStateAsync(new L11I() { // from class: androidx.media3.exoplayer.丨丨LllL
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.ILil(i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new L11I() { // from class: androidx.media3.exoplayer.lILIlI
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.m3125IiL(this.f2947ill, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public void setVolume(final int i, final int i2) {
        this.stateHandler.updateStateAsync(new L11I() { // from class: androidx.media3.exoplayer.LIIIiI
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.m3124IL(i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new L11I() { // from class: androidx.media3.exoplayer.l1ILIl
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return StreamVolumeManager.m3128iILLL1(this.f2944ill, i, i2, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public StreamVolumeManager(Context context, Listener listener, final int i, Looper looper, Looper looper2, Clock clock) {
        this.applicationContext = context.getApplicationContext();
        this.listener = listener;
        BackgroundThreadStateHandler<StreamVolumeState> backgroundThreadStateHandler = new BackgroundThreadStateHandler<>(new StreamVolumeState(i, 0, false, 0, 0), looper, looper2, clock, new BackgroundThreadStateHandler.StateChangeListener() { // from class: androidx.media3.exoplayer.iIL丨
            @Override // androidx.media3.common.util.BackgroundThreadStateHandler.StateChangeListener
            public final void onStateChanged(Object obj, Object obj2) {
                this.f23906IL1Iii.onStreamVolumeStateChanged((StreamVolumeManager.StreamVolumeState) obj, (StreamVolumeManager.StreamVolumeState) obj2);
            }
        });
        this.stateHandler = backgroundThreadStateHandler;
        backgroundThreadStateHandler.runInBackground(new Runnable() { // from class: androidx.media3.exoplayer.LLii1I
            @Override // java.lang.Runnable
            public final void run() {
                StreamVolumeManager.m3129lIiI(this.f2785ill, i);
            }
        });
    }

    public static /* synthetic */ StreamVolumeState IL1Iii(StreamVolumeManager streamVolumeManager, boolean z, StreamVolumeState streamVolumeState) {
        int i;
        streamVolumeManager.getClass();
        int i2 = streamVolumeState.streamType;
        if (streamVolumeState.muted == z) {
            i = streamVolumeState.volume;
        } else if (z) {
            i = 0;
        } else {
            i = streamVolumeManager.volumeBeforeMute;
        }
        return new StreamVolumeState(i2, i, z, streamVolumeState.minVolume, streamVolumeState.maxVolume);
    }

    public static /* synthetic */ StreamVolumeState ILL(StreamVolumeManager streamVolumeManager, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (streamVolumeState.volume >= streamVolumeState.maxVolume) {
            return streamVolumeState;
        }
        ((AudioManager) Assertions.checkNotNull(streamVolumeManager.audioManager)).adjustStreamVolume(streamVolumeState.streamType, 1, i);
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m3125IiL(StreamVolumeManager streamVolumeManager, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (streamVolumeState.streamType == i) {
            return streamVolumeState;
        }
        return streamVolumeManager.generateState(i);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m3128iILLL1(StreamVolumeManager streamVolumeManager, int i, int i2, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (i != streamVolumeState.volume && i >= streamVolumeState.minVolume && i <= streamVolumeState.maxVolume) {
            ((AudioManager) Assertions.checkNotNull(streamVolumeManager.audioManager)).setStreamVolume(streamVolumeState.streamType, i, i2);
            return streamVolumeManager.generateState(streamVolumeState.streamType);
        }
        return streamVolumeState;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m3130lLi1LL(StreamVolumeManager streamVolumeManager, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (streamVolumeState.volume <= streamVolumeState.minVolume) {
            return streamVolumeState;
        }
        ((AudioManager) Assertions.checkNotNull(streamVolumeManager.audioManager)).adjustStreamVolume(streamVolumeState.streamType, -1, i);
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m3131il(StreamVolumeManager streamVolumeManager, boolean z, int i, StreamVolumeState streamVolumeState) {
        int i2;
        streamVolumeManager.getClass();
        if (streamVolumeState.muted == z) {
            return streamVolumeState;
        }
        Assertions.checkNotNull(streamVolumeManager.audioManager);
        AudioManager audioManager = streamVolumeManager.audioManager;
        int i3 = streamVolumeState.streamType;
        if (z) {
            i2 = -100;
        } else {
            i2 = 100;
        }
        audioManager.adjustStreamVolume(i3, i2, i);
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }
}
