package com.novelah.widget;

import androidx.lifecycle.Observer;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.novelah.net.response.RecommendCategory;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Bus.kt\ncom/example/mvvm/bus/Bus$observe$1\n+ 2 RecommendView.kt\ncom/novelah/widget/RecommendView\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,21:1\n95#2,3:22\n98#2,4:27\n1863#3,2:25\n*S KotlinDebug\n*F\n+ 1 RecommendView.kt\ncom/novelah/widget/RecommendView\n*L\n97#1:25,2\n*E\n"})
public final class RecommendView$special$$inlined$observe$1<T> implements Observer {
    final /* synthetic */ RecommendView this$0;

    public RecommendView$special$$inlined$observe$1(RecommendView recommendView) {
        this.this$0 = recommendView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t) {
        RecommendCategory recommendCategory;
        int iIntValue = ((Number) t).intValue();
        if (this.this$0.recommendCategoryList == null || iIntValue < 0) {
            return;
        }
        List list = this.this$0.recommendCategoryList;
        Intrinsics.checkNotNull(list);
        if (iIntValue >= list.size()) {
            return;
        }
        List list2 = this.this$0.recommendCategoryList;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ((RecommendCategory) it.next()).setHasSelect(false);
            }
        }
        List list3 = this.this$0.recommendCategoryList;
        if (list3 != null && (recommendCategory = (RecommendCategory) list3.get(iIntValue)) != null) {
            recommendCategory.setHasSelect(true);
        }
        RecyclerUtilsKt.getBindingAdapter(this.this$0.getRecycler_view_category()).notifyDataSetChanged();
        this.this$0.getRecycler_view_category().smoothScrollToPosition(iIntValue);
    }
}
