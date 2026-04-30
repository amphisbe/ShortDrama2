package com.google.android.exoplayer2.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Consumer;
import com.google.android.exoplayer2.util.CopyOnWriteMultiset;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public ExoMediaDrm.ProvisionRequest f25615I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public byte[] f25616I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ProvisioningManager f25617I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f25618IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final MediaDrmCallback f25619ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ExoMediaDrm f25620ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f5248ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f25621Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ReferenceCountListener f5249IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final HashMap f5250IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f25622Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public HandlerThread f25623LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final UUID f5251Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final CopyOnWriteMultiset f5252L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public DrmSession.DrmSessionException f25624iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public byte[] f25625iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f5253iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final I1I f5254lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public CryptoConfig f5255lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public IL1Iii f5256llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f5257lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f5258il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public ExoMediaDrm.KeyRequest f5259lL;

    public class I1I extends Handler {
        public I1I(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                DefaultDrmSession.this.m4886lIlii(obj, obj2);
            } else {
                if (i != 1) {
                    return;
                }
                DefaultDrmSession.this.m4882Ll1(obj, obj2);
            }
        }
    }

    public class IL1Iii extends Handler {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f25627IL1Iii;

        public synchronized void I1I() {
            removeCallbacksAndMessages(null);
            this.f25627IL1Iii = true;
        }

        public IL1Iii(Looper looper) {
            super(looper);
        }

        public final boolean IL1Iii(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            ILil iLil = (ILil) message.obj;
            if (!iLil.f25631ILil) {
                return false;
            }
            int i = iLil.f25632Ilil + 1;
            iLil.f25632Ilil = i;
            if (i > DefaultDrmSession.this.f5258il.getMinimumLoadableRetryCount(3)) {
                return false;
            }
            long retryDelayMsFor = DefaultDrmSession.this.f5258il.getRetryDelayMsFor(new LoadErrorHandlingPolicy.LoadErrorInfo(new LoadEventInfo(iLil.f25630IL1Iii, mediaDrmCallbackException.dataSpec, mediaDrmCallbackException.uriAfterRedirects, mediaDrmCallbackException.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - iLil.f25629I1I, mediaDrmCallbackException.bytesLoaded), new MediaLoadData(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), iLil.f25632Ilil));
            if (retryDelayMsFor == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f25627IL1Iii) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), retryDelayMsFor);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void ILil(int i, Object obj, boolean z) {
            obtainMessage(i, new ILil(LoadEventInfo.getNewId(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objExecuteProvisionRequest;
            ILil iLil = (ILil) message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                    objExecuteProvisionRequest = defaultDrmSession.f25619ILL.executeProvisionRequest(defaultDrmSession.f5251Ll1, (ExoMediaDrm.ProvisionRequest) iLil.f5260IL);
                } else {
                    if (i != 1) {
                        throw new RuntimeException();
                    }
                    DefaultDrmSession defaultDrmSession2 = DefaultDrmSession.this;
                    objExecuteProvisionRequest = defaultDrmSession2.f25619ILL.executeKeyRequest(defaultDrmSession2.f5251Ll1, (ExoMediaDrm.KeyRequest) iLil.f5260IL);
                }
            } catch (MediaDrmCallbackException e) {
                boolean zIL1Iii = IL1Iii(message, e);
                objExecuteProvisionRequest = e;
                if (zIL1Iii) {
                    return;
                }
            } catch (Exception e2) {
                Log.w("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                objExecuteProvisionRequest = e2;
            }
            DefaultDrmSession.this.f5258il.onLoadTaskConcluded(iLil.f25630IL1Iii);
            synchronized (this) {
                try {
                    if (!this.f25627IL1Iii) {
                        DefaultDrmSession.this.f5254lIiI.obtainMessage(message.what, Pair.create(iLil.f5260IL, objExecuteProvisionRequest)).sendToTarget();
                    }
                } finally {
                }
            }
        }
    }

    public interface ProvisioningManager {
        void onProvisionCompleted();

        void onProvisionError(Exception exc, boolean z);

        void provisionRequired(DefaultDrmSession defaultDrmSession);
    }

    public interface ReferenceCountListener {
        void onReferenceCountDecremented(DefaultDrmSession defaultDrmSession, int i);

        void onReferenceCountIncremented(DefaultDrmSession defaultDrmSession, int i);
    }

    public void Lil(int i) {
        if (i != 2) {
            return;
        }
        m4880ILl();
    }

    public final void iIlLiL(byte[] bArr, int i, boolean z) {
        try {
            this.f5259lL = this.f25620ILil.getKeyRequest(bArr, this.f25618IL1Iii, i, this.f5250IiL);
            ((IL1Iii) Util.castNonNull(this.f5256llL1ii)).ILil(1, Assertions.checkNotNull(this.f5259lL), z);
        } catch (Exception e) {
            m4885lIiI(e, true);
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final boolean m4890lL() {
        try {
            this.f25620ILil.restoreKeys(this.f25625iIlLiL, this.f25616I11li1);
            return true;
        } catch (Exception e) {
            ILL(e, 1);
            return false;
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final long f25629I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final long f25630IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean f25631ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f25632Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Object f5260IL;

        public ILil(long j, boolean z, long j2, Object obj) {
            this.f25630IL1Iii = j;
            this.f25631ILil = z;
            this.f25629I1I = j2;
            this.f5260IL = obj;
        }
    }

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(@Nullable Throwable th) {
            super(th);
        }
    }

    public void I11li1() {
        this.f25615I11L = this.f25620ILil.getProvisionRequest();
        ((IL1Iii) Util.castNonNull(this.f5256llL1ii)).ILil(0, Assertions.checkNotNull(this.f25615I11L), true);
    }

    public final void ILL(final Exception exc, int i) {
        this.f25624iIi1 = new DrmSession.DrmSessionException(exc, DrmUtil.getErrorCodeForMediaDrmException(exc, i));
        Log.e("DefaultDrmSession", "DRM session error", exc);
        m4888lLi1LL(new Consumer() { // from class: com.google.android.exoplayer2.drm.I丨L
            @Override // com.google.android.exoplayer2.util.Consumer
            public final void accept(Object obj) {
                ((DrmSessionEventListener.EventDispatcher) obj).drmSessionManagerError(exc);
            }
        });
        if (this.f5248ILl != 4) {
            this.f5248ILl = 1;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m4880ILl() {
        if (this.f25621Ilil == 0 && this.f5248ILl == 4) {
            Util.castNonNull(this.f25625iIlLiL);
            m4884iILLL1(false);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final long m4881IiL() {
        if (!C.WIDEVINE_UUID.equals(this.f5251Ll1)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) Assertions.checkNotNull(WidevineUtil.getLicenseDurationRemainingSec(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m4882Ll1(Object obj, Object obj2) {
        if (obj == this.f5259lL && m4889il()) {
            this.f5259lL = null;
            if (obj2 instanceof Exception) {
                m4885lIiI((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f25621Ilil == 3) {
                    this.f25620ILil.provideKeyResponse((byte[]) Util.castNonNull(this.f25616I11li1), bArr);
                    m4888lLi1LL(new Consumer() { // from class: com.google.android.exoplayer2.drm.l丨Li1LL
                        @Override // com.google.android.exoplayer2.util.Consumer
                        public final void accept(Object obj3) {
                            ((DrmSessionEventListener.EventDispatcher) obj3).drmKeysRemoved();
                        }
                    });
                    return;
                }
                byte[] bArrProvideKeyResponse = this.f25620ILil.provideKeyResponse(this.f25625iIlLiL, bArr);
                int i = this.f25621Ilil;
                if ((i == 2 || (i == 0 && this.f25616I11li1 != null)) && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    this.f25616I11li1 = bArrProvideKeyResponse;
                }
                this.f5248ILl = 4;
                m4888lLi1LL(new Consumer() { // from class: com.google.android.exoplayer2.drm.iI丨LLL1
                    @Override // com.google.android.exoplayer2.util.Consumer
                    public final void accept(Object obj3) {
                        ((DrmSessionEventListener.EventDispatcher) obj3).drmKeysLoaded();
                    }
                });
            } catch (Exception e) {
                m4885lIiI(e, true);
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m4883L11I(byte[] bArr) {
        return Arrays.equals(this.f25625iIlLiL, bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void acquire(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        int i = this.f25622Lil;
        if (i < 0) {
            StringBuilder sb = new StringBuilder(51);
            sb.append("Session reference count less than zero: ");
            sb.append(i);
            Log.e("DefaultDrmSession", sb.toString());
            this.f25622Lil = 0;
        }
        if (eventDispatcher != null) {
            this.f5252L11I.add(eventDispatcher);
        }
        int i2 = this.f25622Lil + 1;
        this.f25622Lil = i2;
        if (i2 == 1) {
            Assertions.checkState(this.f5248ILl == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f25623LlLI1 = handlerThread;
            handlerThread.start();
            this.f5256llL1ii = new IL1Iii(this.f25623LlLI1.getLooper());
            if (iIi1()) {
                m4884iILLL1(true);
            }
        } else if (eventDispatcher != null && m4889il() && this.f5252L11I.count(eventDispatcher) == 1) {
            eventDispatcher.drmSessionAcquired(this.f5248ILl);
        }
        this.f5249IL.onReferenceCountIncremented(this, this.f25622Lil);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final CryptoConfig getCryptoConfig() {
        return this.f5255lIlii;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final DrmSession.DrmSessionException getError() {
        if (this.f5248ILl == 1) {
            return this.f25624iIi1;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public byte[] getOfflineLicenseKeySetId() {
        return this.f25616I11li1;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final UUID getSchemeUuid() {
        return this.f5251Ll1;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        return this.f5248ILl;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m4884iILLL1(boolean z) {
        if (this.f5253iILLL1) {
            return;
        }
        byte[] bArr = (byte[]) Util.castNonNull(this.f25625iIlLiL);
        int i = this.f25621Ilil;
        if (i != 0 && i != 1) {
            if (i == 2) {
                if (this.f25616I11li1 == null || m4890lL()) {
                    iIlLiL(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            Assertions.checkNotNull(this.f25616I11li1);
            Assertions.checkNotNull(this.f25625iIlLiL);
            iIlLiL(this.f25616I11li1, 3, z);
            return;
        }
        if (this.f25616I11li1 == null) {
            iIlLiL(bArr, 1, z);
            return;
        }
        if (this.f5248ILl == 4 || m4890lL()) {
            long jM4881IiL = m4881IiL();
            if (this.f25621Ilil != 0 || jM4881IiL > 60) {
                if (jM4881IiL <= 0) {
                    ILL(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f5248ILl = 4;
                    m4888lLi1LL(new Consumer() { // from class: com.google.android.exoplayer2.drm.I1I
                        @Override // com.google.android.exoplayer2.util.Consumer
                        public final void accept(Object obj) {
                            ((DrmSessionEventListener.EventDispatcher) obj).drmKeysRestored();
                        }
                    });
                    return;
                }
            }
            StringBuilder sb = new StringBuilder(88);
            sb.append("Offline license has expired or will expire soon. Remaining seconds: ");
            sb.append(jM4881IiL);
            Log.d("DefaultDrmSession", sb.toString());
            iIlLiL(bArr, 2, z);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m4885lIiI(Exception exc, boolean z) {
        if (exc instanceof NotProvisionedException) {
            this.f25617I1I.provisionRequired(this);
        } else {
            ILL(exc, z ? 1 : 2);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m4886lIlii(Object obj, Object obj2) {
        if (obj == this.f25615I11L) {
            if (this.f5248ILl == 2 || m4889il()) {
                this.f25615I11L = null;
                if (obj2 instanceof Exception) {
                    this.f25617I1I.onProvisionError((Exception) obj2, false);
                    return;
                }
                try {
                    this.f25620ILil.provideProvisionResponse((byte[]) obj2);
                    this.f25617I1I.onProvisionCompleted();
                } catch (Exception e) {
                    this.f25617I1I.onProvisionError(e, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m4887llL1ii(Exception exc, boolean z) {
        ILL(exc, z ? 1 : 3);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m4888lLi1LL(Consumer consumer) {
        Iterator it = this.f5252L11I.elementSet().iterator();
        while (it.hasNext()) {
            consumer.accept((DrmSessionEventListener.EventDispatcher) it.next());
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
        return this.f5257lLi1LL;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public Map queryKeyStatus() {
        byte[] bArr = this.f25625iIlLiL;
        if (bArr == null) {
            return null;
        }
        return this.f25620ILil.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void release(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        int i = this.f25622Lil;
        if (i <= 0) {
            Log.e("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.f25622Lil = i2;
        if (i2 == 0) {
            this.f5248ILl = 0;
            ((I1I) Util.castNonNull(this.f5254lIiI)).removeCallbacksAndMessages(null);
            ((IL1Iii) Util.castNonNull(this.f5256llL1ii)).I1I();
            this.f5256llL1ii = null;
            ((HandlerThread) Util.castNonNull(this.f25623LlLI1)).quit();
            this.f25623LlLI1 = null;
            this.f5255lIlii = null;
            this.f25624iIi1 = null;
            this.f5259lL = null;
            this.f25615I11L = null;
            byte[] bArr = this.f25625iIlLiL;
            if (bArr != null) {
                this.f25620ILil.closeSession(bArr);
                this.f25625iIlLiL = null;
            }
        }
        if (eventDispatcher != null) {
            this.f5252L11I.remove(eventDispatcher);
            if (this.f5252L11I.count(eventDispatcher) == 0) {
                eventDispatcher.drmSessionReleased();
            }
        }
        this.f5249IL.onReferenceCountDecremented(this, this.f25622Lil);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean requiresSecureDecoder(String str) {
        return this.f25620ILil.requiresSecureDecoder((byte[]) Assertions.checkStateNotNull(this.f25625iIlLiL), str);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean m4889il() {
        int i = this.f5248ILl;
        return i == 3 || i == 4;
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm exoMediaDrm, ProvisioningManager provisioningManager, ReferenceCountListener referenceCountListener, List list, int i, boolean z, boolean z2, byte[] bArr, HashMap map, MediaDrmCallback mediaDrmCallback, Looper looper, LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        if (i == 1 || i == 3) {
            Assertions.checkNotNull(bArr);
        }
        this.f5251Ll1 = uuid;
        this.f25617I1I = provisioningManager;
        this.f5249IL = referenceCountListener;
        this.f25620ILil = exoMediaDrm;
        this.f25621Ilil = i;
        this.f5257lLi1LL = z;
        this.f5253iILLL1 = z2;
        if (bArr != null) {
            this.f25616I11li1 = bArr;
            this.f25618IL1Iii = null;
        } else {
            this.f25618IL1Iii = Collections.unmodifiableList((List) Assertions.checkNotNull(list));
        }
        this.f5250IiL = map;
        this.f25619ILL = mediaDrmCallback;
        this.f5252L11I = new CopyOnWriteMultiset();
        this.f5258il = loadErrorHandlingPolicy;
        this.f5248ILl = 2;
        this.f5254lIiI = new I1I(looper);
    }

    public void LlLI1() {
        if (iIi1()) {
            m4884iILLL1(true);
        }
    }

    public final boolean iIi1() {
        if (m4889il()) {
            return true;
        }
        try {
            byte[] bArrOpenSession = this.f25620ILil.openSession();
            this.f25625iIlLiL = bArrOpenSession;
            this.f5255lIlii = this.f25620ILil.createCryptoConfig(bArrOpenSession);
            final int i = 3;
            this.f5248ILl = 3;
            m4888lLi1LL(new Consumer() { // from class: com.google.android.exoplayer2.drm.ILil
                @Override // com.google.android.exoplayer2.util.Consumer
                public final void accept(Object obj) {
                    ((DrmSessionEventListener.EventDispatcher) obj).drmSessionAcquired(i);
                }
            });
            Assertions.checkNotNull(this.f25625iIlLiL);
            return true;
        } catch (NotProvisionedException unused) {
            this.f25617I1I.provisionRequired(this);
            return false;
        } catch (Exception e) {
            ILL(e, 1);
            return false;
        }
    }
}
