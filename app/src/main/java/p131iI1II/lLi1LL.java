package p131iI1II;

import com.lxj.xpopup.core.BasePopupView;

/* JADX INFO: renamed from: i丨I1丨II.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface lLi1LL {
    void beforeDismiss(BasePopupView basePopupView);

    void beforeShow(BasePopupView basePopupView);

    boolean onBackPressed(BasePopupView basePopupView);

    void onClickOutside(BasePopupView basePopupView);

    void onCreated(BasePopupView basePopupView);

    void onDismiss(BasePopupView basePopupView);

    void onDrag(BasePopupView basePopupView, int i, float f, boolean z);

    void onKeyBoardStateChanged(BasePopupView basePopupView, int i);

    void onShow(BasePopupView basePopupView);
}
