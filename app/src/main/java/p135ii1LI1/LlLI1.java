package p135ii1LI1;

import iI1Lll.IiL;
import java.io.IOException;
import liLi.I1I;
import org.apache.commons.io.IOUtils;
import p165lil.InterfaceC1101;
import p165lil.LlIl;
import p165lil.llI;
import p167liiLIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LlLI1 extends lIiI {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public char[][] f30737Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public InterfaceC1101 f16083IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public char[][] f16084lLi1LL;

    @Override // liLi.ILil
    public boolean I1I(llI lli2) {
        IL ilM11063lL;
        if (this.f30744IL1Iii || ((lli2 != null && lli2.isCanceled()) || (ilM11063lL = this.f30743I1I.m11063lL(this.f30745ILil, true, false)) == null)) {
            return true;
        }
        Lil lil = ilM11063lL.f31373ILil;
        try {
            if (lil == null) {
                return true;
            }
            try {
                lil.IL1Iii();
                String[] strArrM13289L11I = ilM11063lL.m13289L11I(p172ll1lLI.LlLI1.m13637LIll(this.f16083IL, this.f30745ILil.i1()));
                if (strArrM13289L11I != null) {
                    if (this.f16084lLi1LL == null && this.f30737Ilil == null) {
                        for (String str : strArrM13289L11I) {
                            this.f30743I1I.m11061lliiI1(str, this.f30745ILil);
                        }
                    } else {
                        int length = strArrM13289L11I.length;
                        for (int i = 0; i < length; i++) {
                            if (!p172ll1lLI.LlLI1.m13656l(new LlIl(String.valueOf(this.f30745ILil.toString()) + IOUtils.DIR_SEPARATOR_UNIX + strArrM13289L11I[i]), this.f30737Ilil, this.f16084lLi1LL, false)) {
                                this.f30743I1I.m11061lliiI1(strArrM13289L11I[i], this.f30745ILil);
                            }
                        }
                    }
                }
                return true;
            } catch (IOException e) {
                if (I1I.f17103ILLIi) {
                    p172ll1lLI.LlLI1.m13643iI1iI("-> failed to remove " + this.f16083IL + " from index because of the following exception:", System.err);
                    e.printStackTrace();
                }
                lil.I1I();
                return false;
            }
        } finally {
            lil.I1I();
        }
    }

    public String toString() {
        return "removing " + this.f16083IL + " from index " + this.f30745ILil;
    }

    public LlLI1(InterfaceC1101 interfaceC1101, char[][] cArr, char[][] cArr2, IiL iiL, C3408il c3408il) {
        super(iiL.IL1Iii(), c3408il);
        this.f16083IL = interfaceC1101;
        this.f30737Ilil = cArr;
        this.f16084lLi1LL = cArr2;
    }
}
