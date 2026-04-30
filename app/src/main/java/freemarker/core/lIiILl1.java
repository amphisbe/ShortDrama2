package freemarker.core;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: renamed from: freemarker.core.lIiILl丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class lIiILl1 extends i1IlIiLI {
    @Override // freemarker.core.AbstractC3304lIliI
    public boolean I1I() {
        return false;
    }

    @Override // freemarker.core.i1IlIiLI
    public boolean ILL() {
        return true;
    }

    @Override // freemarker.core.i1IlIiLI
    public abstract void Lil(String str, Writer writer);

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final il1L mo9541IiL(String str) {
        return mo9510lL(str, null);
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final il1L mo9544iILLL1(String str) {
        return mo9510lL(null, str);
    }

    /* JADX INFO: renamed from: 丨lL */
    public abstract il1L mo9510lL(String str, String str2);

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: I11L, reason: merged with bridge method [inline-methods] */
    public final void mo9540ILl(il1L il1l, Writer writer) throws IOException {
        String strI1I = il1l.I1I();
        if (strI1I != null) {
            writer.write(strI1I);
        } else {
            Lil(il1l.m9603iILLL1(), writer);
        }
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: I11li1, reason: merged with bridge method [inline-methods] */
    public boolean mo9542Ll1(il1L il1l) {
        String strM9603iILLL1 = il1l.m9603iILLL1();
        if (strM9603iILLL1 != null) {
            if (strM9603iILLL1.length() != 0) {
                return false;
            }
            return true;
        }
        if (il1l.I1I().length() != 0) {
            return false;
        }
        return true;
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
    public final il1L Ilil(il1L il1l, il1L il1l2) {
        String str;
        String str2;
        String strM9603iILLL1 = il1l.m9603iILLL1();
        String strI1I = il1l.I1I();
        String strM9603iILLL12 = il1l2.m9603iILLL1();
        String strI1I2 = il1l2.I1I();
        if (strM9603iILLL1 != null && strM9603iILLL12 != null) {
            str = strM9603iILLL1 + strM9603iILLL12;
        } else {
            str = null;
        }
        if (strI1I != null && strI1I2 != null) {
            str2 = strI1I + strI1I2;
        } else {
            str2 = null;
        }
        if (str == null && str2 == null) {
            if (strM9603iILLL1 != null) {
                return mo9510lL(null, mo9543L11I(il1l) + strI1I2);
            }
            return mo9510lL(null, strI1I + mo9543L11I(il1l2));
        }
        return mo9510lL(str, str2);
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: iIi1, reason: merged with bridge method [inline-methods] */
    public final String mo9543L11I(il1L il1l) {
        String strI1I = il1l.I1I();
        if (strI1I != null) {
            return strI1I;
        }
        String strMo9509lLi1LL = mo9509lLi1LL(il1l.m9603iILLL1());
        il1l.m9602IiL(strMo9509lLi1LL);
        return strMo9509lLi1LL;
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: iIlLiL, reason: merged with bridge method [inline-methods] */
    public final String mo9545il(il1L il1l) {
        return il1l.m9603iILLL1();
    }
}
