package p185lil;

import Il1iLLi.AbstractC1188ili;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL;
import p046LIIi.ILil;

/* JADX INFO: renamed from: l丨丨il.lL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3710lL extends IL1Iii {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public char[][] f32096I1LI11;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public char[] f32097LIIiL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public ILL f32098LlIILI = null;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public long[] f32099liliiL1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        for (int i2 = 0; i2 < this.f32096I1LI11.length; i2++) {
            if (i2 > 0) {
                stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            stringBuffer.append(this.f32096I1LI11[i2]);
        }
        return stringBuffer;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public ILL m14183LlLiLL(AbstractC1188ili abstractC1188ili) {
        if (abstractC1188ili == null || this.f32098LlIILI != null) {
            return this.f32098LlIILI;
        }
        ILL illII = abstractC1188ili.llliI().iI(this.f32097LIIiL);
        this.f32098LlIILI = illII;
        return illII;
    }

    public C3710lL(char[][] cArr, long[] jArr) {
        this.f32096I1LI11 = cArr;
        this.f32099liliiL1 = jArr;
        this.f32218ILiL = (int) jArr[jArr.length - 1];
        this.f32219ilIlIiI = (int) (jArr[0] >>> 32);
        this.f32097LIIiL = ILil.Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
