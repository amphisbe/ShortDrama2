package com.lxj.easyadapter;

import com.novelah.page.video.LandscapeVideoActivity;
import com.smartdigimkt.q0.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J%\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\nJ3\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\tH&J\u001d\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/lxj/easyadapter/ItemDelegate;", "T", "", "bind", "", "holder", "Lcom/lxj/easyadapter/ViewHolder;", "t", b.b0, "", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;I)V", "bindWithPayloads", "payloads", "", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;ILjava/util/List;)V", "getLayoutId", "isThisType", "", LandscapeVideoActivity.EXTRA_ITEM, "(Ljava/lang/Object;I)Z", "easy-adapter_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ItemDelegate<T> {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static <T> void bindWithPayloads(ItemDelegate<T> itemDelegate, ViewHolder holder, T t, int i, List<? extends Object> payloads) {
            Intrinsics.checkNotNullParameter(itemDelegate, "this");
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            itemDelegate.bind(holder, t, i);
        }
    }

    void bind(ViewHolder holder, T t, int position);

    void bindWithPayloads(ViewHolder holder, T t, int position, List<? extends Object> payloads);

    int getLayoutId();

    boolean isThisType(T item, int position);
}
