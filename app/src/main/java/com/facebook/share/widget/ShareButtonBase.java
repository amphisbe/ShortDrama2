package com.facebook.share.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.CallbackManager;
import com.facebook.FacebookButtonBase;
import com.facebook.FacebookSdk;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.share.model.ShareContent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class ShareButtonBase extends FacebookButtonBase {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f4909L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public CallbackManager f4910LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ShareContent f4911ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f4912;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                try {
                    ShareButtonBase.this.callExternalOnClickListener(view);
                    ShareButtonBase.this.getDialog().show(ShareButtonBase.this.getShareContent());
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                }
            }
        }
    }

    public ShareButtonBase(Context context, AttributeSet attributeSet, int i, String str, String str2) {
        super(context, attributeSet, i, 0, str, str2);
        this.f4912 = 0;
        this.f4909L11 = false;
        this.f4912 = isInEditMode() ? 0 : getDefaultRequestCode();
        m4476IL(false);
    }

    @Override // com.facebook.FacebookButtonBase, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.facebook", this, me);
        return super.dispatchTouchEvent(me);
    }

    public abstract ShareDialog getDialog();

    @Override // com.facebook.FacebookButtonBase, android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public CallbackManager getCallbackManager() {
        return this.f4910LlIl;
    }

    @Override // com.facebook.FacebookButtonBase
    public int getRequestCode() {
        return this.f4912;
    }

    public ShareContent getShareContent() {
        return this.f4911ill;
    }

    public View.OnClickListener getShareOnClickListener() {
        return new IL1Iii();
    }

    public void setShareContent(ShareContent shareContent) {
        this.f4911ill = shareContent;
        if (this.f4909L11) {
            return;
        }
        m4476IL(I1I());
    }

    public boolean I1I() {
        return getDialog().canShow(getShareContent());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m4476IL(boolean z) {
        setEnabled(z);
        this.f4909L11 = false;
    }

    @Override // com.facebook.FacebookButtonBase
    public void configureButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super.configureButton(context, attributeSet, i, i2);
        setInternalOnClickListener(getShareOnClickListener());
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f4909L11 = true;
    }

    public void setRequestCode(int i) {
        if (!FacebookSdk.isFacebookRequestCode(i)) {
            this.f4912 = i;
            return;
        }
        throw new IllegalArgumentException("Request code " + i + " cannot be within the range reserved by the Facebook SDK.");
    }
}
