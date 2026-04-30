package p083LiI11;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.greenrobot.greendao.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String[] f23523I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f23524IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f23525ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Map f2432IL = new HashMap();

    public abstract IL1Iii IL1Iii();

    public void I1I() {
        synchronized (this.f2432IL) {
            try {
                Iterator it = this.f2432IL.entrySet().iterator();
                while (it.hasNext()) {
                    if (((WeakReference) ((Map.Entry) it.next()).getValue()).get() == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ILil(IL1Iii iL1Iii, String str, String[] strArr) {
        this.f23525ILil = iL1Iii;
        this.f23524IL1Iii = str;
        this.f23523I1I = strArr;
    }

    public IL1Iii ILil() {
        IL1Iii IL1Iii2;
        long id = Thread.currentThread().getId();
        synchronized (this.f2432IL) {
            try {
                WeakReference weakReference = (WeakReference) this.f2432IL.get(Long.valueOf(id));
                if (weakReference != null) {
                    IL1Iii2 = (IL1Iii) weakReference.get();
                } else {
                    IL1Iii2 = null;
                }
                if (IL1Iii2 == null) {
                    I1I();
                    IL1Iii2 = IL1Iii();
                    this.f2432IL.put(Long.valueOf(id), new WeakReference(IL1Iii2));
                } else {
                    String[] strArr = this.f23523I1I;
                    System.arraycopy(strArr, 0, IL1Iii2.f2431IL, 0, strArr.length);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return IL1Iii2;
    }
}
