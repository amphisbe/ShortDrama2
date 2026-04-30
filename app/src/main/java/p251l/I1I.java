package p251l;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I1I extends ClickableSpan {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Context f19911L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View.OnClickListener f19912LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f19913ill = -16776961;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f19914 = false;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f19912LlIl;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(ContextCompat.getColor(this.f19911L11, 2131099938));
        textPaint.setUnderlineText(this.f19914);
    }

    public I1I(Context context, View.OnClickListener onClickListener) {
        this.f19911L11 = context;
        this.f19912LlIl = onClickListener;
    }
}
