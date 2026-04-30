package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.InterfaceC1178LlIl;
import Il1iLLi.L11;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ILil extends L111 implements InterfaceC1178LlIl {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public int f31992I1LI11;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public int f17849I1l;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public TypeReference f17850Ill;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public int f31993LIIiL;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public Annotation[] f31994LIL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public int f31995LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public ILL f31996ii1IlLLL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public char[] f17851i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public int f17852iI1II;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public int f31997liliiL1;

    @Override // Il1iLLi.InterfaceC1178LlIl
    public boolean IL1Iii() {
        return false;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public IiL Ilil(AbstractC1188ili abstractC1188ili) {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        return iil1il;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: I丨iL */
    public void mo694IiL(AbstractC3741ILl abstractC3741ILl) {
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo695L111(int i) {
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public boolean iIlLiL() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨II */
    public /* synthetic */ int mo698lIII() {
        return L11.ILil(this);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨lii */
    public Lil[] mo699lIlii() {
        return null;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public /* synthetic */ int llliI() {
        return L11.IL1Iii(this);
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public abstract int mo14089l();

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: 丨lL */
    public void mo701lL(int i) {
        this.f31995LlIILI = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        m140901iIl(i, stringBuffer);
        if (mo14089l() != 3) {
            stringBuffer.append(';');
            return stringBuffer;
        }
        stringBuffer.append(AbstractJsonLexerKt.COMMA);
        return stringBuffer;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public StringBuffer m140901iIl(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer);
        IL1Iii.m14512ILLIi(this.f17849I1l, stringBuffer);
        Annotation[] annotationArr = this.f31994LIL;
        if (annotationArr != null) {
            IL1Iii.m14515iI1iI(annotationArr, stringBuffer);
            stringBuffer.append(' ');
        }
        TypeReference typeReference = this.f17850Ill;
        if (typeReference != null) {
            typeReference.LLL(0, stringBuffer).append(' ');
        }
        stringBuffer.append(this.f17851i1i);
        if (mo14089l() != 3) {
            if (this.f31996ii1IlLLL != null) {
                stringBuffer.append(" = ");
                this.f31996ii1IlLLL.mo14032LLil(i, stringBuffer);
                return stringBuffer;
            }
        } else {
            ILL ill = this.f31996ii1IlLLL;
            if (ill != null) {
                ill.mo14032LLil(i, stringBuffer);
            }
        }
        return stringBuffer;
    }
}
