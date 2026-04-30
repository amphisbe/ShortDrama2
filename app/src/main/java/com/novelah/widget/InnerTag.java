package com.novelah.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.novelah.net.response.ArticleTag;
import com.novelah.page.bookTag.BookTagActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0002\u0016\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0014\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/novelah/widget/InnerTag;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "recycler_view_out", "Landroidx/recyclerview/widget/RecyclerView;", "callback", "Lcom/novelah/widget/InnerTag$Callback;", "setArticleTagList", "", "serverArticleTagList", "", "Lcom/novelah/net/response/ArticleTag;", "setCallback", "Companion", "Callback", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInnerTag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerTag.kt\ncom/novelah/widget/InnerTag\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,94:1\n1#2:95\n257#3,6:96\n*S KotlinDebug\n*F\n+ 1 InnerTag.kt\ncom/novelah/widget/InnerTag\n*L\n46#1:96,6\n*E\n"})
public final class InnerTag extends RelativeLayout {
    public static final int FILL = 1;
    public static final int NOFILL = 2;

    @Nullable
    private Callback callback;

    @NotNull
    private final RecyclerView recycler_view_out;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/novelah/widget/InnerTag$Callback;", "", "click", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void click();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InnerTag(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _init_$lambda$6$lambda$0(ArticleTag addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.view_tv;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InnerTag(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$6(final Context context, final InnerTag innerTag, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.widget.丨丨丨1丨
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(InnerTag._init_$lambda$6$lambda$0((ArticleTag) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(ArticleTag.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(ArticleTag.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(ArticleTag.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.widget.L丨lLLL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InnerTag._init_$lambda$6$lambda$3(context, innerTag, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.tv_tag, new Function2() { // from class: com.novelah.widget.lI丨II
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InnerTag._init_$lambda$6$lambda$5(this.f13767ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$6$lambda$3(Context context, InnerTag innerTag, BindingAdapter.BindingViewHolder onBind) {
        String labelName;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        ArticleTag articleTag = (ArticleTag) onBind.getModel();
        if (articleTag != null && (labelName = articleTag.getLabelName()) != null) {
            if (labelName.length() <= 0) {
                labelName = null;
            }
            if (labelName != null) {
                ((TextView) onBind.findView(R$id.tv_tag)).setText(labelName);
            }
        }
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(iIL.I1I.IL1Iii(context, 2.0f));
            if (articleTag.getDisplayStyle() == 1) {
                gradientDrawable.setStroke(1, Color.parseColor(articleTag.getLabalColor()));
                gradientDrawable.setColor(Color.parseColor(articleTag.getLabalColor()));
                ((TextView) onBind.findView(R$id.tv_tag)).setTextColor(innerTag.getResources().getColor(2131101285));
            } else {
                gradientDrawable.setStroke(1, Color.parseColor(articleTag.getLabalColor()));
                gradientDrawable.setColor(Color.parseColor("#ffffff"));
                ((TextView) onBind.findView(R$id.tv_tag)).setTextColor(Color.parseColor(articleTag.getLabalColor()));
            }
            ((TextView) onBind.findView(R$id.tv_tag)).setBackgroundDrawable(gradientDrawable);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$6$lambda$5(InnerTag innerTag, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        ArticleTag articleTag = (ArticleTag) onClick.getModel();
        BookTagActivity.Companion companion = BookTagActivity.INSTANCE;
        Context context = innerTag.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.open(context, String.valueOf(articleTag.getLabelId()));
        Callback callback = innerTag.callback;
        if (callback != null) {
            callback.click();
        }
        return Unit.INSTANCE;
    }

    public final void setArticleTagList(@NotNull List<ArticleTag> serverArticleTagList) {
        Intrinsics.checkNotNullParameter(serverArticleTagList, "serverArticleTagList");
        RecyclerUtilsKt.setModels(this.recycler_view_out, serverArticleTagList);
    }

    public final void setCallback(@NotNull Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerTag(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullExpressionValue(LayoutInflater.from(getContext()).inflate(R$layout.view_out_tag, this), "inflate(...)");
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_view_out);
        this.recycler_view_out = recyclerView;
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.widget.LL1IL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InnerTag._init_$lambda$6(context, this, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
    }
}
