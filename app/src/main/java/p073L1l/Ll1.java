package p073L1l;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: L丨1l.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Ll1 implements IL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final Bitmap.Config f23349ILL = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f23350I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lIiI f23351IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Set f23352ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long f23353Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL1Iii f2274IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f2275IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f2276L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f2277iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f2278lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f2279il;

    /* JADX INFO: renamed from: L丨1l.Ll丨1$IL1Iii */
    public interface IL1Iii {
        void IL1Iii(Bitmap bitmap);

        void ILil(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: L丨1l.Ll丨1$ILil */
    public static final class ILil implements IL1Iii {
        @Override // p073L1l.Ll1.IL1Iii
        public void IL1Iii(Bitmap bitmap) {
        }

        @Override // p073L1l.Ll1.IL1Iii
        public void ILil(Bitmap bitmap) {
        }
    }

    public Ll1(long j, lIiI liii, Set set) {
        this.f23350I1I = j;
        this.f23353Ilil = j;
        this.f23351IL1Iii = liii;
        this.f23352ILil = set;
        this.f2274IL = new ILil();
    }

    public static void Lil(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    public static void LlLI1(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        Lil(bitmap);
    }

    @Override // p073L1l.IL
    public synchronized void I1I(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f23351IL1Iii.ILil(bitmap) <= this.f23353Ilil && this.f23352ILil.contains(bitmap.getConfig())) {
                int iILil = this.f23351IL1Iii.ILil(bitmap);
                this.f23351IL1Iii.I1I(bitmap);
                this.f2274IL.IL1Iii(bitmap);
                this.f2276L11I++;
                this.f2278lLi1LL += (long) iILil;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    this.f23351IL1Iii.Ilil(bitmap);
                }
                m2738IiL();
                m2742il();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f23351IL1Iii.Ilil(bitmap);
                bitmap.isMutable();
                this.f23352ILil.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final synchronized Bitmap m2740lIiI(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapMo2729IL;
        try {
            m2736lLi1LL(config);
            bitmapMo2729IL = this.f23351IL1Iii.mo2729IL(i, i2, config != null ? config : f23349ILL);
            if (bitmapMo2729IL == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f23351IL1Iii.IL1Iii(i, i2, config);
                }
                this.f2275IiL++;
            } else {
                this.f2277iILLL1++;
                this.f2278lLi1LL -= (long) this.f23351IL1Iii.ILil(bitmapMo2729IL);
                this.f2274IL.ILil(bitmapMo2729IL);
                LlLI1(bitmapMo2729IL);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f23351IL1Iii.IL1Iii(i, i2, config);
            }
            m2738IiL();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapMo2729IL;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final synchronized void m2741llL1ii(long j) {
        while (this.f2278lLi1LL > j) {
            try {
                Bitmap bitmapRemoveLast = this.f23351IL1Iii.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        m2739L11I();
                    }
                    this.f2278lLi1LL = 0L;
                    return;
                } else {
                    this.f2274IL.ILil(bitmapRemoveLast);
                    this.f2278lLi1LL -= (long) this.f23351IL1Iii.ILil(bitmapRemoveLast);
                    this.f2279il++;
                    if (Log.isLoggable("LruBitmapPool", 3)) {
                        this.f23351IL1Iii.Ilil(bitmapRemoveLast);
                    }
                    m2738IiL();
                    bitmapRemoveLast.recycle();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Set ILL() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static lIiI m2734Ll1() {
        return new LlLI1();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Bitmap m2735iILLL1(int i, int i2, Bitmap.Config config) {
        if (config == null) {
            config = f23349ILL;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m2736lLi1LL(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @Override // p073L1l.IL
    public void IL1Iii(int i) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i >= 40 || i >= 20) {
            ILil();
        } else if (i >= 20 || i == 15) {
            m2741llL1ii(m2737ILl() / 2);
        }
    }

    @Override // p073L1l.IL
    public void ILil() {
        Log.isLoggable("LruBitmapPool", 3);
        m2741llL1ii(0L);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public long m2737ILl() {
        return this.f23353Ilil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m2738IiL() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m2739L11I();
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m2739L11I() {
        Objects.toString(this.f23351IL1Iii);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m2742il() {
        m2741llL1ii(this.f23353Ilil);
    }

    @Override // p073L1l.IL
    public Bitmap Ilil(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapM2740lIiI = m2740lIiI(i, i2, config);
        if (bitmapM2740lIiI == null) {
            return m2735iILLL1(i, i2, config);
        }
        return bitmapM2740lIiI;
    }

    @Override // p073L1l.IL
    /* JADX INFO: renamed from: I丨L */
    public Bitmap mo2723IL(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapM2740lIiI = m2740lIiI(i, i2, config);
        if (bitmapM2740lIiI != null) {
            bitmapM2740lIiI.eraseColor(0);
            return bitmapM2740lIiI;
        }
        return m2735iILLL1(i, i2, config);
    }

    public Ll1(long j) {
        this(j, m2734Ll1(), ILL());
    }
}
