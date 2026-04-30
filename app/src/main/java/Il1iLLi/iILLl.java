package Il1iLLi;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.safedk.android.analytics.brandsafety.m;
import java.lang.reflect.Array;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: Il1iLLi.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iILLl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f21675I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][][] f21676IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public I1L11L f21677ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f21678Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f483IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f484IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f485iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f486lLi1LL;

    public void I1I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr2 = this.f21676IL1Iii[llLI1.f18431LlI1];
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = lilArr2[i];
        int i2 = 0;
        if (lilArr3 == null) {
            lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[1];
        } else {
            int length = lilArr3.length;
            for (int i3 = 0; i3 < length; i3++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilArr3[i3];
                if (lil2 == lil) {
                    return;
                }
                if (lil2 == null) {
                    lilArr3[i3] = lil;
                    return;
                }
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr4 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length + 1];
            System.arraycopy(lilArr3, 0, lilArr4, 0, length);
            i2 = length;
            lilArr = lilArr4;
        }
        lilArr[i2] = lil;
        lilArr2[i] = lilArr;
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] IL1Iii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1, int i) {
        return this.f21676IL1Iii[llLI1.f18431LlI1][i];
    }

    public boolean ILil() {
        int length = this.f484IiL.length;
        for (int i = 0; i < length; i++) {
            if (this.f484IiL[i] == null) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(20);
        stringBuffer.append("InferenceContex for ");
        int length = this.f21677ILil.f21546Il1.length;
        for (int i = 0; i < length; i++) {
            stringBuffer.append(this.f21677ILil.f21546Il1[i]);
        }
        stringBuffer.append(this.f21677ILil);
        stringBuffer.append("\n\t[status=");
        int i2 = this.f483IL;
        if (i2 == 0) {
            stringBuffer.append("ok]");
        } else if (i2 == 1) {
            stringBuffer.append("failed]");
        }
        if (this.f21678Ilil == null) {
            stringBuffer.append(" [expectedType=null]");
        } else {
            stringBuffer.append(" [expectedType=");
            stringBuffer.append(this.f21678Ilil.mo520lL());
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        stringBuffer.append(" [depth=");
        stringBuffer.append(this.f21675I1I);
        stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        stringBuffer.append("\n\t[collected={");
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][][] lilArr = this.f21676IL1Iii;
        int length2 = lilArr == null ? 0 : lilArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr2 = this.f21676IL1Iii[i3];
            for (int i4 = 0; i4 <= 2; i4++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = lilArr2[i4];
                if (lilArr3 != null) {
                    for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : lilArr3) {
                        stringBuffer.append("\n\t\t");
                        stringBuffer.append(this.f21677ILil.f21546Il1[i3].f32434iIL);
                        if (i4 == 0) {
                            stringBuffer.append(m.ae);
                        } else if (i4 == 1) {
                            stringBuffer.append("<:");
                        } else if (i4 == 2) {
                            stringBuffer.append(">:");
                        }
                        if (lil != null) {
                            stringBuffer.append(lil.mo520lL());
                        }
                    }
                }
            }
        }
        stringBuffer.append("}]");
        stringBuffer.append("\n\t[inferred=");
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr4 = this.f484IiL;
        int length3 = lilArr4 == null ? 0 : lilArr4.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length3; i6++) {
            if (this.f484IiL[i6] != null) {
                i5++;
                stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
                stringBuffer.append(this.f21677ILil.f21546Il1[i6].f32434iIL);
                stringBuffer.append(m.ae);
                stringBuffer.append(this.f484IiL[i6].mo520lL());
                stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
            }
        }
        if (i5 == 0) {
            stringBuffer.append(JsonUtils.EMPTY_JSON);
        }
        stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        return stringBuffer.toString();
    }

    public iILLl(I1L11L i1l11l) {
        this.f21677ILil = i1l11l;
        int length = i1l11l.f21546Il1.length;
        this.f21676IL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][][]) Array.newInstance((Class<?>) org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[].class, length, 3);
        this.f484IiL = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length];
    }
}
