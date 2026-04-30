package p185lil;

import Il1iLLi.C1189lL;
import Il1iLLi.IL1iLI;
import Il1iLLi.LiL1;
import java.util.HashSet;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL;

/* JADX INFO: renamed from: l丨丨il.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IIi extends IL1Iii {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public char[][] f32001I1LI11;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public int f17853I1l;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public int f32002LIIiL;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public int f32003LIL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public int f32004LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public int f32005ii1IlLLL;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public Annotation[] f17854iI1II;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public long[] f32006liliiL1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        return m14098iILilI(i, stringBuffer, true);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public StringBuffer m14098iILilI(int i, StringBuffer stringBuffer, boolean z) {
        for (int i2 = 0; i2 < this.f32001I1LI11.length; i2++) {
            if (i2 > 0) {
                stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            stringBuffer.append(this.f32001I1LI11[i2]);
        }
        if (z && (this.f18149lILiL & 131072) != 0) {
            stringBuffer.append(".*");
        }
        return stringBuffer;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public char[][] m14096I() {
        return this.f32001I1LI11;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean m14099iiIIi11() {
        return (this.f17853I1l & 8) != 0;
    }

    public IIi(char[][] cArr, long[] jArr, boolean z, int i) {
        this.f32001I1LI11 = cArr;
        this.f32006liliiL1 = jArr;
        if (z) {
            this.f18149lILiL |= 131072;
        }
        this.f32218ILiL = (int) jArr[jArr.length - 1];
        this.f32219ilIlIiI = (int) (jArr[0] >>> 32);
        this.f17853I1l = i;
    }

    public void I1(L1IIlli.IL1Iii iL1Iii, C1189lL c1189lL) {
        iL1Iii.Li1iLi(this, c1189lL);
        iL1Iii.m1370L111(this, c1189lL);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m14097LlLiLL(C1189lL c1189lL) {
        ILL illMo878LL = c1189lL.mo878LL();
        LiL1 liL1M14743LIl = illMo878LL.m14743LIl(this.f32001I1LI11);
        if (liL1M14743LIl instanceof IL1iLI) {
            HashSet hashSet = new HashSet();
            for (LiL1 liL1 : ((IL1iLI) liL1M14743LIl).f471IlL) {
                if (liL1.f21610iLl != illMo878LL && illMo878LL.llI(liL1)) {
                    hashSet.add(liL1.f21610iLl);
                }
            }
            if (!hashSet.isEmpty() && !c1189lL.m872IiL().f191301) {
                c1189lL.mo559IlL1ll1().m16047iliiL(this, hashSet);
            }
        }
    }
}
