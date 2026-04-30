package LIIiL;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class iIi1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static long f22446IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static String f22447ILil;

    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Context f1324ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ String f1325;

        public IL1Iii(Context context, String str) {
            this.f1324ill = context;
            this.f1325 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context contextILil = p164li1.ILil.I1I().ILil();
            if (contextILil == null) {
                contextILil = this.f1324ill.getApplicationContext();
            }
            Toast.makeText(contextILil, this.f1325, 0).show();
            String unused = iIi1.f22447ILil = this.f1325;
        }
    }

    public static void I1I(Context context, String str) {
        if (ILil() && TextUtils.equals(str, f22447ILil)) {
            return;
        }
        Context contextILil = p164li1.ILil.I1I().ILil();
        if (contextILil == null) {
            contextILil = context.getApplicationContext();
        }
        if (liliiL1.IL1Iii.m13200lIiI()) {
            Toast.makeText(contextILil, str, 0).show();
            f22447ILil = str;
        } else {
            liliiL1.IL1Iii.m13194ILl(new IL1Iii(context, str));
        }
    }

    public static boolean ILil() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f22446IL1Iii < 1000) {
            return true;
        }
        f22446IL1Iii = jCurrentTimeMillis;
        return false;
    }
}
