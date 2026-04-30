package com.novelah.page.inviteTask;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$color;
import com.novelah.storyon.databinding.FragmentInviteTaskLayoutBinding;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import org.greenrobot.osgi.framework.AdminPermission;
import p253lIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/novelah/page/inviteTask/InviteAndTaskFragment$initView$navigatorAdapter$1", "L丨lIL丨/IL1Iii;", "", "getCount", "()I", "Landroid/content/Context;", AdminPermission.CONTEXT, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "L丨lIL丨/I丨L;", "getTitleView", "(Landroid/content/Context;I)L丨lIL丨/I丨L;", "L丨lIL丨/I1I;", "getIndicator", "(Landroid/content/Context;)L丨lIL丨/I1I;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InviteAndTaskFragment$initView$navigatorAdapter$1 extends p253lIL.IL1Iii {
    final /* synthetic */ Ref.ObjectRef<String[]> $texts;
    final /* synthetic */ InviteAndTaskFragment this$0;

    public InviteAndTaskFragment$initView$navigatorAdapter$1(Ref.ObjectRef<String[]> objectRef, InviteAndTaskFragment inviteAndTaskFragment) {
        this.$texts = objectRef;
        this.this$0 = inviteAndTaskFragment;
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
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(context, 32.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public IL getTitleView(Context context, final int index) {
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText(this.$texts.element[index]);
        simplePagerTitleView.setNormalColor(this.this$0.getResources().getColor(R$color.color777777));
        simplePagerTitleView.setSelectedColor(this.this$0.getResources().getColor(2131099874));
        simplePagerTitleView.setTextSize(16.0f);
        final InviteAndTaskFragment inviteAndTaskFragment = this.this$0;
        simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.inviteTask.丨il
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteAndTaskFragment$initView$navigatorAdapter$1.getTitleView$lambda$0(inviteAndTaskFragment, index, view);
            }
        });
        return simplePagerTitleView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTitleView$lambda$0(InviteAndTaskFragment inviteAndTaskFragment, int i, View view) {
        ViewPager2 viewPager2;
        FragmentInviteTaskLayoutBinding fragmentInviteTaskLayoutBindingAccess$getBinding = InviteAndTaskFragment.access$getBinding(inviteAndTaskFragment);
        if (fragmentInviteTaskLayoutBindingAccess$getBinding != null && (viewPager2 = fragmentInviteTaskLayoutBindingAccess$getBinding.f11457L11) != null) {
            viewPager2.setCurrentItem(i);
        }
    }
}
