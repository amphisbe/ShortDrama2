package p042L1ll;

import freemarker.core.IllIli1;
import freemarker.core._TemplateModelException;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import li1.lL;

/* JADX INFO: renamed from: L1丨ll.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class lIiI implements l {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final iILLL1 f1214ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Map f1215 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Set f1213L11 = new HashSet();

    @Override // freemarker.template.l
    public boolean isEmpty() {
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract L111 mo1756lLi1LL(Class cls);

    public void I1I() {
        synchronized (this.f1214ill.m1782lL()) {
            this.f1215.clear();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public iILLL1 m1789IiL() {
        return this.f1214ill;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final L111 m1790iILLL1(String str) {
        L111 l111 = (L111) this.f1215.get(str);
        if (l111 != null) {
            return l111;
        }
        Object objM1782lL = this.f1214ill.m1782lL();
        synchronized (objM1782lL) {
            try {
                L111 l1112 = (L111) this.f1215.get(str);
                if (l1112 != null) {
                    return l1112;
                }
                while (l1112 == null && this.f1213L11.contains(str)) {
                    try {
                        objM1782lL.wait();
                        l1112 = (L111) this.f1215.get(str);
                    } catch (InterruptedException e) {
                        throw new RuntimeException("Class inrospection data lookup aborded: " + e);
                    }
                }
                if (l1112 != null) {
                    return l1112;
                }
                this.f1213L11.add(str);
                C1236Lil c1236LilM1765ILl = this.f1214ill.m1765ILl();
                int iM1734ILl = c1236LilM1765ILl.m1734ILl();
                try {
                    Class clsM13070IL = lL.m13070IL(str);
                    c1236LilM1765ILl.ILL(clsM13070IL);
                    L111 l111Mo1756lLi1LL = mo1756lLi1LL(clsM13070IL);
                    if (l111Mo1756lLi1LL != null) {
                        synchronized (objM1782lL) {
                            try {
                                if (c1236LilM1765ILl == this.f1214ill.m1765ILl() && iM1734ILl == c1236LilM1765ILl.m1734ILl()) {
                                    this.f1215.put(str, l111Mo1756lLi1LL);
                                }
                            } finally {
                            }
                        }
                    }
                    synchronized (objM1782lL) {
                        this.f1213L11.remove(str);
                        objM1782lL.notifyAll();
                    }
                    return l111Mo1756lLi1LL;
                } catch (Throwable th) {
                    synchronized (objM1782lL) {
                        this.f1213L11.remove(str);
                        objM1782lL.notifyAll();
                        throw th;
                    }
                }
            } finally {
            }
        }
    }

    public lIiI(iILLL1 iilll1) {
        this.f1214ill = iilll1;
    }

    @Override // freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        try {
            return m1790iILLL1(str);
        } catch (Exception e) {
            if (e instanceof TemplateModelException) {
                throw ((TemplateModelException) e);
            }
            throw new _TemplateModelException(e, "Failed to get value for key ", new IllIli1(str), "; see cause exception.");
        }
    }
}
