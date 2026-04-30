package iIilII1;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p048LIl.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class I1I implements ILL {
    private final int height;

    @Nullable
    private p184li11.ILil request;
    private final int width;

    public I1I() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.manager.Ll1
    public void onDestroy() {
    }

    @Override // iIilII1.ILL
    public void onLoadFailed(@Nullable Drawable drawable) {
    }

    @Override // iIilII1.ILL
    public void onLoadStarted(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.Ll1
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.Ll1
    public void onStop() {
    }

    @Override // iIilII1.ILL
    public final void removeCallback(@NonNull InterfaceC3360il interfaceC3360il) {
    }

    public I1I(int i, int i2) {
        if (Ll1.I11li1(i, i2)) {
            this.width = i;
            this.height = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }

    @Override // iIilII1.ILL
    @Nullable
    public final p184li11.ILil getRequest() {
        return this.request;
    }

    @Override // iIilII1.ILL
    public final void getSize(@NonNull InterfaceC3360il interfaceC3360il) {
        interfaceC3360il.mo10157IL(this.width, this.height);
    }

    @Override // iIilII1.ILL
    public final void setRequest(@Nullable p184li11.ILil iLil) {
        this.request = iLil;
    }
}
