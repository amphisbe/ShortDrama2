package p236i1iIiI;

import android.R;
import android.content.Context;
import android.os.Message;
import android.view.ViewGroup;
import androidx.media3.common.Player;
import com.novelah.storyon.R$id;
import java.io.File;
import java.util.Map;
import lii1.ILil;
import p050LL111l.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class I1I extends ILil {

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static I1I f19759lIlii;

    public static synchronized I1I LLL() {
        try {
            if (f19759lIlii == null) {
                f19759lIlii = new I1I();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f19759lIlii;
    }

    @Override // lii1.ILil
    public p248il1.I1I llI() {
        ILil iLil = new ILil();
        this.f17118IiL = iLil;
        return iLil;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m16317li11(String str, String str2, Player.Listener listener, Map map, boolean z, float f, boolean z2, File file, String str3) {
        Message message = new Message();
        message.what = 0;
        message.obj = new IL1Iii(str, str2, listener, map, z, f, z2, file, str3);
        m13175ill(message);
    }

    public I1I() {
        m13174L1l();
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static void m16313I1L11L() {
        if (LLL().llliI() != null) {
            LLL().llliI().onVideoResume();
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static void m16314ILLIi(boolean z) {
        if (LLL().llliI() != null) {
            LLL().llliI().onVideoResume(z);
        }
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static void m16315iI1iI() {
        if (LLL().llliI() != null) {
            LLL().llliI().onVideoPause();
        }
    }

    public static void iIilII1() {
        if (LLL().llliI() != null) {
            LLL().llliI().onCompletion();
        }
        LLL().mo9032l();
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static boolean m16316lliiI1(Context context) {
        if (((ViewGroup) IL1Iii.m2110ILl(context).findViewById(R.id.content)).findViewById(R$id.full_id) != null) {
            IL1Iii.ILL(context);
            if (LLL().mo9030il() != null) {
                LLL().mo9030il().onBackFullscreen();
            }
            return true;
        }
        return false;
    }
}
