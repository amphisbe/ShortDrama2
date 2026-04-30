package com.bumptech.glide.manager;

import android.content.Context;
import com.bumptech.glide.manager.ILil;

/* JADX INFO: renamed from: com.bumptech.glide.manager.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL implements ILil {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Context f4583ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ILil.IL1Iii f4584;

    @Override // com.bumptech.glide.manager.Ll1
    public void onDestroy() {
    }

    public final void IL1Iii() {
        lIlii.IL1Iii(this.f4583ill).m4303IL(this.f4584);
    }

    public final void ILil() {
        lIlii.IL1Iii(this.f4583ill).Ilil(this.f4584);
    }

    public IL(Context context, ILil.IL1Iii iL1Iii) {
        this.f4583ill = context.getApplicationContext();
        this.f4584 = iL1Iii;
    }

    @Override // com.bumptech.glide.manager.Ll1
    public void onStart() {
        IL1Iii();
    }

    @Override // com.bumptech.glide.manager.Ll1
    public void onStop() {
        ILil();
    }
}
