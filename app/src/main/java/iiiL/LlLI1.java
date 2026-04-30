package iiiL;

import org.greenrobot.eclipse.jdt.core.IL;
import p165lil.InterfaceC1101;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlLI1 extends org.greenrobot.eclipse.jdt.internal.compiler.env.ILil implements IL {
    public LlLI1(InterfaceC1101 interfaceC1101, int i) {
        this(interfaceC1101.toString().toCharArray(), I1I(i));
    }

    public LlLI1(char[] cArr, int i) {
        super(cArr, i);
    }

    public static int I1I(int i) {
        boolean z = (i & 256) != 0;
        int i2 = i & (-257);
        return i2 != 1 ? i2 != 2 ? z ? 33554432 : 0 : z ? 50331928 : 16777496 : z ? 50331955 : 16777523;
    }
}
