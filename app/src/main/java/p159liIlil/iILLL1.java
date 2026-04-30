package p159liIlil;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import java.lang.ref.SoftReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: liIl丨il.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final SoftReference f31287IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final SoftReference f31288ILil;

    public iILLL1(Activity activity) {
        this(activity, null);
    }

    public iILLL1(Activity activity, Fragment fragment) {
        this.f31287IL1Iii = new SoftReference(activity);
        this.f31288ILil = new SoftReference(fragment);
    }

    public static iILLL1 IL1Iii(AppCompatActivity appCompatActivity) {
        return new iILLL1(appCompatActivity);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Intent m13154IL(ArrayList arrayList) {
        return new Intent().putParcelableArrayListExtra("extra_result_media", arrayList);
    }

    public lLi1LL I1I(int i) {
        return new lLi1LL(this, i);
    }

    public Activity ILil() {
        return (Activity) this.f31287IL1Iii.get();
    }
}
