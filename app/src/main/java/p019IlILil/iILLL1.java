package p019IlILil;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.af;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: IlIL丨il.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iILLL1 {

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final Map f21759Lil = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f21760I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f21761IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final L11 f21763ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public IInterface f595ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Intent f597IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ILLIi f599L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f600iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public ServiceConnection f601lIiI;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final List f596IL = new ArrayList();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Set f21764Ilil = new HashSet();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Object f602lLi1LL = new Object();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final IBinder.DeathRecipient f21762ILL = new IBinder.DeathRecipient() { // from class: IlIL丨il.IIi丨丨I
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            iILLL1.ILL(this.f581ill);
        }
    };

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final AtomicInteger f598Ll1 = new AtomicInteger(0);

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final WeakReference f603il = new WeakReference(null);

    public static /* synthetic */ void ILL(iILLL1 iilll1) {
        L11 l112 = iilll1.f21763ILil;
        l112.m994IL("reportBinderDeath", new Object[0]);
        IL1Iii.IL1Iii(iilll1.f603il.get());
        l112.m994IL("%s : Binder has died.", iilll1.f21760I1I);
        List list = iilll1.f596IL;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((LlIl) it.next()).a(iilll1.I11L());
        }
        list.clear();
        synchronized (iilll1.f602lLi1LL) {
            iilll1.llliI();
        }
    }

    public static /* bridge */ /* synthetic */ void LlLI1(final iILLL1 iilll1, final TaskCompletionSource taskCompletionSource) {
        iilll1.f21764Ilil.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: IlIL丨il.l丨liiI1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                iILLL1.m1002Ll1(this.f21768IL1Iii, taskCompletionSource, task);
            }
        });
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static /* synthetic */ void m1002Ll1(iILLL1 iilll1, TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (iilll1.f602lLi1LL) {
            iilll1.f21764Ilil.remove(taskCompletionSource);
        }
    }

    public static /* bridge */ /* synthetic */ void iIi1(iILLL1 iilll1) {
        iilll1.f21763ILil.m994IL("linkToDeath", new Object[0]);
        try {
            iilll1.f595ILl.asBinder().linkToDeath(iilll1.f21762ILL, 0);
        } catch (RemoteException e) {
            iilll1.f21763ILil.I1I(e, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void iIlLiL(iILLL1 iilll1) {
        iilll1.f21763ILil.m994IL("unlinkToDeath", new Object[0]);
        iilll1.f595ILl.asBinder().unlinkToDeath(iilll1.f21762ILL, 0);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m1006lIlii(iILLL1 iilll1, LlIl llIl2) {
        if (iilll1.f595ILl != null || iilll1.f600iILLL1) {
            if (!iilll1.f600iILLL1) {
                llIl2.run();
                return;
            } else {
                iilll1.f21763ILil.m994IL("Waiting to bind to the service.", new Object[0]);
                iilll1.f596IL.add(llIl2);
                return;
            }
        }
        L11 l112 = iilll1.f21763ILil;
        l112.m994IL("Initiate binding to the service.", new Object[0]);
        List list = iilll1.f596IL;
        list.add(llIl2);
        IL il2 = new IL(iilll1, null);
        iilll1.f601lIiI = il2;
        iilll1.f600iILLL1 = true;
        if (iilll1.f21761IL1Iii.bindService(iilll1.f597IiL, il2, 1)) {
            return;
        }
        l112.m994IL("Failed to bind to the service.", new Object[0]);
        iilll1.f600iILLL1 = false;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((LlIl) it.next()).a(new af());
        }
        list.clear();
    }

    public final RemoteException I11L() {
        return new RemoteException(String.valueOf(this.f21760I1I).concat(" : Binder has died."));
    }

    public final void I11li1(LlIl llIl2, TaskCompletionSource taskCompletionSource) {
        I1I().post(new LLL(this, llIl2.c(), taskCompletionSource, llIl2));
    }

    public final Handler I1I() {
        Handler handler;
        Map map = f21759Lil;
        synchronized (map) {
            try {
                String str = this.f21760I1I;
                if (!map.containsKey(str)) {
                    HandlerThread handlerThread = new HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface Ilil() {
        return this.f595ILl;
    }

    public final void llliI() {
        Set set = this.f21764Ilil;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(I11L());
        }
        set.clear();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m1010lL(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f602lLi1LL) {
            this.f21764Ilil.remove(taskCompletionSource);
        }
        I1I().post(new iI1iI(this));
    }

    public iILLL1(Context context, L11 l112, String str, Intent intent, ILLIi iLLIi, I1L11L i1l11l) {
        this.f21761IL1Iii = context;
        this.f21763ILil = l112;
        this.f21760I1I = str;
        this.f597IiL = intent;
        this.f599L11I = iLLIi;
    }
}
