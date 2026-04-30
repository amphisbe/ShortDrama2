package org.htmlcleaner;

import LLi.IiL;
import com.safedk.android.analytics.brandsafety.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import org.htmlcleaner.audit.ErrorType;

/* JADX INFO: renamed from: org.htmlcleaner.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lLi1LL implements IiL {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public boolean f32903I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public boolean f32904I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f32905I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public LlLI1 f32906IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f32907ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f32908ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public OptionalOutput f18962ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f32909Ilil;

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public boolean f18963IIi;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List f18964IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f18965IiL;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public String f18966L111;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public String f32910LL1IL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f32911Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f32912LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public OptionalOutput f18967Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f18969L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean f18970LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public boolean f32913iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public boolean f32914iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f18971iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public OptionalOutput f18973lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean f18974lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f18975lIlii;

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public List f32915llI;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public int f32916llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public String f18976llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f18977lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f18979il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean f18980lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean f18981l;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public String f18983LLlI1;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public String f189841;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public iILLL1 f18982 = new iILLL1();

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public Set f18972l1IIi1 = new HashSet();

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public Set f18968L1l = new HashSet();

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public String f18978iILLl = "UTF-8";

    public void LL1IL() {
        this.f32908ILil = true;
        m15436LlIl("script,style");
        this.f32909Ilil = true;
        this.f18977lLi1LL = true;
        this.f18971iILLL1 = false;
        this.f18965IiL = false;
        this.f18969L11I = false;
        this.f32907ILL = false;
        this.f18979il = false;
        OptionalOutput optionalOutput = OptionalOutput.alwaysOutput;
        this.f18967Ll1 = optionalOutput;
        this.f18973lIiI = optionalOutput;
        this.f18962ILl = optionalOutput;
        this.f32911Lil = true;
        this.f32912LlLI1 = true;
        this.f32913iIi1 = false;
        this.f18975lIlii = true;
        this.f32914iIlLiL = true;
        this.f18970LlLLL = true;
        this.f18974lIII = true;
        this.f32910LL1IL = m.ae;
        m15431IIi(null);
        llI(null);
        this.f18976llL1ii = "self";
        this.f18978iILLl = "UTF-8";
        this.f18982.IL1Iii();
        m15434L111();
        if (m15439L11I() == C3756ILl.f32858I1I) {
            this.f32906IL1Iii = Ll1.f18949;
        } else {
            this.f32906IL1Iii = lIiI.f18955L11;
        }
        this.f32915llI = new ArrayList();
        this.f32904I11li1 = false;
        this.f32903I11L = true;
        this.f189841 = "";
        this.f18981l = false;
    }

    public boolean I11L() {
        return this.f18971iILLL1;
    }

    public boolean I11li1() {
        return this.f18969L11I;
    }

    @Override // LLi.IiL
    public void I1I(boolean z, lL lLVar, ErrorType errorType) {
        Iterator it = this.f32915llI.iterator();
        while (it.hasNext()) {
            ((IiL) it.next()).I1I(z, lLVar, errorType);
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m15429IIiI(boolean z) {
        this.f32911Lil = z;
    }

    @Override // LLi.IiL
    public void IL1Iii(p023IlII.IL1Iii iL1Iii, lL lLVar) {
        Iterator it = this.f32915llI.iterator();
        while (it.hasNext()) {
            ((IiL) it.next()).IL1Iii(iL1Iii, lLVar);
        }
    }

    public Set ILL() {
        return this.f18972l1IIi1;
    }

    @Override // LLi.IiL
    public void ILil(boolean z, lL lLVar, ErrorType errorType) {
        Iterator it = this.f32915llI.iterator();
        while (it.hasNext()) {
            ((IiL) it.next()).ILil(z, lLVar, errorType);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m15430ILl() {
        return this.f32912LlLI1;
    }

    public final void Ilil(Set set, String str) {
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
            while (stringTokenizer.hasMoreTokens()) {
                set.add(new p023IlII.I1I(stringTokenizer.nextToken().trim().toLowerCase()));
            }
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m15431IIi(String str) {
        this.f18966L111 = str;
        m15434L111();
        Ilil(this.f18972l1IIi1, str);
    }

    @Override // LLi.IiL
    /* JADX INFO: renamed from: I丨L */
    public void mo2223IL(boolean z, lL lLVar, ErrorType errorType) {
        Iterator it = this.f32915llI.iterator();
        while (it.hasNext()) {
            ((IiL) it.next()).mo2223IL(z, lLVar, errorType);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public iILLL1 m15432IiL() {
        return this.f18982;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public void m15433L11(boolean z) {
        this.f32909Ilil = z;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m15434L111() {
        this.f18972l1IIi1.clear();
        this.f18972l1IIi1.add(p023IlII.ILil.f21853IL1Iii);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m15435LIll(boolean z) {
        this.f18977lLi1LL = z;
    }

    public boolean Lil() {
        return this.f18980lL;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m15436LlIl(String str) {
        if (str != null) {
            this.f32905I1I = str;
            this.f18964IL = Arrays.asList(str.toLowerCase().split(","));
        } else {
            this.f32905I1I = "";
            this.f18964IL = null;
        }
    }

    public boolean LlLI1() {
        return this.f18975lIlii;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public LlLI1 m15437Ll1() {
        return this.f32906IL1Iii;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m15438L1l(boolean z) {
        this.f18973lIiI = z ? OptionalOutput.omit : OptionalOutput.alwaysOutput;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m15439L11I() {
        return this.f32916llliI;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m15440LlLLL() {
        return this.f32903I11L;
    }

    public boolean iIi1() {
        return this.f32904I11li1;
    }

    public boolean iIlLiL() {
        return this.f18979il;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m15441iILLL1() {
        return this.f18976llL1ii;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m15442ill(LlLI1 llLI1) {
        this.f32906IL1Iii = llLI1;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m15443l1IIi1(boolean z) {
        this.f18975lIlii = z;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m15444lIiI() {
        return this.f32913iIi1;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean m15445lIII(String str) {
        List list = this.f18964IL;
        if (list == null || str == null) {
            return false;
        }
        return list.contains(str.toLowerCase());
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m15446lIlii() {
        return this.f32914iIlLiL;
    }

    public void llI(String str) {
        this.f18983LLlI1 = str;
        m15453(str);
    }

    public boolean llliI() {
        return this.f18977lLi1LL;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m15447llL1ii() {
        return this.f18974lIII;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Set m15448lLi1LL() {
        return this.f18968L1l;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m15449iILLl(boolean z) {
        this.f18967Ll1 = z ? OptionalOutput.omit : OptionalOutput.alwaysOutput;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String m15450il() {
        return this.f32910LL1IL;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean m15451lL() {
        return this.f18962ILl == OptionalOutput.omit;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m15452l() {
        return this.f32907ILL;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m15453(String str) {
        this.f18968L1l.clear();
        Ilil(this.f18968L1l, str);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m15454LLlI1(boolean z) {
        this.f32908ILil = z;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m154551() {
        return this.f18965IiL;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m15456(boolean z) {
        this.f18963IIi = z;
    }

    public lLi1LL() {
        LL1IL();
    }
}
