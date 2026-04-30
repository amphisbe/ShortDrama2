package com.novelah.page.grabPoints.record;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.novelah.storyon.R$color;
import com.novelah.storyon.databinding.ActivityGrabPointsRecordLayoutBinding;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import org.greenrobot.osgi.framework.AdminPermission;
import p253lIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/novelah/page/grabPoints/record/GrabPointsRecordActivity$initView$navigatorAdapter$1", "L丨lIL丨/IL1Iii;", "", "getCount", "()I", "Landroid/content/Context;", AdminPermission.CONTEXT, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "L丨lIL丨/I丨L;", "getTitleView", "(Landroid/content/Context;I)L丨lIL丨/I丨L;", "L丨lIL丨/I1I;", "getIndicator", "(Landroid/content/Context;)L丨lIL丨/I1I;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GrabPointsRecordActivity$initView$navigatorAdapter$1 extends p253lIL.IL1Iii {
    final /* synthetic */ GrabPointsRecordActivity this$0;

    public GrabPointsRecordActivity$initView$navigatorAdapter$1(GrabPointsRecordActivity grabPointsRecordActivity) {
        this.this$0 = grabPointsRecordActivity;
    }

    @Override // p253lIL.IL1Iii
    public int getCount() {
        return this.this$0.getFragmentList().size();
    }

    @Override // p253lIL.IL1Iii
    public p253lIL.I1I getIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setMode(2);
        linePagerIndicator.setRoundRadius(p068Lli1l.ILil.IL1Iii(context, 3.0d));
        linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(this.this$0, 2131099874)));
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(this.this$0, 32.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public IL getTitleView(Context context, final int index) {
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText(this.this$0.getTitleList().get(index));
        simplePagerTitleView.setNormalColor(ContextCompat.getColor(this.this$0, R$color.color777777));
        simplePagerTitleView.setSelectedColor(ContextCompat.getColor(this.this$0, 2131099874));
        simplePagerTitleView.setTextSize(16.0f);
        final GrabPointsRecordActivity grabPointsRecordActivity = this.this$0;
        simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.grabPoints.record.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrabPointsRecordActivity$initView$navigatorAdapter$1.getTitleView$lambda$0(grabPointsRecordActivity, index, view);
            }
        });
        return simplePagerTitleView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void getTitleView$lambda$0(GrabPointsRecordActivity grabPointsRecordActivity, int i, View view) {
        ((ActivityGrabPointsRecordLayoutBinding) grabPointsRecordActivity.getBinding()).f28275iIilII1.setCurrentItem(i);
    }
}
