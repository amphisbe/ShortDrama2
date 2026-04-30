package p217L1I1Ll;

import android.app.Application;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ExternalLiveData;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.jeremyliao.liveeventbus.ipc.receiver.LebIpcReceiver;
import com.jeremyliao.liveeventbus.utils.AppUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f33369I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f33370IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p217L1I1Ll.IL1Iii f33371ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public p054LLi.I1I f33372Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f19626IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f19627IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final C1137ILil f19628L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public LebIpcReceiver f19629iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Map f19630lLi1LL;

    public class I1I implements p217L1I1Ll.I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f33374IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final IL f33375ILil;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Map f33373I1I = new HashMap();

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Handler f19631IL = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: 丨L1I1Ll.ILil$I1I$I1I, reason: collision with other inner class name */
        public class RunnableC1135I1I implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Observer f19632ill;

            public RunnableC1135I1I(Observer observer) {
                this.f19632ill = observer;
            }

            @Override // java.lang.Runnable
            public void run() {
                I1I.this.m15775lIiI(this.f19632ill);
            }
        }

        public class IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ LifecycleOwner f19635ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ Observer f19636;

            public IL1Iii(LifecycleOwner lifecycleOwner, Observer observer) {
                this.f19635ill = lifecycleOwner;
                this.f19636 = observer;
            }

            @Override // java.lang.Runnable
            public void run() {
                I1I.this.ILL(this.f19635ill, this.f19636);
            }
        }

        /* JADX INFO: renamed from: 丨L1I1Ll.ILil$I1I$ILil, reason: collision with other inner class name */
        public class RunnableC1136ILil implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Observer f19637ill;

            public RunnableC1136ILil(Observer observer) {
                this.f19637ill = observer;
            }

            @Override // java.lang.Runnable
            public void run() {
                I1I.this.m15776il(this.f19637ill);
            }
        }

        /* JADX INFO: renamed from: 丨L1I1Ll.ILil$I1I$I丨L, reason: invalid class name */
        public class IL extends ExternalLiveData {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final String f33377IL1Iii;

            public IL(String str) {
                this.f33377IL1Iii = str;
            }

            public final boolean IL1Iii() {
                if (!ILil.this.f19630lLi1LL.containsKey(this.f33377IL1Iii)) {
                    return ILil.this.f19626IL;
                }
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(ILil.this.f19630lLi1LL.get(this.f33377IL1Iii));
                throw null;
            }

            public final boolean ILil() {
                if (!ILil.this.f19630lLi1LL.containsKey(this.f33377IL1Iii)) {
                    return ILil.this.f33369I1I;
                }
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(ILil.this.f19630lLi1LL.get(this.f33377IL1Iii));
                throw null;
            }

            @Override // androidx.lifecycle.ExternalLiveData
            public Lifecycle.State observerActiveLevel() {
                if (ILil()) {
                    return Lifecycle.State.CREATED;
                }
                return Lifecycle.State.STARTED;
            }

            @Override // androidx.lifecycle.LiveData
            public void removeObserver(Observer observer) {
                super.removeObserver(observer);
                if (IL1Iii() && !I1I.this.f33375ILil.hasObservers()) {
                    ILil.m15765IiL().f33370IL1Iii.remove(this.f33377IL1Iii);
                }
                ILil.this.f33372Ilil.IL1Iii(Level.INFO, "observer removed: " + observer);
            }
        }

        /* JADX INFO: renamed from: 丨L1I1Ll.ILil$I1I$l丨Li1LL, reason: invalid class name */
        public class lLi1LL implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public Object f19639ill;

            public lLi1LL(Object obj) {
                this.f19639ill = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                I1I.this.m15774Ll1(this.f19639ill);
            }
        }

        public I1I(String str) {
            this.f33374IL1Iii = str;
            this.f33375ILil = new IL(str);
        }

        public final void ILL(LifecycleOwner lifecycleOwner, Observer observer) {
            IL il2 = ILil.this.new IL(observer);
            il2.f33382ILil = this.f33375ILil.getVersion() > -1;
            this.f33375ILil.observe(lifecycleOwner, il2);
            ILil.this.f33372Ilil.IL1Iii(Level.INFO, "observe observer: " + il2 + "(" + observer + ") on owner: " + lifecycleOwner + " with key: " + this.f33374IL1Iii);
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final void m15774Ll1(Object obj) {
            ILil.this.f33372Ilil.IL1Iii(Level.INFO, "post: " + obj + " with key: " + this.f33374IL1Iii);
            this.f33375ILil.setValue(obj);
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public final void m15775lIiI(Observer observer) {
            if (this.f33373I1I.containsKey(observer)) {
                observer = (Observer) this.f33373I1I.remove(observer);
            }
            this.f33375ILil.removeObserver(observer);
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final void m15776il(Observer observer) {
            IL il2 = ILil.this.new IL(observer);
            il2.f33382ILil = this.f33375ILil.getVersion() > -1;
            this.f33373I1I.put(observer, il2);
            this.f33375ILil.observeForever(il2);
            ILil.this.f33372Ilil.IL1Iii(Level.INFO, "observe forever observer: " + il2 + "(" + observer + ") with key: " + this.f33374IL1Iii);
        }

        @Override // p217L1I1Ll.I1I
        public void I1I(Object obj) {
            if (p038L11Li.IL1Iii.IL1Iii()) {
                m15774Ll1(obj);
            } else {
                this.f19631IL.post(new lLi1LL(obj));
            }
        }

        @Override // p217L1I1Ll.I1I
        public void IL1Iii(Observer observer) {
            if (p038L11Li.IL1Iii.IL1Iii()) {
                m15776il(observer);
            } else {
                this.f19631IL.post(new RunnableC1136ILil(observer));
            }
        }

        @Override // p217L1I1Ll.I1I
        public void ILil(Observer observer) {
            if (p038L11Li.IL1Iii.IL1Iii()) {
                m15775lIiI(observer);
            } else {
                this.f19631IL.post(new RunnableC1135I1I(observer));
            }
        }

        @Override // p217L1I1Ll.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo15763IL(LifecycleOwner lifecycleOwner, Observer observer) {
            if (p038L11Li.IL1Iii.IL1Iii()) {
                ILL(lifecycleOwner, observer);
            } else {
                this.f19631IL.post(new IL1Iii(lifecycleOwner, observer));
            }
        }
    }

    /* JADX INFO: renamed from: 丨L1I1Ll.ILil$ILil, reason: collision with other inner class name */
    public class C1137ILil {
        public C1137ILil() {
        }
    }

    /* JADX INFO: renamed from: 丨L1I1Ll.ILil$I丨L, reason: invalid class name */
    public class IL implements Observer {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Observer f33381IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f33382ILil = false;

        public IL(Observer observer) {
            this.f33381IL1Iii = observer;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object obj) {
            if (this.f33382ILil) {
                this.f33382ILil = false;
                return;
            }
            ILil.this.f33372Ilil.IL1Iii(Level.INFO, "message received: " + obj);
            try {
                this.f33381IL1Iii.onChanged(obj);
            } catch (ClassCastException e) {
                ILil.this.f33372Ilil.ILil(Level.WARNING, "class cast error on message received: " + obj, e);
            } catch (Exception e2) {
                ILil.this.f33372Ilil.ILil(Level.WARNING, "error on message received: " + obj, e2);
            }
        }
    }

    /* JADX INFO: renamed from: 丨L1I1Ll.ILil$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final ILil f33383IL1Iii = new ILil();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public synchronized p217L1I1Ll.I1I m15769il(String str, Class cls) {
        try {
            if (!this.f33370IL1Iii.containsKey(str)) {
                this.f33370IL1Iii.put(str, new I1I(str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (p217L1I1Ll.I1I) this.f33370IL1Iii.get(str);
    }

    public ILil() {
        this.f33371ILil = new p217L1I1Ll.IL1Iii();
        this.f19627IiL = false;
        this.f19628L11I = new C1137ILil();
        this.f33370IL1Iii = new HashMap();
        this.f19630lLi1LL = new HashMap();
        this.f33369I1I = true;
        this.f19626IL = false;
        this.f33372Ilil = new p054LLi.I1I(new p054LLi.IL1Iii());
        this.f19629iILLL1 = new LebIpcReceiver();
        m15766L11I();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m15766L11I() {
        Application applicationIL1Iii;
        if (this.f19627IiL || (applicationIL1Iii = AppUtils.IL1Iii()) == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("intent.action.ACTION_LEB_IPC");
        applicationIL1Iii.registerReceiver(this.f19629iILLL1, intentFilter);
        this.f19627IiL = true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15767iILLL1(boolean z) {
        this.f33372Ilil.I1I(z);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public p217L1I1Ll.IL1Iii m15768lLi1LL() {
        return this.f33371ILil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static ILil m15765IiL() {
        return lLi1LL.f33383IL1Iii;
    }
}
