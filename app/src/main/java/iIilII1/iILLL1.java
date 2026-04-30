package iIilII1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: iIilII1.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iILLL1 {
    public Ll1 IL1Iii(ImageView imageView, Class cls) {
        if (Bitmap.class.equals(cls)) {
            return new ILil(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new IL(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
