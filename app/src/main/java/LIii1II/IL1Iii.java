package LIii1II;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL1Iii extends p258lilli.IL1Iii {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f1391 = 0;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f1389L11 = 0;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final Path f1390LlIl = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (this.f1391 != iWidth || this.f1389L11 != iHeight) {
            int i = (iWidth * 30) / Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE;
            this.f1390LlIl.reset();
            float f = i;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = iWidth;
            float f5 = f4 / 2.0f;
            float f6 = iHeight;
            this.f1390LlIl.moveTo(f5, f6);
            float f7 = f6 / 2.0f;
            this.f1390LlIl.lineTo(0.0f, f7);
            float f8 = f7 - f2;
            this.f1390LlIl.lineTo(f2, f8);
            float f9 = f / 2.0f;
            float f10 = f5 - f9;
            float f11 = (f6 - f3) - f9;
            this.f1390LlIl.lineTo(f10, f11);
            this.f1390LlIl.lineTo(f10, 0.0f);
            float f12 = f5 + f9;
            this.f1390LlIl.lineTo(f12, 0.0f);
            this.f1390LlIl.lineTo(f12, f11);
            this.f1390LlIl.lineTo(f4 - f2, f8);
            this.f1390LlIl.lineTo(f4, f7);
            this.f1390LlIl.close();
            this.f1391 = iWidth;
            this.f1389L11 = iHeight;
        }
        canvas.drawPath(this.f1390LlIl, this.f19950ill);
    }
}
