package com.bytedance.sdk.openadsdk.component.reward.top;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.bwT;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface gb<T extends View> {
    void clickSkip();

    void clickSound(String str);

    View getCloseButton();

    void setListener(pFY pfy);

    void setShowDislike(boolean z);

    void setShowEndCardNextAd(boolean z, bwT bwt);

    void setShowPlayableNextAd(boolean z, bwT bwt);

    void setShowSkip(boolean z);

    void setShowSound(boolean z);

    void setSkipEnable(boolean z);

    void setSkipInvisiable();

    void setSkipText(CharSequence charSequence);

    void setSoundMute(boolean z);

    void setTime(CharSequence charSequence, CharSequence charSequence2);

    void showCloseButton();

    void showCountDownText();

    void showSkipButton();
}
