package lii1;

import android.R;
import android.content.Context;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL1Iii extends ILil {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static IL1Iii f31298I11li1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final int f17115lIlii = R$id.ad_small_id;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final int f31299iIi1 = R$id.ad_full_id;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static String f31300iIlLiL = "GSYVideoADManager";

    public static synchronized IL1Iii LLL() {
        try {
            if (f31298I11li1 == null) {
                f31298I11li1 = new IL1Iii();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f31298I11li1;
    }

    public IL1Iii() {
        m13174L1l();
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static void m13163I1L11L() {
        if (LLL().llliI() != null) {
            LLL().llliI().onVideoResume();
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static void m13164ILLIi() {
        if (LLL().llliI() != null) {
            LLL().llliI().onCompletion();
        }
        LLL().mo9032l();
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static void m13165iI1iI() {
        if (LLL().llliI() != null) {
            LLL().llliI().onVideoPause();
        }
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static boolean m13166lliiI1(Context context) {
        if (((ViewGroup) p050LL111l.IL1Iii.m2110ILl(context).findViewById(R.id.content)).findViewById(f31299iIi1) != null) {
            p050LL111l.IL1Iii.ILL(context);
            if (LLL().mo9030il() != null) {
                LLL().mo9030il().onBackFullscreen();
            }
            return true;
        }
        return false;
    }
}
