package lILIiLL;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import java.io.IOException;
import java.net.URL;
import org.htmlcleaner.lL;
import p081LllI.L11I;
import p081LllI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I extends L11I {
    @Override // p081LllI.L11I
    /* JADX INFO: renamed from: I丨L */
    public void mo2863IL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, iILLL1 iilll1) {
        String strILL = lLVar.ILL("src");
        spannableStringBuilder.append("￼");
        Bitmap bitmapM12875iILLL1 = m12875iILLL1(strILL);
        if (bitmapM12875iILLL1 != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapM12875iILLL1);
            bitmapDrawable.setBounds(0, 0, bitmapM12875iILLL1.getWidth() - 1, bitmapM12875iILLL1.getHeight() - 1);
            iilll1.Ilil(new ImageSpan(bitmapDrawable), i, spannableStringBuilder.length());
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Bitmap m12875iILLL1(String str) {
        try {
            return BitmapFactory.decodeStream(new URL(str).openStream());
        } catch (IOException unused) {
            return null;
        }
    }
}
