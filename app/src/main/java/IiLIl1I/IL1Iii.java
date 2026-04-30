package IiLIl1I;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.Surface;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;
import p200II.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL1Iii implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public GLSurfaceView f268L11;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public I11IIL1.ILil f21419iIilII1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public I11IIL1.IL1Iii f274;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public boolean f271ill = false;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float[] f269LlIl = new float[16];

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float[] f266IIiI = new float[16];

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f272lliiI1 = 0;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f21417LLL = 0;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f270iI1iI = 0;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f265I1L11L = 0;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f267ILLIi = false;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f273li11 = false;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Handler f21418i1 = new Handler();

    /* JADX INFO: renamed from: IiLIl1I.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class RunnableC0010IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Surface f275ill;

        public RunnableC0010IL1Iii(Surface surface) {
            this.f275ill = surface;
        }

        @Override // java.lang.Runnable
        public void run() {
            I11IIL1.IL1Iii iL1Iii = IL1Iii.this.f274;
            if (iL1Iii != null) {
                iL1Iii.onSurfaceAvailable(this.f275ill);
            }
        }
    }

    public class ILil implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f278ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f279;

        public ILil(String str, int i) {
            this.f278ill = str;
            this.f279 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            IL1Iii iL1Iii = IL1Iii.this;
            I11IIL1.ILil iLil = iL1Iii.f21419iIilII1;
            if (iLil != null) {
                iLil.IL1Iii(iL1Iii, this.f278ill + ": glError " + this.f279, this.f279, IL1Iii.this.f273li11);
            }
            IL1Iii.this.f273li11 = false;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract GSYVideoGLView.I1I mo378IL();

    public abstract void LlLI1(lLi1LL lli1ll, boolean z);

    public abstract void iIi1();

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public abstract void mo383lIiI(GSYVideoGLView.I1I i1i);

    public void ILL(int i) {
        this.f21417LLL = i;
    }

    public Bitmap ILil(int i, int i2, int i3, int i4, GL10 gl10) {
        int i5 = i3 * i4;
        int[] iArr = new int[i5];
        int[] iArr2 = new int[i5];
        IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
        intBufferWrap.position(0);
        try {
            gl10.glReadPixels(i, i2, i3, i4, 6408, 5121, intBufferWrap);
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = i6 * i3;
                int i8 = ((i4 - i6) - 1) * i3;
                for (int i9 = 0; i9 < i3; i9++) {
                    int i10 = iArr[i7 + i9];
                    iArr2[i8 + i9] = (i10 & (-16711936)) | ((i10 << 16) & 16711680) | ((i10 >> 16) & 255);
                }
            }
            return this.f271ill ? Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.RGB_565);
        } catch (GLException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m377ILl(I11IIL1.IL1Iii iL1Iii) {
        this.f274 = iL1Iii;
    }

    public float[] Ilil() {
        return this.f269LlIl;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m379IiL(Surface surface) {
        this.f21418i1.post(new RunnableC0010IL1Iii(surface));
    }

    public void Lil(I11IIL1.ILil iLil) {
        this.f21419iIilII1 = iLil;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m380Ll1(int i) {
        this.f272lliiI1 = i;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m381L11I(int i) {
        this.f265I1L11L = i;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m384lIlii(GLSurfaceView gLSurfaceView) {
        this.f268L11 = gLSurfaceView;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m385llL1ii(float[] fArr) {
        this.f269LlIl = fArr;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m386lLi1LL() {
        int i = this.f272lliiI1;
        if (i == 0 || this.f21417LLL == 0) {
            return;
        }
        Matrix.scaleM(this.f269LlIl, 0, i / this.f268L11.getWidth(), this.f21417LLL / this.f268L11.getHeight(), 1.0f);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m387il(int i) {
        this.f270iI1iI = i;
    }

    public int I1I(String str, String str2) {
        int iM382iILLL1;
        int iM382iILLL12 = m382iILLL1(35633, str);
        if (iM382iILLL12 == 0 || (iM382iILLL1 = m382iILLL1(35632, str2)) == 0) {
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram != 0) {
            GLES20.glAttachShader(iGlCreateProgram, iM382iILLL12);
            IL1Iii("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iM382iILLL1);
            IL1Iii("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                p050LL111l.ILil.IL1Iii("Could not link program: ");
                p050LL111l.ILil.IL1Iii(GLES20.glGetProgramInfoLog(iGlCreateProgram));
                GLES20.glDeleteProgram(iGlCreateProgram);
                return 0;
            }
        }
        return iGlCreateProgram;
    }

    public void IL1Iii(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            p050LL111l.ILil.IL1Iii(str + ": glError " + iGlGetError);
            this.f21418i1.post(new ILil(str, iGlGetError));
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m382iILLL1(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] == 0) {
                p050LL111l.ILil.IL1Iii("Could not compile shader " + i + ":");
                p050LL111l.ILil.IL1Iii(GLES20.glGetShaderInfoLog(iGlCreateShader));
                GLES20.glDeleteShader(iGlCreateShader);
                return 0;
            }
        }
        return iGlCreateShader;
    }
}
