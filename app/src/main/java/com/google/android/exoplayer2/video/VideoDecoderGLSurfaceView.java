package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.work.Data;
import com.google.android.exoplayer2.decoder.VideoDecoderOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements VideoDecoderOutputBufferRenderer {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final /* synthetic */ int f6200ill = 0;
    private final IL1Iii renderer;

    public static final class IL1Iii implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public int f6204I1L11L;

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public VideoDecoderOutputBuffer f6206ILLIi;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public GlUtil.Program f6209iI1iI;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final GLSurfaceView f6210ill;

        /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
        public static final float[] f6203li11 = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
        public static final float[] f26328iIilII1 = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: i1, reason: collision with root package name */
        public static final float[] f26327i1 = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
        public static final String[] f6202ili11 = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
        public static final FloatBuffer f6201LIl = GlUtil.createBuffer(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int[] f6212 = new int[3];

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final int[] f6207L11 = new int[3];

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final int[] f6208LlIl = new int[3];

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final int[] f6205IIiI = new int[3];

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final AtomicReference f6211lliiI1 = new AtomicReference();

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final FloatBuffer[] f26329LLL = new FloatBuffer[3];

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
        }

        public void IL1Iii(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = (VideoDecoderOutputBuffer) this.f6211lliiI1.getAndSet(videoDecoderOutputBuffer);
            if (videoDecoderOutputBuffer2 != null) {
                videoDecoderOutputBuffer2.release();
            }
            this.f6210ill.requestRender();
        }

        public final void ILil() {
            GLES20.glGenTextures(3, this.f6212, 0);
            for (int i = 0; i < 3; i++) {
                GLES20.glUniform1i(this.f6209iI1iI.getUniformLocation(f6202ili11[i]), i);
                GLES20.glActiveTexture(33984 + i);
                GLES20.glBindTexture(3553, this.f6212[i]);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
            }
            GlUtil.checkGlError();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) this.f6211lliiI1.getAndSet(null);
            if (videoDecoderOutputBuffer == null && this.f6206ILLIi == null) {
                return;
            }
            if (videoDecoderOutputBuffer != null) {
                VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = this.f6206ILLIi;
                if (videoDecoderOutputBuffer2 != null) {
                    videoDecoderOutputBuffer2.release();
                }
                this.f6206ILLIi = videoDecoderOutputBuffer;
            }
            VideoDecoderOutputBuffer videoDecoderOutputBuffer3 = (VideoDecoderOutputBuffer) Assertions.checkNotNull(this.f6206ILLIi);
            float[] fArr = f26328iIilII1;
            int i = videoDecoderOutputBuffer3.colorspace;
            if (i == 1) {
                fArr = f6203li11;
            } else if (i == 3) {
                fArr = f26327i1;
            }
            GLES20.glUniformMatrix3fv(this.f6204I1L11L, 1, false, fArr, 0);
            int[] iArr = (int[]) Assertions.checkNotNull(videoDecoderOutputBuffer3.yuvStrides);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) Assertions.checkNotNull(videoDecoderOutputBuffer3.yuvPlanes);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = videoDecoderOutputBuffer3.height;
                if (i2 != 0) {
                    i3 = (i3 + 1) / 2;
                }
                int i4 = i3;
                GLES20.glActiveTexture(33984 + i2);
                GLES20.glBindTexture(3553, this.f6212[i2]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i2], i4, 0, 6409, 5121, byteBufferArr[i2]);
            }
            int i5 = videoDecoderOutputBuffer3.width;
            int i6 = (i5 + 1) / 2;
            int[] iArr2 = {i5, i6, i6};
            for (int i7 = 0; i7 < 3; i7++) {
                if (this.f6208LlIl[i7] != iArr2[i7] || this.f6205IIiI[i7] != iArr[i7]) {
                    Assertions.checkState(iArr[i7] != 0);
                    float f = iArr2[i7] / iArr[i7];
                    this.f26329LLL[i7] = GlUtil.createBuffer(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f, 0.0f, f, 1.0f});
                    GLES20.glVertexAttribPointer(this.f6207L11[i7], 2, 5126, false, 0, (Buffer) this.f26329LLL[i7]);
                    this.f6208LlIl[i7] = iArr2[i7];
                    this.f6205IIiI[i7] = iArr[i7];
                }
            }
            GLES20.glClear(16384);
            GLES20.glDrawArrays(5, 0, 4);
            GlUtil.checkGlError();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            GlUtil.Program program = new GlUtil.Program("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.f6209iI1iI = program;
            program.use();
            int attribLocation = this.f6209iI1iI.getAttribLocation("in_pos");
            GLES20.glEnableVertexAttribArray(attribLocation);
            GLES20.glVertexAttribPointer(attribLocation, 2, 5126, false, 0, (Buffer) f6201LIl);
            this.f6207L11[0] = this.f6209iI1iI.getAttribLocation("in_tc_y");
            GLES20.glEnableVertexAttribArray(this.f6207L11[0]);
            this.f6207L11[1] = this.f6209iI1iI.getAttribLocation("in_tc_u");
            GLES20.glEnableVertexAttribArray(this.f6207L11[1]);
            this.f6207L11[2] = this.f6209iI1iI.getAttribLocation("in_tc_v");
            GLES20.glEnableVertexAttribArray(this.f6207L11[2]);
            GlUtil.checkGlError();
            this.f6204I1L11L = this.f6209iI1iI.getUniformLocation("mColorConversion");
            GlUtil.checkGlError();
            ILil();
            GlUtil.checkGlError();
        }

        public IL1Iii(GLSurfaceView gLSurfaceView) {
            this.f6210ill = gLSurfaceView;
            for (int i = 0; i < 3; i++) {
                int[] iArr = this.f6208LlIl;
                this.f6205IIiI[i] = -1;
                iArr[i] = -1;
            }
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.google.android.exoplayer", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Deprecated
    public VideoDecoderOutputBufferRenderer getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public VideoDecoderGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        IL1Iii iL1Iii = new IL1Iii(this);
        this.renderer = iL1Iii;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(iL1Iii);
        setRenderMode(0);
    }

    @Override // com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer
    public void setOutputBuffer(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        this.renderer.IL1Iii(videoDecoderOutputBuffer);
    }
}
