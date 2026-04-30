package IlILI;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: IlILI.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class llL1ii extends lIiI {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f21736I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Format f558I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public EGLDisplay f559ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f560I;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public Surface f561LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final DecoderInputBuffer f21737LLL;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public volatile boolean f562LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f21738i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public I1I f21739iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final float[] f563iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public EGLSurface f21740iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public I1I f564iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public GlUtil.Uniform f565iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public SurfaceTexture f566ili11;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final Context f567lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public EGLContext f568li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f569i11i;

    static {
        GlUtil.glAssertionsEnabled = true;
    }

    public llL1ii(Context context, com.google.android.exoplayer2.transformer.IL1Iii iL1Iii, C1194ILl c1194ILl, C1195il c1195il) {
        super(2, iL1Iii, c1194ILl, c1195il);
        this.f567lliiI1 = context;
        this.f21737LLL = new DecoderInputBuffer(2);
        this.f563iI1iI = new float[16];
        this.f21738i1 = -1;
    }

    private boolean ILil() throws ExoPlaybackException {
        if (this.f21739iI != null && this.f566ili11 != null) {
            return true;
        }
        Assertions.checkState(this.f21738i1 != -1);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f21738i1);
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: IlILI.LlLI1
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f542ill.f562LlLiLL = true;
            }
        });
        Surface surface = new Surface(surfaceTexture);
        this.f561LIl = surface;
        try {
            this.f21739iI = I1I.I1I(this.f558I1L11L, surface);
            this.f566ili11 = surfaceTexture;
            return true;
        } catch (IOException e) {
            throw createRendererException(e, this.f558I1L11L, 4001);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    private boolean m982IiL(I1I i1i) {
        if (!this.f21736I1) {
            Format formatM973il = i1i.m973il();
            if (formatM973il == null) {
                return false;
            }
            this.f21736I1 = true;
            this.f556ill.IL1Iii(formatM973il);
        }
        if (i1i.ILL()) {
            this.f556ill.I1I(getTrackType());
            this.f569i11i = true;
            return false;
        }
        ByteBuffer byteBufferM966IiL = i1i.m966IiL();
        if (byteBufferM966IiL == null) {
            return false;
        }
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) Assertions.checkNotNull(i1i.m968L11I());
        if (!this.f556ill.m5388IiL(getTrackType(), byteBufferM966IiL, (bufferInfo.flags & 1) > 0, bufferInfo.presentationTimeUs)) {
            return false;
        }
        i1i.m972llL1ii();
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    private boolean m983lLi1LL(I1I i1i) {
        if (!i1i.m970lIiI(this.f21737LLL)) {
            return false;
        }
        this.f21737LLL.clear();
        int source = readSource(getFormatHolder(), this.f21737LLL, 0);
        if (source == -5) {
            throw new IllegalStateException("Format changes are not supported.");
        }
        if (source != -4) {
            return false;
        }
        this.f557.IL1Iii(getTrackType(), this.f21737LLL.timeUs);
        DecoderInputBuffer decoderInputBuffer = this.f21737LLL;
        decoderInputBuffer.timeUs -= this.f553IIiI;
        ((ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.data)).flip();
        i1i.Lil(this.f21737LLL);
        return !this.f21737LLL.isEndOfStream();
    }

    public final void I1I() throws ExoPlaybackException {
        if (this.f564iILilI != null) {
            return;
        }
        try {
            Format.Builder height = new Format.Builder().setWidth(this.f558I1L11L.width).setHeight(this.f558I1L11L.height);
            String str = this.f554L11.f579lLi1LL;
            if (str == null) {
                str = this.f558I1L11L.sampleMimeType;
            }
            this.f564iILilI = I1I.m963IL(height.setSampleMimeType(str).build(), ImmutableMap.of());
        } catch (IOException e) {
            throw createRendererException(e, this.f558I1L11L, 4001);
        }
    }

    public final void Ilil() {
        if (this.f559ILLIi == null || this.f21740iIilII1 == null || this.f565iiIIi11 == null) {
            I1I i1i = this.f564iILilI;
            EGLDisplay eGLDisplayCreateEglDisplay = GlUtil.createEglDisplay();
            try {
                EGLContext eGLContextCreateEglContext = GlUtil.createEglContext(eGLDisplayCreateEglDisplay);
                this.f568li11 = eGLContextCreateEglContext;
                EGLSurface eglSurface = GlUtil.getEglSurface(eGLDisplayCreateEglDisplay, Assertions.checkNotNull(i1i.m969iILLL1()));
                Format format = this.f558I1L11L;
                GlUtil.focusSurface(eGLDisplayCreateEglDisplay, eGLContextCreateEglContext, eglSurface, format.width, format.height);
                this.f21738i1 = GlUtil.createExternalTexture();
                try {
                    GlUtil.Program program = new GlUtil.Program(this.f567lliiI1, "shaders/blit_vertex_shader.glsl", "shaders/copy_external_fragment_shader.glsl");
                    program.use();
                    GlUtil.Attribute[] attributes = program.getAttributes();
                    Assertions.checkState(attributes.length == 2, "Expected program to have two vertex attributes.");
                    for (GlUtil.Attribute attribute : attributes) {
                        if (attribute.name.equals("a_position")) {
                            attribute.setBuffer(new float[]{-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f}, 4);
                        } else {
                            if (!attribute.name.equals("a_texcoord")) {
                                throw new IllegalStateException("Unexpected attribute name.");
                            }
                            attribute.setBuffer(new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f}, 4);
                        }
                        attribute.bind();
                    }
                    GlUtil.Uniform[] uniforms = program.getUniforms();
                    Assertions.checkState(uniforms.length == 2, "Expected program to have two uniforms.");
                    for (GlUtil.Uniform uniform : uniforms) {
                        if (uniform.name.equals("tex_sampler")) {
                            uniform.setSamplerTexId(this.f21738i1, 0);
                            uniform.bind();
                        } else {
                            if (!uniform.name.equals("tex_transform")) {
                                throw new IllegalStateException("Unexpected uniform name.");
                            }
                            this.f565iiIIi11 = uniform;
                        }
                    }
                    Assertions.checkNotNull(this.f565iiIIi11);
                    this.f559ILLIi = eGLDisplayCreateEglDisplay;
                    this.f21740iIilII1 = eglSurface;
                } catch (IOException e) {
                    throw new IllegalStateException(e);
                }
            } catch (GlUtil.UnsupportedEglVersionException e2) {
                throw new IllegalStateException("EGL version is unsupported", e2);
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m984IL() {
        if (this.f558I1L11L != null) {
            return true;
        }
        FormatHolder formatHolder = getFormatHolder();
        if (readSource(formatHolder, this.f21737LLL, 2) != -5) {
            return false;
        }
        this.f558I1L11L = (Format) Assertions.checkNotNull(formatHolder.format);
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "TransformerTranscodingVideoRenderer";
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.f569i11i;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onReset() {
        this.f21737LLL.clear();
        this.f21737LLL.data = null;
        GlUtil.destroyEglContext(this.f559ILLIi, this.f568li11);
        this.f559ILLIi = null;
        this.f568li11 = null;
        this.f21740iIilII1 = null;
        int i = this.f21738i1;
        if (i != -1) {
            GlUtil.deleteTexture(i);
        }
        SurfaceTexture surfaceTexture = this.f566ili11;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f566ili11 = null;
        }
        Surface surface = this.f561LIl;
        if (surface != null) {
            surface.release();
            this.f561LIl = null;
        }
        I1I i1i = this.f21739iI;
        if (i1i != null) {
            i1i.LlLI1();
            this.f21739iI = null;
        }
        this.f562LlLiLL = false;
        this.f560I = false;
        this.f565iiIIi11 = null;
        I1I i1i2 = this.f564iILilI;
        if (i1i2 != null) {
            i1i2.LlLI1();
            this.f564iILilI = null;
        }
        this.f21736I1 = false;
        this.f569i11i = false;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j, long j2) throws ExoPlaybackException {
        if (this.f555LlIl && !isEnded() && m984IL()) {
            I1I();
            I1I i1i = this.f564iILilI;
            Ilil();
            EGLDisplay eGLDisplay = this.f559ILLIi;
            EGLSurface eGLSurface = this.f21740iIilII1;
            GlUtil.Uniform uniform = this.f565iiIIi11;
            if (ILil()) {
                I1I i1i2 = this.f21739iI;
                SurfaceTexture surfaceTexture = this.f566ili11;
                while (m982IiL(i1i)) {
                }
                while (m985iILLL1(i1i2, i1i, surfaceTexture, eGLDisplay, eGLSurface, uniform)) {
                }
                while (m983lLi1LL(i1i2)) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m985iILLL1(I1I i1i, I1I i1i2, SurfaceTexture surfaceTexture, EGLDisplay eGLDisplay, EGLSurface eGLSurface, GlUtil.Uniform uniform) {
        if (i1i.ILL()) {
            return false;
        }
        if (!this.f562LlLiLL) {
            if (!this.f560I) {
                if (i1i.m968L11I() != null) {
                    i1i.m971lIlii(true);
                    this.f560I = true;
                }
                if (i1i.ILL()) {
                    i1i2.iIi1();
                }
            }
            return false;
        }
        this.f560I = false;
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f563iI1iI);
        uniform.setFloats(this.f563iI1iI);
        uniform.bind();
        GLES20.glDrawArrays(5, 0, 4);
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, surfaceTexture.getTimestamp());
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        this.f562LlLiLL = false;
        return true;
    }
}
