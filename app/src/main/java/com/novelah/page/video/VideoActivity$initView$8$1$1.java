package com.novelah.page.video;

import com.example.mvvm.mmkv.MMKVUtils;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.PlayletUrl;
import com.novelah.page.video.adapter.VideoViewPageAdapter;
import com.novelah.page.video.dialog.SelectVodResolutionDialog;
import com.novelah.storyon.databinding.ActivityVideoLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/novelah/page/video/VideoActivity$initView$8$1$1", "Lcom/novelah/page/video/dialog/SelectVodResolutionDialog$SelectVodResolutionCallBack;", "selectVodResolution", "", "selResolution", "Lcom/novelah/net/response/PlayletUrl;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoActivity$initView$8$1$1 implements SelectVodResolutionDialog.SelectVodResolutionCallBack {
    final /* synthetic */ int $pos;
    final /* synthetic */ VideoActivity this$0;

    public VideoActivity$initView$8$1$1(VideoActivity videoActivity, int i) {
        this.this$0 = videoActivity;
        this.$pos = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selectVodResolution$lambda$0() {
        VideoActivity.INSTANCE.setChangeResolution(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.novelah.page.video.dialog.SelectVodResolutionDialog.SelectVodResolutionCallBack
    public void selectVodResolution(PlayletUrl selResolution) {
        Intrinsics.checkNotNullParameter(selResolution, "selResolution");
        MMKVUtils.INSTANCE.putString(SpKeyConstantKt.SHORT_RESOLUTION, selResolution.getEpisodesQuality());
        VideoActivity.INSTANCE.setChangeResolution(true);
        VideoViewPageAdapter viewPagerAdapter = this.this$0.getViewPagerAdapter();
        if (viewPagerAdapter != null) {
            viewPagerAdapter.notifyDataSetChanged();
        }
        int currentItem = ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.getCurrentItem();
        int i = this.$pos;
        if (currentItem == i) {
            this.this$0.playPosition(i);
        } else {
            ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.setCurrentItem(this.$pos, false);
        }
        ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.postDelayed(new Runnable() { // from class: com.novelah.page.video.ILI1Ll
            @Override // java.lang.Runnable
            public final void run() {
                VideoActivity$initView$8$1$1.selectVodResolution$lambda$0();
            }
        }, 200L);
        DetailShortSeriesResp mDetailShortSeriesResp = this.this$0.getMDetailShortSeriesResp();
        if (mDetailShortSeriesResp != null) {
            VideoActivity.access$getMViewModel(this.this$0).saveWatchResolution(selResolution.getEpisodesQuality(), mDetailShortSeriesResp.getPlayletId(), mDetailShortSeriesResp.getLastReadPlayletEpisodesId());
        }
    }
}
