package ILiL;

import LIIiL.lIiI;
import android.content.Context;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.luck.picture.lib.basic.PictureCommonFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026I1L.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static IL1Iii f21368IL1Iii;

    public static boolean I1I(Context context) {
        return IL1Iii(context, new String[]{"android.permission.CAMERA"});
    }

    public static boolean IL1Iii(Context context, String[] strArr) {
        if (strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context.getApplicationContext(), str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static IL1Iii ILil() {
        if (f21368IL1Iii == null) {
            synchronized (IL1Iii.class) {
                try {
                    if (f21368IL1Iii == null) {
                        f21368IL1Iii = new IL1Iii();
                    }
                } finally {
                }
            }
        }
        return f21368IL1Iii;
    }

    public static boolean Ilil(Context context) {
        return IL1Iii(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m333IL(Context context) {
        return IL1Iii(context, new String[]{"android.permission.READ_MEDIA_AUDIO"});
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m334IiL(Context context) {
        return IL1Iii(context, new String[]{"android.permission.READ_MEDIA_VIDEO"});
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m337lLi1LL(Context context) {
        return IL1Iii(context, new String[]{"android.permission.READ_MEDIA_IMAGES"});
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m338il(Context context) {
        return IL1Iii(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m340lIiI(Fragment fragment, String[] strArr, I1I i1i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(strArr);
        m339Ll1(fragment, arrayList, 10086, i1i);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m335L11I(Context context, String[] strArr) {
        return IL1Iii(context, strArr);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m336iILLL1(int i, Context context) {
        if (lIiI.m1926IiL()) {
            if (i == IL.I1I()) {
                return m337lLi1LL(context);
            }
            if (i == IL.m1102IL()) {
                return m334IiL(context);
            }
            if (i == IL.ILil()) {
                return m333IL(context);
            }
            if (m337lLi1LL(context) && m334IiL(context)) {
                return true;
            }
            return false;
        }
        return Ilil(context);
    }

    public void ILL(int[] iArr, I1I i1i) {
        if (IL.ILil(iArr)) {
            i1i.onGranted();
        } else {
            i1i.IL1Iii();
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m339Ll1(Fragment fragment, List list, int i, I1I i1i) {
        if (!LIIiL.IL1Iii.I1I(fragment.getActivity()) && (fragment instanceof PictureCommonFragment)) {
            FragmentActivity activity = fragment.getActivity();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                for (String str : (String[]) it.next()) {
                    if (ContextCompat.checkSelfPermission(activity, str) != 0) {
                        arrayList.add(str);
                    }
                }
            }
            if (arrayList.size() > 0) {
                ((PictureCommonFragment) fragment).m7184iILiiLl(i1i);
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                fragment.requestPermissions(strArr, i);
                ActivityCompat.requestPermissions(activity, strArr, i);
                return;
            }
            if (i1i != null) {
                i1i.onGranted();
            }
        }
    }
}
