package p159liIlil;

import LliLiLl.lIiI;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.PictureOnlyCameraFragment;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.basic.PictureSelectorTransparentActivity;
import com.safedk.android.utils.Logger;
import p026I1L.iILLL1;
import p136iiIiiL.IL1Iii;
import p136iiIiiL.ILil;

/* JADX INFO: renamed from: liIl丨il.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p026I1L.lLi1LL f31289IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final iILLL1 f31290ILil;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public lLi1LL IL1Iii(IL1Iii iL1Iii) {
        p026I1L.lLi1LL lli1ll = this.f31289IL1Iii;
        lli1ll.f671iLiLI = iL1Iii;
        lli1ll.f21873LL = true;
        return this;
    }

    public lLi1LL ILil(ILil iLil) {
        this.f31289IL1Iii.f698ili = iLil;
        return this;
    }

    public lLi1LL(iILLL1 iilll1, int i) {
        this.f31290ILil = iilll1;
        p026I1L.lLi1LL lli1ll = new p026I1L.lLi1LL();
        this.f31289IL1Iii = lli1ll;
        iILLL1.I1I().IL1Iii(lli1ll);
        lli1ll.f21862IL1Iii = i;
        lli1ll.f21865ILil = true;
        lli1ll.f21863ILI1Ll = false;
        lli1ll.f651IIi = false;
        lli1ll.f657LIll = false;
        lli1ll.f676ill = false;
    }

    public void forResult(lIiI liii) {
        FragmentManager supportFragmentManager;
        if (!LIIiL.iILLL1.IL1Iii()) {
            Activity activityILil = this.f31290ILil.ILil();
            if (activityILil != null) {
                if (liii != null) {
                    p026I1L.lLi1LL lli1ll = this.f31289IL1Iii;
                    lli1ll.f21870LI11 = true;
                    lli1ll.f21877Liil1L1l = false;
                    lli1ll.f675iliiL = liii;
                    if (activityILil instanceof FragmentActivity) {
                        supportFragmentManager = ((FragmentActivity) activityILil).getSupportFragmentManager();
                    } else {
                        supportFragmentManager = null;
                    }
                    if (supportFragmentManager != null) {
                        String str = PictureOnlyCameraFragment.f7771li11;
                        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
                        if (fragmentFindFragmentByTag != null) {
                            supportFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
                        }
                        IL1Iii.ILil(supportFragmentManager, str, PictureOnlyCameraFragment.m6980iil1());
                        return;
                    }
                    throw new NullPointerException("FragmentManager cannot be null");
                }
                throw new NullPointerException("OnResultCallbackListener cannot be null");
            }
            throw new NullPointerException("Activity cannot be null");
        }
    }

    public void forResultActivity(lIiI liii) {
        if (!LIIiL.iILLL1.IL1Iii()) {
            Activity activityILil = this.f31290ILil.ILil();
            if (activityILil != null) {
                if (liii != null) {
                    p026I1L.lLi1LL lli1ll = this.f31289IL1Iii;
                    lli1ll.f21870LI11 = true;
                    lli1ll.f21877Liil1L1l = false;
                    lli1ll.f675iliiL = liii;
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activityILil, new Intent(activityILil, (Class<?>) PictureSelectorTransparentActivity.class));
                    activityILil.overridePendingTransition(R$anim.ps_anim_fade_in, 0);
                    return;
                }
                throw new NullPointerException("OnResultCallbackListener cannot be null");
            }
            throw new NullPointerException("Activity cannot be null");
        }
    }
}
