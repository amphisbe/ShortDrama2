package com.novelah.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.bumptech.glide.IiL;
import com.novelah.net.response.BillionPointsDetail;
import com.novelah.net.response.DailyTaskBillionPointsLastDetailRank;
import com.novelah.net.response.DailyTaskBillionPointsLastDetailResp;
import com.novelah.page.grabPoints.record.GrabPointsRecordActivity;
import com.novelah.storyon.databinding.ViewGrabPointHisDataLayoutBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/novelah/widget/GrabPointHisDataView;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/novelah/storyon/databinding/ViewGrabPointHisDataLayoutBinding;", "setData", "", "mDailyTaskBillionPointsLastDetailResp", "Lcom/novelah/net/response/DailyTaskBillionPointsLastDetailResp;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GrabPointHisDataView extends RelativeLayout {

    @NotNull
    private final ViewGrabPointHisDataLayoutBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GrabPointHisDataView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GrabPointHisDataView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void setData(@NotNull final DailyTaskBillionPointsLastDetailResp mDailyTaskBillionPointsLastDetailResp) {
        Intrinsics.checkNotNullParameter(mDailyTaskBillionPointsLastDetailResp, "mDailyTaskBillionPointsLastDetailResp");
        this.binding.f12821ili11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.Ll丨1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrabPointHisDataView.setData$lambda$1(mDailyTaskBillionPointsLastDetailResp, this, view);
            }
        });
        BillionPointsDetail taskDetail = mDailyTaskBillionPointsLastDetailResp.getTaskDetail();
        if (taskDetail != null) {
            this.binding.f28817lL.setText(taskDetail.getSuccessUserCountFormat());
            this.binding.f28816iIilII1.setText(taskDetail.getFailUserCountFormat());
        }
        List<DailyTaskBillionPointsLastDetailRank> rankList = mDailyTaskBillionPointsLastDetailResp.getRankList();
        if (rankList == null || rankList.size() < 3) {
            return;
        }
        DailyTaskBillionPointsLastDetailRank dailyTaskBillionPointsLastDetailRank = rankList.get(0);
        this.binding.f12813I.setText(dailyTaskBillionPointsLastDetailRank.getInvestPointFormat());
        this.binding.f12815LIl.setText(dailyTaskBillionPointsLastDetailRank.getNickName());
        this.binding.f12820iiIIi11.setText(dailyTaskBillionPointsLastDetailRank.getReceivePointFormat());
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        try {
            Intrinsics.checkNotNull(((IiL) ((IiL) com.bumptech.glide.ILil.m4176lL(this).m4203ILl(dailyTaskBillionPointsLastDetailRank.getPhoto()).m139951(2131231472)).Lil(2131231472)).m4194iLI(this.binding.f12822ill));
        } catch (Exception unused) {
            Unit unit = Unit.INSTANCE;
        }
        DailyTaskBillionPointsLastDetailRank dailyTaskBillionPointsLastDetailRank2 = rankList.get(1);
        this.binding.f12825i11i.setText(dailyTaskBillionPointsLastDetailRank2.getInvestPointFormat());
        this.binding.f12817LlLiLL.setText(dailyTaskBillionPointsLastDetailRank2.getNickName());
        this.binding.f28812L1iI1.setText(dailyTaskBillionPointsLastDetailRank2.getReceivePointFormat());
        Context context2 = getContext();
        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity2 == null || activity2.isDestroyed() || activity2.isFinishing()) {
            return;
        }
        try {
            Intrinsics.checkNotNull(((IiL) ((IiL) com.bumptech.glide.ILil.m4176lL(this).m4203ILl(dailyTaskBillionPointsLastDetailRank2.getPhoto()).m139951(2131231472)).Lil(2131231472)).m4194iLI(this.binding.f12814L11));
        } catch (Exception unused2) {
            Unit unit2 = Unit.INSTANCE;
        }
        DailyTaskBillionPointsLastDetailRank dailyTaskBillionPointsLastDetailRank3 = rankList.get(2);
        this.binding.f12819iILilI.setText(dailyTaskBillionPointsLastDetailRank3.getInvestPointFormat());
        this.binding.f28815iI.setText(dailyTaskBillionPointsLastDetailRank3.getNickName());
        this.binding.f28811I1.setText(dailyTaskBillionPointsLastDetailRank3.getReceivePointFormat());
        Context context3 = getContext();
        Activity activity3 = context3 instanceof Activity ? (Activity) context3 : null;
        if (activity3 == null || activity3.isDestroyed() || activity3.isFinishing()) {
            return;
        }
        try {
            Intrinsics.checkNotNull(((IiL) ((IiL) com.bumptech.glide.ILil.m4176lL(this).m4203ILl(dailyTaskBillionPointsLastDetailRank3.getPhoto()).m139951(2131231472)).Lil(2131231472)).m4194iLI(this.binding.f12826));
        } catch (Exception unused3) {
            Unit unit3 = Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GrabPointHisDataView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGrabPointHisDataLayoutBinding viewGrabPointHisDataLayoutBindingInflate = ViewGrabPointHisDataLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = viewGrabPointHisDataLayoutBindingInflate;
        viewGrabPointHisDataLayoutBindingInflate.getRoot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$1(DailyTaskBillionPointsLastDetailResp dailyTaskBillionPointsLastDetailResp, GrabPointHisDataView grabPointHisDataView, View view) {
        BillionPointsDetail taskDetail = dailyTaskBillionPointsLastDetailResp.getTaskDetail();
        if (taskDetail != null) {
            GrabPointsRecordActivity.Companion companion = GrabPointsRecordActivity.INSTANCE;
            Context context = grabPointHisDataView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.open(context, taskDetail.getTaskId());
        }
    }
}
