package com.bumptech.glide;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.request.RequestCoordinator;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p048LIl.Ll1;
import p143l1IIi1.ILL;
import p184li11.IL;
import p184li11.iILLL1;

/* JADX INFO: renamed from: com.bumptech.glide.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IiL extends p184li11.IL1Iii implements Cloneable {

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public static final IL f44901iIl = (IL) ((IL) ((IL) new IL().m13976L11I(ILL.f30918I1I)).ILI1Ll(Priority.LOW)).m13984iil1(true);

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public boolean f24860ILI1Ll;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public final IL f24861LI11;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public List f24862LL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public AbstractC1844il f24863LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public Object f24864Liil1L1l;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public final ILil f4491iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public IiL f4492iI1LI;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public final Context f24865ill1LI1l;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public IiL f4493i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public boolean f4494iILiiLl = true;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public final L11I f4495lIIiIlL;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public boolean f4496l;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public Float f44971;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final Class f4498i11LL;

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public iIilII1.ILL m4195IL1iLI(iIilII1.ILL ill) {
        return m4200li1Ii1i(ill, null, p048LIl.IL.ILil());
    }

    /* JADX INFO: renamed from: com.bumptech.glide.I丨iL$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f24866IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final /* synthetic */ int[] f24867ILil;

        static {
            int[] iArr = new int[Priority.values().length];
            f24867ILil = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24867ILil[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24867ILil[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24867ILil[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f24866IL1Iii = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24866IL1Iii[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24866IL1Iii[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f24866IL1Iii[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f24866IL1Iii[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f24866IL1Iii[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f24866IL1Iii[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f24866IL1Iii[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public final Priority m4188I11IIi(Priority priority) {
        int i = IL1Iii.f24867ILil[priority.ordinal()];
        if (i == 1) {
            return Priority.NORMAL;
        }
        if (i == 2) {
            return Priority.HIGH;
        }
        if (i == 3 || i == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + m14000iILLl());
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public final p184li11.ILil m4189IL11L(Object obj, iIilII1.ILL ill, p184li11.I1I i1i, RequestCoordinator requestCoordinator, AbstractC1844il abstractC1844il, Priority priority, int i, int i2, p184li11.IL1Iii iL1Iii, Executor executor) {
        com.bumptech.glide.request.IL1Iii iL1Iii2;
        RequestCoordinator requestCoordinator2;
        Object obj2;
        iIilII1.ILL ill2;
        p184li11.I1I i1i2;
        AbstractC1844il abstractC1844il2;
        Priority priority2;
        int i3;
        int i4;
        p184li11.IL1Iii iL1Iii3;
        Executor executor2;
        IiL iiL;
        if (this.f4492iI1LI != null) {
            iL1Iii2 = new com.bumptech.glide.request.IL1Iii(obj, requestCoordinator);
            requestCoordinator2 = iL1Iii2;
            iiL = this;
            obj2 = obj;
            ill2 = ill;
            i1i2 = i1i;
            abstractC1844il2 = abstractC1844il;
            priority2 = priority;
            i3 = i;
            i4 = i2;
            iL1Iii3 = iL1Iii;
            executor2 = executor;
        } else {
            iL1Iii2 = null;
            requestCoordinator2 = requestCoordinator;
            obj2 = obj;
            ill2 = ill;
            i1i2 = i1i;
            abstractC1844il2 = abstractC1844il;
            priority2 = priority;
            i3 = i;
            i4 = i2;
            iL1Iii3 = iL1Iii;
            executor2 = executor;
            iiL = this;
        }
        p184li11.ILil iLilL1ii1 = iiL.L1ii1(obj2, ill2, i1i2, requestCoordinator2, abstractC1844il2, priority2, i3, i4, iL1Iii3, executor2);
        if (iL1Iii2 == null) {
            return iLilL1ii1;
        }
        int iM14005 = this.f4492iI1LI.m14005();
        int iM13972L111 = this.f4492iI1LI.m13972L111();
        if (Ll1.I11li1(i, i2) && !this.f4492iI1LI.m13999i11LL()) {
            iM14005 = iL1Iii.m14005();
            iM13972L111 = iL1Iii.m13972L111();
        }
        IiL iiL2 = this.f4492iI1LI;
        com.bumptech.glide.request.IL1Iii iL1Iii4 = iL1Iii2;
        iL1Iii4.Lil(iLilL1ii1, iiL2.m4189IL11L(obj, ill, i1i, iL1Iii4, iiL2.f24863LiL1, iiL2.m14000iILLl(), iM14005, iM13972L111, this.f4492iI1LI, executor));
        return iL1Iii4;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final p184li11.ILil L1ii1(Object obj, iIilII1.ILL ill, p184li11.I1I i1i, RequestCoordinator requestCoordinator, AbstractC1844il abstractC1844il, Priority priority, int i, int i2, p184li11.IL1Iii iL1Iii, Executor executor) {
        IiL iiL = this.f4493i1I1I1l;
        if (iiL == null) {
            if (this.f44971 == null) {
                return Lli(obj, ill, i1i, iL1Iii, requestCoordinator, abstractC1844il, priority, i, i2, executor);
            }
            com.bumptech.glide.request.ILil iLil = new com.bumptech.glide.request.ILil(obj, requestCoordinator);
            iLil.m4319ILl(Lli(obj, ill, i1i, iL1Iii, iLil, abstractC1844il, priority, i, i2, executor), Lli(obj, ill, i1i, iL1Iii.clone().m13998IillIi(this.f44971.floatValue()), iLil, abstractC1844il, m4188I11IIi(priority), i, i2, executor));
            return iLil;
        }
        if (this.f4496l) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        AbstractC1844il abstractC1844il2 = iiL.f4494iILiiLl ? abstractC1844il : iiL.f24863LiL1;
        Priority priorityM14000iILLl = iiL.m13969I() ? this.f4493i1I1I1l.m14000iILLl() : m4188I11IIi(priority);
        int iM14005 = this.f4493i1I1I1l.m14005();
        int iM13972L111 = this.f4493i1I1I1l.m13972L111();
        if (Ll1.I11li1(i, i2) && !this.f4493i1I1I1l.m13999i11LL()) {
            iM14005 = iL1Iii.m14005();
            iM13972L111 = iL1Iii.m13972L111();
        }
        com.bumptech.glide.request.ILil iLil2 = new com.bumptech.glide.request.ILil(obj, requestCoordinator);
        p184li11.ILil iLilLli = Lli(obj, ill, i1i, iL1Iii, iLil2, abstractC1844il, priority, i, i2, executor);
        this.f4496l = true;
        IiL iiL2 = this.f4493i1I1I1l;
        p184li11.ILil iLilM4189IL11L = iiL2.m4189IL11L(obj, ill, i1i, iLil2, abstractC1844il2, priorityM14000iILLl, iM14005, iM13972L111, iiL2, executor);
        this.f4496l = false;
        iLil2.m4319ILl(iLilLli, iLilM4189IL11L);
        return iLil2;
    }

    public final p184li11.ILil L1li1(iIilII1.ILL ill, p184li11.I1I i1i, p184li11.IL1Iii iL1Iii, Executor executor) {
        return m4189IL11L(new Object(), ill, i1i, null, this.f24863LiL1, iL1Iii.m14000iILLl(), iL1Iii.m14005(), iL1Iii.m13972L111(), iL1Iii, executor);
    }

    public iIilII1.ILL Li(int i, int i2) {
        return m4195IL1iLI(iIilII1.IiL.ILil(this.f4495lIIiIlL, i, i2));
    }

    public final p184li11.ILil Lli(Object obj, iIilII1.ILL ill, p184li11.I1I i1i, p184li11.IL1Iii iL1Iii, RequestCoordinator requestCoordinator, AbstractC1844il abstractC1844il, Priority priority, int i, int i2, Executor executor) {
        Context context = this.f24865ill1LI1l;
        IL il2 = this.f24861LI11;
        return iILLL1.m14010l(context, il2, obj, this.f24864Liil1L1l, this.f4498i11LL, iL1Iii, i, i2, priority, ill, i1i, this.f24862LL, requestCoordinator, il2.m4187lLi1LL(), abstractC1844il.ILil(), executor);
    }

    @Override // p184li11.IL1Iii
    public boolean equals(Object obj) {
        if (obj instanceof IiL) {
            IiL iiL = (IiL) obj;
            if (super.equals(iiL) && Objects.equals(this.f4498i11LL, iiL.f4498i11LL) && this.f24863LiL1.equals(iiL.f24863LiL1) && Objects.equals(this.f24864Liil1L1l, iiL.f24864Liil1L1l) && Objects.equals(this.f24862LL, iiL.f24862LL) && Objects.equals(this.f4493i1I1I1l, iiL.f4493i1I1I1l) && Objects.equals(this.f4492iI1LI, iiL.f4492iI1LI) && Objects.equals(this.f44971, iiL.f44971) && this.f4494iILiiLl == iiL.f4494iILiiLl && this.f24860ILI1Ll == iiL.f24860ILI1Ll) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public iIilII1.ILL m4196IiIi() {
        return Li(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public final IiL m4197IlL1ll1(Uri uri, IiL iiL) {
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? iiL : m4198i(iiL);
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public final IiL m4198i(IiL iiL) {
        return (IiL) ((IiL) iiL.iIlL1(this.f24865ill1LI1l.getTheme())).li(p121ili11.IL1Iii.I1I(this.f24865ill1LI1l));
    }

    public IiL(ILil iLil, L11I l11i, Class cls, Context context) {
        this.f4491iIl1il = iLil;
        this.f4495lIIiIlL = l11i;
        this.f4498i11LL = cls;
        this.f24865ill1LI1l = context;
        this.f24863LiL1 = l11i.m4213il(cls);
        this.f24861LI11 = iLil.m4178L11I();
        m4191LL(l11i.m4205IiL());
        IL1Iii(l11i.m4207L11I());
    }

    @Override // p184li11.IL1Iii
    /* JADX INFO: renamed from: IIi1II, reason: merged with bridge method [inline-methods] */
    public IiL IL1Iii(p184li11.IL1Iii iL1Iii) {
        p048LIl.ILL.m2054IL(iL1Iii);
        return (IiL) super.IL1Iii(iL1Iii);
    }

    public IiL IL1(p184li11.I1I i1i) {
        if (m13985ili11()) {
            return clone().IL1(i1i);
        }
        this.f24862LL = null;
        return m4193iliiL(i1i);
    }

    public IiL LIiiILi(File file) {
        return m4190LLil(file);
    }

    /* JADX INFO: renamed from: LLi丨l, reason: contains not printable characters */
    public final IiL m4190LLil(Object obj) {
        if (m13985ili11()) {
            return clone().m4190LLil(obj);
        }
        this.f24864Liil1L1l = obj;
        this.f24860ILI1Ll = true;
        return (IiL) LIlLi();
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public final void m4191LL(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m4193iliiL((p184li11.I1I) it.next());
        }
    }

    @Override // p184li11.IL1Iii
    /* JADX INFO: renamed from: Li1l, reason: merged with bridge method [inline-methods] */
    public IiL clone() {
        IiL iiL = (IiL) super.clone();
        iiL.f24863LiL1 = iiL.f24863LiL1.clone();
        if (iiL.f24862LL != null) {
            iiL.f24862LL = new ArrayList(iiL.f24862LL);
        }
        IiL iiL2 = iiL.f4493i1I1I1l;
        if (iiL2 != null) {
            iiL.f4493i1I1I1l = iiL2.clone();
        }
        IiL iiL3 = iiL.f4492iI1LI;
        if (iiL3 != null) {
            iiL.f4492iI1LI = iiL3.clone();
        }
        return iiL;
    }

    public IiL Ll1(Uri uri) {
        return m4197IlL1ll1(uri, m4190LLil(uri));
    }

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public final boolean m4192LllI11(p184li11.IL1Iii iL1Iii, p184li11.ILil iLil) {
        if (!iL1Iii.m13974LlLiLL() && iLil.mo4313iILLL1()) {
            return true;
        }
        return false;
    }

    @Override // p184li11.IL1Iii
    public int hashCode() {
        return Ll1.m2070llL1ii(this.f24860ILI1Ll, Ll1.m2070llL1ii(this.f4494iILiiLl, Ll1.LlLI1(this.f44971, Ll1.LlLI1(this.f4492iI1LI, Ll1.LlLI1(this.f4493i1I1I1l, Ll1.LlLI1(this.f24862LL, Ll1.LlLI1(this.f24864Liil1L1l, Ll1.LlLI1(this.f24863LiL1, Ll1.LlLI1(this.f4498i11LL, super.hashCode())))))))));
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public IiL m4193iliiL(p184li11.I1I i1i) {
        if (m13985ili11()) {
            return clone().m4193iliiL(i1i);
        }
        if (i1i != null) {
            if (this.f24862LL == null) {
                this.f24862LL = new ArrayList();
            }
            this.f24862LL.add(i1i);
        }
        return (IiL) LIlLi();
    }

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public iIilII1.Ll1 m4194iLI(ImageView imageView) {
        p184li11.IL1Iii iL1IiiLI11;
        Ll1.IL1Iii();
        p048LIl.ILL.m2054IL(imageView);
        if (!m13989lIIiIlL() && I1IILIIL() && imageView.getScaleType() != null) {
            switch (IL1Iii.f24866IL1Iii[imageView.getScaleType().ordinal()]) {
                case 1:
                    iL1IiiLI11 = clone().LI11();
                    break;
                case 2:
                    iL1IiiLI11 = clone().LiL1();
                    break;
                case 3:
                case 4:
                case 5:
                    iL1IiiLI11 = clone().Liil1L1l();
                    break;
                case 6:
                    iL1IiiLI11 = clone().LiL1();
                    break;
                default:
                    iL1IiiLI11 = this;
                    break;
            }
        } else {
            iL1IiiLI11 = this;
        }
        return (iIilII1.Ll1) lI11lLL(this.f24861LI11.IL1Iii(imageView, this.f4498i11LL), null, iL1IiiLI11, p048LIl.IL.ILil());
    }

    public final iIilII1.ILL lI11lLL(iIilII1.ILL ill, p184li11.I1I i1i, p184li11.IL1Iii iL1Iii, Executor executor) {
        p048LIl.ILL.m2054IL(ill);
        if (this.f24860ILI1Ll) {
            p184li11.ILil iLilL1li1 = L1li1(ill, i1i, iL1Iii, executor);
            p184li11.ILil request = ill.getRequest();
            if (iLilL1li1.Ilil(request) && !m4192LllI11(iL1Iii, request)) {
                if (!((p184li11.ILil) p048LIl.ILL.m2054IL(request)).isRunning()) {
                    request.mo4316il();
                }
                return ill;
            }
            this.f4495lIIiIlL.Ilil(ill);
            ill.setRequest(iLilL1li1);
            this.f4495lIIiIlL.I11li1(ill, iLilL1li1);
            return ill;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    public IiL lIlIl(Integer num) {
        return m4198i(m4190LLil(num));
    }

    /* JADX INFO: renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    public IiL m4199iIIi1(Object obj) {
        return m4190LLil(obj);
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public iIilII1.ILL m4200li1Ii1i(iIilII1.ILL ill, p184li11.I1I i1i, Executor executor) {
        return lI11lLL(ill, i1i, this, executor);
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public IiL m4201llI11I(IiL iiL) {
        if (m13985ili11()) {
            return clone().m4201llI11I(iiL);
        }
        this.f4492iI1LI = iiL;
        return (IiL) LIlLi();
    }

    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public IiL m4202l1L(String str) {
        return m4190LLil(str);
    }
}
