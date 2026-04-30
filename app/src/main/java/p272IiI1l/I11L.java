package p272IiI1l;

import ili.iILLL1;
import p165lil.L1l;
import p165lil.li11;
import p240iIl.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I11L extends Thread {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static int f20353LlIl;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f20354L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public volatile IL f20355ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final llliI f20356;

    /* JADX WARN: Removed duplicated region for block: B:36:0x008a A[Catch: all -> 0x0037, TryCatch #3 {all -> 0x0037, blocks: (B:4:0x0005, B:7:0x0018, B:9:0x002d, B:12:0x0033, B:15:0x003b, B:17:0x0040, B:18:0x005b, B:19:0x0069, B:50:0x00f6, B:53:0x00fc, B:54:0x00ff, B:56:0x0104, B:57:0x011f, B:58:0x0130, B:30:0x007c, B:33:0x0082, B:34:0x0085, B:36:0x008a, B:37:0x00a5, B:42:0x00bd, B:45:0x00c3, B:46:0x00c6, B:48:0x00cb, B:49:0x00e6, B:8:0x0020, B:29:0x0076, B:39:0x00b4, B:40:0x00ba, B:41:0x00bb), top: B:67:0x0005, inners: #4, #7 }] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p272IiI1l.I11L.run():void");
    }

    public I11L(llliI lllii) {
        StringBuilder sb = new StringBuilder("Worker-");
        int i = f20353LlIl;
        f20353LlIl = i + 1;
        sb.append(i);
        super(sb.toString());
        this.f20354L11 = getName();
        this.f20356 = lllii;
        setContextClassLoader(lllii.f34025ILil);
    }

    public final L1l I1I(IL il2, Throwable th) {
        return new li11(4, "org.greenrobot.eclipse.core.jobs", 2, IL1Iii.IL1Iii(lIlii.f34022Ilil, il2.mo10687Li1IL1()), th);
    }

    public iILLL1 IL1Iii() {
        return (iILLL1) this.f20355ill;
    }

    public final String ILil() {
        String strMo10687Li1IL1 = this.f20355ill.mo10687Li1IL1();
        if (strMo10687Li1IL1 == null || strMo10687Li1IL1.trim().isEmpty()) {
            strMo10687Li1IL1 = "<unnamed job: " + this.f20355ill.getClass().getName() + ">";
        }
        return String.valueOf(this.f20354L11) + ": " + strMo10687Li1IL1;
    }
}
