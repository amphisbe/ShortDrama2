package L1IIlli;

import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3737ILl;
import p185lil.IL11L;

/* JADX INFO: renamed from: L1IIlli.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IiL {
    public static int ILil(IL11L il11l) {
        int i = il11l.f31969Il1 != null ? 2 : 0;
        IL11L[] il11lArr = il11l.f17831Ill;
        int length = il11lArr == null ? 0 : il11lArr.length;
        if (length > 0) {
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = il11lArr[i2].f31968I1LI11;
                if ((i3 & 8) != 0 && (i3 & 2) == 0) {
                    return i | 1;
                }
            }
        }
        return i;
    }

    public static int IL1Iii(LlILli11.IiL iiL) {
        int i;
        int length;
        if (iiL.m2587i11i()) {
            i = 2;
        } else {
            i = 0;
        }
        if (iiL.mo2572lLi1LL()) {
            i |= 4;
        }
        InterfaceC3737ILl[] interfaceC3737ILlArrMo2575lL = iiL.mo2575lL();
        if (interfaceC3737ILlArrMo2575lL == null) {
            length = 0;
        } else {
            length = interfaceC3737ILlArrMo2575lL.length;
        }
        if (length > 0) {
            for (int i2 = 0; i2 < length; i2++) {
                int modifiers = interfaceC3737ILlArrMo2575lL[i2].getModifiers();
                if ((modifiers & 8) != 0 && (modifiers & 2) == 0) {
                    return i | 1;
                }
            }
        }
        return i;
    }
}
