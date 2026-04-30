package p164li1;

import android.content.Context;
import p136iiIiiL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil implements IL1Iii {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static ILil f31331ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f31332IL1Iii;

    public static ILil I1I() {
        if (f31331ILil == null) {
            synchronized (ILil.class) {
                try {
                    if (f31331ILil == null) {
                        f31331ILil = new ILil();
                    }
                } finally {
                }
            }
        }
        return f31331ILil;
    }

    @Override // p164li1.IL1Iii
    public IL IL1Iii() {
        IL1Iii iL1Iii = this.f31332IL1Iii;
        if (iL1Iii == null) {
            return null;
        }
        iL1Iii.IL1Iii();
        return null;
    }

    @Override // p164li1.IL1Iii
    public Context ILil() {
        IL1Iii iL1Iii = this.f31332IL1Iii;
        if (iL1Iii == null) {
            return null;
        }
        return iL1Iii.ILil();
    }
}
