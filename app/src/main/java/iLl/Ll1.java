package iLl;

import com.novelah.net.response.ShortVideoBean;

/* JADX INFO: renamed from: iLl.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Ll1 extends I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static volatile Ll1 f30154IL1Iii;

    public static Ll1 IL1Iii() {
        if (f30154IL1Iii == null) {
            synchronized (Ll1.class) {
                try {
                    if (f30154IL1Iii == null) {
                        f30154IL1Iii = new Ll1();
                    }
                } finally {
                }
            }
        }
        return f30154IL1Iii;
    }

    public void I1I(Long l) {
        if (l.longValue() <= 0) {
            return;
        }
        L11I.IL1Iii().ILil().getShortVideoBeanDao().insertOrReplace(new ShortVideoBean(l, Long.valueOf(System.currentTimeMillis())));
    }

    public ShortVideoBean ILil(long j) {
        try {
            return (ShortVideoBean) L11I.IL1Iii().ILil().getShortVideoBeanDao().load(Long.valueOf(j));
        } catch (Exception unused) {
            return null;
        }
    }
}
