package com.drake.brv.listener;

import android.graphics.Canvas;
import android.view.View;
import androidx.activity.Ll1;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.item.ItemDrag;
import com.drake.brv.item.ItemSwipe;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.facebook.share.internal.ShareConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J@\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J \u0010\u001c\u001a\u00020\f2\n\u0010\u001d\u001a\u00060\u0006R\u00020\u00072\n\u0010\u001e\u001a\u00060\u0006R\u00020\u0007H\u0016J \u0010\u001f\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010H\u0016J\u001a\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0019\u001a\u00020\u0004H\u0016J\u0018\u0010\"\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0018\u00010\u0006R\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\b\u0018\u00010\u0006R\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/drake/brv/listener/DefaultItemTouchCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "()V", "lastActionState", "", "sourceViewHolder", "Lcom/drake/brv/BindingAdapter$BindingViewHolder;", "Lcom/drake/brv/BindingAdapter;", "startMovingPosition", "Ljava/lang/Integer;", "targetViewHolder", "clearView", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getMovementFlags", "getSwipeThreshold", "", "onChildDraw", "c", "Landroid/graphics/Canvas;", "dX", "dY", "actionState", "isCurrentlyActive", "", "onDrag", ShareConstants.FEED_SOURCE_PARAM, TypedValues.AttributesType.S_TARGET, "onMove", "onSelectedChanged", "vh", "onSwiped", "direction", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class DefaultItemTouchCallback extends ItemTouchHelper.Callback {
    private int lastActionState;

    @Nullable
    private BindingAdapter.BindingViewHolder sourceViewHolder;

    @Nullable
    private Integer startMovingPosition;

    @Nullable
    private BindingAdapter.BindingViewHolder targetViewHolder;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeThreshold(@NotNull RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return 1.0f;
    }

    public void onDrag(@NotNull BindingAdapter.BindingViewHolder source, @NotNull BindingAdapter.BindingViewHolder target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void clearView(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.clearView(recyclerView, viewHolder);
        View viewFindViewWithTag = viewHolder.itemView.findViewWithTag("swipe");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setTranslationX(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.ViewHolder viewHolder) {
        int itemOrientationSwipe;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof BindingAdapter.BindingViewHolder) {
            Object model = ((BindingAdapter.BindingViewHolder) viewHolder).getModel();
            int itemOrientationDrag = model instanceof ItemDrag ? ((ItemDrag) model).getItemOrientationDrag() : 0;
            itemOrientationSwipe = model instanceof ItemSwipe ? ((ItemSwipe) model).getItemOrientationSwipe() : 0;
            i = itemOrientationDrag;
        } else {
            itemOrientationSwipe = 0;
        }
        return ItemTouchHelper.Callback.makeMovementFlags(i, itemOrientationSwipe);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onChildDraw(@NotNull Canvas c, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (actionState != 1) {
            super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);
            return;
        }
        View viewFindViewWithTag = viewHolder.itemView.findViewWithTag("swipe");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setTranslationX(dX);
        } else {
            super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.ViewHolder source, @NotNull RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        BindingAdapter bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView);
        if (!Ll1.IL1Iii(bindingAdapter)) {
            bindingAdapter = null;
        }
        if (bindingAdapter == null) {
            return false;
        }
        int childLayoutPosition = recyclerView.getChildLayoutPosition(source.itemView);
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(target.itemView);
        List<Object> models = bindingAdapter.getModels();
        List<Object> list = TypeIntrinsics.isMutableList(models) ? models : null;
        if (list == null || !(source instanceof BindingAdapter.BindingViewHolder) || !(target instanceof BindingAdapter.BindingViewHolder) || !bindingAdapter.isModel(childLayoutPosition2)) {
            return false;
        }
        int headerCount = childLayoutPosition - bindingAdapter.getHeaderCount();
        int headerCount2 = childLayoutPosition2 - bindingAdapter.getHeaderCount();
        Object obj = list.get(headerCount);
        list.remove(headerCount);
        list.add(headerCount2, obj);
        bindingAdapter.notifyItemMoved(childLayoutPosition, childLayoutPosition2);
        if (this.startMovingPosition == null) {
            this.startMovingPosition = Integer.valueOf(((BindingAdapter.BindingViewHolder) target).getBindingAdapterPosition());
        }
        this.sourceViewHolder = (BindingAdapter.BindingViewHolder) source;
        this.targetViewHolder = (BindingAdapter.BindingViewHolder) target;
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSelectedChanged(@Nullable RecyclerView.ViewHolder vh, int actionState) {
        Integer num;
        if (actionState != 0) {
            this.lastActionState = actionState;
            return;
        }
        BindingAdapter.BindingViewHolder bindingViewHolder = this.sourceViewHolder;
        BindingAdapter.BindingViewHolder bindingViewHolder2 = this.targetViewHolder;
        if (this.lastActionState == 2 && bindingViewHolder != null && bindingViewHolder2 != null && (num = this.startMovingPosition) != null) {
            int bindingAdapterPosition = bindingViewHolder.getBindingAdapterPosition();
            if (num == null || num.intValue() != bindingAdapterPosition) {
                onDrag(bindingViewHolder, bindingViewHolder2);
            }
        }
        this.startMovingPosition = null;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(@NotNull RecyclerView.ViewHolder viewHolder, int direction) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> bindingAdapter = viewHolder.getBindingAdapter();
        BindingAdapter bindingAdapter2 = bindingAdapter instanceof BindingAdapter ? (BindingAdapter) bindingAdapter : null;
        if (bindingAdapter2 == null) {
            return;
        }
        int layoutPosition = viewHolder.getLayoutPosition();
        int headerCount = bindingAdapter2.getHeaderCount();
        if (layoutPosition < headerCount) {
            bindingAdapter2.removeHeader(Integer.valueOf(layoutPosition), true);
            return;
        }
        List<Object> models = bindingAdapter2.getModels();
        List<Object> list = TypeIntrinsics.isMutableList(models) ? models : null;
        if (list != null) {
            list.remove(layoutPosition - headerCount);
            bindingAdapter2.notifyItemRemoved(layoutPosition);
        }
    }
}
