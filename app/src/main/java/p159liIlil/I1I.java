package p159liIlil;

import android.content.Context;
import android.content.ContextWrapper;
import p141iL.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class I1I extends ContextWrapper {
    public static ContextWrapper IL1Iii(Context context, int i, int i2) {
        if (i != -2) {
            ILil.m11142IL(context, i, i2);
        }
        return new I1I(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        return "audio".equals(str) ? getApplicationContext().getSystemService(str) : super.getSystemService(str);
    }

    public I1I(Context context) {
        super(context);
    }
}
