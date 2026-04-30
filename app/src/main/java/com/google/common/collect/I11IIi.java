package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.I11II丨i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I11IIi extends IL11L {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public transient int f26495i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public transient int f26496iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final boolean f6503ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public transient long[] f6504li11;

    public I11IIi() {
        this(3);
    }

    public final void I1(int i, int i2) {
        if (i == -2) {
            this.f26496iIilII1 = i2;
        } else {
            m5824i11i(i, i2);
        }
        if (i2 == -2) {
            this.f26495i1 = i;
        } else {
            m5820iILilI(i2, i);
        }
    }

    public I11IIi(int i) {
        this(i, false);
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static I11IIi m5813LIl(int i) {
        return new I11IIi(i);
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static I11IIi m5814ili11() {
        return new I11IIi();
    }

    @Override // com.google.common.collect.IL11L
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void mo5816ILl(int i) {
        if (this.f6503ili11) {
            I1(iI(i), mo5822lIII(i));
            I1(this.f26495i1, i);
            I1(i, -2);
            m5888L111();
        }
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final long[] m5817I() {
        long[] jArr = this.f6504li11;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    @Override // com.google.common.collect.IL11L
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int mo5819LlLLL() {
        return this.f26496iIilII1;
    }

    @Override // com.google.common.collect.IL11L
    public Map iIlLiL(int i) {
        return new LinkedHashMap(i, 1.0f, this.f6503ili11);
    }

    public I11IIi(int i, boolean z) {
        super(i);
        this.f6503ili11 = z;
    }

    @Override // com.google.common.collect.IL11L
    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void mo5815IIiI(int i) {
        super.mo5815IIiI(i);
        this.f6504li11 = Arrays.copyOf(m5817I(), i);
    }

    @Override // com.google.common.collect.IL11L
    public int Lil(int i, int i2) {
        if (i >= size()) {
            return i2;
        }
        return i;
    }

    @Override // com.google.common.collect.IL11L
    public int LlLI1() {
        int iLlLI1 = super.LlLI1();
        this.f6504li11 = new long[iLlLI1];
        return iLlLI1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final long m5818LlLiLL(int i) {
        return m5817I()[i];
    }

    @Override // com.google.common.collect.IL11L, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (m5886IIi()) {
            return;
        }
        this.f26496iIilII1 = -2;
        this.f26495i1 = -2;
        long[] jArr = this.f6504li11;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    public final int iI(int i) {
        return ((int) (m5818LlLiLL(i) >>> 32)) - 1;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final void m5820iILilI(int i, int i2) {
        m5821iiIIi11(i, (m5818LlLiLL(i) & 4294967295L) | (((long) (i2 + 1)) << 32));
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final void m5821iiIIi11(int i, long j) {
        m5817I()[i] = j;
    }

    @Override // com.google.common.collect.IL11L
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public int mo5822lIII(int i) {
        return ((int) m5818LlLiLL(i)) - 1;
    }

    @Override // com.google.common.collect.IL11L
    public void llI(int i, Object obj, Object obj2, int i2, int i3) {
        super.llI(i, obj, obj2, i2, i3);
        I1(this.f26495i1, i);
        I1(i, -2);
    }

    @Override // com.google.common.collect.IL11L
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Map mo5823llL1ii() {
        Map mapMo5823llL1ii = super.mo5823llL1ii();
        this.f6504li11 = null;
        return mapMo5823llL1ii;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final void m5824i11i(int i, int i2) {
        m5821iiIIi11(i, (m5818LlLiLL(i) & (-4294967296L)) | (((long) (i2 + 1)) & 4294967295L));
    }

    @Override // com.google.common.collect.IL11L
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void mo5825iILLl(int i, int i2) {
        int size = size() - 1;
        super.mo5825iILLl(i, i2);
        I1(iI(i), mo5822lIII(i));
        if (i < size) {
            I1(iI(size), i);
            I1(i, mo5822lIII(size));
        }
        m5821iiIIi11(size, 0L);
    }

    @Override // com.google.common.collect.IL11L
    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void mo5826(int i) {
        super.mo5826(i);
        this.f26496iIilII1 = -2;
        this.f26495i1 = -2;
    }
}
