package Il1iLLi;

import java.util.Arrays;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.apache.commons.io.FileUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public AbstractC3741ILl f21567IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public iILLL1[] f21568ILil;

    public static ILil I1I(char[][] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill, C3742il c3742il) {
        AbstractC3741ILl abstractC3741ILlIll1LI1l = c3742il.ill1LI1l(cArr, ill, null);
        if (!abstractC3741ILlIll1LI1l.Lil()) {
            abstractC3741ILlIll1LI1l = ((IillIi) abstractC3741ILlIll1LI1l).f476IIL;
        }
        return c3742il.llliI(abstractC3741ILlIll1LI1l, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18368I1IlL);
    }

    public static ILil ILil(char[][] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill, C3742il c3742il) {
        return c3742il.llliI(c3742il.ill1LI1l(cArr, ill, null), org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18368I1IlL);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m565L11I(AbstractC3741ILl abstractC3741ILl, iILLL1[] iilll1Arr) {
        int length = iilll1Arr.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            iILLL1 iilll1 = iilll1Arr[length];
            I1L11L[] i1l11lArrMo632LlLiLL = abstractC3741ILl.mo632LlLiLL(iilll1.ILil());
            if (i1l11lArrMo632LlLiLL != null && i1l11lArrMo632LlLiLL.length == 1) {
                iilll1.Ilil(i1l11lArrMo632LlLiLL[0]);
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void mo566IiL() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ILil)) {
            return false;
        }
        ILil iLil = (ILil) obj;
        if (mo568lLi1LL() != iLil.mo568lLi1LL()) {
            return false;
        }
        iILLL1[] iilll1ArrMo567iILLL1 = mo567iILLL1();
        iILLL1[] iilll1ArrMo567iILLL12 = iLil.mo567iILLL1();
        int length = iilll1ArrMo567iILLL1.length;
        if (length != iilll1ArrMo567iILLL12.length) {
            return false;
        }
        for (iILLL1 iilll1 : iilll1ArrMo567iILLL1) {
            for (int i = 0; i < length; i++) {
                iILLL1 iilll12 = iilll1ArrMo567iILLL12[i];
                if (iilll1.f32580I1I == iilll12.f32580I1I) {
                    Object obj2 = iilll1.f32582ILil;
                    if (obj2 != null) {
                        Object obj3 = iilll12.f32582ILil;
                        if (obj3 == null) {
                            return false;
                        }
                        if ((obj3 instanceof Object[]) && (obj2 instanceof Object[])) {
                            if (!Arrays.equals((Object[]) obj2, (Object[]) obj3)) {
                                return false;
                            }
                        } else if (!obj3.equals(obj2)) {
                            return false;
                        }
                    } else if (iilll12.f32582ILil != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static ILil[] IL1Iii(ILil[] iLilArr, long j, C3742il c3742il) {
        boolean z;
        if ((j & 8646911250191613952L) == 0) {
            return iLilArr;
        }
        int length = iLilArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (iLilArr[i].mo568lLi1LL().f18423lilIL == 44) {
                z = true;
                break;
            }
            i++;
        }
        long j2 = j & 2332882164804222976L;
        int i2 = j2 == 0 ? 0 : 1;
        long j3 = j & 52776558133248L;
        if (j3 != 0) {
            i2++;
        }
        if (!z && (j & 70368744177664L) != 0) {
            i2++;
        }
        long j4 = j & 140737488355328L;
        if (j4 != 0) {
            i2++;
        }
        long j5 = j & 281474976710656L;
        if (j5 != 0) {
            i2++;
        }
        long j6 = j & 562949953421312L;
        if (j6 != 0) {
            i2++;
        }
        long j7 = j & FileUtils.ONE_PB;
        if (j7 != 0) {
            i2++;
        }
        long j8 = j & 4503599627370496L;
        if (j8 != 0) {
            i2++;
        }
        long j9 = j & 2251799813685248L;
        if (j9 != 0) {
            i2++;
        }
        if (i2 == 0) {
            return iLilArr;
        }
        int length2 = iLilArr.length;
        ILil[] iLilArr2 = new ILil[i2 + length2];
        System.arraycopy(iLilArr, 0, iLilArr2, 0, length2);
        if (j2 != 0) {
            iLilArr2[length2] = Ilil(j, c3742il);
            length2++;
        }
        if (j3 != 0) {
            iLilArr2[length2] = m564IL(j, c3742il);
            length2++;
        }
        if (!z && (j & 70368744177664L) != 0) {
            iLilArr2[length2] = ILil(TypeConstants.f18552iIli1, c3742il.LIlLi(), c3742il);
            length2++;
        }
        if (j4 != 0) {
            iLilArr2[length2] = ILil(TypeConstants.f32496IlILI, c3742il.LIlLi(), c3742il);
            length2++;
        }
        if (j5 != 0) {
            iLilArr2[length2] = ILil(TypeConstants.f32540i1iL1, c3742il.LIlLi(), c3742il);
            length2++;
        }
        if (j6 != 0) {
            iLilArr2[length2] = ILil(TypeConstants.f32559l1L, c3742il.LIlLi(), c3742il);
            length2++;
        }
        if (j7 != 0) {
            iLilArr2[length2] = ILil(TypeConstants.f32480I1i1LL1, c3742il.LIlLi(), c3742il);
            length2++;
        }
        if (j8 != 0) {
            iLilArr2[length2] = I1I(TypeConstants.f32517LLIIllII, c3742il.LIlLi(), c3742il);
            length2++;
        }
        if (j9 != 0) {
            iLilArr2[length2] = ILil(TypeConstants.f32569lLi, c3742il.LIlLi(), c3742il);
        }
        return iLilArr2;
    }

    public static ILil Ilil(long j, C3742il c3742il) {
        char c;
        int i;
        AbstractC3741ILl abstractC3741ILlL1Lll = c3742il.l1Lll(TypeConstants.f18489iIL, null);
        if ((j & 34359738368L) != 0) {
            return new ILil(abstractC3741ILlL1Lll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18368I1IlL);
        }
        long j2 = j & 4398046511104L;
        int i2 = j2 != 0 ? 1 : 0;
        long j3 = j & FileUtils.ONE_TB;
        if (j3 != 0) {
            i2++;
        }
        long j4 = j & 137438953472L;
        if (j4 != 0) {
            i2++;
        }
        long j5 = j & 2199023255552L;
        if (j5 != 0) {
            i2++;
        }
        long j6 = j & 274877906944L;
        if (j6 != 0) {
            i2++;
        }
        long j7 = j & 8796093022208L;
        if (j7 != 0) {
            i2++;
        }
        long j8 = j & 549755813888L;
        if (j8 != 0) {
            i2++;
        }
        long j9 = j & 68719476736L;
        if (j9 != 0) {
            i2++;
        }
        long j10 = j & 9007199254740992L;
        if (j10 != 0) {
            i2++;
        }
        long j11 = j & 18014398509481984L;
        if (j11 != 0) {
            i2++;
        }
        if ((j & LockFreeTaskQueueCore.CLOSED_MASK) != 0) {
            i2++;
        }
        Object[] objArr = new Object[i2];
        if (i2 > 0) {
            AbstractC3741ILl abstractC3741ILlI1IILIIL = c3742il.I1IILIIL(TypeConstants.f18462IiILI, null);
            if (j10 != 0) {
                objArr[0] = abstractC3741ILlI1IILIIL.LLlIiil(TypeConstants.f32514LL, true);
                i = 1;
            } else {
                i = 0;
            }
            if (j2 != 0) {
                c = 0;
                objArr[i] = abstractC3741ILlI1IILIIL.LLlIiil(TypeConstants.f32555ill1LI1l, true);
                i++;
            } else {
                c = 0;
            }
            if (j3 != 0) {
                objArr[i] = abstractC3741ILlI1IILIIL.LLlIiil(TypeConstants.f32560l1Lll, true);
                i++;
            }
            if (j4 != 0) {
                objArr[i] = abstractC3741ILlI1IILIIL.LLlIiil(TypeConstants.f18550i11i, true);
                i++;
            }
            if (j6 != 0) {
                objArr[i] = abstractC3741ILlI1IILIIL.LLlIiil(TypeConstants.f32503L1iI1, true);
                i++;
            }
            if (j7 != 0) {
                objArr[i] = abstractC3741ILlI1IILIIL.LLlIiil(TypeConstants.f18519lIIiIlL, true);
                i++;
            }
            if (j8 != 0) {
                objArr[i] = abstractC3741ILlI1IILIIL.LLlIiil(TypeConstants.f32567lL, true);
                i++;
            }
            if (j11 != 0) {
                objArr[i] = abstractC3741ILlI1IILIIL.LLlIiil(TypeConstants.f18507i1I1I1l, true);
                i++;
            }
            if (j9 != 0) {
                objArr[i] = abstractC3741ILlI1IILIIL.LLlIiil(TypeConstants.f32471I1, true);
                i++;
            }
            if (j5 != 0) {
                objArr[i] = abstractC3741ILlI1IILIIL.LLlIiil(TypeConstants.f32476I1IILIIL, true);
            }
        } else {
            c = 0;
        }
        iILLL1[] iilll1Arr = new iILLL1[1];
        iilll1Arr[c] = new iILLL1(TypeConstants.f32536i1, objArr, (I1L11L) null);
        return c3742il.llliI(abstractC3741ILlL1Lll, iilll1Arr);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILil m564IL(long j, C3742il c3742il) {
        AbstractC3741ILl abstractC3741ILlL1Lll = c3742il.l1Lll(TypeConstants.f32506LI1, null);
        return c3742il.llliI(c3742il.l1Lll(TypeConstants.f32556illl, null), new iILLL1[]{new iILLL1(TypeConstants.f32536i1, (j & 52776558133248L) == 52776558133248L ? abstractC3741ILlL1Lll.LLlIiil(TypeConstants.f18455I, true) : (35184372088832L & j) != 0 ? abstractC3741ILlL1Lll.LLlIiil(TypeConstants.f18480LlLiLL, true) : (j & 17592186044416L) != 0 ? abstractC3741ILlL1Lll.LLlIiil(TypeConstants.f32541iI, true) : null, (I1L11L) null)});
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public iILLL1[] mo567iILLL1() {
        return this.f21568ILil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public AbstractC3741ILl mo568lLi1LL() {
        return this.f21567IL1Iii;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(5);
        stringBuffer.append('@');
        stringBuffer.append(this.f21567IL1Iii.f32434iIL);
        iILLL1[] iilll1Arr = this.f21568ILil;
        if (iilll1Arr != null && iilll1Arr.length > 0) {
            stringBuffer.append('(');
            iILLL1[] iilll1Arr2 = this.f21568ILil;
            if (iilll1Arr2.length == 1 && p046LIIi.ILil.I11li1(iilll1Arr2[0].ILil(), TypeConstants.f32536i1)) {
                stringBuffer.append(this.f21568ILil[0].f32582ILil);
            } else {
                int length = this.f21568ILil.length;
                for (int i = 0; i < length; i++) {
                    if (i > 0) {
                        stringBuffer.append(", ");
                    }
                    stringBuffer.append(this.f21568ILil[i]);
                }
            }
            stringBuffer.append(')');
        }
        return stringBuffer.toString();
    }

    public ILil(AbstractC3741ILl abstractC3741ILl, iILLL1[] iilll1Arr) {
        this.f21567IL1Iii = abstractC3741ILl;
        this.f21568ILil = iilll1Arr;
    }

    public int hashCode() {
        return ((527 + mo568lLi1LL().hashCode()) * 31) + Arrays.hashCode(mo567iILLL1());
    }
}
