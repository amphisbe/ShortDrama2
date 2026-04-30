package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.TimedValueQueue;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.exoplayer2.video.spherical.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class lLi1LL implements VideoFrameMetadataListener, CameraMotionListener {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f6265I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public SurfaceTexture f6267ILLIi;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public byte[] f26352i1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final AtomicBoolean f6271ill = new AtomicBoolean();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final AtomicBoolean f6274 = new AtomicBoolean(true);

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final I1I f6268L11 = new I1I();

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final IL1Iii f6269LlIl = new IL1Iii();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TimedValueQueue f6266IIiI = new TimedValueQueue();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TimedValueQueue f6272lliiI1 = new TimedValueQueue();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final float[] f26351LLL = new float[16];

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final float[] f6270iI1iI = new float[16];

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public volatile int f6273li11 = 0;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f26353iIilII1 = -1;

    public SurfaceTexture I1I() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        GlUtil.checkGlError();
        this.f6268L11.ILil();
        GlUtil.checkGlError();
        this.f6265I1L11L = GlUtil.createExternalTexture();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f6265I1L11L);
        this.f6267ILLIi = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.google.android.exoplayer2.video.spherical.I丨L
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f6237ill.f6271ill.set(true);
            }
        });
        return this.f6267ILLIi;
    }

    public void ILil(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        GlUtil.checkGlError();
        if (this.f6271ill.compareAndSet(true, false)) {
            ((SurfaceTexture) Assertions.checkNotNull(this.f6267ILLIi)).updateTexImage();
            GlUtil.checkGlError();
            if (this.f6274.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f26351LLL, 0);
            }
            long timestamp = this.f6267ILLIi.getTimestamp();
            Long l = (Long) this.f6266IIiI.poll(timestamp);
            if (l != null) {
                this.f6269LlIl.I1I(this.f26351LLL, l.longValue());
            }
            Projection projection = (Projection) this.f6272lliiI1.pollFloor(timestamp);
            if (projection != null) {
                this.f6268L11.m5475IL(projection);
            }
        }
        Matrix.multiplyMM(this.f6270iI1iI, 0, fArr, 0, this.f26351LLL, 0);
        this.f6268L11.IL1Iii(this.f6265I1L11L, this.f6270iI1iI, z);
    }

    public final void Ilil(byte[] bArr, int i, long j) {
        byte[] bArr2 = this.f26352i1;
        int i2 = this.f26353iIilII1;
        this.f26352i1 = bArr;
        if (i == -1) {
            i = this.f6273li11;
        }
        this.f26353iIilII1 = i;
        if (i2 == i && Arrays.equals(bArr2, this.f26352i1)) {
            return;
        }
        byte[] bArr3 = this.f26352i1;
        Projection projectionIL1Iii = bArr3 != null ? ILil.IL1Iii(bArr3, this.f26353iIilII1) : null;
        if (projectionIL1Iii == null || !I1I.I1I(projectionIL1Iii)) {
            projectionIL1Iii = Projection.ILil(this.f26353iIilII1);
        }
        this.f6272lliiI1.add(j, projectionIL1Iii);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m5482IL(int i) {
        this.f6273li11 = i;
    }

    @Override // com.google.android.exoplayer2.video.spherical.CameraMotionListener
    public void onCameraMotion(long j, float[] fArr) {
        this.f6269LlIl.Ilil(j, fArr);
    }

    @Override // com.google.android.exoplayer2.video.spherical.CameraMotionListener
    public void onCameraMotionReset() {
        this.f6266IIiI.clear();
        this.f6269LlIl.m5477IL();
        this.f6274.set(true);
    }

    @Override // com.google.android.exoplayer2.video.VideoFrameMetadataListener
    public void onVideoFrameAboutToBeRendered(long j, long j2, Format format, MediaFormat mediaFormat) {
        this.f6266IIiI.add(j2, Long.valueOf(j));
        Ilil(format.projectionData, format.stereoMode, j2);
    }
}
