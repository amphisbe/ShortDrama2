package p055LLiII;

import iI1Lll.ILil;
import iI1Lll.Lil;
import java.util.zip.ZipEntry;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import p165lil.InterfaceC1101;
import p172ll1lLI.LlLI1;
import p274Il1.I1I;
import p274Il1.lLi1LL;

/* JADX INFO: renamed from: LLi丨II.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IiL extends I1I {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public char[] f1540IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public byte[] f1541iILLL1;

    public IiL(ZipEntry zipEntry, InterfaceC1101 interfaceC1101, byte[] bArr, lLi1LL lli1ll) {
        this(interfaceC1101 + "|" + zipEntry.getName(), bArr, lli1ll);
    }

    public IiL(String str, byte[] bArr, lLi1LL lli1ll) {
        super(str, lli1ll);
        this.f1541iILLL1 = bArr;
    }

    @Override // p274Il1.I1I
    public char[] I1I() {
        char[] cArr = this.f1540IiL;
        if (cArr != null) {
            return cArr;
        }
        try {
            m2226il();
            return LlLI1.iIi1(null);
        } catch (JavaModelException e) {
            if (I1I.f22726I1I || liLi.I1I.f17103ILLIi) {
                e.printStackTrace();
            }
            return null;
        }
    }

    @Override // p274Il1.I1I
    public byte[] ILil() {
        byte[] bArr = this.f1541iILLL1;
        if (bArr != null) {
            return bArr;
        }
        try {
            m2226il();
            return LlLI1.m13649lIlii(null);
        } catch (JavaModelException e) {
            if (I1I.f22726I1I || liLi.I1I.f17103ILLIi) {
                e.printStackTrace();
            }
            return null;
        }
    }

    public String toString() {
        return "SearchDocument for " + m17119lLi1LL();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final ILil m2226il() {
        Lil.I1I();
        throw null;
    }
}
