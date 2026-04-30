package p143l1IIi1;

import androidx.core.util.Pools;
import iI.AbstractC3352il;
import iI.Ll1;
import p048LIl.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class I11li1 implements lL, AbstractC3352il.iILLL1 {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final Pools.Pool f16751IIiI = AbstractC3352il.m9996IL(20, new IL1Iii());

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f16752L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f16753LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Ll1 f16754ill = Ll1.IL1Iii();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public lL f16755;

    public class IL1Iii implements AbstractC3352il.IL {
        @Override // iI.AbstractC3352il.IL
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public I11li1 IL1Iii() {
            return new I11li1();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    private void m12780IL() {
        this.f16755 = null;
        f16751IIiI.release(this);
    }

    public final void ILil(lL lLVar) {
        this.f16753LlIl = false;
        this.f16752L11 = true;
        this.f16755 = lLVar;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized void m12781lLi1LL() {
        this.f16754ill.I1I();
        if (!this.f16752L11) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f16752L11 = false;
        if (this.f16753LlIl) {
            recycle();
        }
    }

    @Override // p143l1IIi1.lL
    public synchronized void recycle() {
        this.f16754ill.I1I();
        this.f16753LlIl = true;
        if (!this.f16752L11) {
            this.f16755.recycle();
            m12780IL();
        }
    }

    public static I11li1 I1I(lL lLVar) {
        I11li1 i11li1 = (I11li1) ILL.m2054IL((I11li1) f16751IIiI.acquire());
        i11li1.ILil(lLVar);
        return i11li1;
    }

    @Override // p143l1IIi1.lL
    public Class IL1Iii() {
        return this.f16755.IL1Iii();
    }

    @Override // iI.AbstractC3352il.iILLL1
    public Ll1 Ilil() {
        return this.f16754ill;
    }

    @Override // p143l1IIi1.lL
    public Object get() {
        return this.f16755.get();
    }

    @Override // p143l1IIi1.lL
    public int getSize() {
        return this.f16755.getSize();
    }
}
