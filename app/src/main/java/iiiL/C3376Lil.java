package iiiL;

import LlIII.InterfaceC0066;
import java.util.ArrayList;
import java.util.HashMap;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.IIi;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.core.L111;
import org.greenrobot.eclipse.jdt.core.lliiI1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3737ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3739il;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.core.C1121;
import org.greenrobot.eclipse.jdt.internal.core.IiL;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.iILLL1;

/* JADX INFO: renamed from: iiiL.Lil, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3376Lil extends LI11 implements InterfaceC0066 {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public lliiI1[] f30222LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.core.LlLI1[] f15585lliiI1 = null;

    /* JADX INFO: renamed from: iiiL.Lil$IL1Iii */
    public class IL1Iii implements L111 {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Object f30224ILil;

        public IL1Iii(Object obj) {
            this.f30224ILil = obj;
        }
    }

    /* JADX INFO: renamed from: iiiL.Lil$ILil */
    public class ILil implements L111 {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f30226ILil;

        public ILil(String str) {
            this.f30226ILil = str;
        }
    }

    public final void LII(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, L11I[] l11iArr, long j, HashMap map) {
        m103941iIl(llLI1, null, l11iArr, j, map);
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public final L111[] m10390iI1L1Ll(long j) {
        Object array;
        ArrayList arrayList = new ArrayList();
        String str = new String(p046LIIi.ILil.Lil(TypeConstants.f18462IiILI, FilenameUtils.EXTENSION_SEPARATOR)) + FilenameUtils.EXTENSION_SEPARATOR;
        if ((68719476736L & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f32471I1));
        }
        if ((137438953472L & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f18550i11i));
        }
        if ((274877906944L & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f32503L1iI1));
        }
        if ((549755813888L & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f32567lL));
        }
        if ((FileUtils.ONE_TB & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f32560l1Lll));
        }
        if ((2199023255552L & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f32476I1IILIIL));
        }
        if ((4398046511104L & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f32555ill1LI1l));
        }
        if ((8796093022208L & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f18519lIIiIlL));
        }
        if ((9007199254740992L & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f32514LL));
        }
        if ((18014398509481984L & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f18507i1I1I1l));
        }
        if ((LockFreeTaskQueueCore.CLOSED_MASK & j) != 0) {
            arrayList.add(String.valueOf(str) + new String(TypeConstants.f32525LiL1));
        }
        if (arrayList.size() != 0) {
            array = arrayList.size() == 1 ? arrayList.get(0) : arrayList.toArray(new String[arrayList.size()]);
        } else {
            if ((j & 34359738368L) == 0) {
                return org.greenrobot.eclipse.jdt.internal.core.I1I.f32630iI;
            }
            array = p046LIIi.ILil.f22450I1I;
        }
        return new L111[]{new IL1Iii(array)};
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public final void m10391iI1LI(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, HashMap map, L11I l11i, String str) {
        ILI1Ll(llLI1, null, map, l11i, str);
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public void m10392iLiLI(IiL iiL, HashMap map, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil) {
        C3376Lil c3376Lil;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        iILLL1 iilll1 = (iILLL1) iiL.getType();
        ArrayList arrayList3 = new ArrayList();
        if (lil != null) {
            LII(iilll1, lil.getAnnotations(), lil.ILil(), map);
            c3376Lil = this;
            m10395ILI(iilll1, lil.mo2567IL(), map, arrayList3);
            LIlLi(iilll1, lil, map, arrayList2);
            arrayList = arrayList3;
            c3376Lil.m10396IillIi(iilll1, lil, map, arrayList2, arrayList);
            li(iilll1, lil, arrayList2);
        } else {
            c3376Lil = this;
            arrayList = arrayList3;
        }
        org.greenrobot.eclipse.jdt.internal.core.LlLI1[] llLI1Arr = new org.greenrobot.eclipse.jdt.internal.core.LlLI1[arrayList2.size()];
        c3376Lil.f15585lliiI1 = llLI1Arr;
        arrayList2.toArray(llLI1Arr);
        int size = arrayList.size();
        if (size == 0) {
            c3376Lil.f30222LLL = C1121.f18819ili11;
            return;
        }
        lliiI1[] lliii1Arr = new lliiI1[size];
        c3376Lil.f30222LLL = lliii1Arr;
        arrayList.toArray(lliii1Arr);
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public final void m10393iil1(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, char[][] cArr, L111[] l111Arr, HashMap map) {
        org.greenrobot.eclipse.jdt.internal.core.I1I i1i = new org.greenrobot.eclipse.jdt.internal.core.I1I(llLI1, new String(p046LIIi.ILil.Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR)));
        I1I i1i2 = new I1I();
        i1i2.f15545lliiI1 = l111Arr;
        map.put(i1i, i1i2);
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final void m103941iIl(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, char[] cArr, L11I[] l11iArr, long j, HashMap map) {
        if (l11iArr != null) {
            int length = l11iArr.length;
            int i = 0;
            while (i < length) {
                org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI12 = llLI1;
                char[] cArr2 = cArr;
                ILI1Ll(llLI12, cArr2, map, l11iArr[i], null);
                i++;
                llLI1 = llLI12;
                cArr = cArr2;
            }
        }
        iIlL1(llLI1, cArr, j, map);
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final void m10395ILI(IiL iiL, char[] cArr, HashMap map, ArrayList arrayList) {
        if (cArr == null) {
            return;
        }
        for (char[] cArr2 : ILLIi.m14440L1l(cArr)) {
            char[] cArrM14432IIi = ILLIi.m14432IIi(cArr2);
            p046LIIi.ILil.m1942ILLIi(cArr2, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
            char[][] cArrM14445l1IIi1 = ILLIi.m14445l1IIi1(cArr2);
            int length = cArrM14445l1IIi1.length;
            char[][] cArr3 = new char[length][];
            for (int i = 0; i < length; i++) {
                cArr3[i] = ILLIi.m14444ill(cArrM14445l1IIi1[i]);
            }
            C1121 c1121 = new C1121(iiL, new String(cArrM14432IIi));
            Li1l li1l = new Li1l();
            li1l.f15582lliiI1 = cArr3;
            li1l.f30218LLL = cArrM14445l1IIi1;
            arrayList.add(c1121);
            while (map.containsKey(c1121)) {
                c1121.f30281iIilII1++;
            }
            map.put(c1121, li1l);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043 A[PHI: r12
  0x0043: PHI (r12v12 java.lang.String[]) = (r12v0 java.lang.String[]), (r12v0 java.lang.String[]), (r12v14 java.lang.String[]) binds: [B:15:0x002a, B:16:0x002c, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093 A[PHI: r3 r12
  0x0093: PHI (r3v2 char[]) = (r3v1 char[]), (r3v1 char[]), (r3v18 char[]), (r3v1 char[]), (r3v1 char[]) binds: [B:29:0x0064, B:30:0x0066, B:38:0x0095, B:32:0x006c, B:34:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x0093: PHI (r12v5 java.lang.String[]) = 
  (r12v4 java.lang.String[])
  (r12v4 java.lang.String[])
  (r12v8 java.lang.String[])
  (r12v4 java.lang.String[])
  (r12v4 java.lang.String[])
 binds: [B:29:0x0064, B:30:0x0066, B:38:0x0095, B:32:0x006c, B:34:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0101  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r31v0, types: [org.greenrobot.eclipse.jdt.core.IIi丨丨I, org.greenrobot.eclipse.jdt.core.LL1IL] */
    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m10396IillIi(org.greenrobot.eclipse.jdt.core.IIiI r31, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil r32, java.util.HashMap r33, java.util.ArrayList r34, java.util.ArrayList r35) {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iiiL.C3376Lil.m10396IillIi(org.greenrobot.eclipse.jdt.core.IIi丨丨I, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil, java.util.HashMap, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void ILI1Ll(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, char[] cArr, HashMap map, L11I l11i, String str) {
        org.greenrobot.eclipse.jdt.internal.core.I1I i1i = new org.greenrobot.eclipse.jdt.internal.core.I1I(llLI1, new String(ILLIi.m14444ill(p046LIIi.ILil.iIilII1(l11i.getTypeName(), IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR))), str);
        while (map.containsKey(i1i)) {
            i1i.f30281iIilII1++;
        }
        map.put(i1i, l11i);
        InterfaceC3739il[] interfaceC3739ilArrMo2555IiL = l11i.mo2555IiL();
        int length = interfaceC3739ilArrMo2555IiL.length;
        for (int i = 0; i < length; i++) {
            Object value = interfaceC3739ilArrMo2555IiL[i].getValue();
            if (value instanceof L11I) {
                m10391iI1LI(i1i, map, (L11I) value, new String(interfaceC3739ilArrMo2555IiL[i].getName()));
            } else if (value instanceof Object[]) {
                for (Object obj : (Object[]) value) {
                    if (obj instanceof L11I) {
                        m10391iI1LI(i1i, map, (L11I) obj, new String(interfaceC3739ilArrMo2555IiL[i].getName()));
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIlLi(IIiI iIiI, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, HashMap map, ArrayList arrayList) {
        org.greenrobot.eclipse.jdt.internal.compiler.env.ILL[] fields = lil.getFields();
        if (fields != null) {
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            for (org.greenrobot.eclipse.jdt.internal.compiler.env.ILL ill : fields) {
                iILLL1 iilll1 = new iILLL1((org.greenrobot.eclipse.jdt.internal.core.LlLI1) iIiI, javaModelManagerM15021.L1iI1(new String(ill.getName())));
                map.put(iilll1, ill);
                arrayList.add(iilll1);
                LII(iilll1, ill.getAnnotations(), ill.ILil(), map);
            }
        }
    }

    public final void li(IIiI iIiI, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, ArrayList arrayList) {
        InterfaceC3737ILl[] interfaceC3737ILlArrMo2575lL = lil.mo2575lL();
        if (interfaceC3737ILlArrMo2575lL != null) {
            IIi iIi = (IIi) iIiI.llliI(4);
            for (InterfaceC3737ILl interfaceC3737ILl : interfaceC3737ILlArrMo2575lL) {
                arrayList.add(new iILLL1((org.greenrobot.eclipse.jdt.internal.core.LlLI1) iIi.ill1LI1l(new String(IiL.LLii1I(interfaceC3737ILl.getName())) + ".class"), IiL.m15008IiILI(interfaceC3737ILl.getName())));
            }
        }
    }

    public final void iIlL1(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, char[] cArr, long j, HashMap map) {
        if ((8646911250191613952L & j) != 0) {
            if ((2332882164804222976L & j) != 0) {
                m10393iil1(llLI1, TypeConstants.f18489iIL, m10390iI1L1Ll(j), map);
            }
            if ((52776558133248L & j) != 0) {
                m10393iil1(llLI1, TypeConstants.f32556illl, lLIL1(j), map);
            }
            if ((70368744177664L & j) != 0) {
                m10393iil1(llLI1, TypeConstants.f18552iIli1, org.greenrobot.eclipse.jdt.internal.core.I1I.f32630iI, map);
            }
            if ((140737488355328L & j) != 0) {
                m10393iil1(llLI1, TypeConstants.f32496IlILI, org.greenrobot.eclipse.jdt.internal.core.I1I.f32630iI, map);
            }
            if ((281474976710656L & j) != 0) {
                m10393iil1(llLI1, TypeConstants.f32540i1iL1, org.greenrobot.eclipse.jdt.internal.core.I1I.f32630iI, map);
            }
            if ((4503599627370496L & j) != 0) {
                m10393iil1(llLI1, TypeConstants.f32517LLIIllII, org.greenrobot.eclipse.jdt.internal.core.I1I.f32630iI, map);
            }
            if ((j & 2251799813685248L) != 0) {
                m10393iil1(llLI1, TypeConstants.f32569lLi, org.greenrobot.eclipse.jdt.internal.core.I1I.f32630iI, map);
            }
        }
    }

    public final L111[] lLIL1(long j) {
        String str;
        long j2 = j & 52776558133248L;
        if (j2 == 0) {
            return org.greenrobot.eclipse.jdt.internal.core.I1I.f32630iI;
        }
        if (j2 == 52776558133248L) {
            str = new String(p046LIIi.ILil.Lil(TypeConstants.f32506LI1, FilenameUtils.EXTENSION_SEPARATOR)) + FilenameUtils.EXTENSION_SEPARATOR + new String(TypeConstants.f18455I);
        } else if ((j & 17592186044416L) != 0) {
            str = new String(p046LIIi.ILil.Lil(TypeConstants.f32506LI1, FilenameUtils.EXTENSION_SEPARATOR)) + FilenameUtils.EXTENSION_SEPARATOR + new String(TypeConstants.f32541iI);
        } else {
            str = new String(p046LIIi.ILil.Lil(TypeConstants.f32506LI1, FilenameUtils.EXTENSION_SEPARATOR)) + FilenameUtils.EXTENSION_SEPARATOR + new String(TypeConstants.f18480LlLiLL);
        }
        return new L111[]{new ILil(str)};
    }
}
