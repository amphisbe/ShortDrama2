package org.htmlcleaner;

import kotlin.text.Typography;

/* JADX INFO: renamed from: org.htmlcleaner.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C3757il extends ILil implements IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f32917I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String f32918Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f18985IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String f18988lLi1LL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Integer f18987iILLL1 = null;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Boolean f18986IiL = null;

    public C3757il(String str, String str2, String str3, String str4) {
        this.f32917I1I = str;
        this.f18985IL = str2 != null ? str2.toUpperCase() : str2;
        this.f32918Ilil = I1I(str3);
        this.f18988lLi1LL = I1I(str4);
        m15458iILLL1();
    }

    public final String I1I(String str) {
        return str != null ? str.replace(Typography.greater, ' ').replace(Typography.less, ' ').replace(Typography.amp, ' ').replace('\'', ' ').replace('\"', ' ') : str;
    }

    public String Ilil() {
        return this.f32918Ilil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m15457IL() {
        String str;
        if (this.f18987iILLL1.intValue() == 0) {
            str = "<!DOCTYPE " + this.f32917I1I;
        } else if (this.f18987iILLL1.intValue() >= 30) {
            str = "<!DOCTYPE html";
        } else {
            str = "<!DOCTYPE HTML";
        }
        if (this.f18985IL != null) {
            String str2 = str + " " + this.f18985IL + " \"" + this.f32918Ilil + "\"";
            if ("".equals(this.f18988lLi1LL)) {
                str = str2;
            } else {
                str = str2 + " \"" + this.f18988lLi1LL + "\"";
            }
        }
        return str + ">";
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m15458iILLL1() {
        if (!"public".equalsIgnoreCase(this.f18985IL) && !"system".equalsIgnoreCase(this.f18985IL) && "html".equalsIgnoreCase(this.f32917I1I) && this.f18985IL == null) {
            this.f18987iILLL1 = 60;
            this.f18986IiL = Boolean.TRUE;
        }
        if ("public".equalsIgnoreCase(this.f18985IL)) {
            if ("-//W3C//DTD HTML 4.0//EN".equals(Ilil())) {
                this.f18987iILLL1 = 10;
                if ("http://www.w3.org/TR/REC-html40/strict.dtd".equals(this.f18988lLi1LL) || "".equals(m15459lLi1LL())) {
                    this.f18986IiL = Boolean.TRUE;
                } else {
                    this.f18986IiL = Boolean.FALSE;
                }
            }
            if ("-//W3C//DTD HTML 4.01//EN".equals(Ilil())) {
                this.f18987iILLL1 = 21;
                if ("http://www.w3.org/TR/html4/strict.dtd".equals(this.f18988lLi1LL) || "".equals(m15459lLi1LL())) {
                    this.f18986IiL = Boolean.TRUE;
                } else {
                    this.f18986IiL = Boolean.FALSE;
                }
            }
            if ("-//W3C//DTD HTML 4.01 Transitional//EN".equals(Ilil())) {
                this.f18987iILLL1 = 22;
                if ("http://www.w3.org/TR/html4/loose.dtd".equals(m15459lLi1LL())) {
                    this.f18986IiL = Boolean.TRUE;
                } else {
                    this.f18986IiL = Boolean.FALSE;
                }
            }
            if ("-//W3C//DTD HTML 4.01 Frameset//EN".equals(Ilil())) {
                this.f18987iILLL1 = 23;
                if ("http://www.w3.org/TR/html4/frameset.dtd".equals(m15459lLi1LL())) {
                    this.f18986IiL = Boolean.TRUE;
                } else {
                    this.f18986IiL = Boolean.FALSE;
                }
            }
            if ("-//W3C//DTD XHTML 1.0 Strict//EN".equals(Ilil())) {
                this.f18987iILLL1 = 31;
                if ("http://www.w3.org/TR/xhtml1/DTD/xhtml1-strict.dtd".equals(m15459lLi1LL())) {
                    this.f18986IiL = Boolean.TRUE;
                } else {
                    this.f18986IiL = Boolean.FALSE;
                }
            }
            if ("-//W3C//DTD XHTML 1.0 Transitional//EN".equals(Ilil())) {
                this.f18987iILLL1 = 32;
                if ("http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd".equals(m15459lLi1LL())) {
                    this.f18986IiL = Boolean.TRUE;
                } else {
                    this.f18986IiL = Boolean.FALSE;
                }
            }
            if ("-//W3C//DTD XHTML 1.0 Frameset//EN".equals(Ilil())) {
                this.f18987iILLL1 = 33;
                if ("http://www.w3.org/TR/xhtml1/DTD/xhtml1-frameset.dtd".equals(m15459lLi1LL())) {
                    this.f18986IiL = Boolean.TRUE;
                } else {
                    this.f18986IiL = Boolean.FALSE;
                }
            }
            if ("-//W3C//DTD XHTML 1.1//EN".equals(Ilil())) {
                this.f18987iILLL1 = 40;
                if ("http://www.w3.org/TR/xhtml11/DTD/xhtml11.dtd".equals(m15459lLi1LL())) {
                    this.f18986IiL = Boolean.TRUE;
                } else {
                    this.f18986IiL = Boolean.FALSE;
                }
            }
            if ("-//W3C//DTD XHTML Basic 1.1//EN".equals(Ilil())) {
                this.f18987iILLL1 = 41;
                if ("http://www.w3.org/TR/xhtml11/DTD/xhtml-basic11.dtd".equals(m15459lLi1LL())) {
                    this.f18986IiL = Boolean.TRUE;
                } else {
                    this.f18986IiL = Boolean.FALSE;
                }
            }
        }
        if ("system".equalsIgnoreCase(this.f18985IL) && "about:legacy-compat".equals(Ilil())) {
            this.f18987iILLL1 = 61;
            this.f18986IiL = Boolean.TRUE;
        }
        if (this.f18987iILLL1 == null) {
            this.f18987iILLL1 = 0;
            this.f18986IiL = Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m15459lLi1LL() {
        return this.f18988lLi1LL;
    }

    public String toString() {
        return m15457IL();
    }

    public C3757il(String str, String str2, String str3, String str4, String str5) {
        this.f32917I1I = str;
        this.f18985IL = str2 != null ? str2.toUpperCase() : str2;
        this.f32918Ilil = I1I(str3);
        this.f18988lLi1LL = I1I(str5);
        m15458iILLL1();
    }
}
