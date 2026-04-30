package p048LIl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: LI丨l.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f22558I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f22559IL1Iii = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f22560ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long f1443IL;

    public synchronized Object ILL(Object obj, Object obj2) {
        int iMo2057L11I = mo2057L11I(obj2);
        long j = iMo2057L11I;
        if (j >= this.f22558I1I) {
            mo2061il(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f1443IL += j;
        }
        IL1Iii iL1Iii = (IL1Iii) this.f22559IL1Iii.put(obj, obj2 == null ? null : new IL1Iii(obj2, iMo2057L11I));
        if (iL1Iii != null) {
            this.f1443IL -= (long) iL1Iii.f22562ILil;
            if (!iL1Iii.f22561IL1Iii.equals(obj2)) {
                mo2061il(obj, iL1Iii.f22561IL1Iii);
            }
        }
        m2060lLi1LL();
        return iL1Iii != null ? iL1Iii.f22561IL1Iii : null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public synchronized long m2055IiL() {
        return this.f22558I1I;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public synchronized Object m2056Ll1(Object obj) {
        IL1Iii iL1Iii = (IL1Iii) this.f22559IL1Iii.remove(obj);
        if (iL1Iii == null) {
            return null;
        }
        this.f1443IL -= (long) iL1Iii.f22562ILil;
        return iL1Iii.f22561IL1Iii;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int mo2057L11I(Object obj) {
        return 1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized Object m2058iILLL1(Object obj) {
        IL1Iii iL1Iii;
        iL1Iii = (IL1Iii) this.f22559IL1Iii.get(obj);
        return iL1Iii != null ? iL1Iii.f22561IL1Iii : null;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public synchronized void m2059lIiI(long j) {
        while (this.f1443IL > j) {
            Iterator it = this.f22559IL1Iii.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            IL1Iii iL1Iii = (IL1Iii) entry.getValue();
            this.f1443IL -= (long) iL1Iii.f22562ILil;
            Object key = entry.getKey();
            it.remove();
            mo2061il(key, iL1Iii.f22561IL1Iii);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void mo2061il(Object obj, Object obj2) {
    }

    /* JADX INFO: renamed from: LI丨l.I丨iL$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f22561IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f22562ILil;

        public IL1Iii(Object obj, int i) {
            this.f22561IL1Iii = obj;
            this.f22562ILil = i;
        }
    }

    public void ILil() {
        m2059lIiI(0L);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2060lLi1LL() {
        m2059lIiI(this.f22558I1I);
    }

    public IiL(long j) {
        this.f22560ILil = j;
        this.f22558I1I = j;
    }
}
