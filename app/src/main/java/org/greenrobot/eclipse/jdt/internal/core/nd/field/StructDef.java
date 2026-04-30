package org.greenrobot.eclipse.jdt.internal.core.nd.field;

import IL1lIiiI.lL;
import Liil.C1283il;
import Liil.I11L;
import Liil.I11li1;
import Liil.ILL;
import Liil.L11I;
import Liil.LlLI1;
import Liil.iILLL1;
import Liil.iIi1;
import Liil.iIlLiL;
import Liil.lIiI;
import Liil.llliI;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p156lL1Ll.I1I;
import p156lL1Ll.IiL;
import p156lL1Ll.lLi1LL;
import p220L1LLL.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class StructDef {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Set f32756I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Class f32757IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public List f32758ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public StructDef f32759ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public lLi1LL f18805ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f32760Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List f18806IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f18807IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f32761Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public DeletionSemantics f32762LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public List f18808Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public List f18809L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List f18810iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f18811lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f18812lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final lL.I1I f18813llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f18814lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f18815il;

    public enum DeletionSemantics {
        EXPLICIT,
        OWNED,
        REFCOUNTED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static DeletionSemantics[] valuesCustom() {
            DeletionSemantics[] deletionSemanticsArrValuesCustom = values();
            int length = deletionSemanticsArrValuesCustom.length;
            DeletionSemantics[] deletionSemanticsArr = new DeletionSemantics[length];
            System.arraycopy(deletionSemanticsArrValuesCustom, 0, deletionSemanticsArr, 0, length);
            return deletionSemanticsArr;
        }
    }

    public class IL1Iii implements lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Constructor f32763I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f32765ILil;

        public IL1Iii(String str, Constructor constructor) {
            this.f32765ILil = str;
            this.f32763I1I = constructor;
        }

        @Override // p156lL1Ll.lLi1LL
        public Class I1I() {
            return StructDef.this.f32757IL1Iii;
        }

        @Override // p156lL1Ll.lLi1LL
        public int IL1Iii() {
            return StructDef.this.m15180L111();
        }

        @Override // p156lL1Ll.lLi1LL
        public Object ILil(IiL iiL, long j) {
            if (StructDef.this.f18811lIiI) {
                throw new UnsupportedOperationException("Attempting to instantiate abstract class" + this.f32765ILil);
            }
            try {
                return this.f32763I1I.newInstance(iiL, Long.valueOf(j));
            } catch (IllegalAccessException e) {
                e = e;
                throw new RuntimeException("Error in AutoTypeFactory", e);
            } catch (InstantiationException e2) {
                e = e2;
                throw new RuntimeException("Error in AutoTypeFactory", e);
            } catch (InvocationTargetException e3) {
                Throwable cause = e3.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new RuntimeException("Error in AutoTypeFactory", e3);
            }
        }
    }

    public StructDef(Class cls) {
        this(cls, null);
    }

    public StructDef(Class cls, StructDef structDef) {
        this(cls, structDef, Modifier.isAbstract(cls.getModifiers()));
    }

    public static StructDef I11L(Class cls, StructDef structDef) {
        return new StructDef(cls, structDef, true);
    }

    public static StructDef I11li1(Class cls, StructDef structDef) {
        return new StructDef(cls, structDef);
    }

    public static StructDef iIlLiL(Class cls) {
        return new StructDef(cls);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static StructDef m15176lL(Class cls) {
        return new StructDef(cls, null, true);
    }

    public Liil.IiL I1I() {
        Liil.IiL iiL = new Liil.IiL(m15186lIII(), this.f18806IL.size());
        IL1Iii(iiL);
        return iiL;
    }

    public LlLI1 ILL() {
        LlLI1 llLI1 = new LlLI1(m15186lIII(), this.f18806IL.size());
        IL1Iii(llLI1);
        return llLI1;
    }

    public iILLL1 ILil() {
        iILLL1 iilll1 = new iILLL1(m15186lIII(), this.f18806IL.size());
        IL1Iii(iilll1);
        return iilll1;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public iIlLiL m15177ILl() {
        iIlLiL iillil = new iIlLiL(m15186lIII(), this.f18806IL.size());
        IL1Iii(iillil);
        Ilil(iillil);
        return iillil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m15178IL(StructDef structDef) {
        if (!structDef.LL1IL(new HashSet(), this)) {
            if (this.f32756I1I.add(structDef)) {
                this.f32759ILil.f18810iILLL1.add(this);
            }
        } else {
            throw new IllegalArgumentException("Circular dependency detected. Struct " + m15186lIII() + " and struct " + structDef.m15186lIII() + " both depend on one another");
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ILL m15179IiL() {
        ILL ill = new ILL(m15186lIII(), this.f18806IL.size());
        IL1Iii(ill);
        return ill;
    }

    public final boolean LL1IL(Set set, StructDef structDef) {
        for (StructDef structDef2 : this.f18810iILLL1) {
            if (set.add(structDef2) && (structDef2.equals(structDef) || structDef2.LL1IL(set, structDef))) {
                return true;
            }
        }
        return false;
    }

    public final boolean Lil() {
        Iterator it = this.f32756I1I.iterator();
        while (it.hasNext()) {
            if (!((StructDef) it.next()).LlLI1()) {
                return false;
            }
        }
        return true;
    }

    public boolean LlLI1() {
        return this.f18814lLi1LL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public lIiI m15182L11I() {
        lIiI liii = new lIiI(m15186lIII(), this.f18806IL.size());
        IL1Iii(liii);
        return liii;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public Class m15183LlLLL() {
        return this.f32757IL1Iii;
    }

    public final void iIi1() {
        StructDef structDef = this.f32759ILil;
        int iM15180L111 = structDef == null ? 0 : structDef.m15180L111();
        for (I11L i11l : this.f18806IL) {
            int iIL1Iii = ILil.IL1Iii(iM15180L111, i11l.getAlignment());
            i11l.I1I(iIL1Iii);
            iM15180L111 = iIL1Iii + i11l.IL1Iii();
        }
        this.f18807IiL = iM15180L111;
        if (this.f18815il) {
            this.f32762LlLI1 = DeletionSemantics.REFCOUNTED;
        } else if (this.f18808Ll1.isEmpty()) {
            StructDef structDef2 = this.f32759ILil;
            if (structDef2 != null) {
                this.f32762LlLI1 = structDef2.f32762LlLI1;
            } else {
                this.f32762LlLI1 = DeletionSemantics.EXPLICIT;
            }
        } else {
            this.f32762LlLI1 = DeletionSemantics.OWNED;
        }
        StructDef structDef3 = this.f32759ILil;
        if (structDef3 != null) {
            DeletionSemantics deletionSemantics = this.f32762LlLI1;
            DeletionSemantics deletionSemantics2 = structDef3.f32762LlLI1;
            if (deletionSemantics != deletionSemantics2 && deletionSemantics2 != DeletionSemantics.EXPLICIT) {
                throw new IllegalStateException("A class (" + this.f32757IL1Iii.getName() + ") that uses " + this.f32762LlLI1.toString() + " deletion semantics may not inherit from a class that uses " + this.f32759ILil.f32762LlLI1.toString() + " semantics");
            }
        }
        this.f18814lLi1LL = true;
        for (StructDef structDef4 : this.f18810iILLL1) {
            if (structDef4.f32760Ilil) {
                structDef4.iIi1();
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public C1283il m15184iILLL1() {
        C1283il c1283il = new C1283il(m15186lIII(), this.f18806IL.size());
        IL1Iii(c1283il);
        return c1283il;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public iIi1 m15185lIiI() {
        iIi1 iii1 = new iIi1(m15186lIII(), this.f18806IL.size());
        IL1Iii(iii1);
        return iii1;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public String m15186lIII() {
        return this.f32757IL1Iii.getSimpleName();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m15187lIlii() {
        if (!this.f18814lLi1LL) {
            throw new IllegalStateException("Must call done() before using the struct");
        }
    }

    public void llliI() {
        if (this.f32760Ilil) {
            throw new IllegalStateException("May not call done() more than once");
        }
        this.f32760Ilil = true;
        if (Lil()) {
            iIi1();
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m15188llL1ii() {
        if (this.f32760Ilil) {
            throw new IllegalStateException("May not modify a StructDef after done() has been called");
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L11I m15189lLi1LL() {
        L11I l11i = new L11I(m15186lIII(), this.f18806IL.size());
        IL1Iii(l11i);
        return l11i;
    }

    public String toString() {
        return this.f32757IL1Iii.getName();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public lLi1LL m15191l() {
        return this.f18805ILl;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int m151931() {
        return this.f18806IL.size();
    }

    public StructDef(Class cls, StructDef structDef, boolean z) {
        Constructor constructor;
        this.f32756I1I = new HashSet();
        this.f18806IL = new ArrayList();
        this.f18810iILLL1 = new ArrayList();
        this.f18809L11I = new ArrayList();
        this.f32758ILL = new ArrayList();
        this.f18808Ll1 = new ArrayList();
        this.f18813llL1ii = lL.m319IL("Destructing struct " + cls.getSimpleName());
        this.f32757IL1Iii = cls;
        this.f18812lIlii = p156lL1Ll.L11I.class.isAssignableFrom(cls);
        this.f32759ILil = structDef;
        if (structDef != null) {
            m15178IL(structDef);
        }
        this.f18811lIiI = z;
        String name = cls.getName();
        if (this.f18811lIiI) {
            constructor = null;
        } else {
            try {
                constructor = cls.getConstructor(IiL.class, Long.TYPE);
            } catch (NoSuchMethodException | SecurityException unused) {
                throw new IllegalArgumentException("The node class " + name + " does not have an appropriate constructor for it to be used with Nd");
            }
        }
        this.f32761Lil = I1I.class.isAssignableFrom(cls);
        this.f18805ILl = new IL1Iii(name, constructor);
    }

    public void IL1Iii(I11L i11l) {
        m15188llL1ii();
        this.f18806IL.add(i11l);
    }

    public void Ilil(I11li1 i11li1) {
        m15188llL1ii();
        this.f18809L11I.add(i11li1);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public int m15180L111() {
        m15187lIlii();
        return this.f18807IiL;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m15181Ll1(llliI lllii) {
        m15188llL1ii();
        this.f32758ILL.add(lllii);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m15190il(llliI lllii) {
        m15188llL1ii();
        this.f18808Ll1.add(lllii);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public StructDef m15192LLlI1() {
        m15188llL1ii();
        this.f18815il = true;
        return this;
    }
}
