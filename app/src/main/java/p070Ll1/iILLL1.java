package p070Ll1;

import androidx.collection.LruCache;
import com.airbnb.lottie.L11I;

/* JADX INFO: renamed from: Ll丨1.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final iILLL1 f23332ILil = new iILLL1();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LruCache f23333IL1Iii = new LruCache(20);

    public static iILLL1 ILil() {
        return f23332ILil;
    }

    public void I1I(String str, L11I l11i) {
        if (str == null) {
            return;
        }
        this.f23333IL1Iii.put(str, l11i);
    }

    public L11I IL1Iii(String str) {
        if (str == null) {
            return null;
        }
        return (L11I) this.f23333IL1Iii.get(str);
    }
}
