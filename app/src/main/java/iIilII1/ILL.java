package iIilII1;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.manager.Ll1;
import i1.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface ILL extends Ll1 {
    @Nullable
    p184li11.ILil getRequest();

    void getSize(@NonNull InterfaceC3360il interfaceC3360il);

    void onLoadCleared(@Nullable Drawable drawable);

    void onLoadFailed(@Nullable Drawable drawable);

    void onLoadStarted(@Nullable Drawable drawable);

    void onResourceReady(@NonNull Object obj, @Nullable lLi1LL lli1ll);

    void removeCallback(@NonNull InterfaceC3360il interfaceC3360il);

    void setRequest(@Nullable p184li11.ILil iLil);
}
