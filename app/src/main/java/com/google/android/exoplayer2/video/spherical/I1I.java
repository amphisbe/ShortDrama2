package com.google.android.exoplayer2.video.spherical;

import android.opengl.GLES20;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.video.spherical.Projection;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IL1Iii f26336I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f26337IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public IL1Iii f26338ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f26339Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public GlUtil.Program f6230IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f6231IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f6232L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f6233iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f6234lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final String[] f6229il = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final String[] f26333ILL = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final float[] f6227Ll1 = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final float[] f6228lIiI = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final float[] f6226ILl = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final float[] f26334Lil = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final float[] f26335LlLI1 = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final FloatBuffer f26340I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f26341IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final FloatBuffer f26342ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f6235IL;

        public IL1Iii(Projection.SubMesh subMesh) {
            this.f26341IL1Iii = subMesh.getVertexCount();
            this.f26342ILil = GlUtil.createBuffer(subMesh.vertices);
            this.f26340I1I = GlUtil.createBuffer(subMesh.textureCoords);
            int i = subMesh.mode;
            if (i != 1) {
                if (i != 2) {
                    this.f6235IL = 4;
                    return;
                } else {
                    this.f6235IL = 6;
                    return;
                }
            }
            this.f6235IL = 5;
        }
    }

    public static boolean I1I(Projection projection) {
        Projection.Mesh mesh = projection.f26348IL1Iii;
        Projection.Mesh mesh2 = projection.f26349ILil;
        return mesh.getSubMeshCount() == 1 && mesh.getSubMesh(0).textureId == 0 && mesh2.getSubMeshCount() == 1 && mesh2.getSubMesh(0).textureId == 0;
    }

    public void IL1Iii(int i, float[] fArr, boolean z) {
        IL1Iii iL1Iii = z ? this.f26336I1I : this.f26338ILil;
        if (iL1Iii == null) {
            return;
        }
        ((GlUtil.Program) Assertions.checkNotNull(this.f6230IL)).use();
        GlUtil.checkGlError();
        GLES20.glEnableVertexAttribArray(this.f6233iILLL1);
        GLES20.glEnableVertexAttribArray(this.f6231IiL);
        GlUtil.checkGlError();
        int i2 = this.f26337IL1Iii;
        GLES20.glUniformMatrix3fv(this.f6234lLi1LL, 1, false, i2 == 1 ? z ? f6226ILl : f6228lIiI : i2 == 2 ? z ? f26335LlLI1 : f26334Lil : f6227Ll1, 0);
        GLES20.glUniformMatrix4fv(this.f26339Ilil, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(this.f6232L11I, 0);
        GlUtil.checkGlError();
        GLES20.glVertexAttribPointer(this.f6233iILLL1, 3, 5126, false, 12, (Buffer) iL1Iii.f26342ILil);
        GlUtil.checkGlError();
        GLES20.glVertexAttribPointer(this.f6231IiL, 2, 5126, false, 8, (Buffer) iL1Iii.f26340I1I);
        GlUtil.checkGlError();
        GLES20.glDrawArrays(iL1Iii.f6235IL, 0, iL1Iii.f26341IL1Iii);
        GlUtil.checkGlError();
        GLES20.glDisableVertexAttribArray(this.f6233iILLL1);
        GLES20.glDisableVertexAttribArray(this.f6231IiL);
    }

    public void ILil() {
        GlUtil.Program program = new GlUtil.Program(f6229il, f26333ILL);
        this.f6230IL = program;
        this.f26339Ilil = program.getUniformLocation("uMvpMatrix");
        this.f6234lLi1LL = this.f6230IL.getUniformLocation("uTexMatrix");
        this.f6233iILLL1 = this.f6230IL.getAttribLocation("aPosition");
        this.f6231IiL = this.f6230IL.getAttribLocation("aTexCoords");
        this.f6232L11I = this.f6230IL.getUniformLocation("uTexture");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m5475IL(Projection projection) {
        if (!I1I(projection)) {
            return;
        }
        this.f26337IL1Iii = projection.f26347I1I;
        IL1Iii iL1Iii = new IL1Iii(projection.f26348IL1Iii.getSubMesh(0));
        this.f26338ILil = iL1Iii;
        if (!projection.f6245IL) {
            iL1Iii = new IL1Iii(projection.f26349ILil.getSubMesh(0));
        }
        this.f26336I1I = iL1Iii;
    }
}
