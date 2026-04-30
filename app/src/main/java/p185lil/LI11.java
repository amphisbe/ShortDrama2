package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1;
import Il1iLLi.Li1l;
import LlIII.IiL;
import org.apache.commons.io.FilenameUtils;
import p046LIIi.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class LI11 extends l1Lll {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public char[] f17876I1l;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public IIi f32031LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public C3710lL[] f32032ii1IlLLL;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public C1 f17877iI1II;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int mo14117LlLiLL(int i) {
        return 1;
    }

    public C1 I1(AbstractC1188ili abstractC1188ili) {
        C1 c1 = this.f17877iI1II;
        if (c1 != null) {
            return c1;
        }
        Li1l li1l = abstractC1188ili.m890iILLL1().f505iILLL1.f32307LlIILI.f32024l11IL;
        C1 c1M14747iI1iI = li1l != null ? li1l.m14747iI1iI(this.f32031LlIILI.f32001I1LI11) : null;
        this.f17877iI1II = c1M14747iI1iI;
        return c1M14747iI1iI;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public C3710lL[] m14116I() {
        return this.f32032ii1IlLLL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        this.f32031LlIILI.LLL(i, stringBuffer);
        if (m14119iiIIi11()) {
            stringBuffer.append(" to ");
            for (int i2 = 0; i2 < this.f32032ii1IlLLL.length; i2++) {
                if (i2 > 0) {
                    stringBuffer.append(", ");
                }
                this.f32032ii1IlLLL[i2].LLL(0, stringBuffer);
            }
        }
        return stringBuffer;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean m14119iiIIi11() {
        C3710lL[] c3710lLArr = this.f32032ii1IlLLL;
        return c3710lLArr != null && c3710lLArr.length > 0;
    }

    public LI11(IIi iIi, C3710lL[] c3710lLArr) {
        this.f32031LlIILI = iIi;
        this.f17876I1l = ILil.Lil(iIi.f32001I1LI11, FilenameUtils.EXTENSION_SEPARATOR);
        this.f32032ii1IlLLL = c3710lLArr;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean m14118iILilI(AbstractC1188ili abstractC1188ili) {
        boolean z;
        int i = 0;
        if (I1(abstractC1188ili) == null) {
            z = true;
        } else {
            z = false;
        }
        if (m14119iiIIi11()) {
            IiL iiL = new IiL(this.f32032ii1IlLLL.length);
            while (true) {
                C3710lL[] c3710lLArr = this.f32032ii1IlLLL;
                if (i >= c3710lLArr.length) {
                    break;
                }
                C3710lL c3710lL = c3710lLArr[i];
                if (iiL.ILil(c3710lL.f32097LIIiL)) {
                    abstractC1188ili.mo559IlL1ll1().Ili(8389922, c3710lL);
                    z = true;
                } else {
                    iiL.m2485IL(c3710lL.f32097LIIiL, c3710lL);
                }
                i++;
            }
        }
        return !z;
    }
}
