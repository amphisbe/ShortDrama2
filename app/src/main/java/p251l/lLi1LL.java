package p251l;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: renamed from: 丨l.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLi1LL extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f19915ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f19916;

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, textPaint.descent() - textPaint.ascent(), this.f19915ill, this.f19916, Shader.TileMode.MIRROR));
    }

    public lLi1LL(int i, int i2) {
        this.f19915ill = i;
        this.f19916 = i2;
    }
}
