package lLL;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import p178lLIL.I1I;

/* JADX INFO: renamed from: lLL.iI丨1LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class iI1LI extends i11LL {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public I1I f16951I1l;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public boolean f31129LIL;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public UnconditionalFlowInfo f16952iI1II;

    @Override // lLL.i11LL
    public boolean iIlLiL() {
        return true;
    }

    @Override // lLL.i11LL
    public I1I IL1Iii() {
        return this.f16951I1l;
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void mo12982lIII(iIl1il iil1il) {
        UnconditionalFlowInfo unconditionalFlowInfo = this.f16952iI1II;
        if ((unconditionalFlowInfo.f31128IL1Iii & 1) == 0) {
            this.f16952iI1II = unconditionalFlowInfo.mo12981(iil1il.i1());
        } else {
            this.f16952iI1II = iil1il.mo12973li11();
        }
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: lI丨lii */
    public String mo12941lIlii() {
        StringBuffer stringBuffer = new StringBuffer("Switch flow context");
        stringBuffer.append("[initsOnBreak -");
        stringBuffer.append(this.f16952iI1II.toString());
        stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        return stringBuffer.toString();
    }

    public iI1LI(i11LL i11ll, IL1Iii iL1Iii, I1I i1i, boolean z, boolean z2) {
        super(i11ll, iL1Iii, z2);
        this.f16952iI1II = iIl1il.f31127ILil;
        this.f31129LIL = false;
        this.f16951I1l = i1i;
        if (z && i11ll.f16978Li > -1) {
            this.f16978Li++;
        }
    }
}
