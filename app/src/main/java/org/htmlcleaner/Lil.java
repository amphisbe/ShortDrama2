package org.htmlcleaner;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.text.Typography;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Lil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public transient int f32879I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public BufferedReader f32880IL1Iii;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f18938ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public transient boolean f18940IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public String f32884Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public C3756ILl f32885LlLI1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public transient C3757il f18942L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public IL f32886iIi1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public iILLL1 f18945lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public lLi1LL f18946llL1ii;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public transient I11L f18948il;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public char[] f32882ILil = new char[1024];

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public transient int f18939IL = -1;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public transient int f32883Ilil = 1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public transient int f18947lLi1LL = 1;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public transient StringBuffer f18943iILLL1 = new StringBuffer(512);

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public transient List f32881ILL = new ArrayList();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public transient Set f18941Ll1 = new HashSet();

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f18944lIiI = true;

    public final void ILL() throws IOException {
        m15384Ll1(1);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final String m15378ILl(boolean z) throws IOException {
        this.f18944lIiI = true;
        if (!m15398lL()) {
            this.f18944lIiI = false;
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (!LlLI1() && ((z && iIlLiL()) || (!z && I11L()))) {
            m15401LLlI1();
            stringBuffer.append(this.f32882ILil[this.f32879I1I]);
            ILL();
        }
        if (stringBuffer.length() == 0) {
            return null;
        }
        String string = stringBuffer.toString();
        int iIndexOf = string.indexOf(58);
        if (iIndexOf >= 0) {
            String strSubstring = string.substring(0, iIndexOf);
            string = string.substring(iIndexOf + 1);
            int iIndexOf2 = string.indexOf(58);
            if (iIndexOf2 >= 0) {
                string = string.substring(0, iIndexOf2);
            }
            if (this.f18946llL1ii.m15446lIlii()) {
                string = strSubstring + ":" + string;
                if (!"xmlns".equalsIgnoreCase(strSubstring)) {
                    this.f18941Ll1.add(strSubstring.toLowerCase());
                }
            }
        }
        return string;
    }

    public final void Ilil() throws IOException {
        m15384Ll1(4);
        while (!LlLI1() && !m15385L1l("-->")) {
            m15401LLlI1();
            ILL();
        }
        if (m15385L1l("-->")) {
            m15384Ll1(3);
        }
        if (this.f18943iILLL1.length() > 0) {
            if (!this.f18946llL1ii.iIlLiL()) {
                String strM15450il = this.f18946llL1ii.m15450il();
                String strReplaceAll = this.f18943iILLL1.toString().replaceAll("--", strM15450il + strM15450il);
                if (strReplaceAll.length() > 0 && strReplaceAll.charAt(0) == '-') {
                    strReplaceAll = strM15450il + strReplaceAll.substring(1);
                }
                int length = strReplaceAll.length();
                if (length > 0) {
                    int i = length - 1;
                    if (strReplaceAll.charAt(i) == '-') {
                        strReplaceAll = strReplaceAll.substring(0, i) + strM15450il;
                    }
                }
                ILil(new IiL(strReplaceAll));
            }
            StringBuffer stringBuffer = this.f18943iILLL1;
            stringBuffer.delete(0, stringBuffer.length());
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m15379IIi() throws IOException {
        I11li1 tagInfo;
        llliI llliiI1I;
        m15400(2);
        m15384Ll1(2);
        this.f18947lLi1LL += 2;
        if (LlLI1()) {
            return;
        }
        String strM15378ILl = m15378ILl(false);
        iILLL1 iilll1 = this.f18945lIlii;
        if (iilll1 != null && iilll1.m15416IL(strM15378ILl) && (llliiI1I = this.f18945lIlii.I1I(strM15378ILl)) != null) {
            strM15378ILl = llliiI1I.m15425IL();
        }
        if (strM15378ILl != null && (((tagInfo = this.f32885LlLI1.iIi1().getTagInfo(strM15378ILl)) == null && !this.f18946llL1ii.I11L() && this.f18946llL1ii.m154551() && !m15399l(strM15378ILl) && !this.f18946llL1ii.m15446lIlii()) || (tagInfo != null && tagInfo.I11li1() && !this.f18946llL1ii.I11li1() && this.f18946llL1ii.m15452l()))) {
            m15395lLi1LL();
            return;
        }
        this.f18948il = new ILL(strM15378ILl);
        if (!this.f18944lIiI) {
            IL1Iii();
            return;
        }
        llI();
        m15396iILLl();
        if (strM15378ILl != null) {
            ILil(this.f18948il);
        }
        if (m15394llL1ii(Typography.greater)) {
            ILL();
        }
        if (this.f18946llL1ii.m15445lIII(strM15378ILl)) {
            this.f18938ILl = false;
            this.f32884Lil = strM15378ILl;
        }
        if (strM15378ILl != null && strM15378ILl.equalsIgnoreCase("html")) {
            llI();
        }
        this.f18948il = null;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m15390l1IIi1() {
        String string;
        this.f18948il = null;
        this.f32881ILL.clear();
        this.f18944lIiI = true;
        this.f18938ILl = false;
        this.f18940IiL = false;
        this.f18941Ll1.clear();
        this.f32879I1I = 1024;
        LL1IL(0);
        while (true) {
            boolean z = true;
            while (!LlLI1()) {
                if (Thread.currentThread().isInterrupted()) {
                    m15391lIiI();
                    this.f32881ILL.clear();
                    this.f18941Ll1.clear();
                    this.f32880IL1Iii.close();
                    return;
                }
                StringBuffer stringBuffer = this.f18943iILLL1;
                stringBuffer.delete(0, stringBuffer.length());
                this.f18948il = null;
                this.f18944lIiI = true;
                LL1IL(10);
                if (this.f18938ILl) {
                    int length = this.f32884Lil.length();
                    if (m15385L1l("</" + this.f32884Lil) && (m15392lIII(this.f32879I1I + length + 2) || m15393lIlii(this.f32879I1I + length + 2, Typography.greater))) {
                        m15379IIi();
                    } else if (z && m15385L1l("<!--")) {
                        Ilil();
                    } else if (m15385L1l("/*<![CDATA[*/") || m15385L1l("<![CDATA[") || m15385L1l("//<![CDATA[")) {
                        m15380IL();
                    } else {
                        boolean zM15395lLi1LL = m15395lLi1LL();
                        if (z && zM15395lLi1LL) {
                            List list = this.f32881ILL;
                            IL1Iii iL1Iii = (IL1Iii) list.get(list.size() - 1);
                            if (iL1Iii != null && (string = iL1Iii.toString()) != null && string.trim().length() > 0) {
                                z = false;
                            }
                        }
                    }
                    if (!this.f18938ILl) {
                        break;
                    }
                } else if (m15385L1l("<!doctype")) {
                    if (this.f18940IiL) {
                        Lil(Typography.less);
                    } else {
                        m15388iILLL1();
                        this.f18940IiL = true;
                    }
                } else if (m15385L1l("</") && iIi1(this.f32879I1I + 2)) {
                    this.f18940IiL = true;
                    m15379IIi();
                } else if (m15385L1l("/*<![CDATA[*/") || m15385L1l("<![CDATA[") || m15385L1l("//<![CDATA[")) {
                    m15380IL();
                } else if (m15385L1l("<!--")) {
                    Ilil();
                } else if (m15385L1l("<") && iIi1(this.f32879I1I + 1)) {
                    this.f18940IiL = true;
                    m15383LIll();
                } else if (this.f18946llL1ii.LlLI1() && (m15385L1l("<!") || m15385L1l("<?"))) {
                    Lil(Typography.less);
                    if (m15394llL1ii(Typography.greater)) {
                        ILL();
                    }
                } else if (m15385L1l("<?xml")) {
                    Lil(Typography.less);
                } else {
                    m15395lLi1LL();
                }
            }
            this.f32880IL1Iii.close();
            return;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m15391lIiI() {
    }

    public final boolean I11L() {
        return llliI(this.f32879I1I);
    }

    public final boolean I11li1(int i) {
        int i2 = this.f18939IL;
        if (i2 >= 0 && i >= i2) {
            return false;
        }
        char c = this.f32882ILil[i];
        return (Character.isWhitespace(c) || c == 0 || c == 65533 || c == '\"' || c == "'".charAt(0) || c == '>' || c == '/' || c == '=' || Character.isISOControl(c) || !Character.isDefined(c)) ? false : true;
    }

    public final boolean IL1Iii() {
        if (this.f18943iILLL1.length() <= 0) {
            return false;
        }
        ILil(new L11I(this.f18946llL1ii.Lil() ? l.I1I(this.f18943iILLL1.toString(), this.f18946llL1ii.llliI()) : this.f18943iILLL1.toString()));
        StringBuffer stringBuffer = this.f18943iILLL1;
        stringBuffer.delete(0, stringBuffer.length());
        return true;
    }

    public final void ILil(IL1Iii iL1Iii) {
        iL1Iii.ILil(this.f32883Ilil);
        iL1Iii.IL1Iii(this.f18947lLi1LL);
        this.f32881ILL.add(iL1Iii);
        C3756ILl c3756ILl = this.f32885LlLI1;
        List list = this.f32881ILL;
        c3756ILl.m15352LlLLL(list, list.listIterator(list.size() - 1), this.f32886iIi1);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m15380IL() throws IOException {
        if (!this.f18938ILl && !this.f18946llL1ii.iIi1()) {
            m15395lLi1LL();
            return;
        }
        if (m15385L1l("/*<![CDATA[*/")) {
            m15384Ll1(13);
        } else if (m15385L1l("//<![CDATA[")) {
            m15384Ll1(11);
        } else {
            m15384Ll1(9);
        }
        int length = this.f18943iILLL1.length();
        while (!LlLI1() && !m15385L1l("/*]]>*/") && !m15385L1l("]]>") && !m15385L1l("//]]>")) {
            m15401LLlI1();
            ILL();
        }
        if (m15385L1l("/*]]>*/")) {
            m15384Ll1(7);
        } else if (m15385L1l("//]]>")) {
            m15384Ll1(5);
        } else {
            if (!m15385L1l("]]>")) {
                m15384Ll1(length - this.f18943iILLL1.length());
                return;
            }
            m15384Ll1(3);
        }
        if (this.f18943iILLL1.length() > 0 && (this.f18938ILl || !this.f18946llL1ii.iIi1())) {
            ILil(new I1I(this.f18943iILLL1.toString().substring(length)));
        }
        StringBuffer stringBuffer = this.f18943iILLL1;
        stringBuffer.delete(length, stringBuffer.length());
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public C3757il m15381IiL() {
        return this.f18942L11I;
    }

    public final void LL1IL(int i) throws IOException {
        if (this.f18939IL != -1) {
            return;
        }
        int i2 = this.f32879I1I;
        if (i + i2 < 1024) {
            return;
        }
        int i3 = 1024 - i2;
        char[] cArr = this.f32882ILil;
        int i4 = 0;
        System.arraycopy(cArr, i2, cArr, 0, i3);
        this.f32879I1I = 0;
        int i5 = 1024 - i3;
        int i6 = i3;
        int i7 = 0;
        do {
            int i8 = this.f32880IL1Iii.read(this.f32882ILil, i6, i5);
            if (i8 >= 0) {
                i7 += i8;
                i6 += i8;
                i5 -= i8;
            }
            if (i8 < 0) {
                break;
            }
        } while (i5 > 0);
        if (i5 > 0) {
            this.f18939IL = i7 + i3;
        }
        while (true) {
            int i9 = this.f18939IL;
            if (i9 < 0) {
                i9 = 1024;
            }
            if (i4 >= i9) {
                return;
            }
            char[] cArr2 = this.f32882ILil;
            char c = cArr2[i4];
            if (c >= 1 && c <= ' ' && c != '\n' && c != '\r') {
                cArr2[i4] = ' ';
            }
            if (c == 0) {
                cArr2[i4] = 65533;
            }
            i4++;
        }
    }

    public final boolean LlLI1() {
        int i = this.f18939IL;
        return i >= 0 && this.f32879I1I >= i;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m15384Ll1(int i) throws IOException {
        this.f32879I1I += i;
        LL1IL(i - 1);
        if (this.f32879I1I < 0) {
            this.f32879I1I = 0;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Set m15386L11I() {
        return this.f18941Ll1;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final boolean m15387LlLLL() {
        return m15392lIII(this.f32879I1I);
    }

    public final boolean iIi1(int i) {
        int i2 = this.f18939IL;
        if (i2 < 0 || i < i2) {
            return Character.isUnicodeIdentifierStart(this.f32882ILil[i]);
        }
        return false;
    }

    public final boolean iIlLiL() {
        return I11li1(this.f32879I1I);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m15388iILLL1() throws IOException {
        m15384Ll1(9);
        llI();
        String strM15378ILl = m15378ILl(false);
        llI();
        String strM15378ILl2 = m15378ILl(false);
        llI();
        String strI1I = I1I();
        llI();
        String strI1I2 = I1I();
        llI();
        String strI1I3 = I1I();
        Lil(Typography.less);
        if (strI1I3 == null || strI1I3.length() == 0) {
            this.f18942L11I = new C3757il(strM15378ILl, strM15378ILl2, strI1I, strI1I2);
        } else {
            this.f18942L11I = new C3757il(strM15378ILl, strM15378ILl2, strI1I, strI1I2, strI1I3);
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final void m15389ill(char c) {
        if (c != '\n') {
            this.f18947lLi1LL++;
        } else {
            this.f32883Ilil++;
            this.f18947lLi1LL = 1;
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final boolean m15392lIII(int i) {
        int i2 = this.f18939IL;
        if (i2 < 0 || i < i2) {
            return Character.isWhitespace(this.f32882ILil[i]);
        }
        return false;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean m15393lIlii(int i, char c) {
        int i2 = this.f18939IL;
        return (i2 < 0 || i < i2) && Character.toLowerCase(c) == Character.toLowerCase(this.f32882ILil[i]);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m15394llL1ii(char c) {
        return m15393lIlii(this.f32879I1I, c);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m15397il() {
        return this.f32881ILL;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final boolean m15398lL() {
        if (this.f32882ILil[this.f32879I1I] == '<') {
            return false;
        }
        return iIlLiL();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final boolean m15399l(String str) {
        return "html".equalsIgnoreCase(str) || "head".equalsIgnoreCase(str) || "body".equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final boolean m154021() {
        return m15385L1l("</") || m15385L1l("<!") || m15385L1l("<?") || (m15385L1l("<") && iIi1(this.f32879I1I + 1));
    }

    public Lil(C3756ILl c3756ILl, Reader reader, IL il2) {
        this.f32880IL1Iii = new BufferedReader(reader);
        this.f32885LlLI1 = c3756ILl;
        this.f18946llL1ii = c3756ILl.m15358llL1ii();
        this.f18945lIlii = c3756ILl.iIlLiL();
        this.f32886iIi1 = il2;
    }

    public final String I1I() throws IOException {
        llI();
        if (!m15394llL1ii(Typography.less) && !m15394llL1ii(Typography.greater) && !m15385L1l("/>")) {
            StringBuffer stringBuffer = new StringBuffer();
            boolean z = true;
            boolean z2 = false;
            if (m15394llL1ii('\'')) {
                m15401LLlI1();
                ILL();
            } else if (m15394llL1ii('\"')) {
                m15401LLlI1();
                ILL();
                z2 = true;
                z = false;
            } else {
                z = false;
            }
            boolean zM15430ILl = this.f18946llL1ii.m15430ILl();
            boolean zM15444lIiI = this.f18946llL1ii.m15444lIiI();
            while (!LlLI1() && ((z && !m15394llL1ii('\'') && ((zM15444lIiI || (!m15394llL1ii(Typography.greater) && !m15394llL1ii(Typography.less))) && (zM15430ILl || !m15387LlLLL()))) || ((z2 && !m15394llL1ii('\"') && ((zM15444lIiI || (!m15394llL1ii(Typography.greater) && !m15394llL1ii(Typography.less))) && (zM15430ILl || !m15387LlLLL()))) || (!z && !z2 && !m15387LlLLL() && !m15394llL1ii(Typography.greater) && !m15394llL1ii(Typography.less))))) {
                stringBuffer.append(this.f32882ILil[this.f32879I1I]);
                m15401LLlI1();
                ILL();
            }
            if (m15394llL1ii('\'') && z) {
                m15401LLlI1();
                ILL();
            } else if (m15394llL1ii('\"') && z2) {
                m15401LLlI1();
                ILL();
            }
            return stringBuffer.toString();
        }
        return "";
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m15382L111(char c) {
        m15389ill(c);
        this.f18943iILLL1.append(c);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m15383LIll() throws IOException {
        I11li1 tagInfo;
        m15401LLlI1();
        ILL();
        if (LlLI1()) {
            return;
        }
        String strM15378ILl = m15378ILl(false);
        String strILil = this.f18945lIlii.ILil(strM15378ILl);
        if (strILil != null && (((tagInfo = this.f32885LlLI1.iIi1().getTagInfo(strILil)) == null && !this.f18946llL1ii.I11L() && this.f18946llL1ii.m154551() && !m15399l(strILil) && !this.f18946llL1ii.m15446lIlii()) || (tagInfo != null && tagInfo.I11li1() && !this.f18946llL1ii.I11li1() && this.f18946llL1ii.m15452l()))) {
            m15395lLi1LL();
            return;
        }
        lL lLVar = new lL(strILil);
        lLVar.m15474iILLl(this.f18946llL1ii.m15440LlLLL());
        this.f18948il = lLVar;
        if (this.f18944lIiI) {
            llI();
            m15396iILLl();
            if (strILil != null) {
                iILLL1 iilll1 = this.f18945lIlii;
                if (iilll1 != null) {
                    lLVar.m15470lIII(iilll1.Ilil(strM15378ILl, lLVar.m15469lIiI()));
                }
                ILil(this.f18948il);
            }
            if (m15394llL1ii(Typography.greater)) {
                ILL();
                if (this.f18946llL1ii.m15445lIII(strILil)) {
                    this.f18938ILl = true;
                    this.f32884Lil = strILil;
                }
            } else if (m15385L1l("/>")) {
                m15384Ll1(2);
                ILil(new ILL(strILil));
            }
            this.f18948il = null;
            return;
        }
        IL1Iii();
    }

    public final void Lil(char c) throws IOException {
        while (!LlLI1()) {
            ILL();
            m15389ill(this.f32882ILil[this.f32879I1I]);
            if (m15394llL1ii(c)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final boolean m15385L1l(String str) throws IOException {
        int length = str.length();
        LL1IL(length);
        int i = this.f18939IL;
        if (i >= 0 && this.f32879I1I + length > i) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (Character.toLowerCase(str.charAt(i2)) != Character.toLowerCase(this.f32882ILil[this.f32879I1I + i2])) {
                return false;
            }
        }
        return true;
    }

    public final void llI() throws IOException {
        while (!LlLI1() && m15387LlLLL()) {
            m15401LLlI1();
            ILL();
        }
    }

    public final boolean llliI(int i) {
        if (!I11li1(i)) {
            return false;
        }
        int i2 = this.f18939IL;
        if ((i2 >= 0 && i >= i2) || this.f32882ILil[i] == '<') {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m15395lLi1LL() throws IOException {
        while (!LlLI1()) {
            m15401LLlI1();
            ILL();
            if (m15385L1l("/*<![CDATA[*/") || m15385L1l("<![CDATA[") || m15385L1l("//<![CDATA[") || m154021()) {
                break;
            }
        }
        return IL1Iii();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m15396iILLl() throws IOException {
        String strI1I;
        while (!LlLI1() && this.f18944lIiI && !m15394llL1ii(Typography.greater) && !m15385L1l("/>")) {
            if (Thread.currentThread().isInterrupted()) {
                m15391lIiI();
                return;
            }
            llI();
            String strM15378ILl = m15378ILl(true);
            if (!this.f18944lIiI) {
                if (!m15394llL1ii(Typography.less) && !m15394llL1ii(Typography.greater) && !m15385L1l("/>")) {
                    m15401LLlI1();
                    ILL();
                }
                if (!m15394llL1ii(Typography.less)) {
                    this.f18944lIiI = true;
                }
            } else {
                llI();
                if (m15394llL1ii('=')) {
                    m15401LLlI1();
                    ILL();
                    strI1I = I1I();
                } else if ("empty".equals(this.f18946llL1ii.m15441iILLL1())) {
                    strI1I = "";
                } else if ("true".equals(this.f18946llL1ii.m15441iILLL1())) {
                    strI1I = "true";
                } else {
                    strI1I = strM15378ILl;
                }
                if (this.f18944lIiI) {
                    this.f18948il.I1I(strM15378ILl, strI1I);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m15400(int i) throws IOException {
        LL1IL(i);
        int i2 = this.f32879I1I;
        while (!LlLI1() && i > 0) {
            m15382L111(this.f32882ILil[i2]);
            i2++;
            i--;
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m15401LLlI1() {
        if (!LlLI1()) {
            m15382L111(this.f32882ILil[this.f32879I1I]);
        }
    }
}
