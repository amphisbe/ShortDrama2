package com.novelah.page.read.commentAndErrorDialog;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.ViewPager;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.busEvent.AddOrReduceParagraphCorrectionNumByCommentBean;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelParagraphCommentTopTabInfoResp;
import com.novelah.net.response.Paragraph;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.novelah.widget.dialog.BaseFragmentAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class CommentAndErrorDialog extends BaseBottomPopupView implements View.OnClickListener, LifecycleOwner {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public MagicIndicator f28039I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public lLi1LL f9355I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ImageView f9356IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public List f9357ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String f9358I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ChapterBean f9359L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f9360LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public LinearLayout f28040LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Paragraph f9361LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public GetNovelParagraphCommentTopTabInfoResp f9362LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f28041i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public BaseFragmentAdapter f28042iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public ViewPager f9363iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f28043iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public List f9364iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final LifecycleRegistry f9365iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f9366ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public FragmentActivity f9367ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public ImageView f9368lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f9369li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f9370;

    public CommentAndErrorDialog(FragmentActivity fragmentActivity, int i, ChapterBean chapterBean) {
        super(fragmentActivity);
        this.f9370 = -1;
        this.f9357ILLIi = new ArrayList();
        this.f9369li11 = 0;
        this.f28043iIilII1 = 0;
        this.f9360LIl = false;
        this.f9358I = "";
        this.f9365iiIIi11 = new LifecycleRegistry(this);
        this.f9364iILilI = new ArrayList();
        this.f9367ill = fragmentActivity;
        this.f9370 = i;
        this.f9359L11 = chapterBean;
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_comment_error_layout;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    private void m7964ILl() {
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Error_Rewarded_List).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.commentAndErrorDialog.ILil
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28049IL1Iii.LlLI1(obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Paragraph_Comment_Number).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.commentAndErrorDialog.I1I
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28047IL1Iii.m7971llL1ii(obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Paragraph_Comment_Number_Reduce).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.commentAndErrorDialog.I丨L
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28050IL1Iii.m7970lIlii(obj);
            }
        });
    }

    private void initData() {
        if (this.f9359L11 == null) {
            dismiss();
        }
        JavaToKotlinNet.INSTANCE.getNovelParagraphCommentTopTabInfo(this.f9359L11.getNovelId() + "", this.f9359L11.getChapterNo() + "", this.f9361LlIl.getParagraphId() + "", new J2KCallBackWithT() { // from class: com.novelah.page.read.commentAndErrorDialog.IL1Iii
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f28048IL1Iii.Lil((GetNovelParagraphCommentTopTabInfoResp) obj);
            }
        });
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void initListener() {
        Resources resources;
        int i;
        Resources resources2;
        int i2;
        BaseFragmentAdapter baseFragmentAdapter = new BaseFragmentAdapter(this.f9364iILilI, this.f9367ill.getSupportFragmentManager());
        this.f28042iI = baseFragmentAdapter;
        this.f9363iI1iI.setAdapter(baseFragmentAdapter);
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdjustMode(true);
        Context context = getContext();
        List list = this.f9357ILLIi;
        ViewPager viewPager = this.f9363iI1iI;
        ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
        if (readSettingUtil.isDay()) {
            resources = this.f9367ill.getResources();
            i = R$color.color333333;
        } else {
            resources = this.f9367ill.getResources();
            i = R$color.colorD4D4D4;
        }
        int color = resources.getColor(i);
        if (readSettingUtil.isDay()) {
            resources2 = this.f9367ill.getResources();
            i2 = 2131099875;
        } else {
            resources2 = this.f9367ill.getResources();
            i2 = 2131099876;
        }
        lLi1LL lli1ll = new lLi1LL(context, list, viewPager, color, resources2.getColor(i2));
        this.f9355I1L11L = lli1ll;
        commonNavigator.setAdapter(lli1ll);
        this.f28039I1.setNavigator(commonNavigator);
        i11lLl.I1I.IL1Iii(this.f28039I1, this.f9363iI1iI);
        this.f9368lliiI1.setOnClickListener(this);
        this.f9356IIiI.setOnClickListener(this);
    }

    public final /* synthetic */ void Lil(GetNovelParagraphCommentTopTabInfoResp getNovelParagraphCommentTopTabInfoResp) {
        if (getNovelParagraphCommentTopTabInfoResp == null) {
            return;
        }
        this.f9362LlLiLL = getNovelParagraphCommentTopTabInfoResp;
        this.f9364iILilI.clear();
        this.f9357ILLIi.clear();
        this.f9369li11 = getNovelParagraphCommentTopTabInfoResp.commentInfo.commentNum;
        this.f28043iIilII1 = getNovelParagraphCommentTopTabInfoResp.voteInfo.voteNum;
        this.f28041i1 = this.f9367ill.getString(R$string.comment) + "(" + this.f9369li11 + ")";
        this.f9366ili11 = this.f9367ill.getString(R$string.vote) + "(" + this.f28043iIilII1 + ")";
        this.f9364iILilI.add(ParagraphCommentFragment.INSTANCE.getInstance(this.f9370, this.f9359L11, this.f9360LIl, getNovelParagraphCommentTopTabInfoResp.forbiddenInfo, this.f9358I));
        this.f9357ILLIi.add(this.f28041i1);
        if (getNovelParagraphCommentTopTabInfoResp.voteInfo.voteNum > 0) {
            this.f9364iILilI.add(ErrorRewardedVoteFragment.INSTANCE.getInstance(this.f9370, this.f9359L11, getMaxHeight()));
            this.f9357ILLIi.add(this.f9366ili11);
        }
        this.f28042iI.notifyDataSetChanged();
        this.f9355I1L11L.notifyDataSetChanged();
        if (this.f9360LIl || getNovelParagraphCommentTopTabInfoResp.commentInfo.commentNum >= 1 || getNovelParagraphCommentTopTabInfoResp.voteInfo.voteNum <= 0) {
            return;
        }
        this.f28039I1.I1I(1);
        this.f9363iI1iI.setCurrentItem(1);
    }

    public final /* synthetic */ void LlLI1(Object obj) {
        int iIntValue;
        if (obj == null || !(obj instanceof Integer) || (iIntValue = ((Integer) obj).intValue()) == 0) {
            return;
        }
        this.f28043iIilII1 = iIntValue;
        iIi1();
        this.f9355I1L11L.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m7968Ll1(boolean z) {
        if (z) {
            l1.ILil.IL1Iii(this.f9356IIiI, R$drawable.icon_error_rewarded_tip_night);
            l1.ILil.IL1Iii(this.f9368lliiI1, R$drawable.icon_vote_under_night);
            this.f28039I1.setBackgroundColor(this.f9367ill.getResources().getColor(2131099889));
            this.f28040LLL.setBackground(this.f9367ill.getResources().getDrawable(2131233156));
            return;
        }
        l1.ILil.IL1Iii(this.f9356IIiI, R$drawable.icon_error_rewarded_tip);
        l1.ILil.IL1Iii(this.f9368lliiI1, R$drawable.icon_vote_under);
        this.f28039I1.setBackgroundColor(this.f9367ill.getResources().getColor(2131101285));
        this.f28040LLL.setBackground(this.f9367ill.getResources().getDrawable(2131233155));
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        this.f9365iiIIi11.setCurrentState(Lifecycle.State.DESTROYED);
        super.dismiss();
        try {
            if (AbstractC3165ILl.IL1Iii(this.f9364iILilI)) {
                return;
            }
            Iterator it = this.f9364iILilI.iterator();
            while (it.hasNext()) {
                this.f9367ill.getSupportFragmentManager().beginTransaction().remove((Fragment) it.next()).commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView, androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f9365iiIIi11;
    }

    public final void iIi1() {
        this.f28041i1 = this.f9367ill.getString(R$string.comment) + "(" + this.f9369li11 + ")";
        this.f9366ili11 = this.f9367ill.getString(R$string.vote) + "(" + this.f28043iIilII1 + ")";
        this.f9357ILLIi.clear();
        this.f9357ILLIi.add(this.f28041i1);
        if (this.f9362LlLiLL.voteInfo.voteNum > 0) {
            this.f9357ILLIi.add(this.f9366ili11);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m7969lIiI() {
        this.f9361LlIl = this.f9359L11.getParagraphList().get(this.f9370);
        this.f28040LLL = (LinearLayout) findViewById(R$id.ll_dialog_error_rewarded_vote_layout);
        MagicIndicator magicIndicator = (MagicIndicator) findViewById(R$id.magic_indicator);
        this.f28039I1 = magicIndicator;
        magicIndicator.canScrollHorizontally(1);
        this.f9363iI1iI = (ViewPager) findViewById(R$id.vp_dialog);
        this.f9356IIiI = (ImageView) findViewById(R$id.title_iv_right_image);
        this.f9368lliiI1 = (ImageView) findViewById(R$id.title_iv_left_image);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final /* synthetic */ void m7970lIlii(Object obj) {
        int i = this.f9369li11;
        if (i > 0) {
            this.f9369li11 = i - 1;
        }
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Add_OrReduce_Paragraph_Correction_Num).I1I(new AddOrReduceParagraphCorrectionNumByCommentBean(this.f9370, this.f9361LlIl, this.f9359L11, false));
        iIi1();
        this.f9355I1L11L.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final /* synthetic */ void m7971llL1ii(Object obj) {
        this.f9369li11++;
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Add_OrReduce_Paragraph_Correction_Num).I1I(new AddOrReduceParagraphCorrectionNumByCommentBean(this.f9370, this.f9361LlIl, this.f9359L11, true));
        iIi1();
        this.f9355I1L11L.notifyDataSetChanged();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(getContext()) * 0.97f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupHeight() {
        return (int) (lLi1LL.m7380lIiI(getContext()) * 1.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R$id.title_iv_left_image /* 2131364282 */:
                dismiss();
                break;
            case R$id.title_iv_right_image /* 2131364283 */:
                H5Activity.INSTANCE.open(this.f9367ill, AbstractC0675.ILil(MainConstant.APP_H5_ERROR_INSTRUCTIONS_PAGE));
                break;
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        ChapterBean chapterBean;
        super.onCreate();
        this.f9365iiIIi11.setCurrentState(Lifecycle.State.RESUMED);
        if (this.f9370 != -1 && (chapterBean = this.f9359L11) != null && chapterBean.getParagraphList() != null && this.f9370 < this.f9359L11.getParagraphList().size()) {
            m7969lIiI();
            initListener();
            initData();
            m7968Ll1(!ReadSettingUtil.INSTANCE.isDay());
            return;
        }
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        m7964ILl();
        FragmentActivity fragmentActivity = this.f9367ill;
        if (fragmentActivity != null && !fragmentActivity.isDestroyed() && !this.f9367ill.isFinishing()) {
            return super.show();
        }
        return null;
    }

    public CommentAndErrorDialog(FragmentActivity fragmentActivity, int i, ChapterBean chapterBean, String str) {
        super(fragmentActivity);
        this.f9370 = -1;
        this.f9357ILLIi = new ArrayList();
        this.f9369li11 = 0;
        this.f28043iIilII1 = 0;
        this.f9360LIl = false;
        this.f9358I = "";
        this.f9365iiIIi11 = new LifecycleRegistry(this);
        this.f9364iILilI = new ArrayList();
        this.f9367ill = fragmentActivity;
        this.f9370 = i;
        this.f9359L11 = chapterBean;
        this.f9358I = str;
    }

    public CommentAndErrorDialog(FragmentActivity fragmentActivity, int i, ChapterBean chapterBean, boolean z) {
        super(fragmentActivity);
        this.f9370 = -1;
        this.f9357ILLIi = new ArrayList();
        this.f9369li11 = 0;
        this.f28043iIilII1 = 0;
        this.f9360LIl = false;
        this.f9358I = "";
        this.f9365iiIIi11 = new LifecycleRegistry(this);
        this.f9364iILilI = new ArrayList();
        this.f9367ill = fragmentActivity;
        this.f9370 = i;
        this.f9359L11 = chapterBean;
        this.f9360LIl = z;
    }
}
