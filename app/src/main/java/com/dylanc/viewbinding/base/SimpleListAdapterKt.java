package com.dylanc.viewbinding.base;

import androidx.recyclerview.widget.DiffUtil;
import androidx.viewbinding.ViewBinding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\u001aK\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00040\u00020\u0001\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00052\u001f\b\u0004\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u001aK\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002H\u00040\u00020\u0001\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00052\u001f\b\u0004\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u001aK\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u00040\u00020\u0001\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00052\u001f\b\u0004\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u001aK\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002H\u00040\u00020\u0001\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00052\u001f\b\u0004\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u001a_\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u0002H\u00040\u00020\u0001\"\u0004\b\u0000\u0010\u0011\"\n\b\u0001\u0010\u0004\u0018\u0001*\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00110\u00132\u001f\b\u0004\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u001aK\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002H\u00040\u00020\u0001\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00052\u001f\b\u0004\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u001aK\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002H\u00040\u00020\u0001\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00052\u001f\b\u0004\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018"}, d2 = {"simpleBooleanListAdapter", "Lkotlin/Lazy;", "Lcom/dylanc/viewbinding/base/SimpleListAdapter;", "", "VB", "Landroidx/viewbinding/ViewBinding;", "onBindViewHolder", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "simpleDoubleListAdapter", "", "simpleFloatListAdapter", "", "simpleIntListAdapter", "", "simpleListAdapter", "T", "diffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "simpleLongListAdapter", "", "simpleStringListAdapter", "", "viewbinding-base-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SimpleListAdapterKt {
    public static final /* synthetic */ <VB extends ViewBinding> Lazy<SimpleListAdapter<Boolean, VB>> simpleBooleanListAdapter(final Function2<? super VB, ? super Boolean, Unit> onBindViewHolder) {
        Intrinsics.checkNotNullParameter(onBindViewHolder, "onBindViewHolder");
        final BooleanDiffCallback booleanDiffCallback = new BooleanDiffCallback();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SimpleListAdapter<Boolean, VB>>() { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleBooleanListAdapter$$inlined$simpleListAdapter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SimpleListAdapter<Boolean, VB> invoke() {
                Intrinsics.needClassReification();
                return new SimpleListAdapter<Boolean, VB>(booleanDiffCallback) { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleBooleanListAdapter$$inlined$simpleListAdapter$1.1
                    final /* synthetic */ DiffUtil.ItemCallback $diffCallback;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemCallback);
                        this.$diffCallback = itemCallback;
                    }

                    /* JADX WARN: Incorrect types in method signature: (TVB;Ljava/lang/Boolean;I)V */
                    @Override // com.dylanc.viewbinding.base.SimpleListAdapter
                    public void onBindViewHolder(@NotNull ViewBinding binding, Boolean item, int position) {
                        Intrinsics.checkNotNullParameter(binding, "binding");
                        this.$onBindViewHolder.invoke(binding, item);
                    }
                };
            }
        });
    }

    public static final /* synthetic */ <VB extends ViewBinding> Lazy<SimpleListAdapter<Double, VB>> simpleDoubleListAdapter(final Function2<? super VB, ? super Double, Unit> onBindViewHolder) {
        Intrinsics.checkNotNullParameter(onBindViewHolder, "onBindViewHolder");
        final DoubleDiffCallback doubleDiffCallback = new DoubleDiffCallback();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SimpleListAdapter<Double, VB>>() { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleDoubleListAdapter$$inlined$simpleListAdapter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SimpleListAdapter<Double, VB> invoke() {
                Intrinsics.needClassReification();
                return new SimpleListAdapter<Double, VB>(doubleDiffCallback) { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleDoubleListAdapter$$inlined$simpleListAdapter$1.1
                    final /* synthetic */ DiffUtil.ItemCallback $diffCallback;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemCallback);
                        this.$diffCallback = itemCallback;
                    }

                    /* JADX WARN: Incorrect types in method signature: (TVB;Ljava/lang/Double;I)V */
                    @Override // com.dylanc.viewbinding.base.SimpleListAdapter
                    public void onBindViewHolder(@NotNull ViewBinding binding, Double item, int position) {
                        Intrinsics.checkNotNullParameter(binding, "binding");
                        this.$onBindViewHolder.invoke(binding, item);
                    }
                };
            }
        });
    }

    public static final /* synthetic */ <VB extends ViewBinding> Lazy<SimpleListAdapter<Float, VB>> simpleFloatListAdapter(final Function2<? super VB, ? super Float, Unit> onBindViewHolder) {
        Intrinsics.checkNotNullParameter(onBindViewHolder, "onBindViewHolder");
        final FloatDiffCallback floatDiffCallback = new FloatDiffCallback();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SimpleListAdapter<Float, VB>>() { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleFloatListAdapter$$inlined$simpleListAdapter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SimpleListAdapter<Float, VB> invoke() {
                Intrinsics.needClassReification();
                return new SimpleListAdapter<Float, VB>(floatDiffCallback) { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleFloatListAdapter$$inlined$simpleListAdapter$1.1
                    final /* synthetic */ DiffUtil.ItemCallback $diffCallback;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemCallback);
                        this.$diffCallback = itemCallback;
                    }

                    /* JADX WARN: Incorrect types in method signature: (TVB;Ljava/lang/Float;I)V */
                    @Override // com.dylanc.viewbinding.base.SimpleListAdapter
                    public void onBindViewHolder(@NotNull ViewBinding binding, Float item, int position) {
                        Intrinsics.checkNotNullParameter(binding, "binding");
                        this.$onBindViewHolder.invoke(binding, item);
                    }
                };
            }
        });
    }

    public static final /* synthetic */ <VB extends ViewBinding> Lazy<SimpleListAdapter<Integer, VB>> simpleIntListAdapter(final Function2<? super VB, ? super Integer, Unit> onBindViewHolder) {
        Intrinsics.checkNotNullParameter(onBindViewHolder, "onBindViewHolder");
        final IntDiffCallback intDiffCallback = new IntDiffCallback();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SimpleListAdapter<Integer, VB>>() { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleIntListAdapter$$inlined$simpleListAdapter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SimpleListAdapter<Integer, VB> invoke() {
                Intrinsics.needClassReification();
                return new SimpleListAdapter<Integer, VB>(intDiffCallback) { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleIntListAdapter$$inlined$simpleListAdapter$1.1
                    final /* synthetic */ DiffUtil.ItemCallback $diffCallback;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemCallback);
                        this.$diffCallback = itemCallback;
                    }

                    /* JADX WARN: Incorrect types in method signature: (TVB;Ljava/lang/Integer;I)V */
                    @Override // com.dylanc.viewbinding.base.SimpleListAdapter
                    public void onBindViewHolder(@NotNull ViewBinding binding, Integer item, int position) {
                        Intrinsics.checkNotNullParameter(binding, "binding");
                        this.$onBindViewHolder.invoke(binding, item);
                    }
                };
            }
        });
    }

    public static final /* synthetic */ <T, VB extends ViewBinding> Lazy<SimpleListAdapter<T, VB>> simpleListAdapter(final DiffUtil.ItemCallback<T> diffCallback, final Function2<? super VB, ? super T, Unit> onBindViewHolder) {
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        Intrinsics.checkNotNullParameter(onBindViewHolder, "onBindViewHolder");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SimpleListAdapter<T, VB>>() { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt.simpleListAdapter.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SimpleListAdapter<T, VB> invoke() {
                Intrinsics.needClassReification();
                return new SimpleListAdapter<T, VB>(onBindViewHolder, diffCallback) { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt.simpleListAdapter.1.1
                    final /* synthetic */ DiffUtil.ItemCallback<T> $diffCallback;
                    final /* synthetic */ Function2<VB, T, Unit> $onBindViewHolder;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(itemCallback);
                        this.$diffCallback = itemCallback;
                    }

                    /* JADX WARN: Incorrect types in method signature: (TVB;TT;I)V */
                    @Override // com.dylanc.viewbinding.base.SimpleListAdapter
                    public void onBindViewHolder(@NotNull ViewBinding binding, Object item, int position) {
                        Intrinsics.checkNotNullParameter(binding, "binding");
                        this.$onBindViewHolder.invoke(binding, item);
                    }
                };
            }
        });
    }

    public static final /* synthetic */ <VB extends ViewBinding> Lazy<SimpleListAdapter<Long, VB>> simpleLongListAdapter(final Function2<? super VB, ? super Long, Unit> onBindViewHolder) {
        Intrinsics.checkNotNullParameter(onBindViewHolder, "onBindViewHolder");
        final LongDiffCallback longDiffCallback = new LongDiffCallback();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SimpleListAdapter<Long, VB>>() { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleLongListAdapter$$inlined$simpleListAdapter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SimpleListAdapter<Long, VB> invoke() {
                Intrinsics.needClassReification();
                return new SimpleListAdapter<Long, VB>(longDiffCallback) { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleLongListAdapter$$inlined$simpleListAdapter$1.1
                    final /* synthetic */ DiffUtil.ItemCallback $diffCallback;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemCallback);
                        this.$diffCallback = itemCallback;
                    }

                    /* JADX WARN: Incorrect types in method signature: (TVB;Ljava/lang/Long;I)V */
                    @Override // com.dylanc.viewbinding.base.SimpleListAdapter
                    public void onBindViewHolder(@NotNull ViewBinding binding, Long item, int position) {
                        Intrinsics.checkNotNullParameter(binding, "binding");
                        this.$onBindViewHolder.invoke(binding, item);
                    }
                };
            }
        });
    }

    public static final /* synthetic */ <VB extends ViewBinding> Lazy<SimpleListAdapter<String, VB>> simpleStringListAdapter(final Function2<? super VB, ? super String, Unit> onBindViewHolder) {
        Intrinsics.checkNotNullParameter(onBindViewHolder, "onBindViewHolder");
        final StringDiffCallback stringDiffCallback = new StringDiffCallback();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SimpleListAdapter<String, VB>>() { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleStringListAdapter$$inlined$simpleListAdapter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SimpleListAdapter<String, VB> invoke() {
                Intrinsics.needClassReification();
                return new SimpleListAdapter<String, VB>(stringDiffCallback) { // from class: com.dylanc.viewbinding.base.SimpleListAdapterKt$simpleStringListAdapter$$inlined$simpleListAdapter$1.1
                    final /* synthetic */ DiffUtil.ItemCallback $diffCallback;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemCallback);
                        this.$diffCallback = itemCallback;
                    }

                    /* JADX WARN: Incorrect types in method signature: (TVB;Ljava/lang/String;I)V */
                    @Override // com.dylanc.viewbinding.base.SimpleListAdapter
                    public void onBindViewHolder(@NotNull ViewBinding binding, String item, int position) {
                        Intrinsics.checkNotNullParameter(binding, "binding");
                        this.$onBindViewHolder.invoke(binding, item);
                    }
                };
            }
        });
    }
}
