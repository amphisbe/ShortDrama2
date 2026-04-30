package p034Il;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import io.adjoe.core.net.x;
import io.adjoe.sdk.internal.C3402ILl;
import io.adjoe.sdk.internal.C3403lIII;
import java.util.HashMap;
import java.util.Map;
import p139il1Li.iIlLiL;
import p139il1Li.l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class llliI {

    public class IL1Iii extends iliiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Map f21968IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f21969ILil;

        @Override // p034Il.iliiL
        public final void IL1Iii(x xVar) {
        }

        public IL1Iii(Map map, String str) {
            this.f21968IL1Iii = map;
            this.f21969ILil = str;
        }

        @Override // p034Il.iliiL
        public final void Ilil(byte[] bArr) {
            if (bArr != null) {
                this.f21968IL1Iii.put(this.f21969ILil, bArr);
            }
        }
    }

    public static Bitmap I1I(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        Bitmap bitmapCreateBitmap = (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) ? Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static void Ilil(Map map, Context context) {
        HashMap map2 = new HashMap();
        try {
            for (String str : map.keySet()) {
                String str2 = (String) map.get(str);
                if (str2 != null && !str2.trim().isEmpty()) {
                    C3402ILl.f30577IL1Iii.m10856IL().ILL(context, str2, new IL1Iii(map2, str));
                }
            }
            C3403lIII c3403lIIIIL1Iii = C3403lIII.f30629ILil.IL1Iii(context);
            if (map2.isEmpty()) {
                return;
            }
            try {
                l.I1I(new ILI(c3403lIIIIL1Iii, map2));
            } catch (Exception e) {
                iIlL1.m1230lLi1LL("SQLiteRepository", e);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m1232IL(final Context context, final Map map) {
        iIlLiL.f30838IL1Iii.IL1Iii().execute(new Runnable() { // from class: I丨l.I11L
            @Override // java.lang.Runnable
            public final void run() {
                llliI.Ilil(map, context);
            }
        });
    }

    public static Bitmap ILil(Context context, String str) {
        try {
            context.getPackageName();
            return I1I(context.getPackageManager().getApplicationIcon(str));
        } catch (PackageManager.NameNotFoundException unused) {
            byte[] bArrI11L = C3403lIII.f30629ILil.IL1Iii(context).I11L(str);
            if (bArrI11L == null) {
                return null;
            }
            try {
                return BitmapFactory.decodeByteArray(bArrI11L, 0, bArrI11L.length);
            } catch (Exception unused2) {
                return null;
            }
        }
    }
}
