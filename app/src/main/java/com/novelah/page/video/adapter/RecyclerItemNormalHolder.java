package com.novelah.page.video.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.media3.common.util.UnstableApi;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.novelah.key.AppConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.PlayletInfo;
import com.novelah.net.response.VotePopupInfoResp;
import com.novelah.net.response.VoteSubtitleInfo;
import com.novelah.page.video.VideoActivity;
import com.novelah.page.video.dialog.VoteSubtitleDialog;
import com.novelah.storyon.R$id;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.smartdigimkt.q0.b;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0017\u00103\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/novelah/page/video/adapter/RecyclerItemNormalHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroid/view/View;", "v", "<init>", "(Landroid/view/View;)V", "Lcom/novelah/net/response/DetailShortSeriesResp;", "detailShortSeriesResp", "Lcom/shuyu/gsyvideoplayer/video/StandardGSYVideoPlayer;", "player", "Lcom/novelah/page/video/orientation/ScreenOrientationManager;", "screenOrientationManager", "", "setupLandscapeSwitchButton", "(Lcom/novelah/net/response/DetailShortSeriesResp;Lcom/shuyu/gsyvideoplayer/video/StandardGSYVideoPlayer;Lcom/novelah/page/video/orientation/ScreenOrientationManager;)V", "standardGSYVideoPlayer", "resolveFullBtn", "(Lcom/shuyu/gsyvideoplayer/video/StandardGSYVideoPlayer;)V", "", b.b0, "Lcom/novelah/net/response/PlayletInfo;", "videoModel", "onBind", "(ILcom/novelah/net/response/PlayletInfo;Lcom/novelah/net/response/DetailShortSeriesResp;Lcom/novelah/page/video/orientation/ScreenOrientationManager;)V", "Landroid/content/Context;", AdminPermission.CONTEXT, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "Lcom/novelah/page/video/adapter/SampleCoverVideo;", "gsyVideoPlayer", "Lcom/novelah/page/video/adapter/SampleCoverVideo;", "getGsyVideoPlayer", "()Lcom/novelah/page/video/adapter/SampleCoverVideo;", "setGsyVideoPlayer", "(Lcom/novelah/page/video/adapter/SampleCoverVideo;)V", "L丨i丨i1/IL1Iii;", "gsyVideoOptionBuilder", "L丨i丨i1/IL1Iii;", "getGsyVideoOptionBuilder", "()L丨i丨i1/IL1Iii;", "setGsyVideoOptionBuilder", "(L丨i丨i1/IL1Iii;)V", "", "lastCurrentPosition", "J", "triggerSecondsBeforeEnd", "I", "Landroid/widget/TextView;", "tvLandscapeSwitch", "Landroid/widget/TextView;", "getTvLandscapeSwitch", "()Landroid/widget/TextView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@UnstableApi
@SourceDebugExtension({"SMAP\nRecyclerItemNormalHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecyclerItemNormalHolder.kt\ncom/novelah/page/video/adapter/RecyclerItemNormalHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,307:1\n774#2:308\n865#2,2:309\n10#3,2:311\n10#3,2:313\n10#3,2:315\n10#3,2:317\n10#3,2:319\n*S KotlinDebug\n*F\n+ 1 RecyclerItemNormalHolder.kt\ncom/novelah/page/video/adapter/RecyclerItemNormalHolder\n*L\n80#1:308\n80#1:309,2\n123#1:311,2\n127#1:313,2\n131#1:315,2\n199#1:317,2\n201#1:319,2\n*E\n"})
public final class RecyclerItemNormalHolder extends BaseViewHolder {

    @NotNull
    private Context context;

    @NotNull
    private p250ii1.IL1Iii gsyVideoOptionBuilder;

    @NotNull
    private SampleCoverVideo gsyVideoPlayer;
    private long lastCurrentPosition;
    private int triggerSecondsBeforeEnd;

    @NotNull
    private final TextView tvLandscapeSwitch;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setupLandscapeSwitchButton(com.novelah.net.response.DetailShortSeriesResp r2, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer r3, final com.novelah.page.video.orientation.ScreenOrientationManager r4) {
        /*
            r1 = this;
            r3 = 0
            if (r2 == 0) goto L1b
            boolean r2 = com.novelah.net.response.DetailShortSeriesRespKt.getSupportLandscape(r2)
            r0 = 1
            if (r2 != r0) goto L1b
            kotlinx.coroutines.flow.StateFlow r2 = r4.isLandscape()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L1b
            goto L1c
        L1b:
            r0 = r3
        L1c:
            android.widget.TextView r2 = r1.tvLandscapeSwitch
            if (r0 == 0) goto L21
            goto L23
        L21:
            r3 = 8
        L23:
            r2.setVisibility(r3)
            android.widget.TextView r2 = r1.tvLandscapeSwitch
            com.novelah.page.video.adapter.IL1Iii r3 = new com.novelah.page.video.adapter.IL1Iii
            r3.<init>()
            r2.setOnClickListener(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.video.adapter.RecyclerItemNormalHolder.setupLandscapeSwitchButton(com.novelah.net.response.DetailShortSeriesResp, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.novelah.page.video.orientation.ScreenOrientationManager):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBind(final int r15, @org.jetbrains.annotations.NotNull final com.novelah.net.response.PlayletInfo r16, @org.jetbrains.annotations.Nullable final com.novelah.net.response.DetailShortSeriesResp r17, @org.jetbrains.annotations.NotNull final com.novelah.page.video.orientation.ScreenOrientationManager r18) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.video.adapter.RecyclerItemNormalHolder.onBind(int, com.novelah.net.response.PlayletInfo, com.novelah.net.response.DetailShortSeriesResp, com.novelah.page.video.orientation.ScreenOrientationManager):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerItemNormalHolder(@NotNull View v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        this.triggerSecondsBeforeEnd = 10;
        this.context = v.getContext();
        this.gsyVideoPlayer = (SampleCoverVideo) v.findViewById(R$id.video_item_player);
        this.tvLandscapeSwitch = (TextView) v.findViewById(R$id.tv_landscape_switch);
        this.triggerSecondsBeforeEnd = MMKVUtils.INSTANCE.getInt(AppConstant.TRIGGER_SECONDS_BEFORE_END, 10);
        this.gsyVideoOptionBuilder = new p250ii1.IL1Iii();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBind$lambda$2(RecyclerItemNormalHolder recyclerItemNormalHolder, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, int i, Ref.BooleanRef booleanRef3, DetailShortSeriesResp detailShortSeriesResp, PlayletInfo playletInfo, long j, long j2, long j3, long j4) {
        VotePopupInfoResp votePopupInfoResp;
        long j5;
        recyclerItemNormalHolder.gsyVideoPlayer.getSeekBar().setProgress((int) j);
        recyclerItemNormalHolder.lastCurrentPosition = j3;
        VideoActivity.Companion companion = VideoActivity.INSTANCE;
        companion.setLastCurrentPosition(j3);
        if (j3 < 2000 || j < 2) {
            booleanRef.element = false;
            booleanRef2.element = false;
        }
        if (!booleanRef.element && j4 - j3 <= 11000) {
            booleanRef.element = true;
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.CHECK_NEXT_IS_VIP, Integer.class).I1I(Integer.valueOf(i));
        }
        if (!booleanRef3.element && j4 - j3 <= recyclerItemNormalHolder.triggerSecondsBeforeEnd * 1000) {
            booleanRef3.element = true;
            Bus bus2 = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.CHECK_NEXT_URL, Integer.class).I1I(Integer.valueOf(i));
        }
        if (!booleanRef2.element && j3 >= 20000) {
            booleanRef2.element = true;
            Bus bus3 = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.SAVE_WATCHED_RECORD, Integer.class).I1I(Integer.valueOf(i));
        }
        if (AppUtils.INSTANCE.getUserId().length() > 0) {
            if (detailShortSeriesResp == null || !detailShortSeriesResp.getShouldPopup() || companion.getVotePopupInfoResp() == null || (votePopupInfoResp = companion.getVotePopupInfoResp()) == null || votePopupInfoResp.getPlayletEpisodesId() != playletInfo.getPlayletEpisodesId() || !companion.isShowVoteToday()) {
                recyclerItemNormalHolder.gsyVideoPlayer.getSubtitleView().setVisibility(0);
                return;
            }
            VotePopupInfoResp votePopupInfoResp2 = companion.getVotePopupInfoResp();
            if (votePopupInfoResp2 != null) {
                Iterator<VoteSubtitleInfo> it = votePopupInfoResp2.getCurrentVotes().iterator();
                boolean z = false;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    VoteSubtitleInfo next = it.next();
                    if (next.getHasShownVotePopup() || next.getStartTimeMillis() == 0) {
                        j5 = 0;
                    } else {
                        j5 = 0;
                        long j6 = 1000;
                        long startTimeMillis = next.getStartTimeMillis() - j6;
                        if (j3 <= next.getEndTimeMillis() + j6 && startTimeMillis <= j3 && VideoActivity.INSTANCE.getVoteLastShowTime() + ((votePopupInfoResp2.getVoteInterval() - 1) * j6) < ((System.currentTimeMillis() + next.getEndTimeMillis()) + j6) - j3) {
                            z = true;
                        }
                    }
                    if (!next.getHasShownVotePopup() && next.getEndTimeMillis() != j5) {
                        long endTimeMillis = next.getEndTimeMillis();
                        if (j3 <= next.getEndTimeMillis() + ((long) 1000) && endTimeMillis <= j3) {
                            next.setHasShownVotePopup(true);
                            Context context = recyclerItemNormalHolder.context;
                            if (context instanceof Activity) {
                                VoteSubtitleDialog.Companion companion2 = VoteSubtitleDialog.INSTANCE;
                                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                companion2.open((Activity) context, playletInfo.getPlayletId(), playletInfo.getPlayletEpisodesId(), next, votePopupInfoResp2.getVoteInterval());
                            }
                            it.remove();
                        }
                    }
                }
                recyclerItemNormalHolder.gsyVideoPlayer.getSubtitleView().setVisibility(z ? 4 : 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBind$lambda$3(int i) {
        if (i == 2) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEOSTATE_ACTIVITY, Integer.class).I1I(1);
        } else {
            Bus bus2 = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEOSTATE_ACTIVITY, Integer.class).I1I(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBind$lambda$4(RecyclerItemNormalHolder recyclerItemNormalHolder, View view) {
        recyclerItemNormalHolder.resolveFullBtn(recyclerItemNormalHolder.gsyVideoPlayer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBind$lambda$5(RecyclerItemNormalHolder recyclerItemNormalHolder, View view) {
        Context context = recyclerItemNormalHolder.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
    }

    private final void resolveFullBtn(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        standardGSYVideoPlayer.startWindowFullscreen(this.context, true, true);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final p250ii1.IL1Iii getGsyVideoOptionBuilder() {
        return this.gsyVideoOptionBuilder;
    }

    @NotNull
    public final SampleCoverVideo getGsyVideoPlayer() {
        return this.gsyVideoPlayer;
    }

    @NotNull
    public final TextView getTvLandscapeSwitch() {
        return this.tvLandscapeSwitch;
    }

    public final void setContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setGsyVideoOptionBuilder(@NotNull p250ii1.IL1Iii iL1Iii) {
        Intrinsics.checkNotNullParameter(iL1Iii, "<set-?>");
        this.gsyVideoOptionBuilder = iL1Iii;
    }

    public final void setGsyVideoPlayer(@NotNull SampleCoverVideo sampleCoverVideo) {
        Intrinsics.checkNotNullParameter(sampleCoverVideo, "<set-?>");
        this.gsyVideoPlayer = sampleCoverVideo;
    }
}
