package com.novelah.storyon.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.novelah.net.response.HotComment;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$mipmap;
import com.novelah.util.EventUtils;
import com.novelah.util.databinding.BindingHelper;
import com.novelah.widget.CircleImageView;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.FloorView;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ItemHotCommentLayoutBindingImpl extends ItemHotCommentLayoutBinding {

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28652LII = null;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public static final SparseIntArray f28653LIlLi;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public long f119441iIl;

    public ItemHotCommentLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 39, f28652LII, f28653LIlLi));
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f119441iIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f119441iIl = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (2 != i) {
            return false;
        }
        m8502iILLL1((HotComment) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28653LIlLi = sparseIntArray;
        sparseIntArray.put(R$id.ll_comment_top, 25);
        sparseIntArray.put(R$id.ll_give_a_like, 26);
        sparseIntArray.put(R$id.fv_comment, 27);
        sparseIntArray.put(R$id.iv_comment_report_or_delete, 28);
        sparseIntArray.put(R$id.ll_author_comment_top, 29);
        sparseIntArray.put(R$id.tv_author_reply_sign, 30);
        sparseIntArray.put(R$id.ll_book_info, 31);
        sparseIntArray.put(R$id.ll_chapter_comment_top, 32);
        sparseIntArray.put(R$id.tv_chapter_comment_praise_count, 33);
        sparseIntArray.put(R$id.ll_chapter_give_a_like, 34);
        sparseIntArray.put(R$id.fv_chapter_comment, 35);
        sparseIntArray.put(R$id.iv_chapter_comment_report_or_delete, 36);
        sparseIntArray.put(R$id.ll_chapter, 37);
        sparseIntArray.put(R$id.ll_chapter_book_info, 38);
    }

    public ItemHotCommentLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CircleImageView) objArr[8], (CircleImageView) objArr[16], (CircleImageView) objArr[2], (ExposureLayout) objArr[0], (FloorView) objArr[35], (FloorView) objArr[27], (RoundImageView) objArr[12], (RoundImageView) objArr[22], (ImageView) objArr[18], (ImageView) objArr[36], (ImageView) objArr[4], (ImageView) objArr[28], (LinearLayout) objArr[29], (LinearLayout) objArr[31], (LinearLayout) objArr[37], (LinearLayout) objArr[38], (LinearLayout) objArr[32], (LinearLayout) objArr[34], (LinearLayout) objArr[25], (LinearLayout) objArr[26], (RelativeLayout) objArr[7], (RelativeLayout) objArr[1], (RelativeLayout) objArr[15], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[11], (TextView) objArr[30], (TextView) objArr[20], (TextView) objArr[17], (TextView) objArr[33], (TextView) objArr[24], (TextView) objArr[21], (TextView) objArr[19], (TextView) objArr[23], (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[14], (TextView) objArr[5], (TextView) objArr[13]);
        this.f119441iIl = -1L;
        this.f11933ill.setTag(null);
        this.f11943.setTag(null);
        this.f11923L11.setTag(null);
        this.f11925LlIl.setTag(null);
        this.f28643LLL.setTag(null);
        this.f11927iI1iI.setTag(null);
        this.f11919I1L11L.setTag(null);
        this.f11939li11.setTag(null);
        this.f28637I1.setTag(null);
        this.f11941i11i.setTag(null);
        this.f28640L1iI1.setTag(null);
        this.f28651lL.setTag(null);
        this.f28650l1Lll.setTag(null);
        this.f28638I1IILIIL.setTag(null);
        this.f11936lIIiIlL.setTag(null);
        this.f11942i11LL.setTag(null);
        this.f28641LI11.setTag(null);
        this.f28644LiL1.setTag(null);
        this.f28645Liil1L1l.setTag(null);
        this.f28642LL.setTag(null);
        this.f11934i1I1I1l.setTag(null);
        this.f11929iI1LI.setTag(null);
        this.f119401.setTag(null);
        this.f11935iILiiLl.setTag(null);
        this.f28639ILI1Ll.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Drawable drawable;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        int i;
        boolean z;
        boolean zEquals;
        boolean zEquals2;
        boolean z2;
        int i2;
        boolean z3;
        String novelName;
        String novelPhoto;
        String commendTime;
        String str12;
        String commendNickName;
        String replyContent;
        String commendContent;
        String penName;
        String photo;
        String commendPic;
        String replyTime;
        boolean z4;
        int i3;
        int pickNum;
        int sex;
        synchronized (this) {
            j = this.f119441iIl;
            this.f119441iIl = 0L;
        }
        HotComment hotComment = this.f11937l;
        long j5 = j & 3;
        String str13 = null;
        if (j5 != 0) {
            if (hotComment != null) {
                str13 = hotComment.commentType;
                commendTime = hotComment.getCommendTime();
                str12 = hotComment.paragraphContent;
                commendNickName = hotComment.getCommendNickName();
                replyContent = hotComment.getReplyContent();
                commendContent = hotComment.getCommendContent();
                j2 = 0;
                z4 = hotComment.isPick;
                novelPhoto = hotComment.getNovelPhoto();
                int authonIsReply = hotComment.getAuthonIsReply();
                penName = hotComment.getPenName();
                pickNum = hotComment.getPickNum();
                photo = hotComment.getPhoto();
                commendPic = hotComment.getCommendPic();
                sex = hotComment.getSex();
                replyTime = hotComment.getReplyTime();
                novelName = hotComment.getNovelName();
                j3 = 3;
                i3 = authonIsReply;
            } else {
                j2 = 0;
                j3 = 3;
                novelName = null;
                novelPhoto = null;
                commendTime = null;
                str12 = null;
                commendNickName = null;
                replyContent = null;
                commendContent = null;
                penName = null;
                photo = null;
                commendPic = null;
                replyTime = null;
                z4 = false;
                i3 = 0;
                pickNum = 0;
                sex = 0;
            }
            if (j5 != 0) {
                j |= z4 ? 40L : 20L;
            }
            if (str13 != null) {
                zEquals = str13.equals(EventUtils.NOVEL);
                zEquals2 = str13.equals("novel_paragraph");
            } else {
                zEquals = false;
                zEquals2 = false;
            }
            boolean z5 = str12 != null;
            int i4 = z4 ? 2131099875 : 2131100012;
            int i5 = z4 ? R$mipmap.icon_givealike : R$mipmap.icon_dis_givealike;
            boolean z6 = i3 == 1;
            String strValueOf = String.valueOf(pickNum);
            boolean z7 = pickNum > 0;
            String str14 = novelName;
            int color = ContextCompat.getColor(getRoot().getContext(), i4);
            Drawable drawable2 = ContextCompat.getDrawable(getRoot().getContext(), i5);
            i2 = color;
            str9 = str12;
            z = z5;
            str10 = strValueOf;
            str11 = str14;
            str6 = novelPhoto;
            z2 = z6;
            str3 = commendNickName;
            str4 = photo;
            drawable = drawable2;
            z3 = z7;
            str13 = commendTime;
            str5 = commendPic;
            i = sex;
            long j6 = j;
            str = replyContent;
            str2 = commendContent;
            str8 = penName;
            str7 = replyTime;
            j4 = j6;
        } else {
            j2 = 0;
            j3 = 3;
            j4 = j;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            drawable = null;
            str7 = null;
            str8 = null;
            str9 = null;
            str10 = null;
            str11 = null;
            i = 0;
            z = false;
            zEquals = false;
            zEquals2 = false;
            z2 = false;
            i2 = 0;
            z3 = false;
        }
        if ((j4 & j3) != j2) {
            BindingHelper.loadImage(this.f11933ill, str4);
            BindingHelper.loadImage(this.f11943, str5);
            BindingHelper.loadImage(this.f11923L11, str5);
            BindingHelper.loadImage(this.f28643LLL, str6);
            BindingHelper.loadImage(this.f11927iI1iI, str6);
            ImageViewBindingAdapter.setImageDrawable(this.f11919I1L11L, drawable);
            ImageViewBindingAdapter.setImageDrawable(this.f11939li11, drawable);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f28637I1, z2);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f11941i11i, zEquals);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f28640L1iI1, zEquals2);
            TextViewBindingAdapter.setText(this.f28651lL, str7);
            TextViewBindingAdapter.setText(this.f28650l1Lll, str8);
            TextViewBindingAdapter.setText(this.f28638I1IILIIL, str);
            TextViewBindingAdapter.setText(this.f11936lIIiIlL, str2);
            BindingHelper.setSexIcon(this.f11942i11LL, i);
            TextViewBindingAdapter.setText(this.f11942i11LL, str3);
            TextViewBindingAdapter.setText(this.f28641LI11, str13);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f28644LiL1, z);
            BindingHelper.setTrimChapter(this.f28644LiL1, str9);
            boolean z8 = z3;
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f28645Liil1L1l, z8);
            String str15 = str10;
            TextViewBindingAdapter.setText(this.f28645Liil1L1l, str15);
            int i6 = i2;
            this.f28645Liil1L1l.setTextColor(i6);
            String str16 = str11;
            TextViewBindingAdapter.setText(this.f28642LL, str16);
            TextViewBindingAdapter.setText(this.f11934i1I1I1l, str2);
            BindingHelper.setSexIcon(this.f11929iI1LI, i);
            TextViewBindingAdapter.setText(this.f11929iI1LI, str3);
            TextViewBindingAdapter.setText(this.f119401, str13);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f11935iILiiLl, z8);
            TextViewBindingAdapter.setText(this.f11935iILiiLl, str15);
            this.f11935iILiiLl.setTextColor(i6);
            TextViewBindingAdapter.setText(this.f28639ILI1Ll, str16);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8502iILLL1(HotComment hotComment) {
        this.f11937l = hotComment;
        synchronized (this) {
            this.f119441iIl |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }
}
