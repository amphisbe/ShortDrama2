package com.drake.brv.listener;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0016J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0016¨\u0006\t"}, d2 = {"Lcom/drake/brv/listener/ItemDifferCallback;", "", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "getChangePayload", "DEFAULT", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ItemDifferCallback {

    /* JADX INFO: renamed from: DEFAULT, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static Object getChangePayload(@NotNull ItemDifferCallback itemDifferCallback, @NotNull Object oldItem, @NotNull Object newItem) {
            Intrinsics.checkNotNullParameter(itemDifferCallback, "this");
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return null;
        }

        public static boolean areContentsTheSame(@NotNull ItemDifferCallback itemDifferCallback, @NotNull Object oldItem, @NotNull Object newItem) {
            Intrinsics.checkNotNullParameter(itemDifferCallback, "this");
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        public static boolean areItemsTheSame(@NotNull ItemDifferCallback itemDifferCallback, @NotNull Object oldItem, @NotNull Object newItem) {
            Intrinsics.checkNotNullParameter(itemDifferCallback, "this");
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    boolean areContentsTheSame(@NotNull Object oldItem, @NotNull Object newItem);

    boolean areItemsTheSame(@NotNull Object oldItem, @NotNull Object newItem);

    @Nullable
    Object getChangePayload(@NotNull Object oldItem, @NotNull Object newItem);

    /* JADX INFO: renamed from: com.drake.brv.listener.ItemDifferCallback$DEFAULT, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/drake/brv/listener/ItemDifferCallback$DEFAULT;", "Lcom/drake/brv/listener/ItemDifferCallback;", "()V", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements ItemDifferCallback {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Override // com.drake.brv.listener.ItemDifferCallback
        public boolean areContentsTheSame(@NotNull Object obj, @NotNull Object obj2) {
            return DefaultImpls.areContentsTheSame(this, obj, obj2);
        }

        @Override // com.drake.brv.listener.ItemDifferCallback
        public boolean areItemsTheSame(@NotNull Object obj, @NotNull Object obj2) {
            return DefaultImpls.areItemsTheSame(this, obj, obj2);
        }

        @Override // com.drake.brv.listener.ItemDifferCallback
        @Nullable
        public Object getChangePayload(@NotNull Object obj, @NotNull Object obj2) {
            return DefaultImpls.getChangePayload(this, obj, obj2);
        }
    }
}
