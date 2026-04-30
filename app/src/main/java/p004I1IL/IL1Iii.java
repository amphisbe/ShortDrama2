package p004I1IL;

import android.graphics.PointF;
import android.view.View;
import p001I1ILII1.ILL;
import p118ilI1ILI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii implements ILL {
    public ILL boundary;
    public PointF mActionEvent;
    public boolean mEnableLoadMoreWhenContentNotFull = true;

    @Override // p001I1ILII1.ILL
    public boolean canLoadMore(View view) {
        ILL ill = this.boundary;
        return ill != null ? ill.canLoadMore(view) : ILil.IL1Iii(view, this.mActionEvent, this.mEnableLoadMoreWhenContentNotFull);
    }

    @Override // p001I1ILII1.ILL
    public boolean canRefresh(View view) {
        ILL ill = this.boundary;
        return ill != null ? ill.canRefresh(view) : ILil.ILil(view, this.mActionEvent);
    }
}
