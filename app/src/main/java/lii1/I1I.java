package lii1;

import android.R;
import android.content.Context;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I extends ILil {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static I1I f31295I11li1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final int f17114lIlii = R$id.small_id;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final int f31296iIi1 = R$id.full_id;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static String f31297iIlLiL = "GSYVideoManager";

    public static synchronized I1I LLL() {
        try {
            if (f31295I11li1 == null) {
                f31295I11li1 = new I1I();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f31295I11li1;
    }

    public I1I() {
        m13174L1l();
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static void m13161iI1iI() {
        if (LLL().llliI() != null) {
            LLL().llliI().onCompletion();
        }
        LLL().mo9032l();
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static boolean m13162lliiI1(Context context) {
        if (((ViewGroup) p050LL111l.IL1Iii.m2110ILl(context).findViewById(R.id.content)).findViewById(f31296iIi1) != null) {
            p050LL111l.IL1Iii.ILL(context);
            if (LLL().mo9030il() != null) {
                LLL().mo9030il().onBackFullscreen();
            }
            return true;
        }
        return false;
    }
}
