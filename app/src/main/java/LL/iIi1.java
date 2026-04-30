package ll;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.iIilII1;
import org.greenrobot.eclipse.jface.text.BadLocationException;
import org.greenrobot.eclipse.jface.text.BadPositionCategoryException;
import p2841.AbstractC3824IiL;
import p2841.AbstractC3826Lil;
import p2841.I;
import p2841.IlILI;
import p2841.LL1IL;
import p2841.LlLLL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class iIi1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f31398I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f31399IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f31401ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final C1 f31402Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final I11L f17244IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Map f17255lLi1LL;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static final InterfaceC3674il f17242 = new lLi1LL("");

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public static final InterfaceC3674il f31395llI = new lLi1LL(" ");

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static final InterfaceC3674il f17241l1IIi1 = new lLi1LL(" : ");

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final InterfaceC3674il f17250iILLL1 = new IiL("A a={};", "a={", 2);

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final InterfaceC3674il f17245IiL = new IiL("void a() {}", ") {", 4);

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final InterfaceC3674il f17248L11I = new IiL("try {} finally {}", "} finally {", 2);

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final InterfaceC3674il f17256il = new IiL("try {} catch(Exception e) {}", "} c", 2);

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final InterfaceC3674il f31400ILL = new IiL("String value() default 1;", ") default 1", 4);

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final InterfaceC3674il f17247Ll1 = new IiL("enum E { A(){void foo(){}} }", "){v", 8);

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final InterfaceC3674il f17251lIiI = new IiL("enum E { A(){void foo(){ }}, B}", "}},", 8);

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final InterfaceC3674il f17243ILl = new IiL("A<? extends B> a;", "? extends B", 4);

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final InterfaceC3674il f31404Lil = new IiL("A<? super B> a;", "? super B", 4);

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final InterfaceC3674il f31405LlLI1 = new IiL("enum E { X;}", "{ X", 8);

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final InterfaceC3674il f17254llL1ii = new IiL("@A @B class C {}", "A @", 8);

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final InterfaceC3674il f17253lIlii = new IiL("void foo(@A @B C p) { }", "A @", 4);

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public final InterfaceC3674il f31406iIi1 = new IiL("@A @B C p;", "A @", 2);

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final InterfaceC3674il f31407iIlLiL = new IiL("C<@A @B D> l;", "A @", 2);

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public final InterfaceC3674il f31397I11li1 = new IiL("void foo(A ... a) { }", "A .", 4);

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final InterfaceC3674il f17257lL = new IiL("try (A a = new A(); B b = new B()) {}", "; B", 2);

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public final InterfaceC3674il f31396I11L = new IiL("try (A a = new A(); B b = new B()) {}", "y (", 2);

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public final ILil f31408llliI = new IL("if (true)", "else{}", 8);

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final ILil f17258l = new I1I("if (true)", 8);

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final ILil f172601 = new I1I("if (true) foo();else ", 15);

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final ILil f17249LlLLL = new I1I("if (true) {}else ", 11);

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final InterfaceC3674il f17252lIII = new IiL("case A, B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, 1);

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public final ILil f31403LL1IL = new I1I("for (;;) ", 7);

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final ILil f17246L111 = new I1I("while (true)", 11);

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final ILil f17259LLlI1 = new IL("do ", "while (true);", 1);

    public class I1I implements ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f31410IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f31411ILil;

        public I1I(String str, int i) {
            this.f31411ILil = i;
            this.f31410IL1Iii = str;
        }

        @Override // ll.iIi1.ILil
        public String[] IL1Iii(int i, AbstractC3824IiL abstractC3824IiL, C1 c1) {
            String strIlil = String.valueOf(this.f31410IL1Iii) + lIlii.IL1Iii(abstractC3824IiL, c1);
            iI11.iIlLiL iillil = new iI11.iIlLiL(this.f31411ILil, (this.f31410IL1Iii.length() + 1) - this.f31411ILil);
            p233L1.lLi1LL lli1llM13311iILLL1 = iIi1.this.m13311iILLL1(2, strIlil, 0, strIlil.length(), i);
            if (lli1llM13311iILLL1 != null) {
                strIlil = iIi1.Ilil(strIlil, lli1llM13311iILLL1, new iI11.iIlLiL[]{iillil});
            }
            int i2 = iillil.f29901IL1Iii;
            return new String[]{strIlil.substring(i2 + 1, (i2 + iillil.f29902ILil) - 1), ""};
        }
    }

    public class IL1Iii extends iI11.lLi1LL {
        @Override // iI11.lLi1LL
        public boolean Ilil() {
            int i = this.f15170IL;
            int i2 = this.f29909Ilil + i;
            iI11.iIlLiL iillil = this.f29908ILil;
            int i3 = iillil.f29901IL1Iii;
            if (i >= i3 || i3 + iillil.f29902ILil >= i2) {
                return true;
            }
            iillil.f29901IL1Iii = i2;
            return false;
        }

        public IL1Iii(String str) {
            super(str);
        }
    }

    public interface ILil {
        String[] IL1Iii(int i, AbstractC3824IiL abstractC3824IiL, C1 c1);
    }

    /* JADX INFO: renamed from: ll.iIi1$I丨L, reason: invalid class name */
    public class IL implements ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f31412I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f31413IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f31414ILil;

        public IL(String str, String str2, int i) {
            this.f31412I1I = i;
            this.f31414ILil = str2;
            this.f31413IL1Iii = str;
        }

        @Override // ll.iIi1.ILil
        public String[] IL1Iii(int i, AbstractC3824IiL abstractC3824IiL, C1 c1) {
            String strIL1Iii = lIlii.IL1Iii(abstractC3824IiL, c1);
            int length = this.f31413IL1Iii.length();
            int length2 = (strIL1Iii.length() + length) - 1;
            String strIlil = String.valueOf(this.f31413IL1Iii) + strIL1Iii + this.f31414ILil;
            int i2 = this.f31412I1I;
            iI11.iIlLiL iillil = new iI11.iIlLiL(i2, (length + 1) - i2);
            iI11.iIlLiL iillil2 = new iI11.iIlLiL(length2, 2);
            p233L1.lLi1LL lli1llM13311iILLL1 = iIi1.this.m13311iILLL1(2, strIlil, 0, strIlil.length(), i);
            if (lli1llM13311iILLL1 != null) {
                strIlil = iIi1.Ilil(strIlil, lli1llM13311iILLL1, new iI11.iIlLiL[]{iillil, iillil2});
            }
            int i3 = iillil.f29901IL1Iii;
            String strSubstring = strIlil.substring(i3 + 1, (i3 + iillil.f29902ILil) - 1);
            int i4 = iillil2.f29901IL1Iii;
            return new String[]{strSubstring, strIlil.substring(i4 + 1, (i4 + iillil2.f29902ILil) - 1)};
        }
    }

    /* JADX INFO: renamed from: ll.iIi1$I丨iL, reason: invalid class name */
    public class IiL implements InterfaceC3674il {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f31415I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f31416IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f31417ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f17262IL;

        @Override // ll.iIi1.InterfaceC3674il
        public String IL1Iii(int i) {
            iI11.iIlLiL iillil = new iI11.iIlLiL(this.f31415I1I, this.f17262IL);
            String strIlil = this.f31417ILil;
            p233L1.lLi1LL lli1llM13311iILLL1 = iIi1.this.m13311iILLL1(this.f31416IL1Iii, strIlil, 0, strIlil.length(), i);
            if (lli1llM13311iILLL1 != null) {
                strIlil = iIi1.Ilil(strIlil, lli1llM13311iILLL1, new iI11.iIlLiL[]{iillil});
            }
            int i2 = iillil.f29901IL1Iii;
            return strIlil.substring(i2 + 1, (i2 + iillil.f29902ILil) - 1);
        }

        public IiL(String str, String str2, int i) {
            this.f31415I1I = str.indexOf(str2);
            this.f17262IL = str2.length();
            this.f31417ILil = str;
            this.f31416IL1Iii = i;
        }
    }

    /* JADX INFO: renamed from: ll.iIi1$L丨1丨1丨I, reason: invalid class name */
    public static class L11I extends iI11.iIlLiL {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Object f17263IL;
    }

    /* JADX INFO: renamed from: ll.iIi1$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends lIlii {

        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public ArrayList f17264lL;

        public iILLL1(C1 c1) {
            super(c1);
            this.f17264lL = new ArrayList();
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final L11I m13314ILl(Object obj, int i, int i2) {
            L11I l11i = new L11I();
            l11i.f29901IL1Iii = i;
            l11i.f29902ILil = i2;
            l11i.f17263IL = obj;
            this.f17264lL.add(l11i);
            return l11i;
        }

        public final void Lil(Object obj, int i) {
            for (int size = this.f17264lL.size() - 1; size >= 0; size--) {
                L11I l11i = (L11I) this.f17264lL.get(size);
                if (l11i.f17263IL == obj) {
                    l11i.f29902ILil = i - l11i.f29901IL1Iii;
                    return;
                }
            }
        }

        public L11I[] LlLI1() {
            ArrayList arrayList = this.f17264lL;
            return (L11I[]) arrayList.toArray(new L11I[arrayList.size()]);
        }

        @Override // p2841.AbstractC3828Ll1
        public void postVisit(AbstractC3824IiL abstractC3824IiL) {
            Object objIL1Iii = iIi1.this.m13309Ll1().IL1Iii(abstractC3824IiL);
            if (objIL1Iii != null) {
                Lil(objIL1Iii, this.f31431IL1Iii.length());
            }
            iIi1.this.m13308IiL().ILL(abstractC3824IiL);
        }

        @Override // p2841.AbstractC3828Ll1
        public void preVisit(AbstractC3824IiL abstractC3824IiL) {
            iIi1.this.m13308IiL().ILL(abstractC3824IiL);
            Object objIL1Iii = iIi1.this.m13309Ll1().IL1Iii(abstractC3824IiL);
            if (objIL1Iii != null) {
                m13314ILl(objIL1Iii, this.f31431IL1Iii.length(), 0);
            }
        }

        @Override // ll.lIlii, p2841.AbstractC3828Ll1
        public boolean visit(LlLLL llLLL) {
            if (!iIi1.this.m13309Ll1().ILil(llLLL)) {
                return super.visit(llLLL);
            }
            ILL(llLLL, LlLLL.f20629Ll1, null);
            return false;
        }
    }

    /* JADX INFO: renamed from: ll.iIi1$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL implements InterfaceC3674il {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f31420IL1Iii;

        @Override // ll.iIi1.InterfaceC3674il
        public String IL1Iii(int i) {
            return this.f31420IL1Iii;
        }

        public lLi1LL(String str) {
            this.f31420IL1Iii = str;
        }
    }

    /* JADX INFO: renamed from: ll.iIi1$丨il, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC3674il {
        String IL1Iii(int i);
    }

    public static String Ilil(String str, p233L1.lLi1LL lli1ll, iI11.iIlLiL[] iillilArr) {
        try {
            iI11.iILLL1 iilll1I1I = I1I(str, iillilArr);
            lli1ll.m15837iILLL1(iilll1I1I, 0);
            if (iillilArr != null) {
                for (iI11.iIlLiL iillil : iillilArr) {
                    p165lil.LlLLL.m13237lLi1LL(!iillil.f29900I1I, "Position got deleted");
                }
            }
            return iilll1I1I.get();
        } catch (BadLocationException e) {
            p165lil.LlLLL.m13237lLi1LL(false, "Fromatter created edits with wrong positions: " + e.getMessage());
            return null;
        }
    }

    public static iI11.iILLL1 I1I(String str, iI11.iIlLiL[] iillilArr) {
        iI11.iILLL1 iilll1 = new iI11.iILLL1(str);
        if (iillilArr != null) {
            try {
                iilll1.m10022ILl("myCategory");
                iilll1.Lil(new IL1Iii("myCategory"));
                for (int i = 0; i < iillilArr.length; i++) {
                    try {
                        iilll1.m10035lIiI("myCategory", iillilArr[i]);
                    } catch (BadLocationException e) {
                        throw new IllegalArgumentException("Position outside of string. offset: " + iillilArr[i].f29901IL1Iii + ", length: " + iillilArr[i].f29902ILil + ", string size: " + str.length(), e);
                    }
                }
            } catch (BadPositionCategoryException unused) {
            }
        }
        return iilll1;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static p233L1.lLi1LL m13306lIiI(p233L1.lLi1LL lli1ll, int i) {
        p233L1.lLi1LL i1i;
        if (lli1ll instanceof p233L1.IL) {
            p233L1.IL il2 = (p233L1.IL) lli1ll;
            i1i = new p233L1.IL(il2.iIlLiL() - i, il2.iIi1(), il2.m15825L11());
        } else if (lli1ll instanceof p233L1.ILil) {
            p233L1.ILil iLil = (p233L1.ILil) lli1ll;
            i1i = new p233L1.ILil(iLil.iIlLiL() - i, iLil.m15824L11());
        } else if (lli1ll instanceof p233L1.IL1Iii) {
            p233L1.IL1Iii iL1Iii = (p233L1.IL1Iii) lli1ll;
            i1i = new p233L1.IL1Iii(iL1Iii.iIlLiL() - i, iL1Iii.iIi1());
        } else {
            if (!(lli1ll instanceof p233L1.I1I)) {
                return null;
            }
            i1i = new p233L1.I1I();
        }
        for (p233L1.lLi1LL lli1ll2 : lli1ll.LlLI1()) {
            p233L1.lLi1LL lli1llM13306lIiI = m13306lIiI(lli1ll2, i);
            if (lli1llM13306lIiI != null) {
                i1i.ILil(lli1llM13306lIiI);
            }
        }
        return i1i;
    }

    public String IL1Iii(String str, int i, String str2) {
        return p186ll.I1I.ILil(str, i, this.f31401ILil, this.f31398I1I, str2, this.f31399IL1Iii);
    }

    public String ILL() {
        return this.f31399IL1Iii;
    }

    public int ILil(String str) {
        return p186ll.I1I.m14208Ll1(str, this.f31401ILil, this.f31398I1I);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m13307IL(int i) {
        return iIilII1.IL1Iii(this.f17255lLi1LL).IL1Iii(i);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public C1 m13308IiL() {
        return this.f31402Ilil;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I11L m13309Ll1() {
        return this.f17244IL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String m13310L11I(AbstractC3824IiL abstractC3824IiL, int i, Collection collection) {
        iILLL1 iilll1 = new iILLL1(this.f31402Ilil);
        abstractC3824IiL.ILil(iilll1);
        L11I[] l11iArrLlLI1 = iilll1.LlLI1();
        Collections.addAll(collection, l11iArrLlLI1);
        String strM13321iILLL1 = iilll1.m13321iILLL1();
        p233L1.lLi1LL lli1llM13312lLi1LL = m13312lLi1LL(abstractC3824IiL, strM13321iILLL1, i);
        if (lli1llM13312lLi1LL == null) {
            if (i <= 0) {
                return strM13321iILLL1;
            }
            String strM13307IL = m13307IL(i);
            p233L1.IL[] ilArrM14206IL = p186ll.I1I.m14206IL(strM13321iILLL1, 0, this.f31401ILil, this.f31398I1I, strM13307IL);
            p233L1.I1I i1i = new p233L1.I1I();
            i1i.ILil(new p233L1.ILil(0, strM13307IL));
            i1i.I1I(ilArrM14206IL);
            lli1llM13312lLi1LL = i1i;
        }
        return Ilil(strM13321iILLL1, lli1llM13312lLi1LL, l11iArrLlLI1);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public p233L1.lLi1LL m13311iILLL1(int i, String str, int i2, int i3, int i4) {
        return iIilII1.IL1Iii(this.f17255lLi1LL).ILil(i, str, i2, i3, i4, this.f31399IL1Iii);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final p233L1.lLi1LL m13312lLi1LL(AbstractC3824IiL abstractC3824IiL, String str, int i) {
        String str2;
        int i2;
        int i3 = 2;
        String str3 = "";
        if (abstractC3824IiL instanceof IlILI) {
            if (abstractC3824IiL.LlLI1() == 49) {
                str3 = "switch(1) {";
                str2 = "}";
                i2 = 2;
            }
            i2 = i3;
            str2 = "";
        } else {
            if (!(abstractC3824IiL instanceof I) || abstractC3824IiL.LlLI1() == 58) {
                if (abstractC3824IiL instanceof LL1IL) {
                    str2 = "";
                } else {
                    switch (abstractC3824IiL.LlLI1()) {
                        case 1:
                            str3 = "new A()";
                            i2 = 2;
                            str2 = ";";
                            break;
                        case 5:
                        case 39:
                        case 43:
                        case 74:
                        case 75:
                            str3 = "void m(final ";
                            str2 = " x);";
                            break;
                        case 12:
                            str3 = "try {}";
                            str2 = "";
                            i2 = 2;
                            break;
                        case 15:
                            str2 = "";
                            i2 = 8;
                            break;
                        case 26:
                        case 29:
                        case 35:
                            break;
                        case 44:
                            str3 = "void m(";
                            str2 = ");";
                            break;
                        case 58:
                            i2 = 2;
                            str2 = ";";
                            break;
                        case 59:
                            str3 = "A ";
                            i2 = 2;
                            str2 = ";";
                            break;
                        case 73:
                            str3 = "class X<";
                            str2 = "> {}";
                            i2 = 8;
                            break;
                        case 76:
                            str3 = "A<";
                            str2 = "> x;";
                            break;
                        case 80:
                            str3 = "@Author(";
                            str2 = ") class x {}";
                            i2 = 8;
                            break;
                        case 83:
                            str2 = " class x {}";
                            i2 = 8;
                            break;
                        case 93:
                        case 99:
                            i2 = 128;
                            str2 = "";
                            break;
                        default:
                            return null;
                    }
                }
                i2 = 4;
            } else if (!(abstractC3824IiL instanceof AbstractC3826Lil)) {
                i3 = 1;
                i2 = i3;
                str2 = "";
            }
            str2 = "\nclass A {}";
            i2 = 8;
        }
        p233L1.lLi1LL lli1llM13311iILLL1 = m13311iILLL1(i2, str3 + str + str2, str3.length(), str.length(), i);
        return str3.length() > 0 ? m13306lIiI(lli1llM13311iILLL1, str3.length()) : lli1llM13311iILLL1;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String m13313il(String str) {
        return p186ll.I1I.I1I(str, this.f31401ILil, this.f31398I1I);
    }

    public iIi1(I11L i11l, C1 c1, Map map, String str) {
        Map map2;
        this.f17244IL = i11l;
        this.f31402Ilil = c1;
        if (map == null) {
            map2 = I1L11L.ILL();
        } else {
            map2 = new HashMap(map);
        }
        this.f17255lLi1LL = map2;
        map2.put("org.greenrobot.eclipse.jdt.core.formatter.alignment_for_resources_in_try", p186ll.ILil.IL1Iii(true, 5, 0));
        this.f31399IL1Iii = str;
        this.f31401ILil = p186ll.I1I.m14210iILLL1(map);
        this.f31398I1I = p186ll.I1I.Ilil(map);
    }
}
