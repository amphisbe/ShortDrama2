package com.novelah.page.read.view;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.IiL;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.App;
import com.novelah.net.response.ArticleTag;
import com.novelah.net.response.NovelBean;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.util.LlIl;
import com.novelah.util.lIlii;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.IExposureCallback;
import com.novelah.widget.TagView;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p039L11.L111;
import p039L11.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00192\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0019B\u0019\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/novelah/page/read/view/BookOverRecommendAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/novelah/net/response/NovelBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/chad/library/adapter/base/module/IL1Iii;", "", "list", "<init>", "(Ljava/util/List;)V", "holder", EventUtils.NOVEL, "", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/novelah/net/response/NovelBean;)V", "", "keyword", "Ljava/lang/String;", "getKeyword", "()Ljava/lang/String;", "setKeyword", "(Ljava/lang/String;)V", "", "noTag", "Z", "ReadBookNovelID", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookOverRecommendAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookOverRecommendAdapter.kt\ncom/novelah/page/read/view/BookOverRecommendAdapter\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,230:1\n108#2:231\n80#2,22:232\n*S KotlinDebug\n*F\n+ 1 BookOverRecommendAdapter.kt\ncom/novelah/page/read/view/BookOverRecommendAdapter\n*L\n73#1:231\n73#1:232,22\n*E\n"})
public final class BookOverRecommendAdapter extends BaseQuickAdapter<NovelBean, BaseViewHolder> implements com.chad.library.adapter.base.module.IL1Iii {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @Nullable
    public String ReadBookNovelID;

    @Nullable
    private String keyword;
    private final boolean noTag;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¨\u0006\u000b"}, d2 = {"Lcom/novelah/page/read/view/BookOverRecommendAdapter$Companion;", "", "<init>", "()V", "findSearch", "Landroid/text/SpannableString;", "color", "", "text", "", "keyword", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final SpannableString findSearch(int color, @Nullable String text, @Nullable String keyword) {
            SpannableString spannableString = new SpannableString(text);
            Matcher matcher = Pattern.compile(keyword).matcher(spannableString);
            while (matcher.find()) {
                spannableString.setSpan(new ForegroundColorSpan(color), matcher.start(), matcher.end(), 33);
            }
            return spannableString;
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @Nullable final NovelBean novel) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (novel == null) {
            return;
        }
        ExposureLayout exposureLayout = (ExposureLayout) holder.getView(R$id.exposureLayout);
        exposureLayout.setTimeLimit(2000);
        exposureLayout.setShowRatio(0.5f);
        exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.novelah.page.read.view.BookOverRecommendAdapter.convert.1
            @Override // com.novelah.widget.IExposureCallback
            public void show() {
                int i4;
                EventUtils eventUtils = EventUtils.INSTANCE;
                String str = "ReadEnd_recommend_show_" + novel.novelId;
                long novelId = novel.getNovelId();
                StringBuilder sb = new StringBuilder();
                sb.append(novelId);
                String string = sb.toString();
                String str2 = novel.recommend;
                if (TextUtils.isEmpty(this.ReadBookNovelID)) {
                    i4 = 0;
                } else {
                    String str3 = this.ReadBookNovelID;
                    Intrinsics.checkNotNull(str3);
                    i4 = Integer.parseInt(str3);
                }
                eventUtils.sendEvent("show", str, string, str2, i4);
                App.INSTANCE.getFireBaseInstance().IL1Iii("ReadEnd_recommend_show_" + novel.novelId, new Bundle());
            }
        });
        if (TextUtils.isEmpty(this.keyword)) {
            holder.setText(R$id.tv_bookname, novel.getName());
        } else {
            holder.setText(R$id.tv_bookname, INSTANCE.findSearch(Color.parseColor("#EF322E"), novel.getName(), this.keyword));
        }
        if (TextUtils.isEmpty(novel.getSummary())) {
            holder.setText(R$id.tv_bookdesc, novel.getSummary());
        } else {
            String summary = novel.getSummary();
            Intrinsics.checkNotNullExpressionValue(summary, "getSummary(...)");
            int length = summary.length() - 1;
            int i4 = 0;
            boolean z = false;
            while (i4 <= length) {
                boolean z2 = Intrinsics.compare((int) summary.charAt(!z ? i4 : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i4++;
                } else {
                    z = true;
                }
            }
            holder.setText(R$id.tv_bookdesc, LlIl.ILil(summary.subSequence(i4, length + 1).toString()));
        }
        holder.setText(R$id.tv_bookauthor, novel.getAuthor());
        TextView textView = (TextView) holder.getView(R$id.tv_state_serialization);
        TextView textView2 = (TextView) holder.getView(R$id.tv_state_free);
        TextView textView3 = (TextView) holder.getView(R$id.tv_state_end);
        TextView textView4 = (TextView) holder.getView(R$id.tv_bookname);
        TextView textView5 = (TextView) holder.getView(R$id.tv_bookdesc);
        TextView textView6 = (TextView) holder.getView(R$id.tv_bookauthor);
        ImageView imageView = (ImageView) holder.getView(R$id.iv_person_icon);
        ImageView imageView2 = (ImageView) holder.getView(R$id.iv_book);
        ImageView imageView3 = (ImageView) holder.getView(R$id.iv_exclusive);
        View view = holder.getView(R$id.v_half_transparent);
        TagView tagView = (TagView) holder.getView(R$id.tagView);
        if (ReadSettingUtil.INSTANCE.isDay()) {
            textView.setBackgroundResource(2131230968);
            textView2.setBackgroundResource(2131230965);
            textView3.setBackgroundResource(2131230962);
            textView4.setTextColor(getContext().getResources().getColor(2131099728));
            textView5.setTextColor(getContext().getResources().getColor(2131099822));
            textView6.setTextColor(getContext().getResources().getColor(2131099928));
            imageView.setImageResource(R$drawable.icon_username);
            ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(holder.itemView.getContext()).m4203ILl(novel.getPhoto()).m14002ili(new Ll1(), new L111(lIlii.m8547IL(getContext(), getContext().getResources().getDimensionPixelOffset(2131165518))))).m139951(R$drawable.ic_book_list_default)).m4201llI11I((IiL) com.bumptech.glide.ILil.I11li1(getContext()).m4206Ll1(Integer.valueOf(R$drawable.ic_book_list_default)).m14002ili(new Ll1(), new L111(lIlii.m8547IL(getContext(), getContext().getResources().getDimensionPixelOffset(2131165518))))).m4194iLI(imageView2);
            view.setVisibility(8);
            i2 = 0;
            i = 1;
        } else {
            textView.setBackgroundResource(R$drawable.bg_book_state_serialization_night);
            textView2.setBackgroundResource(R$drawable.bg_book_state_free_night);
            textView3.setBackgroundResource(R$drawable.bg_book_state_end_night);
            textView4.setTextColor(getContext().getResources().getColor(2131099924));
            textView5.setTextColor(getContext().getResources().getColor(2131099907));
            textView6.setTextColor(getContext().getResources().getColor(2131099899));
            imageView.setImageResource(R$drawable.icon_username_night);
            for (ArticleTag articleTag : novel.labelList) {
                articleTag.setLabalColor("#161616");
                articleTag.setDisplayStyle(1);
            }
            i = 1;
            ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(holder.itemView.getContext()).m4203ILl(novel.getPhoto()).m14002ili(new L111(lIlii.m8547IL(getContext(), getContext().getResources().getDimensionPixelOffset(2131165518))), new Ll1())).m139951(R$drawable.ic_book_list_default_night)).m4201llI11I((IiL) com.bumptech.glide.ILil.I11li1(getContext()).m4206Ll1(Integer.valueOf(R$drawable.ic_book_list_default_night)).m14002ili(new L111(lIlii.m8547IL(getContext(), getContext().getResources().getDimensionPixelOffset(2131165518))), new Ll1())).m4194iLI(imageView2);
            i2 = 0;
            view.setVisibility(0);
        }
        if (novel.contractOnlyOne == i) {
            imageView3.setVisibility(i2);
            i3 = 8;
        } else {
            i3 = 8;
            imageView3.setVisibility(8);
        }
        int status = novel.getStatus();
        if (status == i) {
            textView.setVisibility(0);
            textView3.setVisibility(i3);
        } else if (status != 2) {
            textView.setVisibility(i3);
            textView3.setVisibility(i3);
        } else {
            textView.setVisibility(i3);
            textView3.setVisibility(0);
        }
        tagView.setData(novel.labelList);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.view.丨il
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BookOverRecommendAdapter.convert$lambda$1(holder, novel, this, view2);
            }
        });
    }

    @Nullable
    public final String getKeyword() {
        return this.keyword;
    }

    public final void setKeyword(@Nullable String str) {
        this.keyword = str;
    }

    public BookOverRecommendAdapter(@Nullable List<NovelBean> list) {
        super(R$layout.item_book_over_recommend, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$1(BaseViewHolder baseViewHolder, NovelBean novelBean, BookOverRecommendAdapter bookOverRecommendAdapter, View view) {
        int i;
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        NovelDetailActivity.Companion companion = NovelDetailActivity.INSTANCE;
        Context context = baseViewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        long j = novelBean.novelId;
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        companion.open(context, sb.toString(), "ReadEnd_recommend", novelBean.recommend);
        EventUtils eventUtils = EventUtils.INSTANCE;
        String str = "ReadEnd_recommend_click_" + novelBean.novelId;
        long novelId = novelBean.getNovelId();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(novelId);
        String string = sb2.toString();
        String str2 = novelBean.recommend;
        if (TextUtils.isEmpty(bookOverRecommendAdapter.ReadBookNovelID)) {
            i = 0;
        } else {
            String str3 = bookOverRecommendAdapter.ReadBookNovelID;
            Intrinsics.checkNotNull(str3);
            i = Integer.parseInt(str3);
        }
        eventUtils.sendEvent("click", str, string, str2, i);
        App.INSTANCE.getFireBaseInstance().IL1Iii("ReadEnd_recommend_click_" + novelBean.novelId, new Bundle());
    }
}
