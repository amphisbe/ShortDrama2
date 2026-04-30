package com.novelah.widget;

import android.content.Context;
import android.widget.LinearLayout;
import com.thinkup.nativead.api.TUNativeImageView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class MutiImageView extends LinearLayout {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13247ill;

    public MutiImageView(Context context) {
        super(context);
        setOrientation(0);
        this.f13247ill = IL1Iii(context, 5.0f);
    }

    public int IL1Iii(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void ILil(List list, int i, int i2) {
        removeAllViews();
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            int i3 = getResources().getDisplayMetrics().widthPixels;
            TUNativeImageView tUNativeImageView = new TUNativeImageView(getContext());
            tUNativeImageView.setImage(str);
            int i4 = this.f13247ill;
            tUNativeImageView.setPadding(i4, i4, i4, i4);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, ((i3 * 600) / size) / 1024);
            if (i > 0 && i2 > 0) {
                layoutParams.height = ((i3 * i2) / size) / i;
            }
            layoutParams.weight = 1.0f;
            addView(tUNativeImageView, layoutParams);
        }
    }
}
