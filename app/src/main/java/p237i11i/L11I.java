package p237i11i;

import L1iI1.ILil;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: 丨i1丨1i.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f33535I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AtomicInteger f33536IL1Iii = new AtomicInteger(0);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f33537ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final I1I f33538Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILil f19786IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public volatile lLi1LL f19787lLi1LL;

    /* JADX INFO: renamed from: 丨i1丨1i.L丨1丨1丨I$IL1Iii */
    public static final class IL1Iii extends Handler implements ILil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f19788ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final List f19789;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Iterator it = this.f19789.iterator();
            while (it.hasNext()) {
                ((ILil) it.next()).ILil((File) message.obj, this.f19788ill, message.arg1);
            }
        }

        public IL1Iii(String str, List list) {
            super(Looper.getMainLooper());
            this.f19788ill = str;
            this.f19789 = list;
        }

        @Override // p237i11i.ILil
        public void ILil(File file, String str, int i) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.arg1 = i;
            messageObtainMessage.obj = file;
            sendMessage(messageObtainMessage);
        }
    }

    public final synchronized void IL1Iii() {
        if (this.f33536IL1Iii.decrementAndGet() <= 0) {
            this.f19787lLi1LL.m16334lIiI();
            this.f19787lLi1LL = null;
        }
    }

    public final synchronized void Ilil() {
        try {
            this.f19787lLi1LL = this.f19787lLi1LL == null ? I1I() : this.f19787lLi1LL;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final lLi1LL I1I() {
        String str = this.f33537ILil;
        I1I i1i = this.f33538Ilil;
        lLi1LL lli1ll = new lLi1LL(new C3801il(str, i1i.f19764IL, i1i.f33512Ilil, i1i.f19766lLi1LL, i1i.f19765iILLL1), new ILil(this.f33538Ilil.IL1Iii(this.f33537ILil), this.f33538Ilil.f33509I1I));
        lli1ll.iIlLiL(this.f19786IL);
        return lli1ll;
    }

    public int ILil() {
        return this.f33536IL1Iii.get();
    }

    public L11I(String str, I1I i1i) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f33535I1I = copyOnWriteArrayList;
        this.f33537ILil = (String) lIiI.m16359IL(str);
        this.f33538Ilil = (I1I) lIiI.m16359IL(i1i);
        this.f19786IL = new IL1Iii(str, copyOnWriteArrayList);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m16355IL(IL il2, Socket socket) {
        Ilil();
        try {
            this.f33536IL1Iii.incrementAndGet();
            this.f19787lLi1LL.iIi1(il2, socket);
        } finally {
            IL1Iii();
        }
    }
}
