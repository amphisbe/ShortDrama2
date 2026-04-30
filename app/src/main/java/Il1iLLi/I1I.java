package Il1iLLi;

import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Il1iLLi.ILil[] f21542IL1Iii;

    public static class IL1Iii extends ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Object f21543I1I;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public C3742il f355IL;

        @Override // Il1iLLi.I1I
        public Object ILil() {
            Object obj = this.f21543I1I;
            if (obj instanceof IlL1ll1) {
                C3742il c3742il = this.f355IL;
                if (c3742il == null) {
                    throw new IllegalStateException();
                }
                this.f21543I1I = ((IlL1ll1) obj).m838ili(c3742il, false);
            }
            return this.f21543I1I;
        }

        public IL1Iii(Il1iLLi.ILil[] iLilArr, Il1iLLi.ILil[][] iLilArr2, Object obj, C3742il c3742il) {
            super(iLilArr, iLilArr2);
            this.f21543I1I = obj;
            this.f355IL = c3742il;
        }
    }

    public static class ILil extends I1I {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Il1iLLi.ILil[][] f21544ILil;

        @Override // Il1iLLi.I1I
        public Il1iLLi.ILil[][] I1I() {
            return this.f21544ILil;
        }

        @Override // Il1iLLi.I1I
        /* JADX INFO: renamed from: I丨L */
        public I1I mo475IL(Il1iLLi.ILil[] iLilArr) {
            if (iLilArr == null || iLilArr.length == 0) {
                iLilArr = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
            }
            this.f21542IL1Iii = iLilArr;
            return this;
        }

        public ILil(Il1iLLi.ILil[] iLilArr, Il1iLLi.ILil[][] iLilArr2) {
            mo475IL(iLilArr);
            this.f21544ILil = iLilArr2;
        }
    }

    public Il1iLLi.ILil[][] I1I() {
        return null;
    }

    public Object ILil() {
        return null;
    }

    public static I1I Ilil(Il1iLLi.ILil[] iLilArr, Il1iLLi.ILil[][] iLilArr2, Object obj, C3742il c3742il) {
        if (iLilArr2 != null) {
            int length = iLilArr2.length;
            boolean z = true;
            while (z) {
                length--;
                if (length < 0) {
                    break;
                }
                Il1iLLi.ILil[] iLilArr3 = iLilArr2[length];
                if (iLilArr3 != null && iLilArr3.length > 0) {
                    z = false;
                }
            }
            if (z) {
                iLilArr2 = null;
            }
        }
        return obj != null ? new IL1Iii(iLilArr, iLilArr2, obj, c3742il) : iLilArr2 != null ? new ILil(iLilArr, iLilArr2) : new I1I().mo475IL(iLilArr);
    }

    public Il1iLLi.ILil[] IL1Iii() {
        return this.f21542IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public I1I mo475IL(Il1iLLi.ILil[] iLilArr) {
        this.f21542IL1Iii = iLilArr;
        if (iLilArr == null || iLilArr.length == 0) {
            return null;
        }
        return this;
    }
}
