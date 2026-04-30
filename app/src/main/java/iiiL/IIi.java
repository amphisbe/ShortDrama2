package iiiL;

import iI1Lll.L11I;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.internal.core.C1;
import org.greenrobot.eclipse.jdt.internal.core.IiL;
import org.greenrobot.eclipse.jdt.internal.core.l;
import org.greenrobot.eclipse.jdt.internal.core.llL1ii;
import p165lil.InterfaceC1101;
import p165lil.LlIl;

/* JADX INFO: renamed from: iiiL.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IIi extends l {
    @Override // org.greenrobot.eclipse.jdt.internal.core.l
    public boolean l11() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public boolean mo10357llI11I() {
        return true;
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public Object mo10355ILI() {
        return new LIll();
    }

    public IIi(C1 c1, String[] strArr) {
        super(c1, strArr);
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public final Object[] m10354IlLLl(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return llL1ii.f18796ill;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < size; i++) {
            String str = (String) arrayList.get(i);
            if (!p172ll1lLI.LlLI1.m13642LlLLL(str)) {
                LlIl llIl2 = new LlIl(str);
                InterfaceC1101 interfaceC1101Mo13232i11i = llIl2.mo13232i11i(this.f32770iIilII1.length);
                if (!map.containsKey(interfaceC1101Mo13232i11i)) {
                    L1l l1l = new L1l(llIl2.mo13215ILl());
                    map.put(interfaceC1101Mo13232i11i, l1l);
                    if (interfaceC1101Mo13232i11i.i1() == 1) {
                        l1l.m10496ILI(this);
                        arrayList2.add(l1l);
                    } else {
                        InterfaceC1101 interfaceC1101IIlLiL = interfaceC1101Mo13232i11i.iIlLiL(1);
                        while (true) {
                            InterfaceC1101 interfaceC1101 = interfaceC1101IIlLiL;
                            InterfaceC1101 interfaceC11012 = interfaceC1101Mo13232i11i;
                            interfaceC1101Mo13232i11i = interfaceC1101;
                            if (interfaceC1101Mo13232i11i.i1() > 0) {
                                ArrayList arrayList3 = (ArrayList) map2.get(interfaceC1101Mo13232i11i);
                                if (arrayList3 == null) {
                                    l1IIi1 l1iii1 = new l1IIi1(interfaceC1101Mo13232i11i.mo13215ILl());
                                    map.put(interfaceC1101Mo13232i11i, l1iii1);
                                    ArrayList arrayList4 = new ArrayList();
                                    map2.put(interfaceC1101Mo13232i11i, arrayList4);
                                    arrayList4.add(interfaceC11012);
                                    if (interfaceC1101Mo13232i11i.i1() == 1) {
                                        arrayList2.add(l1iii1);
                                        break;
                                    }
                                    interfaceC1101IIlLiL = interfaceC1101Mo13232i11i.iIlLiL(1);
                                } else {
                                    arrayList3.add(interfaceC11012);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            InterfaceC1101 interfaceC11013 = (InterfaceC1101) entry.getKey();
            ArrayList arrayList5 = (ArrayList) entry.getValue();
            l1IIi1 l1iii12 = (l1IIi1) map.get(interfaceC11013);
            int size2 = arrayList5.size();
            org.greenrobot.eclipse.jdt.core.lL[] lLVarArr = new org.greenrobot.eclipse.jdt.core.lL[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                iILLl iilll = (iILLl) map.get(arrayList5.get(i2));
                iilll.m10496ILI(l1iii12);
                lLVarArr[i2] = iilll;
            }
            l1iii12.lLIL1(lLVarArr);
            if (interfaceC11013.i1() == 1) {
                l1iii12.m10496ILI(this);
            }
        }
        return arrayList2.toArray(new Object[arrayList2.size()]);
    }

    @Override // iiiL.iIl1il
    public boolean Lli(LI11 li11, p165lil.llI lli2, Map map, L11I l11i) throws JavaModelException {
        ArrayList[] arrayListArr = (ArrayList[]) ((C3377ill) ((org.greenrobot.eclipse.jdt.internal.core.Lil) getParent()).m15092IIiI()).f15641ILLIi.ILil(this.f32770iIilII1);
        if (arrayListArr != null) {
            LIll lIll = (LIll) li11;
            lIll.LiL1(i1iL1(arrayListArr[0]));
            lIll.m10366i1I1I1l(m10354IlLLl(arrayListArr[1]));
            map.put(this, lIll);
            return true;
        }
        throw m15100IL1iLI();
    }

    public final org.greenrobot.eclipse.jdt.core.I11L[] i1iL1(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18735iI1iI;
        }
        org.greenrobot.eclipse.jdt.core.I11L[] i11lArr = new org.greenrobot.eclipse.jdt.core.I11L[size];
        for (int i = 0; i < size; i++) {
            String str = (String) arrayList.get(i);
            if ("module-info".equals(str)) {
                i11lArr[i] = new org.greenrobot.eclipse.jdt.internal.core.lL(this);
            } else {
                i11lArr[i] = new IiL(this, str);
            }
        }
        return i11lArr;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIi
    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public boolean mo10356IillIi() {
        return ((LIll) m15092IIiI()).m10482iI1LI();
    }
}
