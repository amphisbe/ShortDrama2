package com.luck.picture.lib.adapter.holder;

import android.view.View;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.entity.LocalMedia;
import p262lILiL.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class PreviewImageHolder extends BasePreviewHolder {

    public class IL1Iii implements ILL {
        public IL1Iii() {
        }

        @Override // p262lILiL.ILL
        public void IL1Iii(View view, float f, float f2) {
            BasePreviewHolder.IL1Iii iL1Iii = PreviewImageHolder.this.f7843IiL;
            if (iL1Iii != null) {
                iL1Iii.IL1Iii();
            }
        }
    }

    public class ILil implements View.OnLongClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ LocalMedia f7899ill;

        public ILil(LocalMedia localMedia) {
            this.f7899ill = localMedia;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BasePreviewHolder.IL1Iii iL1Iii = PreviewImageHolder.this.f7843IiL;
            if (iL1Iii == null) {
                return false;
            }
            iL1Iii.ILil(this.f7899ill);
            return false;
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void ILil(View view) {
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: I丨iL */
    public void mo7123IiL(LocalMedia localMedia) {
        this.f7844iILLL1.setOnLongClickListener(new ILil(localMedia));
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo7126iILLL1() {
        this.f7844iILLL1.setOnViewTapListener(new IL1Iii());
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo7128lLi1LL(LocalMedia localMedia, int i, int i2) {
        this.f7845lLi1LL.getClass();
    }

    public PreviewImageHolder(View view) {
        super(view);
    }
}
