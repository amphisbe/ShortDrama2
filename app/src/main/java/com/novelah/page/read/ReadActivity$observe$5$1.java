package com.novelah.page.read;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/novelah/page/read/ReadActivity$observe$5$1", "Lcom/novelah/page/read/LI丨丨l丨l;", "Lcom/novelah/page/read/TxtChapter;", "o", "", "onNext", "(Lcom/novelah/page/read/TxtChapter;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadActivity$observe$5$1 extends LIll {
    final /* synthetic */ l11IL.ILil $subscribeEvent;
    final /* synthetic */ ReadActivity this$0;

    public ReadActivity$observe$5$1(ReadActivity readActivity, l11IL.ILil iLil) {
        this.this$0 = readActivity;
    }

    @Override // io.reactivex.Observer
    public void onNext(TxtChapter o) {
        Intrinsics.checkNotNullParameter(o, "o");
        try {
            if (!this.this$0.isDestroyed() && !this.this$0.isFinishing()) {
                iILLL1.llliI();
                throw null;
            }
        } catch (Exception unused) {
        }
    }
}
