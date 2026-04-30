package com.drake.brv.item;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bR\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/drake/brv/item/ItemDepth;", "", "itemDepth", "", "getItemDepth", "()I", "setItemDepth", "(I)V", "Companion", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ItemDepth {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/drake/brv/item/ItemDepth$Companion;", "", "()V", "refreshItemDepth", "", "T", "models", "initDepth", "", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static /* synthetic */ List refreshItemDepth$default(Companion companion, List list, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.refreshItemDepth(list, i);
        }

        @NotNull
        public final <T> List<T> refreshItemDepth(@NotNull List<? extends T> models, int initDepth) {
            List<? extends T> itemSublist;
            Intrinsics.checkNotNullParameter(models, "models");
            List<? extends T> list = models;
            for (T t : list) {
                if (t instanceof ItemDepth) {
                    ((ItemDepth) t).setItemDepth(initDepth);
                }
                if ((t instanceof ItemExpand) && (itemSublist = ((ItemExpand) t).getItemSublist()) != null) {
                    $$INSTANCE.refreshItemDepth(itemSublist, initDepth + 1);
                }
            }
            return list;
        }

        private Companion() {
        }
    }

    int getItemDepth();

    void setItemDepth(int i);
}
