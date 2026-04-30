package com.novelah.page.h5;

import LlIILI.IL1Iii;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import com.novelah.net.response.GetAppTaskStateResponse;
import com.novelah.storyon.R$string;
import com.novelah.util.iI1iI;
import com.novelah.widget.dialog.AdViewRewardSuccessDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/novelah/page/h5/H5ActivityOrientationUser$mHandler$1", "Landroid/os/Handler;", "handleMessage", "", "msg", "Landroid/os/Message;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H5ActivityOrientationUser$mHandler$1 extends Handler {
    final /* synthetic */ H5ActivityOrientationUser this$0;

    public H5ActivityOrientationUser$mHandler$1(H5ActivityOrientationUser h5ActivityOrientationUser) {
        this.this$0 = h5ActivityOrientationUser;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        iI1iI ii1ii;
        TextView textView5;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.handleMessage(msg);
        int i = msg.what;
        if (i == 1) {
            if (!this.this$0.noParameter) {
                this.this$0.initUrl();
                return;
            } else {
                H5ActivityOrientationUser h5ActivityOrientationUser = this.this$0;
                h5ActivityOrientationUser.loadUrl(h5ActivityOrientationUser.noParameter);
                return;
            }
        }
        if (i == 2) {
            if (this.this$0.title == null || (ii1ii = this.this$0.title) == null || (textView5 = ii1ii.f13093IiL) == null) {
                return;
            }
            textView5.setText(this.this$0.titleName);
            return;
        }
        if (i == 3) {
            iI1iI ii1ii2 = this.this$0.title;
            if (ii1ii2 != null && (textView4 = ii1ii2.f13098lLi1LL) != null) {
                textView4.setVisibility(0);
            }
            iI1iI ii1ii3 = this.this$0.title;
            if (ii1ii3 != null && (textView3 = ii1ii3.f13098lLi1LL) != null) {
                textView3.setText(R$string.close);
            }
            iI1iI ii1ii4 = this.this$0.title;
            if (ii1ii4 == null || (textView2 = ii1ii4.f13098lLi1LL) == null) {
                return;
            }
            final H5ActivityOrientationUser h5ActivityOrientationUser2 = this.this$0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.LlLI1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    h5ActivityOrientationUser2.finish();
                }
            });
            return;
        }
        if (i == 4) {
            iI1iI ii1ii5 = this.this$0.title;
            if (ii1ii5 == null || (textView = ii1ii5.f13098lLi1LL) == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (i != this.this$0.showRewardDialog || this.this$0.taskStateResponse == null || this.this$0.isFinishing()) {
            return;
        }
        IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(this.this$0);
        H5ActivityOrientationUser h5ActivityOrientationUser3 = this.this$0;
        GetAppTaskStateResponse getAppTaskStateResponse = h5ActivityOrientationUser3.taskStateResponse;
        c0067IL1Iii.ILil(new AdViewRewardSuccessDialog(h5ActivityOrientationUser3, getAppTaskStateResponse != null ? getAppTaskStateResponse.getAdcolonyGold() : null, false)).show();
        com.novelah.util.LL1IL ll1il = this.this$0.timeCount;
        if (ll1il != null) {
            ll1il.start();
        }
    }
}
