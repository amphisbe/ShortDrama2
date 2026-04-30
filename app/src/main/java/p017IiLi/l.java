package p017IiLi;

import LLlIiil.IiL;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.p086firebaseauthapi.zzzh;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Ii丨丨Li.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class l {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Logger f21534IL1Iii = new Logger("GetTokenResultFactory", new String[0]);

    public static IiL IL1Iii(String str) {
        Map map;
        try {
            map = LlLLL.ILil(str);
        } catch (zzzh e) {
            f21534IL1Iii.e("Error parsing token claims", e, new Object[0]);
            map = new HashMap();
        }
        return new IiL(str, map);
    }
}
