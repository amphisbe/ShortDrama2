package freemarker.core;

import freemarker.template.L111;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import java.io.StringReader;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class l1ILIl extends AbstractC3299lilIL {
    @Override // freemarker.core.AbstractC3299lilIL
    public L111 IIi1II(Environment environment) {
        return m9770i(L111.IIi1II(this.f29568LLL, environment), environment);
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public L111 m9770i(String str, Environment environment) throws _MiscTemplateException {
        char c;
        char c2;
        char c3;
        int i;
        i1iIiI i1iiiiIlll;
        StringBuilder sb;
        Template templateM9610iI1iI = m9610iI1iI();
        try {
            i1iiiiIlll = templateM9610iI1iI.illl();
            c = 5;
            try {
                c2 = 4;
            } catch (ParseException e) {
                e = e;
                c2 = 4;
                c3 = 3;
                i = 7;
                String str2 = this.f14705iI1iI;
                Li li2 = new Li(e);
                Object[] objArr = new Object[i];
                objArr[0] = "Failed to \"?";
                objArr[1] = str2;
                objArr[2] = "\" string with this error:\n\n";
                objArr[c3] = "---begin-message---\n";
                objArr[c2] = li2;
                objArr[c] = "\n---end-message---";
                objArr[6] = "\n\nThe failing expression:";
                throw new _MiscTemplateException(this, environment, objArr);
            } catch (TokenMgrError e2) {
                e = e2;
                c2 = 4;
                c3 = 3;
                i = 7;
                throw e.toParseException(templateM9610iI1iI);
            }
        } catch (ParseException e3) {
            e = e3;
            c = 5;
        } catch (TokenMgrError e4) {
            e = e4;
            c = 5;
        }
        try {
            c3 = 3;
            try {
                sb = new StringBuilder();
                i = 7;
            } catch (ParseException e5) {
                e = e5;
                i = 7;
                String str22 = this.f14705iI1iI;
                Li li22 = new Li(e);
                Object[] objArr2 = new Object[i];
                objArr2[0] = "Failed to \"?";
                objArr2[1] = str22;
                objArr2[2] = "\" string with this error:\n\n";
                objArr2[c3] = "---begin-message---\n";
                objArr2[c2] = li22;
                objArr2[c] = "\n---end-message---";
                objArr2[6] = "\n\nThe failing expression:";
                throw new _MiscTemplateException(this, environment, objArr2);
            } catch (TokenMgrError e6) {
                e = e6;
                i = 7;
                throw e.toParseException(templateM9610iI1iI);
            }
        } catch (ParseException e7) {
            e = e7;
            c3 = 3;
            i = 7;
            String str222 = this.f14705iI1iI;
            Li li222 = new Li(e);
            Object[] objArr22 = new Object[i];
            objArr22[0] = "Failed to \"?";
            objArr22[1] = str222;
            objArr22[2] = "\" string with this error:\n\n";
            objArr22[c3] = "---begin-message---\n";
            objArr22[c2] = li222;
            objArr22[c] = "\n---end-message---";
            objArr22[6] = "\n\nThe failing expression:";
            throw new _MiscTemplateException(this, environment, objArr22);
        } catch (TokenMgrError e8) {
            e = e8;
            c3 = 3;
            i = 7;
            throw e.toParseException(templateM9610iI1iI);
        }
        try {
            try {
                sb.append("(");
                sb.append(str);
                sb.append(")");
                I1iIi i1iIi = new I1iIi(new StringReader(sb.toString()), -1000000000, 1, str.length() + 2);
                i1iIi.m9464lIiI(i1iiiiIlll.I1I());
                C3333lL1 c3333lL1 = new C3333lL1(i1iIi);
                c3333lL1.I1I(2);
                AbstractC3304lIliI outputFormat = i1iiiiIlll.getOutputFormat();
                AbstractC3304lIliI abstractC3304lIliI = this.f29673iIilII1;
                if (outputFormat != abstractC3304lIliI) {
                    i1iiiiIlll = new C3243IlliI(i1iiiiIlll, abstractC3304lIliI, Integer.valueOf(this.f29672i1));
                }
                try {
                    return new C3285iLiiI(templateM9610iI1iI, false, c3333lL1, i1iiiiIlll).I11L().m9833i11LL(environment);
                } catch (TemplateException e9) {
                    throw new _MiscTemplateException(e9, this, environment, "Failed to \"?", this.f14705iI1iI, "\" string with this error:\n\n", "---begin-message---\n", new LiI1III(e9), "\n---end-message---", "\n\nThe failing expression:");
                }
            } catch (ParseException e10) {
                e = e10;
                String str2222 = this.f14705iI1iI;
                Li li2222 = new Li(e);
                Object[] objArr222 = new Object[i];
                objArr222[0] = "Failed to \"?";
                objArr222[1] = str2222;
                objArr222[2] = "\" string with this error:\n\n";
                objArr222[c3] = "---begin-message---\n";
                objArr222[c2] = li2222;
                objArr222[c] = "\n---end-message---";
                objArr222[6] = "\n\nThe failing expression:";
                throw new _MiscTemplateException(this, environment, objArr222);
            }
        } catch (TokenMgrError e11) {
            e = e11;
            throw e.toParseException(templateM9610iI1iI);
        }
    }
}
