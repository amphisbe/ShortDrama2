package ILL;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.C0135;
import iIi1.ILL;
import iIi1.iILLL1;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ILil {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Object f247IL = new Object();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f21348I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f21349IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f21350ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m330IL(com.airbnb.lottie.ILil iLil) {
    }

    public final Bitmap I1I(String str, Bitmap bitmap) {
        synchronized (f247IL) {
            ((C0135) this.f21348I1I.get(str)).m3764lLi1LL(bitmap);
        }
        return bitmap;
    }

    public Bitmap IL1Iii(String str) {
        C0135 c0135 = (C0135) this.f21348I1I.get(str);
        if (c0135 == null) {
            return null;
        }
        Bitmap bitmapIL1Iii = c0135.IL1Iii();
        if (bitmapIL1Iii != null) {
            return bitmapIL1Iii;
        }
        String strILil = c0135.ILil();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strILil.startsWith("data:") && strILil.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strILil.substring(strILil.indexOf(44) + 1), 0);
                return I1I(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e) {
                iILLL1.m10138IL("data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f21350ILil)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                return I1I(str, ILL.m10115Ll1(BitmapFactory.decodeStream(this.f21349IL1Iii.getAssets().open(this.f21350ILil + strILil), null, options), c0135.Ilil(), c0135.I1I()));
            } catch (IllegalArgumentException e2) {
                iILLL1.m10138IL("Unable to decode image.", e2);
                return null;
            }
        } catch (IOException e3) {
            iILLL1.m10138IL("Unable to open asset.", e3);
            return null;
        }
    }

    public boolean ILil(Context context) {
        return (context == null && this.f21349IL1Iii == null) || this.f21349IL1Iii.equals(context);
    }

    public ILil(Drawable.Callback callback, String str, com.airbnb.lottie.ILil iLil, Map map) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.f21350ILil = str + IOUtils.DIR_SEPARATOR_UNIX;
        } else {
            this.f21350ILil = str;
        }
        if (!(callback instanceof View)) {
            iILLL1.I1I("LottieDrawable must be inside of a view for images to work.");
            this.f21348I1I = new HashMap();
            this.f21349IL1Iii = null;
        } else {
            this.f21349IL1Iii = ((View) callback).getContext();
            this.f21348I1I = map;
            m330IL(iLil);
        }
    }
}
