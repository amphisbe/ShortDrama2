package iiiL;

import java.util.Iterator;
import org.greenrobot.eclipse.jdt.core.BufferChangedEvent;
import org.greenrobot.eclipse.jdt.core.IiL;
import org.greenrobot.eclipse.jdt.core.l1IIi1;
import p165lil.IIi;
import p165lil.ILLIi;

/* JADX INFO: renamed from: iiiL.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class L11I implements IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IIi f30227I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f30228IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public char[] f30229ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public l1IIi1 f15589IL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f30230Ilil = -1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f15591lLi1LL = -1;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Object f15590iILLL1 = new Object();

    /* JADX INFO: renamed from: iiiL.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements p165lil.l1IIi1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ BufferChangedEvent f30231I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ org.greenrobot.eclipse.jdt.core.L11I f30233ILil;

        public IL1Iii(org.greenrobot.eclipse.jdt.core.L11I l11i, BufferChangedEvent bufferChangedEvent) {
            this.f30233ILil = l11i;
            this.f30231I1I = bufferChangedEvent;
        }

        @Override // p165lil.l1IIi1
        public void handleException(Throwable th) {
            p172ll1lLI.LlLI1.m13657(th, "Exception occurred in listener of buffer change notification");
        }

        @Override // p165lil.l1IIi1
        public void run() {
            this.f30233ILil.iI(this.f30231I1I);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.IiL
    public synchronized void I11li1(org.greenrobot.eclipse.jdt.core.L11I l11i) {
        IIi iIi = this.f30227I1I;
        if (iIi != null) {
            iIi.ILil(l11i);
            if (this.f30227I1I.size() == 0) {
                this.f30227I1I = null;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.IiL
    public synchronized void iIi1(org.greenrobot.eclipse.jdt.core.L11I l11i) {
        try {
            if (this.f30227I1I == null) {
                this.f30227I1I = new IIi();
            }
            this.f30227I1I.IL1Iii(l11i);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void I1I(BufferChangedEvent bufferChangedEvent) {
        IIi iIi = this.f30227I1I;
        if (iIi != null) {
            Iterator it = iIi.iterator();
            while (it.hasNext()) {
                ILLIi.Ilil(new IL1Iii((org.greenrobot.eclipse.jdt.core.L11I) it.next(), bufferChangedEvent));
            }
        }
    }

    public int IL1Iii() {
        synchronized (this.f15590iILLL1) {
            try {
                char[] cArr = this.f30229ILil;
                if (cArr == null) {
                    return -1;
                }
                return cArr.length - (this.f15591lLi1LL - this.f30230Ilil);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.IiL
    public l1IIi1 ILL() {
        return this.f15589IL;
    }

    public boolean ILil() {
        return (this.f30228IL1Iii & 2) != 0;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m10401IL(boolean z) {
        if (z) {
            this.f30228IL1Iii |= 2;
        } else {
            this.f30228IL1Iii &= -3;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.IiL
    public boolean LlLI1() {
        return (this.f30228IL1Iii & 1) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IiL
    public void close() {
        synchronized (this.f15590iILLL1) {
            try {
                if (isClosed()) {
                    return;
                }
                BufferChangedEvent bufferChangedEvent = new BufferChangedEvent(this, 0, 0, null);
                this.f30229ILil = null;
                this.f30228IL1Iii |= 4;
                I1I(bufferChangedEvent);
                synchronized (this) {
                    this.f30227I1I = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.IiL
    public char[] iIlLiL() {
        synchronized (this.f15590iILLL1) {
            try {
                char[] cArr = this.f30229ILil;
                if (cArr == null) {
                    return null;
                }
                int i = this.f30230Ilil;
                if (i < 0) {
                    return cArr;
                }
                int length = cArr.length;
                char[] cArr2 = new char[(length - this.f15591lLi1LL) + i];
                System.arraycopy(cArr, 0, cArr2, 0, i);
                char[] cArr3 = this.f30229ILil;
                int i2 = this.f15591lLi1LL;
                System.arraycopy(cArr3, i2, cArr2, this.f30230Ilil, length - i2);
                return cArr2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.IiL
    public boolean isClosed() {
        return (this.f30228IL1Iii & 4) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IiL
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void mo10403llL1ii(char[] cArr) {
        if (this.f30229ILil == null) {
            synchronized (this.f15590iILLL1) {
                this.f30229ILil = cArr;
                this.f30228IL1Iii &= -2;
            }
        } else {
            if (ILil()) {
                return;
            }
            String str = cArr != null ? new String(cArr) : null;
            synchronized (this.f15590iILLL1) {
                try {
                    if (this.f30229ILil == null) {
                        return;
                    }
                    this.f30229ILil = cArr;
                    this.f30228IL1Iii |= 1;
                    this.f30230Ilil = -1;
                    this.f15591lLi1LL = -1;
                    I1I(new BufferChangedEvent(this, 0, IL1Iii(), str));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r7 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Owner: "
            r1.<init>(r2)
            org.greenrobot.eclipse.jdt.core.l1IIi1丨 r2 = r7.f15589IL
            org.greenrobot.eclipse.jdt.internal.core.LlLI1 r2 = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) r2
            java.lang.String r2 = r2.m15093LLil()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "\nHas unsaved changes: "
            r1.<init>(r2)
            boolean r2 = r7.LlLI1()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "\nIs readonly: "
            r1.<init>(r2)
            boolean r2 = r7.ILil()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "\nIs closed: "
            r1.<init>(r2)
            boolean r2 = r7.isClosed()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = "\nContents:\n"
            r0.append(r1)
            char[] r1 = r7.iIlLiL()
            if (r1 != 0) goto L6e
            java.lang.String r1 = "<null>"
            r0.append(r1)
            goto L72
        L6e:
            int r2 = r1.length
            r3 = 0
        L70:
            if (r3 < r2) goto L77
        L72:
            java.lang.String r0 = r0.toString()
            return r0
        L77:
            char r4 = r1[r3]
            r5 = 10
            if (r4 == r5) goto L9e
            r6 = 13
            if (r4 == r6) goto L85
            r0.append(r4)
            goto La3
        L85:
            int r4 = r2 + (-1)
            if (r3 >= r4) goto L98
            char[] r4 = r7.f30229ILil
            int r6 = r3 + 1
            char r4 = r4[r6]
            if (r4 != r5) goto L98
            java.lang.String r3 = "\\r\\n\n"
            r0.append(r3)
            r3 = r6
            goto La3
        L98:
            java.lang.String r4 = "\\r\n"
            r0.append(r4)
            goto La3
        L9e:
            java.lang.String r4 = "\\n\n"
            r0.append(r4)
        La3:
            int r3 = r3 + 1
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: iiiL.L11I.toString():java.lang.String");
    }

    public L11I(iI1Lll.ILil iLil, l1IIi1 l1iii1, boolean z) {
        this.f15589IL = l1iii1;
        if (iLil == null) {
            m10401IL(z);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.IiL
    public String Lil() {
        char[] cArrIIlLiL = iIlLiL();
        if (cArrIIlLiL == null) {
            return null;
        }
        return new String(cArrIIlLiL);
    }

    @Override // org.greenrobot.eclipse.jdt.core.IiL
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void mo10402lIlii(String str) {
        mo10403llL1ii(str.toCharArray());
    }
}
