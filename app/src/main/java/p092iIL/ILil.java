package p092iIL;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.File;
import java.util.Iterator;
import java.util.Set;
import p037IiILI.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1 f29960IL1Iii;

    public final synchronized void IL1Iii(Context context, Set set) {
        AssetManager assets = context.getAssets();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ILil(assets, (File) it.next());
        }
    }

    public static final int ILil(AssetManager assetManager, File file) {
        return ((Integer) L111.m1258IL(assetManager, "addAssetPath", Integer.class, String.class, file.getPath())).intValue();
    }

    public ILil(iILLL1 iilll1) {
        this.f29960IL1Iii = iilll1;
    }
}
