package lLL;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import p185lil.iLiLI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class LiL1 extends AbstractC36581 {

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public UnconditionalFlowInfo f16949iI1II;

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public iLiLI mo12943L11() {
        return (iLiLI) this.f31154ilIlIiI;
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: lI丨lii */
    public String mo12941lIlii() {
        StringBuffer stringBuffer = new StringBuffer("Inside SubRoutine flow context");
        stringBuffer.append("[initsOnReturn -");
        stringBuffer.append(this.f16949iI1II.toString());
        stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        return stringBuffer.toString();
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void mo12944iILLl(UnconditionalFlowInfo unconditionalFlowInfo) {
        if ((unconditionalFlowInfo.f31128IL1Iii & 1) == 0) {
            UnconditionalFlowInfo unconditionalFlowInfo2 = this.f16949iI1II;
            if (unconditionalFlowInfo2 == iIl1il.f31127ILil) {
                this.f16949iI1II = (UnconditionalFlowInfo) unconditionalFlowInfo.mo12961L11I();
            } else {
                this.f16949iI1II = unconditionalFlowInfo2.mo12981(unconditionalFlowInfo);
            }
        }
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean mo12945lL() {
        return ((iLiLI) this.f31154ilIlIiI).lI1I1();
    }

    public LiL1(i11LL i11ll, IL1Iii iL1Iii) {
        super(i11ll, iL1Iii);
        this.f16949iI1II = iIl1il.f31127ILil;
    }
}
