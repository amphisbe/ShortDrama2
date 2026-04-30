package com.novelah.page.read;

import com.novelah.storyon.databinding.ActivityReadBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/novelah/page/read/ReadActivity$observe$15$1", "Lcom/novelah/page/read/LI丨丨l丨l;", "Lcom/novelah/page/read/TxtChapter;", "o", "", "onNext", "(Lcom/novelah/page/read/TxtChapter;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadActivity$observe$15$1 extends LIll {
    final /* synthetic */ p168lilIL.IL1Iii $lockChapterEvent;
    final /* synthetic */ ReadActivity this$0;

    public ReadActivity$observe$15$1(ReadActivity readActivity, p168lilIL.IL1Iii iL1Iii) {
        this.this$0 = readActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.Observer
    public void onNext(TxtChapter o) {
        Intrinsics.checkNotNullParameter(o, "o");
        try {
            EmptyView emptyView = this.this$0.ev;
            if (emptyView != null) {
                emptyView.ILil();
            }
            ((ActivityReadBinding) this.this$0.getBinding()).f10387iI1iI.setVisibility(8);
            ((ActivityReadBinding) this.this$0.getBinding()).f10404.setOnTouchListener(null);
            EmptyView emptyView2 = this.this$0.ev;
            if (emptyView2 != null) {
                emptyView2.ILil();
            }
            this.this$0.txtPageList.clear();
            List list = this.this$0.txtPageList;
            List listM7960il = o.m7960il();
            Intrinsics.checkNotNullExpressionValue(listM7960il, "getTxtPageList(...)");
            list.addAll(listM7960il);
            VerticalBookPageAdapter verticalBookPageAdapter = this.this$0.pagerAdapter;
            if (verticalBookPageAdapter != null) {
                verticalBookPageAdapter.notifyDataSetChanged();
            }
            BookViewPagerAdapter bookViewPagerAdapter = this.this$0.pagerAdapterHorizontal;
            if (bookViewPagerAdapter != null) {
                bookViewPagerAdapter.notifyDataSetChanged();
            }
            ReadActivity readActivity = this.this$0;
            readActivity.setPosition(((ActivityReadBinding) readActivity.getBinding()).f10383L11.getCurrentItem());
            this.this$0.showIcon(ReadActivity.INSTANCE.getChapterPos());
            iILLL1.llliI();
            throw null;
        } catch (Exception e) {
            e.printStackTrace();
            iILLL1.llliI();
            throw null;
        }
    }
}
