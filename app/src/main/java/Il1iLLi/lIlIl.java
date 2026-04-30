package Il1iLLi;

import LlIII.l;
import androidx.fragment.app.FragmentTransaction;
import androidx.mediarouter.media.MediaRouter;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class lIlIl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public l f21648IL1Iii;

    public static void I1I(lIlIl lilil, AbstractC3741ILl[] abstractC3741ILlArr) {
        int length = abstractC3741ILlArr == null ? 0 : abstractC3741ILlArr.length;
        for (int i = 0; i < length; i++) {
            ILil(lilil, abstractC3741ILlArr[i]);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m776IL(lIlIl lilil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        int length = lilArr == null ? 0 : lilArr.length;
        for (int i = 0; i < length; i++) {
            ILil(lilil, lilArr[i]);
        }
    }

    public void IL1Iii() {
        this.f21648IL1Iii = null;
    }

    public boolean ILL(lIiI liii) {
        return true;
    }

    public boolean Ilil(C0018 c0018) {
        return true;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean mo777IiL(IliLL1i iliLL1i) {
        return true;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean mo778Ll1(AbstractC3741ILl abstractC3741ILl) {
        return true;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean mo779L11I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii) {
        return true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean mo780iILLL1(iil1 iil1Var) {
        return true;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean mo781lIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1) {
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m782lLi1LL(ILI1Ll iLI1Ll) {
        return true;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean mo783il(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil) {
        return true;
    }

    public static void ILil(lIlIl lilil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (lil == null) {
            return;
        }
        l lVar = lilil.f21648IL1Iii;
        if (lVar == null) {
            lVar = new l(3);
            lilil.f21648IL1Iii = lVar;
        }
        Object objILil = lVar.ILil(lil);
        Boolean bool = Boolean.TRUE;
        if (objILil == bool) {
            return;
        }
        lVar.Ilil(lil, bool);
        switch (lil.mo507llL1ii()) {
            case 4:
            case 2052:
                AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lil;
                if (lilil.mo778Ll1(abstractC3741ILl)) {
                    ILil(lilil, abstractC3741ILl.mo764lliiI1());
                    I1I(lilil, abstractC3741ILl.mo636iiLL());
                    return;
                }
                return;
            case 68:
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil;
                if (lilil.mo779L11I(iL1Iii)) {
                    ILil(lilil, iL1Iii.f32412l1);
                    return;
                }
                return;
            case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                lilil.mo783il((org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil) lil);
                return;
            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED /* 260 */:
                lIiI liii = (lIiI) lil;
                if (lilil.ILL(liii)) {
                    ILil(lilil, liii.mo764lliiI1());
                    m776IL(lilil, liii.f18586LlI1);
                    return;
                }
                return;
            case 516:
            case 8196:
                IliLL1i iliLL1i = (IliLL1i) lil;
                if (!lilil.mo777IiL(iliLL1i) || iliLL1i.f378LLil1iI == 0) {
                    return;
                }
                ILil(lilil, iliLL1i.f381Lilil);
                m776IL(lilil, iliLL1i.f380LLi1);
                return;
            case 1028:
                lilil.mo780iILLL1((iil1) lil);
                return;
            case FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN /* 4100 */:
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lil;
                if (lilil.mo781lIiI(llLI1)) {
                    ILil(lilil, llLI1.f18430Lilil);
                    ILil(lilil, llLI1.f18429LLi1);
                    I1I(lilil, llLI1.f32462LIIL);
                    return;
                }
                return;
            case 32772:
                C0018 c0018 = (C0018) lil;
                if (lilil.Ilil(c0018)) {
                    I1I(lilil, c0018.f526IIL);
                    return;
                }
                return;
            case 65540:
                lilil.m782lLi1LL((ILI1Ll) lil);
                return;
            default:
                throw new InternalError("Unexpected binding type");
        }
    }
}
