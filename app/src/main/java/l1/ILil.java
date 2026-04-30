package l1;

import android.widget.ImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ILil {
    public static void IL1Iii(ImageView imageView, int i) {
        if (imageView != null) {
            imageView.setImageDrawable(imageView.getContext().getResources().getDrawable(i));
        }
    }
}
