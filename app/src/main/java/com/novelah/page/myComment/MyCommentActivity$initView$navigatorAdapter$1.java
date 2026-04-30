package com.novelah.page.myComment;

import android.content.Context;
import android.view.View;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.novelah.storyon.R$color;
import com.novelah.storyon.databinding.ActivityCommentBinding;
import com.novelah.storyon.databinding.FrgMyCommentLayoutBinding;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import kotlin.Metadata;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import org.greenrobot.osgi.framework.AdminPermission;
import p253lIL.I1I;
import p253lIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/novelah/page/myComment/MyCommentActivity$initView$navigatorAdapter$1", "L丨lIL丨/IL1Iii;", "", "getCount", "()I", "Landroid/content/Context;", AdminPermission.CONTEXT, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "L丨lIL丨/I丨L;", "getTitleView", "(Landroid/content/Context;I)L丨lIL丨/I丨L;", "L丨lIL丨/I1I;", "getIndicator", "(Landroid/content/Context;)L丨lIL丨/I1I;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyCommentActivity$initView$navigatorAdapter$1 extends p253lIL.IL1Iii {
    final /* synthetic */ List<BaseRecyclerViewModelFragment<? extends BaseRecyclerViewModel, FrgMyCommentLayoutBinding>> $fragmentList;
    final /* synthetic */ List<String> $titleList;
    final /* synthetic */ MyCommentActivity this$0;

    public MyCommentActivity$initView$navigatorAdapter$1(List<BaseRecyclerViewModelFragment<? extends BaseRecyclerViewModel, FrgMyCommentLayoutBinding>> list, List<String> list2, MyCommentActivity myCommentActivity) {
        this.$fragmentList = list;
        this.$titleList = list2;
        this.this$0 = myCommentActivity;
    }

    @Override // p253lIL.IL1Iii
    public int getCount() {
        return this.$fragmentList.size();
    }

    @Override // p253lIL.IL1Iii
    public I1I getIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setMode(2);
        linePagerIndicator.setRoundRadius(p068Lli1l.ILil.IL1Iii(context, 3.0d));
        linePagerIndicator.setColors(Integer.valueOf(this.this$0.getResources().getColor(2131099874)));
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(this.this$0, 32.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public IL getTitleView(Context context, final int index) {
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText(this.$titleList.get(index));
        simplePagerTitleView.setNormalColor(this.this$0.getResources().getColor(R$color.color777777));
        simplePagerTitleView.setSelectedColor(this.this$0.getResources().getColor(2131099874));
        simplePagerTitleView.setTextSize(16.0f);
        final MyCommentActivity myCommentActivity = this.this$0;
        simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.myComment.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyCommentActivity$initView$navigatorAdapter$1.getTitleView$lambda$0(myCommentActivity, index, view);
            }
        });
        return simplePagerTitleView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void getTitleView$lambda$0(MyCommentActivity myCommentActivity, int i, View view) {
        ((ActivityCommentBinding) myCommentActivity.getBinding()).f28260LLL.setCurrentItem(i);
    }
}
