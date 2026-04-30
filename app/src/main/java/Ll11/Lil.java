package Ll11;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.gyf.immersionbar.RequestManagerFragment;
import com.gyf.immersionbar.SupportRequestManagerFragment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Lil implements Handler.Callback {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Map f1990L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final Map f1991LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f1992ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Handler f1993;

    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final Lil f23117IL1Iii = new Lil();
    }

    public final RequestManagerFragment I1I(FragmentManager fragmentManager, String str) {
        return m2455IL(fragmentManager, str, false);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final SupportRequestManagerFragment m2457lLi1LL(androidx.fragment.app.FragmentManager fragmentManager, String str) {
        return m2456iILLL1(fragmentManager, str, false);
    }

    public Lil() {
        this.f1992ill = IiL.class.getName();
        this.f1990L11 = new HashMap();
        this.f1991LlIl = new HashMap();
        this.f1993 = new Handler(Looper.getMainLooper(), this);
    }

    public static void IL1Iii(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public IiL ILil(Activity activity) {
        IL1Iii(activity, "activity is null");
        String str = this.f1992ill + System.identityHashCode(activity);
        return activity instanceof FragmentActivity ? m2457lLi1LL(((FragmentActivity) activity).getSupportFragmentManager(), str).ILil(activity) : I1I(activity.getFragmentManager(), str).IL1Iii(activity);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.f1990L11.remove((FragmentManager) message.obj);
            return true;
        }
        if (i != 2) {
            return false;
        }
        this.f1991LlIl.remove((androidx.fragment.app.FragmentManager) message.obj);
        return true;
    }

    public static Lil Ilil() {
        return ILil.f23117IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final RequestManagerFragment m2455IL(FragmentManager fragmentManager, String str, boolean z) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (requestManagerFragment == null && (requestManagerFragment = (RequestManagerFragment) this.f1990L11.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            requestManagerFragment = new RequestManagerFragment();
            this.f1990L11.put(fragmentManager, requestManagerFragment);
            fragmentManager.beginTransaction().add(requestManagerFragment, str).commitAllowingStateLoss();
            this.f1993.obtainMessage(1, fragmentManager).sendToTarget();
        }
        if (z) {
            fragmentManager.beginTransaction().remove(requestManagerFragment).commitAllowingStateLoss();
            return null;
        }
        return requestManagerFragment;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final SupportRequestManagerFragment m2456iILLL1(androidx.fragment.app.FragmentManager fragmentManager, String str, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(str);
        if (supportRequestManagerFragment == null && (supportRequestManagerFragment = (SupportRequestManagerFragment) this.f1991LlIl.get(fragmentManager)) == null) {
            if (z) {
                return null;
            }
            supportRequestManagerFragment = new SupportRequestManagerFragment();
            this.f1991LlIl.put(fragmentManager, supportRequestManagerFragment);
            fragmentManager.beginTransaction().add(supportRequestManagerFragment, str).commitAllowingStateLoss();
            this.f1993.obtainMessage(2, fragmentManager).sendToTarget();
        }
        if (z) {
            fragmentManager.beginTransaction().remove(supportRequestManagerFragment).commitAllowingStateLoss();
            return null;
        }
        return supportRequestManagerFragment;
    }
}
