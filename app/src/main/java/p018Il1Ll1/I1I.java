package p018Il1Ll1;

import android.R;
import android.app.Activity;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.novelah.util.rxActivity.AppFragment;
import com.novelah.util.rxActivity.V4Fragment;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static PublishSubject f21716IL1Iii = PublishSubject.create();

    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public FragmentTransaction f21717I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f21718IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Bundle f21719ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public androidx.fragment.app.FragmentTransaction f529IL;

        /* JADX INFO: renamed from: Il1丨Ll丨1.I1I$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0019IL1Iii implements Predicate {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ p018Il1Ll1.IL1Iii f530ill;

            public C0019IL1Iii(p018Il1Ll1.IL1Iii iL1Iii) {
                this.f530ill = iL1Iii;
            }

            @Override // io.reactivex.functions.Predicate
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public boolean test(ILil iLil) {
                return this.f530ill.f21721ILil == iLil.f21724ILil;
            }
        }

        public Observable IL1Iii(Intent intent) {
            if (intent == null) {
                throw new RuntimeException("intent can not be null");
            }
            intent.putExtras(this.f21719ILil);
            p018Il1Ll1.IL1Iii iL1Iii = new p018Il1Ll1.IL1Iii(intent, intent.hashCode());
            if (this.f21718IL1Iii) {
                V4Fragment v4Fragment = new V4Fragment();
                v4Fragment.ILil(iL1Iii);
                this.f529IL.replace(R.id.content, v4Fragment).commitAllowingStateLoss();
                this.f529IL = null;
            } else {
                AppFragment appFragment = new AppFragment();
                appFragment.IL1Iii(iL1Iii);
                this.f21717I1I.replace(R.id.content, appFragment).commitAllowingStateLoss();
                this.f529IL = null;
            }
            return I1I.f21716IL1Iii.filter(new C0019IL1Iii(iL1Iii));
        }

        public IL1Iii(Activity activity) {
            this.f21719ILil = new Bundle();
            this.f21717I1I = activity.getFragmentManager().beginTransaction();
        }

        public IL1Iii(FragmentActivity fragmentActivity) {
            this.f21719ILil = new Bundle();
            this.f21718IL1Iii = true;
            this.f529IL = fragmentActivity.getSupportFragmentManager().beginTransaction();
        }
    }

    public static void IL1Iii(ILil iLil) {
        f21716IL1Iii.onNext(iLil);
    }

    public static IL1Iii ILil(Context context) {
        if (context instanceof FragmentActivity) {
            return new IL1Iii((FragmentActivity) context);
        }
        if (context instanceof Activity) {
            return new IL1Iii((Activity) context);
        }
        throw new RuntimeException("context must be activity or fragment");
    }
}
