package com.novelah.util.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.BindingAdapter;
import com.bumptech.glide.ILil;
import com.bumptech.glide.IiL;
import com.example.mvvm.utils.MainConstant;
import com.novelah.net.response.WordCard;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$string;
import com.novelah.widget.CircleImageView;
import com.novelah.widget.LikeView;
import com.novelah.widget.RoundImageView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/novelah/util/databinding/BindingHelper;", "", "<init>", "()V", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BindingHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001a\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0007J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0007J\u001a\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0018H\u0007J\u0018\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0011H\u0007¨\u0006 "}, d2 = {"Lcom/novelah/util/databinding/BindingHelper$Companion;", "", "<init>", "()V", "loadImage", "", "view", "Lcom/novelah/widget/RoundImageView;", "url", "", "Lcom/novelah/widget/CircleImageView;", "setTrimChapter", "v", "Landroid/widget/TextView;", "content", "setSexIcon", "state", "", "setGiftName", "tv_gift_name", "card", "Lcom/novelah/net/response/WordCard;", "setBold", "isBold", "", "Landroid/widget/ImageView;", "originCode", "loadImageUrl", "finishAnimation", "Lcom/novelah/widget/LikeView;", "isFinished", "fontSize", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBindingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindingHelper.kt\ncom/novelah/util/databinding/BindingHelper$Companion\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,220:1\n108#2:221\n80#2,22:222\n*S KotlinDebug\n*F\n+ 1 BindingHelper.kt\ncom/novelah/util/databinding/BindingHelper$Companion\n*L\n48#1:221\n48#1:222,22\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @BindingAdapter({"imageUrl"})
        @JvmStatic
        public final void loadImage(@NotNull RoundImageView view, @Nullable String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            ((IiL) ((IiL) ILil.I11li1(view.getContext()).m4203ILl(url).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI(view);
        }

        @BindingAdapter({"dealGiftName"})
        @JvmStatic
        public final void setGiftName(@NotNull TextView tv_gift_name, @NotNull WordCard card) {
            Intrinsics.checkNotNullParameter(tv_gift_name, "tv_gift_name");
            Intrinsics.checkNotNullParameter(card, "card");
            Context context = tv_gift_name.getContext();
            if (TextUtils.isEmpty(card.cardMode)) {
                tv_gift_name.setText("");
                return;
            }
            if (!card.cardMode.equals("gift")) {
                tv_gift_name.setText(tv_gift_name.getContext().getString(R$string.someone_present, context.getString(2131951743)) + card.giftTime);
                return;
            }
            if (TextUtils.isEmpty(card.giftUserName)) {
                tv_gift_name.setText(context.getString(R$string.someone_present, card.giftUserName) + card.giftTime);
                return;
            }
            if (card.giftUserName.length() <= 10) {
                tv_gift_name.setText(context.getString(R$string.someone_present, card.giftUserName) + card.giftTime);
                return;
            }
            String giftUserName = card.giftUserName;
            Intrinsics.checkNotNullExpressionValue(giftUserName, "giftUserName");
            String strSubstring = giftUserName.substring(0, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            tv_gift_name.setText(context.getString(R$string.someone_present, strSubstring + "...") + card.giftTime);
        }

        private Companion() {
        }

        @BindingAdapter({"animationFinish"})
        @JvmStatic
        public final void finishAnimation(@NotNull LikeView view, boolean isFinished) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (isFinished) {
                view.animationOff();
            } else {
                view.animationOn();
            }
        }

        @BindingAdapter({"fontSize"})
        @JvmStatic
        public final void fontSize(@NotNull TextView view, int fontSize) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (fontSize == 16) {
                view.setTextSize(0, view.getContext().getResources().getDimension(2131165473));
                return;
            }
            if (fontSize == 18) {
                view.setTextSize(0, view.getContext().getResources().getDimension(2131165495));
                return;
            }
            if (fontSize == 20) {
                view.setTextSize(0, view.getContext().getResources().getDimension(2131165519));
                return;
            }
            if (fontSize == 22) {
                view.setTextSize(0, view.getContext().getResources().getDimension(2131165541));
            } else if (fontSize != 24) {
                view.setTextSize(0, view.getContext().getResources().getDimension(2131165451));
            } else {
                view.setTextSize(0, view.getContext().getResources().getDimension(2131165563));
            }
        }

        @BindingAdapter({"imageUrl"})
        @JvmStatic
        public final void loadImage(@NotNull CircleImageView view, @Nullable String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            ((IiL) ILil.I11li1(view.getContext()).m4203ILl(url).Lil(R$drawable.ic_book_list_default)).m4194iLI(view);
        }

        @BindingAdapter({"circleImageUrl"})
        @JvmStatic
        public final void loadImageUrl(@NotNull CircleImageView view, @Nullable String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            ((IiL) ILil.I11li1(view.getContext()).m4203ILl(url).Lil(R$drawable.ic_book_list_default)).m4194iLI(view);
        }

        @BindingAdapter({"isBold"})
        @JvmStatic
        public final void setBold(@NotNull TextView view, boolean isBold) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (isBold) {
                view.setTypeface(null, 1);
            } else {
                view.setTypeface(null, 0);
            }
        }

        @BindingAdapter({"afterSexIcon"})
        @JvmStatic
        public final void setSexIcon(@NotNull TextView v, int state) {
            Intrinsics.checkNotNullParameter(v, "v");
            if (state == 1) {
                v.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(v.getContext(), R$drawable.icon_man_small), (Drawable) null);
            } else if (state != 2) {
                v.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                v.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(v.getContext(), R$drawable.icon_woman_small), (Drawable) null);
            }
        }

        @BindingAdapter({"trimChapter"})
        @JvmStatic
        public final void setTrimChapter(@NotNull TextView v, @Nullable String content) {
            Intrinsics.checkNotNullParameter(v, "v");
            if (content == null || content.length() == 0) {
                return;
            }
            String strReplace$default = StringsKt.replace$default(content, (char) 12288, ' ', false, 4, (Object) null);
            int length = strReplace$default.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) strReplace$default.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            v.setText(strReplace$default.subSequence(i, length + 1).toString());
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @BindingAdapter({"imagePath"})
        @JvmStatic
        public final void loadImage(@NotNull ImageView view, @Nullable String originCode) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (originCode != null) {
                switch (originCode.hashCode()) {
                    case -1803461041:
                        if (originCode.equals(MainConstant.SYSTEM)) {
                            view.setImageResource(R$drawable.system_share);
                            break;
                        }
                        break;
                    case -1707903162:
                        if (originCode.equals(MainConstant.WECHAT)) {
                            view.setImageResource(R$drawable.wechat_share);
                            break;
                        }
                        break;
                    case -1483385069:
                        if (originCode.equals(MainConstant.ARTICLECOLLECTYES)) {
                            view.setImageResource(R$drawable.icon_article_collect_yes);
                            break;
                        }
                        break;
                    case -1374250742:
                        if (originCode.equals(MainConstant.ARTICLEREISRECOMMENDNO)) {
                            view.setImageResource(R$drawable.icon_info_recommend_no);
                            break;
                        }
                        break;
                    case -1295823583:
                        if (originCode.equals(MainConstant.Telegram)) {
                            view.setImageResource(R$drawable.telegram_share);
                            break;
                        }
                        break;
                    case -1156230123:
                        if (originCode.equals(MainConstant.ARTICLECOLLECTNO)) {
                            view.setImageResource(R$drawable.icon_article_collect_no);
                            break;
                        }
                        break;
                    case -692829107:
                        if (originCode.equals(MainConstant.WECHATMOMENTS)) {
                            view.setImageResource(R$drawable.icon_wechatmoments);
                            break;
                        }
                        break;
                    case 2106261:
                        if (originCode.equals(MainConstant.COPY)) {
                            view.setImageResource(R$drawable.copy_share);
                            break;
                        }
                        break;
                    case 2368532:
                        if (originCode.equals(MainConstant.Line)) {
                            view.setImageResource(R$drawable.line_share);
                            break;
                        }
                        break;
                    case 2777866:
                        if (originCode.equals(MainConstant.Zalo)) {
                            view.setImageResource(R$drawable.zalo_share);
                            break;
                        }
                        break;
                    case 67066748:
                        if (originCode.equals(MainConstant.EMAIL)) {
                            view.setImageResource(R$drawable.email_share);
                            break;
                        }
                        break;
                    case 276692426:
                        if (originCode.equals(MainConstant.ARTICLEREPORT)) {
                            view.setImageResource(R$drawable.icon_article_report);
                            break;
                        }
                        break;
                    case 347910334:
                        if (originCode.equals(MainConstant.ARTICLEREISRECOMMENDYES)) {
                            view.setImageResource(R$drawable.icon_info_recommend_yes);
                            break;
                        }
                        break;
                    case 561774310:
                        if (originCode.equals(MainConstant.FACEBOOK)) {
                            view.setImageResource(R$drawable.facebook_share);
                            break;
                        }
                        break;
                    case 567859955:
                        if (originCode.equals(MainConstant.MESSENGER)) {
                            view.setImageResource(R$drawable.messenger_share);
                            break;
                        }
                        break;
                    case 748307027:
                        if (originCode.equals(MainConstant.TWITTER)) {
                            view.setImageResource(R$drawable.twitter_share);
                            break;
                        }
                        break;
                    case 1254092997:
                        if (originCode.equals(MainConstant.Share_DisLike)) {
                            view.setImageResource(R$drawable.icon_dislike);
                            break;
                        }
                        break;
                    case 1999424946:
                        if (originCode.equals(MainConstant.WHATSAPP)) {
                            view.setImageResource(R$drawable.whatsapp_share);
                        }
                        break;
                }
            }
        }
    }

    @BindingAdapter({"animationFinish"})
    @JvmStatic
    public static final void finishAnimation(@NotNull LikeView likeView, boolean z) {
        INSTANCE.finishAnimation(likeView, z);
    }

    @BindingAdapter({"fontSize"})
    @JvmStatic
    public static final void fontSize(@NotNull TextView textView, int i) {
        INSTANCE.fontSize(textView, i);
    }

    @BindingAdapter({"imagePath"})
    @JvmStatic
    public static final void loadImage(@NotNull ImageView imageView, @Nullable String str) {
        INSTANCE.loadImage(imageView, str);
    }

    @BindingAdapter({"circleImageUrl"})
    @JvmStatic
    public static final void loadImageUrl(@NotNull CircleImageView circleImageView, @Nullable String str) {
        INSTANCE.loadImageUrl(circleImageView, str);
    }

    @BindingAdapter({"isBold"})
    @JvmStatic
    public static final void setBold(@NotNull TextView textView, boolean z) {
        INSTANCE.setBold(textView, z);
    }

    @BindingAdapter({"dealGiftName"})
    @JvmStatic
    public static final void setGiftName(@NotNull TextView textView, @NotNull WordCard wordCard) {
        INSTANCE.setGiftName(textView, wordCard);
    }

    @BindingAdapter({"afterSexIcon"})
    @JvmStatic
    public static final void setSexIcon(@NotNull TextView textView, int i) {
        INSTANCE.setSexIcon(textView, i);
    }

    @BindingAdapter({"trimChapter"})
    @JvmStatic
    public static final void setTrimChapter(@NotNull TextView textView, @Nullable String str) {
        INSTANCE.setTrimChapter(textView, str);
    }

    @BindingAdapter({"imageUrl"})
    @JvmStatic
    public static final void loadImage(@NotNull CircleImageView circleImageView, @Nullable String str) {
        INSTANCE.loadImage(circleImageView, str);
    }

    @BindingAdapter({"imageUrl"})
    @JvmStatic
    public static final void loadImage(@NotNull RoundImageView roundImageView, @Nullable String str) {
        INSTANCE.loadImage(roundImageView, str);
    }
}
