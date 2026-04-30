package p243iILLl;

import android.content.Context;
import java.io.File;
import p243iILLl.IL;

/* JADX INFO: renamed from: 丨iI丨丨LLl.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iILLL1 extends IL {

    /* JADX INFO: renamed from: 丨iI丨丨LLl.iI丨LLL1$IL1Iii */
    public class IL1Iii implements IL.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f33565IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f33566ILil;

        public IL1Iii(Context context, String str) {
            this.f33565IL1Iii = context;
            this.f33566ILil = str;
        }

        @Override // p243iILLl.IL.IL1Iii
        public File IL1Iii() {
            File cacheDir = this.f33565IL1Iii.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f33566ILil != null ? new File(cacheDir, this.f33566ILil) : cacheDir;
        }
    }

    public iILLL1(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public iILLL1(Context context, String str, long j) {
        super(new IL1Iii(context, str), j);
    }
}
