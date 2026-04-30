package p105iL;

import android.content.Context;
import com.snail.antifake.jni.PropertiesGet;
import p105iL.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL1Iii {
    public static String IL1Iii() {
        return PropertiesGet.IL1Iii("ro.product.cpu.abi");
    }

    public static void getMac(ILil.I1I i1i) {
        new ILil().startScan(i1i);
    }

    public static boolean ILil(Context context) {
        return p157lL1lLI.IL1Iii.m12938IL(context);
    }
}
