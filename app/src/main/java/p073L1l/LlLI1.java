package p073L1l;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p048LIl.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class LlLI1 implements lIiI {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Bitmap.Config[] f23341Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Bitmap.Config[] f2270IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final Bitmap.Config[] f2271IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Bitmap.Config[] f2272iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Bitmap.Config[] f2273lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final I1I f23343IL1Iii = new I1I();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IiL f23344ILil = new IiL();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f23342I1I = new HashMap();

    public static class I1I extends p073L1l.I1I {
        @Override // p073L1l.I1I
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ILil IL1Iii() {
            return new ILil(this);
        }

        public ILil Ilil(int i, Bitmap.Config config) {
            ILil iLil = (ILil) ILil();
            iLil.ILil(i, config);
            return iLil;
        }
    }

    public static final class ILil implements InterfaceC1303ILl {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Bitmap.Config f23346I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final I1I f23347IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f23348ILil;

        @Override // p073L1l.InterfaceC1303ILl
        public void IL1Iii() {
            this.f23347IL1Iii.I1I(this);
        }

        public void ILil(int i, Bitmap.Config config) {
            this.f23348ILil = i;
            this.f23346I1I = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ILil) {
                ILil iLil = (ILil) obj;
                if (this.f23348ILil == iLil.f23348ILil && Ll1.m2063IL(this.f23346I1I, iLil.f23346I1I)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = this.f23348ILil * 31;
            Bitmap.Config config = this.f23346I1I;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return LlLI1.m2727IiL(this.f23348ILil, this.f23346I1I);
        }

        public ILil(I1I i1i) {
            this.f23347IL1Iii = i1i;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f2270IL = configArr;
        f23341Ilil = configArr;
        f2273lLi1LL = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f2272iILLL1 = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f2271IiL = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Bitmap.Config[] m2728L11I(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f23341Ilil;
        }
        int i = IL1Iii.f23345IL1Iii[config.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? new Bitmap.Config[]{config} : f2271IiL : f2272iILLL1 : f2273lLi1LL : f2270IL;
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f23345IL1Iii;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f23345IL1Iii = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23345IL1Iii[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23345IL1Iii[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23345IL1Iii[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m2727IiL(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        return r0;
     */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final L丨1l.LlLI1.ILil m2730iILLL1(int r9, android.graphics.Bitmap.Config r10) {
        /*
            r8 = this;
            L丨1l.LlLI1$I1I r0 = r8.f23343IL1Iii
            L丨1l.LlLI1$ILil r0 = r0.Ilil(r9, r10)
            android.graphics.Bitmap$Config[] r1 = m2728L11I(r10)
            int r2 = r1.length
            r3 = 0
        Lc:
            if (r3 >= r2) goto L4c
            r4 = r1[r3]
            java.util.NavigableMap r5 = r8.m2732il(r4)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            java.lang.Object r5 = r5.ceilingKey(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L49
            int r6 = r5.intValue()
            int r7 = r9 * 8
            if (r6 > r7) goto L49
            int r1 = r5.intValue()
            if (r1 != r9) goto L39
            if (r4 != 0) goto L33
            if (r10 == 0) goto L4c
            goto L39
        L33:
            boolean r9 = r4.equals(r10)
            if (r9 != 0) goto L4c
        L39:
            L丨1l.LlLI1$I1I r9 = r8.f23343IL1Iii
            r9.I1I(r0)
            L丨1l.LlLI1$I1I r9 = r8.f23343IL1Iii
            int r10 = r5.intValue()
            L丨1l.LlLI1$ILil r9 = r9.Ilil(r10, r4)
            return r9
        L49:
            int r3 = r3 + 1
            goto Lc
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p073L1l.LlLI1.m2730iILLL1(int, android.graphics.Bitmap$Config):L丨1l.LlLI1$ILil");
    }

    @Override // p073L1l.lIiI
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f23344ILil.m2726lLi1LL();
        if (bitmap != null) {
            m2731lLi1LL(Integer.valueOf(Ll1.m2064IiL(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f23344ILil);
        sb.append(", sortedSizes=(");
        for (Map.Entry entry : this.f23342I1I.entrySet()) {
            sb.append(entry.getKey());
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f23342I1I.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final NavigableMap m2732il(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f23342I1I.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f23342I1I.put(config, treeMap);
        return treeMap;
    }

    @Override // p073L1l.lIiI
    public void I1I(Bitmap bitmap) {
        ILil Ilil2 = this.f23343IL1Iii.Ilil(Ll1.m2064IiL(bitmap), bitmap.getConfig());
        this.f23344ILil.m2725IL(Ilil2, bitmap);
        NavigableMap navigableMapM2732il = m2732il(bitmap.getConfig());
        Integer num = (Integer) navigableMapM2732il.get(Integer.valueOf(Ilil2.f23348ILil));
        Integer numValueOf = Integer.valueOf(Ilil2.f23348ILil);
        int iIntValue = 1;
        if (num != null) {
            iIntValue = 1 + num.intValue();
        }
        navigableMapM2732il.put(numValueOf, Integer.valueOf(iIntValue));
    }

    @Override // p073L1l.lIiI
    public String IL1Iii(int i, int i2, Bitmap.Config config) {
        return m2727IiL(Ll1.m2067iILLL1(i, i2, config), config);
    }

    @Override // p073L1l.lIiI
    public int ILil(Bitmap bitmap) {
        return Ll1.m2064IiL(bitmap);
    }

    @Override // p073L1l.lIiI
    public String Ilil(Bitmap bitmap) {
        return m2727IiL(Ll1.m2064IiL(bitmap), bitmap.getConfig());
    }

    @Override // p073L1l.lIiI
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Bitmap mo2729IL(int i, int i2, Bitmap.Config config) {
        ILil iLilM2730iILLL1 = m2730iILLL1(Ll1.m2067iILLL1(i, i2, config), config);
        Bitmap bitmap = (Bitmap) this.f23344ILil.IL1Iii(iLilM2730iILLL1);
        if (bitmap != null) {
            m2731lLi1LL(Integer.valueOf(iLilM2730iILLL1.f23348ILil), bitmap);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2731lLi1LL(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapM2732il = m2732il(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapM2732il.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapM2732il.remove(num);
                return;
            } else {
                navigableMapM2732il.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + Ilil(bitmap) + ", this: " + this);
    }
}
