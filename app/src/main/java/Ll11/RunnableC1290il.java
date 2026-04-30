package Ll11;

import android.app.Activity;
import android.content.res.Configuration;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: Ll11.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class RunnableC1290il implements Runnable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2005L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IiL f2006ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public I1I f2007;

    public void Ilil() {
        this.f2007 = null;
        IiL iiL = this.f2006ill;
        if (iiL != null) {
            iiL.m2441ill();
            this.f2006ill = null;
        }
    }

    public final void IL1Iii(Configuration configuration) {
        IiL iiL = this.f2006ill;
        if (iiL == null || !iiL.llI()) {
            return;
        }
        this.f2006ill.m2445lIlii().getClass();
    }

    public IiL ILil() {
        return this.f2006ill;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2479IL(Configuration configuration) {
        IiL iiL = this.f2006ill;
        if (iiL != null) {
            iiL.m2431LIll(configuration);
            IL1Iii(configuration);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2480lLi1LL() {
        IiL iiL = this.f2006ill;
        if (iiL != null) {
            iiL.m2454();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        IiL iiL = this.f2006ill;
        if (iiL == null || iiL.LlLI1() == null) {
            return;
        }
        Activity activityLlLI1 = this.f2006ill.LlLI1();
        IL1Iii iL1Iii = new IL1Iii(activityLlLI1);
        this.f2007.m2406iILLL1(iL1Iii.m2411L11I());
        this.f2007.ILil(iL1Iii.ILL());
        this.f2007.I1I(iL1Iii.m2408IL());
        this.f2007.m2405IL(iL1Iii.m2413lLi1LL());
        this.f2007.IL1Iii(iL1Iii.IL1Iii());
        boolean zILL = Ll1.ILL(activityLlLI1);
        this.f2007.m2407lLi1LL(zILL);
        if (zILL && this.f2005L11 == 0) {
            int iM2464IL = Ll1.m2464IL(activityLlLI1);
            this.f2005L11 = iM2464IL;
            this.f2007.Ilil(iM2464IL);
        }
        throw null;
    }

    public RunnableC1290il(Object obj) {
        if (obj instanceof Activity) {
            if (this.f2006ill == null) {
                this.f2006ill = new IiL((Activity) obj);
                return;
            }
            return;
        }
        if (obj instanceof Fragment) {
            if (this.f2006ill == null) {
                if (obj instanceof DialogFragment) {
                    this.f2006ill = new IiL((DialogFragment) obj);
                    return;
                } else {
                    this.f2006ill = new IiL((Fragment) obj);
                    return;
                }
            }
            return;
        }
        if ((obj instanceof android.app.Fragment) && this.f2006ill == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.f2006ill = new IiL((android.app.DialogFragment) obj);
            } else {
                this.f2006ill = new IiL((android.app.Fragment) obj);
            }
        }
    }

    public void I1I(Configuration configuration) {
        IL1Iii(configuration);
    }
}
