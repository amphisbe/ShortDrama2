package com.novelah.page.message;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$layout;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgeAnchor;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView;
import org.greenrobot.osgi.framework.AdminPermission;
import p253lIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/novelah/page/message/MessageAndNoticeActivity$initView$navigatorAdapter$1", "L丨lIL丨/IL1Iii;", "", "getCount", "()I", "Landroid/content/Context;", AdminPermission.CONTEXT, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "L丨lIL丨/I丨L;", "getTitleView", "(Landroid/content/Context;I)L丨lIL丨/I丨L;", "L丨lIL丨/I1I;", "getIndicator", "(Landroid/content/Context;)L丨lIL丨/I1I;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageAndNoticeActivity$initView$navigatorAdapter$1 extends p253lIL.IL1Iii {
    final /* synthetic */ Ref.ObjectRef<String[]> $texts;
    final /* synthetic */ MessageAndNoticeActivity this$0;

    public MessageAndNoticeActivity$initView$navigatorAdapter$1(Ref.ObjectRef<String[]> objectRef, MessageAndNoticeActivity messageAndNoticeActivity) {
        this.$texts = objectRef;
        this.this$0 = messageAndNoticeActivity;
    }

    @Override // p253lIL.IL1Iii
    public int getCount() {
        return this.$texts.element.length;
    }

    @Override // p253lIL.IL1Iii
    public p253lIL.I1I getIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setMode(2);
        linePagerIndicator.setRoundRadius(p068Lli1l.ILil.IL1Iii(context, 3.0d));
        linePagerIndicator.setColors(Integer.valueOf(this.this$0.getResources().getColor(2131099874)));
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(this.this$0, 32.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public IL getTitleView(Context context, final int index) {
        BadgePagerTitleView badgePagerTitleView = new BadgePagerTitleView(context);
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText(this.$texts.element[index]);
        simplePagerTitleView.setNormalColor(this.this$0.getResources().getColor(R$color.color777777));
        simplePagerTitleView.setSelectedColor(this.this$0.getResources().getColor(2131099874));
        simplePagerTitleView.setTextSize(16.0f);
        final MessageAndNoticeActivity messageAndNoticeActivity = this.this$0;
        simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.message.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MessageAndNoticeActivity$initView$navigatorAdapter$1.getTitleView$lambda$0(messageAndNoticeActivity, index, view);
            }
        });
        badgePagerTitleView.setInnerPagerTitleView(simplePagerTitleView);
        if ((index == 0 && this.this$0.getNoticeDotRed() == 1) || (index == 1 && this.this$0.getMessageDotRed() == 1)) {
            View viewInflate = LayoutInflater.from(context).inflate(R$layout.simple_red_dot_badge_layout, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.ImageView");
            badgePagerTitleView.setBadgeView((ImageView) viewInflate);
            badgePagerTitleView.setXBadgeRule(new p1951LI.IL1Iii(BadgeAnchor.CONTENT_RIGHT, -p068Lli1l.ILil.IL1Iii(context, 3.0d)));
            badgePagerTitleView.setYBadgeRule(new p1951LI.IL1Iii(BadgeAnchor.TOP, p068Lli1l.ILil.IL1Iii(context, 2.0d)));
            badgePagerTitleView.setAutoCancelBadge(true);
        }
        return badgePagerTitleView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTitleView$lambda$0(MessageAndNoticeActivity messageAndNoticeActivity, int i, View view) {
        messageAndNoticeActivity.getBinding().f10339IIiI.setCurrentItem(i);
    }
}
