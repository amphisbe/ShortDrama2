package com.novelah.page.video.dialog;

import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.core.DrawerPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.page.video.adapter.ShortAdapter;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogShortListLandLayoutBinding;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/novelah/page/video/dialog/ShortListLandDialog;", "Lcom/lxj/xpopup/core/DrawerPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "bean", "Lcom/novelah/net/response/DetailShortSeriesResp;", "<init>", "(Landroid/app/Activity;Lcom/novelah/net/response/DetailShortSeriesResp;)V", "getContext", "()Landroid/app/Activity;", "getBean", "()Lcom/novelah/net/response/DetailShortSeriesResp;", "binding", "Lcom/novelah/storyon/databinding/DialogShortListLandLayoutBinding;", "onCreate", "", "getMaxHeight", "", "getImplLayoutId", "dismiss", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShortListLandDialog extends DrawerPopupView {

    @NotNull
    private final DetailShortSeriesResp bean;
    private DialogShortListLandLayoutBinding binding;

    @NotNull
    private final Activity context;

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_short_list_land_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortListLandDialog(@NotNull Activity context, @NotNull DetailShortSeriesResp bean) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.context = context;
        this.bean = bean;
    }

    @NotNull
    public final DetailShortSeriesResp getBean() {
        return this.bean;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7383llL1ii(this.context) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.DrawerPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.binding = DialogShortListLandLayoutBinding.bind(getPopupContentView());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(CollectionsKt.toList(new IntRange(1, this.bean.getList().size())));
        ShortAdapter shortAdapter = new ShortAdapter(arrayList, new ShortAdapter.CallBack() { // from class: com.novelah.page.video.dialog.ShortListLandDialog$onCreate$adapter$1
            @Override // com.novelah.page.video.adapter.ShortAdapter.CallBack
            public void dis(int episodesNo, int index) {
                this.this$0.dismiss();
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.PLAY_SHORT, Integer.class).I1I(Integer.valueOf(index));
            }
        });
        shortAdapter.setResp(this.bean);
        DialogShortListLandLayoutBinding dialogShortListLandLayoutBinding = this.binding;
        DialogShortListLandLayoutBinding dialogShortListLandLayoutBinding2 = null;
        if (dialogShortListLandLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListLandLayoutBinding = null;
        }
        dialogShortListLandLayoutBinding.f11212L11.setLayoutManager(new GridLayoutManager(this.context, 4));
        shortAdapter.setSelect(this.bean.getLastReadEpisodesNo());
        DialogShortListLandLayoutBinding dialogShortListLandLayoutBinding3 = this.binding;
        if (dialogShortListLandLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListLandLayoutBinding3 = null;
        }
        dialogShortListLandLayoutBinding3.f11212L11.setAdapter(shortAdapter);
        DialogShortListLandLayoutBinding dialogShortListLandLayoutBinding4 = this.binding;
        if (dialogShortListLandLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogShortListLandLayoutBinding2 = dialogShortListLandLayoutBinding4;
        }
        dialogShortListLandLayoutBinding2.f11215.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.LlLI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f10008ill.dismiss();
            }
        });
    }
}
