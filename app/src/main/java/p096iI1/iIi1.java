package p096iI1;

import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class iIi1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f30056IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final HashMap f30057ILil = new HashMap();

    public String IL1Iii(String str) {
        if (str == null) {
            return str;
        }
        Object obj = this.f30057ILil.get(str);
        if (obj == null) {
            this.f30057ILil.put(str, str);
            return str;
        }
        if (obj != str) {
            this.f30056IL1Iii += (str.length() * 2) + 44;
        }
        return (String) obj;
    }

    public int ILil() {
        return this.f30056IL1Iii;
    }
}
