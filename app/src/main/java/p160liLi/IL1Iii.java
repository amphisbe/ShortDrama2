package p160liLi;

import ilLlL.iILLL1;
import ilLlL.lLi1LL;
import java.net.URI;
import java.util.EventListener;
import java.util.HashMap;
import org.greenrobot.eclipse.core.runtime.CoreException;
import p165lil.I1L11L;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii implements EventListener {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final IL1Iii f31292ILil = new IL1Iii();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public HashMap f31293IL1Iii;

    public final synchronized HashMap ILil() {
        HashMap map;
        map = this.f31293IL1Iii;
        if (map == null) {
            this.f31293IL1Iii = new HashMap();
            I1L11L.IL1Iii();
            throw null;
        }
        return map;
    }

    public static IL1Iii I1I() {
        return f31292ILil;
    }

    public IL1Iii() {
        I1L11L.IL1Iii();
        throw null;
    }

    public iILLL1 IL1Iii(String str) throws CoreException {
        str.getClass();
        HashMap mapILil = ILil();
        Object obj = mapILil.get(str);
        if (obj == null) {
            I1I.IL1Iii(566, p240iIl.IL1Iii.IL1Iii(ILil.f31294Ilil, str));
        }
        try {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(obj);
            throw null;
        } catch (CoreException e) {
            mapILil.remove(str);
            throw e;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lLi1LL m13160IL(URI uri) throws CoreException {
        String scheme = uri.getScheme();
        if (scheme == null) {
            I1I.IL1Iii(566, String.valueOf(ILil.f17113lLi1LL) + uri);
        }
        IL1Iii(scheme);
        throw null;
    }
}
