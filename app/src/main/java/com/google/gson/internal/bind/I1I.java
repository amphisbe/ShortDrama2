package com.google.gson.internal.bind;

import com.google.gson.C2080il;
import com.google.gson.IiL;
import com.google.gson.L11I;
import com.google.gson.Ll1;
import com.google.gson.lLi1LL;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class I1I extends p028IILLI.ILil {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public IiL f7671LIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final List f27382i1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f7672ili11;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final Writer f27381iI = new IL1Iii();

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final Ll1 f7670LlLiLL = new Ll1("closed");

    public class IL1Iii extends Writer implements AutoCloseable {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    @Override // p028IILLI.ILil, java.io.Flushable
    public void flush() {
    }

    public I1I() {
        super(f27381iI);
        this.f27382i1 = new ArrayList();
        this.f7671LIl = L11I.f7634ill;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m6907IIiI(IiL iiL) {
        if (this.f7672ili11 != null) {
            if (!iiL.Ilil() || ILL()) {
                ((C2080il) m6909LlIl()).m6972IiL(this.f7672ili11, iiL);
            }
            this.f7672ili11 = null;
            return;
        }
        if (this.f27382i1.isEmpty()) {
            this.f7671LIl = iiL;
            return;
        }
        IiL iiLM6909LlIl = m6909LlIl();
        if (!(iiLM6909LlIl instanceof lLi1LL)) {
            throw new IllegalStateException();
        }
        ((lLi1LL) iiLM6909LlIl).m6971IiL(iiL);
    }

    @Override // p028IILLI.ILil
    public p028IILLI.ILil Ilil() {
        C2080il c2080il = new C2080il();
        m6907IIiI(c2080il);
        this.f27382i1.add(c2080il);
        return this;
    }

    @Override // p028IILLI.ILil
    /* JADX INFO: renamed from: I丨Ii */
    public p028IILLI.ILil mo1134IIi(Number number) {
        if (number == null) {
            return iIi1();
        }
        if (!m1133ILl()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m6907IIiI(new Ll1(number));
        return this;
    }

    @Override // p028IILLI.ILil
    /* JADX INFO: renamed from: I丨L */
    public p028IILLI.ILil mo1135IL() {
        lLi1LL lli1ll = new lLi1LL();
        m6907IIiI(lli1ll);
        this.f27382i1.add(lli1ll);
        return this;
    }

    @Override // p028IILLI.ILil
    /* JADX INFO: renamed from: I丨iL */
    public p028IILLI.ILil mo1136IiL() {
        if (this.f27382i1.isEmpty() || this.f7672ili11 != null) {
            throw new IllegalStateException();
        }
        if (!(m6909LlIl() instanceof C2080il)) {
            throw new IllegalStateException();
        }
        this.f27382i1.remove(r0.size() - 1);
        return this;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public IiL m6908L11() {
        if (this.f27382i1.isEmpty()) {
            return this.f7671LIl;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f27382i1);
    }

    @Override // p028IILLI.ILil
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public p028IILLI.ILil mo1138LIll(String str) {
        if (str == null) {
            return iIi1();
        }
        m6907IIiI(new Ll1(str));
        return this;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final IiL m6909LlIl() {
        return (IiL) this.f27382i1.get(r0.size() - 1);
    }

    @Override // p028IILLI.ILil
    public p028IILLI.ILil LlLI1(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f27382i1.isEmpty() || this.f7672ili11 != null) {
            throw new IllegalStateException();
        }
        if (!(m6909LlIl() instanceof C2080il)) {
            throw new IllegalStateException();
        }
        this.f7672ili11 = str;
        return this;
    }

    @Override // p028IILLI.ILil
    /* JADX INFO: renamed from: L丨1l */
    public p028IILLI.ILil mo1140L1l(Boolean bool) {
        if (bool == null) {
            return iIi1();
        }
        m6907IIiI(new Ll1(bool));
        return this;
    }

    @Override // p028IILLI.ILil, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f27382i1.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f27382i1.add(f7670LlLiLL);
    }

    @Override // p028IILLI.ILil
    public p028IILLI.ILil iIi1() {
        m6907IIiI(L11I.f7634ill);
        return this;
    }

    @Override // p028IILLI.ILil
    /* JADX INFO: renamed from: iI丨LLL1 */
    public p028IILLI.ILil mo1142iILLL1() {
        if (this.f27382i1.isEmpty() || this.f7672ili11 != null) {
            throw new IllegalStateException();
        }
        if (!(m6909LlIl() instanceof lLi1LL)) {
            throw new IllegalStateException();
        }
        this.f27382i1.remove(r0.size() - 1);
        return this;
    }

    @Override // p028IILLI.ILil
    /* JADX INFO: renamed from: il丨l丨 */
    public p028IILLI.ILil mo1143ill(boolean z) {
        m6907IIiI(new Ll1(Boolean.valueOf(z)));
        return this;
    }

    @Override // p028IILLI.ILil
    public p028IILLI.ILil llI(long j) {
        m6907IIiI(new Ll1(Long.valueOf(j)));
        return this;
    }

    @Override // p028IILLI.ILil
    /* JADX INFO: renamed from: 丨丨 */
    public p028IILLI.ILil mo1148(double d) {
        if (!m1133ILl() && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d);
        }
        m6907IIiI(new Ll1(Double.valueOf(d)));
        return this;
    }
}
