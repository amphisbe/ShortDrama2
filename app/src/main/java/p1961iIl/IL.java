package p1961iIl;

import android.os.Build;
import p1961iIl.ILil;

/* JADX INFO: renamed from: 丨1丨iIl.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL implements ILil.InterfaceC1130ILil {
    @Override // p1961iIl.ILil.InterfaceC1130ILil
    public String[] I1I() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !lLi1LL.IL1Iii(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // p1961iIl.ILil.InterfaceC1130ILil
    public String Ilil(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // p1961iIl.ILil.InterfaceC1130ILil
    public void IL1Iii(String str) {
        System.loadLibrary(str);
    }

    @Override // p1961iIl.ILil.InterfaceC1130ILil
    public String ILil(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // p1961iIl.ILil.InterfaceC1130ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo15613IL(String str) {
        System.load(str);
    }
}
