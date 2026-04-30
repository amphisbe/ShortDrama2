package IiLIl1I;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import androidx.media3.common.C;
import androidx.work.Data;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p200II.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil extends IL1Iii {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f21420I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public lLi1LL f21421I1IILIIL;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public int f280I;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f21423iI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f283iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f284iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final float[] f285ili11;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public SurfaceTexture f21425l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public FloatBuffer f21426lL;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final String f281LIl = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int[] f282LlLiLL = new int[2];

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f286i11i = false;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public boolean f21422L1iI1 = false;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public GSYVideoGLView.I1I f21424ill1LI1l = new p1931L1il.IL1Iii();

    @Override // IiLIl1I.IL1Iii
    public void iIi1() {
        this.f21422L1iI1 = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            try {
                if (this.f286i11i) {
                    this.f21425l1Lll.updateTexImage();
                    this.f21425l1Lll.getTransformMatrix(this.f266IIiI);
                    this.f286i11i = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        I11L();
        iIlLiL();
        llliI();
        m389l(gl10);
        GLES20.glFinish();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f286i11i = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    public void I11L() {
        if (this.f267ILLIi) {
            this.f21423iI = I1I(m388lL(), I11li1());
            this.f267ILLIi = false;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f21423iI);
        IL1Iii("glUseProgram");
    }

    public String I11li1() {
        return this.f21424ill1LI1l.IL1Iii(this.f268L11);
    }

    @Override // IiLIl1I.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public GSYVideoGLView.I1I mo378IL() {
        return this.f21424ill1LI1l;
    }

    @Override // IiLIl1I.IL1Iii
    public void LlLI1(lLi1LL lli1ll, boolean z) {
        this.f21421I1IILIIL = lli1ll;
        this.f271ill = z;
    }

    @Override // IiLIl1I.IL1Iii
    /* JADX INFO: renamed from: lIi丨I */
    public void mo383lIiI(GSYVideoGLView.I1I i1i) {
        if (i1i != null) {
            this.f21424ill1LI1l = i1i;
        }
        this.f267ILLIi = true;
        this.f273li11 = true;
    }

    public void llliI() {
        this.f21426lL.position(0);
        GLES20.glVertexAttribPointer(this.f283iILilI, 3, 5126, false, 20, (Buffer) this.f21426lL);
        IL1Iii("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f283iILilI);
        IL1Iii("glEnableVertexAttribArray maPositionHandle");
        this.f21426lL.position(3);
        GLES20.glVertexAttribPointer(this.f21420I1, 3, 5126, false, 20, (Buffer) this.f21426lL);
        IL1Iii("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f21420I1);
        IL1Iii("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f280I, 1, false, this.f269LlIl, 0);
        GLES20.glUniformMatrix4fv(this.f284iiIIi11, 1, false, this.f266IIiI, 0);
        GLES20.glDrawArrays(5, 0, 4);
        IL1Iii("glDrawArrays");
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public String m388lL() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m389l(GL10 gl10) {
        if (this.f21422L1iI1) {
            this.f21422L1iI1 = false;
            if (this.f21421I1IILIIL != null) {
                this.f21421I1IILIIL.IL1Iii(ILil(0, 0, this.f268L11.getWidth(), this.f268L11.getHeight(), gl10));
            }
        }
    }

    public ILil() {
        float[] fArr = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        this.f285ili11 = fArr;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f21426lL = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr).position(0);
        Matrix.setIdentityM(this.f266IIiI, 0);
        Matrix.setIdentityM(this.f269LlIl, 0);
    }

    public void iIlLiL() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f282LlLiLL[0]);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int iI1I = I1I(m388lL(), I11li1());
        this.f21423iI = iI1I;
        if (iI1I == 0) {
            return;
        }
        this.f283iILilI = GLES20.glGetAttribLocation(iI1I, "aPosition");
        IL1Iii("glGetAttribLocation aPosition");
        if (this.f283iILilI != -1) {
            this.f21420I1 = GLES20.glGetAttribLocation(this.f21423iI, "aTextureCoord");
            IL1Iii("glGetAttribLocation aTextureCoord");
            if (this.f21420I1 != -1) {
                this.f280I = GLES20.glGetUniformLocation(this.f21423iI, "uMVPMatrix");
                IL1Iii("glGetUniformLocation uMVPMatrix");
                if (this.f280I != -1) {
                    this.f284iiIIi11 = GLES20.glGetUniformLocation(this.f21423iI, "uSTMatrix");
                    IL1Iii("glGetUniformLocation uSTMatrix");
                    if (this.f284iiIIi11 != -1) {
                        GLES20.glGenTextures(2, this.f282LlLiLL, 0);
                        GLES20.glBindTexture(36197, this.f282LlLiLL[0]);
                        IL1Iii("glBindTexture mTextureID");
                        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
                        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
                        GLES20.glTexParameteri(3553, 10242, 33071);
                        GLES20.glTexParameteri(3553, 10243, 33071);
                        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f282LlLiLL[0]);
                        this.f21425l1Lll = surfaceTexture;
                        surfaceTexture.setOnFrameAvailableListener(this);
                        m379IiL(new Surface(this.f21425l1Lll));
                        return;
                    }
                    throw new RuntimeException("Could not get attrib location for uSTMatrix");
                }
                throw new RuntimeException("Could not get attrib location for uMVPMatrix");
            }
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        throw new RuntimeException("Could not get attrib location for aPosition");
    }
}
