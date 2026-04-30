package iI1ILI;

import freemarker.core.Environment;
import freemarker.core.LII1;
import freemarker.core.LLil1iI;
import freemarker.core.iLLlI;
import freemarker.debug.Breakpoint;
import freemarker.debug.EnvironmentSuspendedEvent;
import freemarker.template.Template;
import freemarker.template.utility.UndeclaredThrowableException;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.rmi.RemoteException;
import java.rmi.server.RemoteObject;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: iI1ILI.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iILLL1 extends iI1ILI.ILil {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public iI1ILI.IL1Iii f15197iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lLi1LL f15198lLi1LL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f29926ILil = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final HashSet f29925I1I = new HashSet();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Map f15196IL = new HashMap();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final ReferenceQueue f29927Ilil = new ReferenceQueue();

    /* JADX INFO: renamed from: iI1ILI.iI丨LLL1$ILil */
    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f29929IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final List f29930ILil;

        public ILil() {
            this.f29929IL1Iii = new ArrayList();
            this.f29930ILil = new ArrayList();
        }

        public boolean IL1Iii() {
            return this.f29929IL1Iii.isEmpty() && this.f29930ILil.isEmpty();
        }
    }

    /* JADX INFO: renamed from: iI1ILI.iI丨LLL1$I1I */
    public static final class I1I extends WeakReference {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f29928IL1Iii;

        public I1I(String str, Template template, ReferenceQueue referenceQueue) {
            super(template, referenceQueue);
            this.f29928IL1Iii = str;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m10069il() {
        while (true) {
            I1I i1i = (I1I) this.f29927Ilil.poll();
            if (i1i == null) {
                return;
            }
            ILil iLilM10067iILLL1 = m10067iILLL1(i1i.f29928IL1Iii);
            if (iLilM10067iILLL1 != null) {
                iLilM10067iILLL1.f29929IL1Iii.remove(i1i);
                if (iLilM10067iILLL1.IL1Iii()) {
                    this.f29926ILil.remove(i1i.f29928IL1Iii);
                }
            }
        }
    }

    public iILLL1() {
        try {
            lLi1LL lli1ll = new lLi1LL(this);
            this.f15198lLi1LL = lli1ll;
            iI1ILI.IL1Iii iL1Iii = new iI1ILI.IL1Iii(RemoteObject.toStub(lli1ll));
            this.f15197iILLL1 = iL1Iii;
            iL1Iii.m10062lLi1LL();
        } catch (RemoteException e) {
            e.printStackTrace();
            throw new UndeclaredThrowableException(e);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static LLil1iI m10065IiL(LLil1iI lLil1iI, int i) {
        LLil1iI lLil1iI2 = null;
        if (lLil1iI.m9609LlLLL() > i || lLil1iI.m9613l1IIi1() < i) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Enumeration enumerationIll1LI1l = lLil1iI.ill1LI1l();
        while (enumerationIll1LI1l.hasMoreElements()) {
            LLil1iI lLil1iIM10065IiL = m10065IiL((LLil1iI) enumerationIll1LI1l.nextElement(), i);
            if (lLil1iIM10065IiL != null) {
                arrayList.add(lLil1iIM10065IiL);
            }
        }
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                break;
            }
            LLil1iI lLil1iI3 = (LLil1iI) arrayList.get(i2);
            if (lLil1iI2 == null) {
                lLil1iI2 = lLil1iI3;
            }
            if (lLil1iI3.m9609LlLLL() == i && lLil1iI3.m9613l1IIi1() > i) {
                lLil1iI2 = lLil1iI3;
            }
            if (lLil1iI3.m9609LlLLL() == lLil1iI3.m9613l1IIi1() && lLil1iI3.m9609LlLLL() == i) {
                lLil1iI2 = lLil1iI3;
                break;
            }
            i2++;
        }
        if (lLil1iI2 != null) {
            return lLil1iI2;
        }
        return lLil1iI;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m10066L11I(Template template, Breakpoint breakpoint) {
        LLil1iI lLil1iIM10065IiL = m10065IiL(template.LI1(), breakpoint.getLine());
        if (lLil1iIM10065IiL == null) {
            return;
        }
        LLil1iI lLil1iIM9572lLi1LL = iLLlI.m9572lLi1LL(lLil1iIM10065IiL);
        lLil1iIM9572lLi1LL.m9522iI1L1Ll(lLil1iIM9572lLi1LL.m95301(lLil1iIM10065IiL), new LII1(lLil1iIM10065IiL));
    }

    @Override // iI1ILI.ILil
    public void I1I(Template template) {
        String strL1L = template.l1L();
        synchronized (this.f29926ILil) {
            try {
                ILil iLilM10068lLi1LL = m10068lLi1LL(strL1L);
                iLilM10068lLi1LL.f29929IL1Iii.add(new I1I(strL1L, template, this.f29927Ilil));
                Iterator it = iLilM10068lLi1LL.f29930ILil.iterator();
                while (it.hasNext()) {
                    m10066L11I(template, (Breakpoint) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // iI1ILI.ILil
    public boolean Ilil(Environment environment, String str, int i) {
        IL il2 = (IL) IL.ILil(environment);
        synchronized (this.f29925I1I) {
            this.f29925I1I.add(il2);
        }
        try {
            new EnvironmentSuspendedEvent(this, str, i, il2);
            synchronized (this.f15196IL) {
                Iterator it = this.f15196IL.values().iterator();
                if (it.hasNext()) {
                    androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                    throw null;
                }
            }
            synchronized (il2) {
                try {
                    il2.wait();
                } catch (InterruptedException unused) {
                }
            }
            boolean zI1I = il2.I1I();
            synchronized (this.f29925I1I) {
                this.f29925I1I.remove(il2);
            }
            return zI1I;
        } catch (Throwable th) {
            synchronized (this.f29925I1I) {
                this.f29925I1I.remove(il2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ILil m10067iILLL1(String str) {
        m10069il();
        return (ILil) this.f29926ILil.get(str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ILil m10068lLi1LL(String str) {
        ILil iLilM10067iILLL1 = m10067iILLL1(str);
        if (iLilM10067iILLL1 == null) {
            ILil iLil = new ILil();
            this.f29926ILil.put(str, iLil);
            return iLil;
        }
        return iLilM10067iILLL1;
    }
}
