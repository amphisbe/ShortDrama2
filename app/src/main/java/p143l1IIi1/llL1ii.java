package p143l1IIi1;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p048LIl.ILL;
import p266.ILil;

/* JADX INFO: renamed from: l1IIi1丨.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class llL1ii implements lL {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ILil f16844IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final lL f16845L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f30994LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final IL1Iii f16846LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final boolean f16847ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f16848lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final boolean f16849;

    /* JADX INFO: renamed from: l1IIi1丨.ll丨L1ii$IL1Iii */
    public interface IL1Iii {
        void IL1Iii(ILil iLil, llL1ii lll1ii);
    }

    public synchronized void ILil() {
        if (this.f30994LLL) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f16848lliiI1++;
    }

    public void Ilil() {
        boolean z;
        synchronized (this) {
            int i = this.f16848lliiI1;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f16848lliiI1 = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f16846LlIl.IL1Iii(this.f16844IIiI, this);
        }
    }

    @Override // p143l1IIi1.lL
    public synchronized void recycle() {
        if (this.f16848lliiI1 > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f30994LLL) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f30994LLL = true;
        if (this.f16849) {
            this.f16845L11.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f16847ill + ", listener=" + this.f16846LlIl + ", key=" + this.f16844IIiI + ", acquired=" + this.f16848lliiI1 + ", isRecycled=" + this.f30994LLL + ", resource=" + this.f16845L11 + AbstractJsonLexerKt.END_OBJ;
    }

    public lL I1I() {
        return this.f16845L11;
    }

    @Override // p143l1IIi1.lL
    public Class IL1Iii() {
        return this.f16845L11.IL1Iii();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m12837IL() {
        return this.f16847ill;
    }

    @Override // p143l1IIi1.lL
    public Object get() {
        return this.f16845L11.get();
    }

    @Override // p143l1IIi1.lL
    public int getSize() {
        return this.f16845L11.getSize();
    }

    public llL1ii(lL lLVar, boolean z, boolean z2, ILil iLil, IL1Iii iL1Iii) {
        this.f16845L11 = (lL) ILL.m2054IL(lLVar);
        this.f16847ill = z;
        this.f16849 = z2;
        this.f16844IIiI = iLil;
        this.f16846LlIl = (IL1Iii) ILL.m2054IL(iL1Iii);
    }
}
