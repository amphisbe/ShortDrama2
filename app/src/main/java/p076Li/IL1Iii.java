package p076Li;

import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: L丨i.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0071IL1Iii extends GridLayoutManager.SpanSizeLookup {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup f23437I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ILil f23438IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ GridLayoutManager f23439ILil;

        public C0071IL1Iii(ILil iLil, GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup) {
            this.f23438IL1Iii = iLil;
            this.f23439ILil = gridLayoutManager;
            this.f23437I1I = spanSizeLookup;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            return this.f23438IL1Iii.IL1Iii(this.f23439ILil, this.f23437I1I, i);
        }
    }

    public interface ILil {
        int IL1Iii(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup, int i);
    }

    public static void ILil(RecyclerView.ViewHolder viewHolder) {
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
    }

    public static void IL1Iii(RecyclerView.Adapter adapter, RecyclerView recyclerView, ILil iLil) {
        adapter.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new C0071IL1Iii(iLil, gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
            gridLayoutManager.setSpanCount(gridLayoutManager.getSpanCount());
        }
    }
}
