package org.greenrobot.eclipse.jdt.internal.core;

import iI1Lll.L11I;
import iiiL.iI1L1Ll;
import iiiL.iI1iI;
import iiiL.iIl1il;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import kotlin.io.encoding.Base64;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.C1;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.l;
import org.greenrobot.eclipse.jdt.core.l1IIi1;
import p165lil.L1l;
import p165lil.LLL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LlLI1 extends LLL implements org.greenrobot.eclipse.jdt.core.I11L {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public LlLI1 f18739ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final byte[] f18738 = {34};

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final byte[] f18733L11 = {99, 104, 97, 114, 115, 101, 116, Base64.padSymbol};

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final byte[] f18734LlIl = {99, 104, 97, 114, 115, 101, 116, Base64.padSymbol, 34};

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final byte[] f18731IIiI = {60, 109, 101, 116, 97};

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final byte[] f18736lliiI1 = {34, 62};

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final String[] f32706LLL = new String[0];

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final LlLI1[] f18735iI1iI = new LlLI1[0];

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final Object f18730I1L11L = new Object();

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static Set f18732ILLIi = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static Set f18737li11 = null;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Object m15092IIiI() {
        return mo15095Li1IL1(null);
    }

    public l L1li1() {
        org.greenrobot.eclipse.jdt.core.I11L parent = this;
        while (!(parent instanceof l)) {
            parent = parent.getParent();
            if (parent == null) {
                return null;
            }
        }
        return (l) parent;
    }

    /* JADX INFO: renamed from: LLi丨l, reason: contains not printable characters */
    public String m15093LLil() {
        return m15101IlL1ll1(true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (this.f18739ill == null) {
            return super.equals(obj);
        }
        LlLI1 llLI1 = (LlLI1) obj;
        return IL1Iii().equals(llLI1.IL1Iii()) && this.f18739ill.equals(llLI1.f18739ill);
    }

    /* JADX INFO: renamed from: iI1L1丨Ll */
    public abstract void mo10454iI1L1Ll(Object obj, HashMap map, p165lil.llI lli2);

    public abstract L11I lI11lLL();

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public org.greenrobot.eclipse.jdt.core.I11L llliI(int i) {
        for (org.greenrobot.eclipse.jdt.core.I11L parent = this; parent != null; parent = parent.getParent()) {
            if (parent.mo103301iIl() == i) {
                return parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨ILI */
    public abstract Object mo10355ILI();

    /* JADX INFO: renamed from: 丨i */
    public abstract char mo10331i();

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨i1丨1丨LL */
    public LlLLL mo14419i11LL() {
        org.greenrobot.eclipse.jdt.core.I11L parent = this;
        while (!(parent instanceof LlLLL)) {
            parent = parent.getParent();
            if (parent == null) {
                return null;
            }
        }
        return (LlLLL) parent;
    }

    /* JADX INFO: renamed from: 丨ili丨 */
    public org.greenrobot.eclipse.jdt.core.ILL mo10345ili() {
        return null;
    }

    /* JADX INFO: renamed from: 丨ll丨I11I */
    public boolean mo10357llI11I() {
        return false;
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public iI1iI m15091I11IIi() {
        return new iI1iI(969, this);
    }

    /* JADX INFO: renamed from: IL11L丨 */
    public l1IIi1 mo10493IL11L() {
        return (l1IIi1) this.f18739ill;
    }

    public String IL1Iii() {
        return "";
    }

    public void LIiiILi(int i, StringBuffer stringBuffer, Object obj) {
        if (obj == null || !(obj instanceof llL1ii)) {
            return;
        }
        for (org.greenrobot.eclipse.jdt.core.I11L i11l : ((llL1ii) obj).I1IILIIL()) {
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            ((LlLI1) i11l).IL1(i + 1, stringBuffer);
        }
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public JavaModelException m15094LL(L1l l1l) {
        return l1l instanceof C1 ? new JavaModelException((C1) l1l) : new JavaModelException((C1) new iI1iI(l1l.mo10427IL(), l1l.getCode(), l1l.getMessage()));
    }

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public String m15096LllI11() {
        StringBuffer stringBuffer = new StringBuffer();
        mo10343iIIi1(0, stringBuffer, f18730I1L11L, true);
        return stringBuffer.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public org.greenrobot.eclipse.jdt.core.I11L getParent() {
        return this.f18739ill;
    }

    public int hashCode() {
        return this.f18739ill == null ? super.hashCode() : p172ll1lLI.LlLI1.IL1Iii(IL1Iii().hashCode(), this.f18739ill.hashCode());
    }

    public void iIlL1(StringBuffer stringBuffer, char c) {
        stringBuffer.append('=');
        stringBuffer.append(c);
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public String m15098iliiL() {
        StringBuffer stringBuffer = new StringBuffer();
        IIi1II(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public String m15099iLI(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        while (i > 0) {
            stringBuffer.append("  ");
            i--;
        }
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        IL1(0, stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public JavaModelException m15100IL1iLI() {
        return new JavaModelException((C1) m15091I11IIi());
    }

    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public String m15101IlL1ll1(boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        mo10343iIIi1(0, stringBuffer, f18730I1L11L, z);
        Ll1(stringBuffer);
        return stringBuffer.toString();
    }

    public LlLI1(LlLI1 llLI1) {
        this.f18739ill = llLI1;
    }

    public void IIi1II(StringBuffer stringBuffer) {
        ((LlLI1) getParent()).IIi1II(stringBuffer);
        stringBuffer.append(mo10331i());
        lLIL1(stringBuffer, IL1Iii());
    }

    public void IL1(int i, StringBuffer stringBuffer) {
        Object objLIlIl = lIlIl(i, stringBuffer);
        if (i == 0) {
            Ll1(stringBuffer);
        }
        LIiiILi(i, stringBuffer, objLIlIl);
    }

    public iI1L1Ll L1ii1() {
        return ((LlLI1) getParent()).L1ii1();
    }

    public boolean Li1l(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        org.greenrobot.eclipse.jdt.core.I11L parent = i11l.getParent();
        while (parent != null && !parent.equals(this)) {
            parent = parent.getParent();
        }
        if (parent != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public Object mo15095Li1IL1(p165lil.llI lli2) {
        Object objM15029IIi = JavaModelManager.m15021().m15029IIi(this);
        if (objM15029IIi != null) {
            return objM15029IIi;
        }
        return m15102li1Ii1i(mo10355ILI(), false, lli2);
    }

    public void Ll1(StringBuffer stringBuffer) {
        LlLI1 llLI1 = (LlLI1) getParent();
        if (llLI1 != null && llLI1.getParent() != null) {
            stringBuffer.append(" [in ");
            llLI1.mo10343iIIi1(0, stringBuffer, f18730I1L11L, false);
            llLI1.Ll1(stringBuffer);
            stringBuffer.append("]");
        }
    }

    public void close() {
        JavaModelManager.m15021().ILI1Ll(this);
    }

    public boolean exists() {
        try {
            m15092IIiI();
            return true;
        } catch (JavaModelException unused) {
            return false;
        }
    }

    public org.greenrobot.eclipse.jdt.core.I11L[] getChildren() {
        Object objM15092IIiI = m15092IIiI();
        if (objM15092IIiI instanceof llL1ii) {
            return ((llL1ii) objM15092IIiI).I1IILIIL();
        }
        return f18735iI1iI;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public String iIilII1() {
        return m15098iliiL();
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public ArrayList m15097iLiLI(int i) {
        org.greenrobot.eclipse.jdt.core.I11L[] children = getChildren();
        ArrayList arrayList = new ArrayList(children.length);
        for (org.greenrobot.eclipse.jdt.core.I11L i11l : children) {
            LlLI1 llLI1 = (LlLI1) i11l;
            if (llLI1.mo103301iIl() == i) {
                arrayList.add(llLI1);
            }
        }
        return arrayList;
    }

    public Object lIlIl(int i, StringBuffer stringBuffer) {
        Object objLiil1L1l = JavaModelManager.m15021().Liil1L1l(this);
        mo10343iIIi1(i, stringBuffer, objLiil1L1l, true);
        return objLiil1L1l;
    }

    /* JADX INFO: renamed from: lI丨lii */
    public l1IIi1 mo10460lIlii() {
        return mo10493IL11L();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public void lLIL1(java.lang.StringBuffer r5, java.lang.String r6) {
        /*
            r4 = this;
            int r0 = r6.length()
            r1 = 0
        L5:
            if (r1 < r0) goto L8
            return
        L8:
            char r2 = r6.charAt(r1)
            r3 = 33
            if (r2 == r3) goto L37
            r3 = 35
            if (r2 == r3) goto L37
            r3 = 37
            if (r2 == r3) goto L37
            r3 = 47
            if (r2 == r3) goto L37
            r3 = 64
            if (r2 == r3) goto L37
            r3 = 39
            if (r2 == r3) goto L37
            r3 = 40
            if (r2 == r3) goto L37
            r3 = 60
            if (r2 == r3) goto L37
            r3 = 61
            if (r2 == r3) goto L37
            switch(r2) {
                case 91: goto L37;
                case 92: goto L37;
                case 93: goto L37;
                case 94: goto L37;
                default: goto L33;
            }
        L33:
            switch(r2) {
                case 123: goto L37;
                case 124: goto L37;
                case 125: goto L37;
                case 126: goto L37;
                default: goto L36;
            }
        L36:
            goto L3c
        L37:
            r3 = 92
            r5.append(r3)
        L3c:
            r5.append(r2)
            int r1 = r1 + 1
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.LlLI1.lLIL1(java.lang.StringBuffer, java.lang.String):void");
    }

    public L11I li() {
        lI11lLL();
        return null;
    }

    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        mo10473l1L(stringBuffer);
        if (obj == null) {
            stringBuffer.append(" (not open)");
        }
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public Object m15102li1Ii1i(Object obj, boolean z, p165lil.llI lli2) {
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        boolean zM15046iILilI = javaModelManagerM15021.m15046iILilI();
        try {
            HashMap mapM15033LIl = javaModelManagerM15021.m15033LIl();
            mo10454iI1L1Ll(obj, mapM15033LIl, lli2);
            if (obj == null) {
                obj = mapM15033LIl.get(this);
            }
            if (obj == null && (obj = javaModelManagerM15021.m15029IIi(this)) != null) {
                if (!zM15046iILilI) {
                    javaModelManagerM15021.li();
                }
                return obj;
            }
            if (obj == null) {
                iIl1il iil1il = (iIl1il) mo10460lIlii();
                if (mapM15033LIl.containsKey(iil1il)) {
                    iil1il.Li();
                }
                throw m15100IL1iLI();
            }
            if (!zM15046iILilI) {
                obj = javaModelManagerM15021.LL(this, obj, z, mapM15033LIl);
            }
            if (!zM15046iILilI) {
                javaModelManagerM15021.li();
            }
            return obj;
        } catch (Throwable th) {
            if (!zM15046iILilI) {
                javaModelManagerM15021.li();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 丨丨l丨1L */
    public void mo10473l1L(StringBuffer stringBuffer) {
        stringBuffer.append(IL1Iii());
    }
}
