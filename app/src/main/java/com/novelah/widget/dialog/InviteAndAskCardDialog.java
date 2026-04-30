package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.adapter.ShareWithoutNameAdapter;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.GetTaskCardContentReq;
import com.novelah.net.response.GetTaskCardContentResp;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3167ill;
import com.novelah.util.AbstractC3169il;
import com.ruite.ad.utils.ScreenUtils;
import com.safedk.android.utils.Logger;
import com.zhy.adapter.recyclerview.CommonAdapter;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class InviteAndAskCardDialog extends CenterPopupView {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public TextView f28989I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public RecyclerView f28990I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public MagicIndicator f13457I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public GetTaskCardContentResp f13458IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public List f13459ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public TextView f13460I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f13461L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public LinearLayout f28991L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public View f28992LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public ImageView f13462LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f28993LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public View f28994LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public View f28995Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public GetTaskCardContentResp f13463LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public TextView f13464LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public CommonAdapter f28996i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public TextView f28997iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public LinearLayout f13465iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public List f28998iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public HorizontalScrollView f13466iIl1il;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public TextView f13467iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public TextView f13468iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public List f13469ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public RecyclerView f28999ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13470ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public LinearLayout f29000l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public RelativeLayout f13471lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public LinearLayout f29001lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f13472lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public com.novelah.adapter.I1I f13473li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public LinearLayout f13474i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public ShareWithoutNameAdapter f13475i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public SHOW_TYPE f13476;

    public class I1I extends RecyclerView.ItemDecoration {
        public I1I() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            rect.left = 10;
            rect.right = 10;
            rect.bottom = 10;
        }
    }

    public class IL1Iii implements IiL {
        public IL1Iii() {
        }

        @Override // com.novelah.widget.dialog.InviteAndAskCardDialog.IiL
        public void IL1Iii(int i) {
            InviteAndAskCardDialog.this.f13476 = i == 0 ? SHOW_TYPE.Invite : SHOW_TYPE.Ask;
            InviteAndAskCardDialog inviteAndAskCardDialog = InviteAndAskCardDialog.this;
            inviteAndAskCardDialog.LlLI1(inviteAndAskCardDialog.f13476);
        }
    }

    public class ILil extends CommonAdapter {
        public ILil(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // com.zhy.adapter.recyclerview.CommonAdapter
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void convert(ViewHolder viewHolder, String str, int i) {
            viewHolder.Ilil(R$id.tv_word, str);
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.InviteAndAskCardDialog$I丨L, reason: invalid class name */
    public class IL implements J2KCallBackWithT {
        public IL() {
        }

        @Override // com.novelah.net.J2KCallBackWithT
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void backT(GetTaskCardContentResp getTaskCardContentResp) {
            if (getTaskCardContentResp != null) {
                InviteAndAskCardDialog.this.f13463LlIl = getTaskCardContentResp;
                InviteAndAskCardDialog.this.LlLI1(SHOW_TYPE.Invite);
            } else {
                if (iILLL1.f29005IL1Iii[InviteAndAskCardDialog.this.f13476.ordinal()] != 1) {
                    return;
                }
                InviteAndAskCardDialog.this.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.InviteAndAskCardDialog$I丨iL, reason: invalid class name */
    public interface IiL {
        void IL1Iii(int i);
    }

    public enum SHOW_TYPE {
        Invite,
        Ask
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.InviteAndAskCardDialog$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements J2KCallBackWithT {
        public lLi1LL() {
        }

        @Override // com.novelah.net.J2KCallBackWithT
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void backT(GetTaskCardContentResp getTaskCardContentResp) {
            if (getTaskCardContentResp != null) {
                InviteAndAskCardDialog.this.f13458IIiI = getTaskCardContentResp;
                InviteAndAskCardDialog.this.LlLI1(SHOW_TYPE.Ask);
            } else {
                if (iILLL1.f29005IL1Iii[InviteAndAskCardDialog.this.f13476.ordinal()] != 2) {
                    return;
                }
                InviteAndAskCardDialog.this.dismiss();
            }
        }
    }

    public InviteAndAskCardDialog(Activity activity, SHOW_TYPE show_type, String str) {
        super(activity);
        this.f13461L11 = "";
        this.f28993LLL = "";
        this.f13459ILLIi = new ArrayList();
        this.f28998iIilII1 = new ArrayList();
        this.f13469ili11 = new ArrayList();
        this.f13470ill = activity;
        this.f13476 = show_type;
        this.f28993LLL = str;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_invite_ask_card;
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.InviteAndAskCardDialog$iI丨LLL1, reason: invalid class name */
    public static /* synthetic */ class iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f29005IL1Iii;

        static {
            int[] iArr = new int[SHOW_TYPE.values().length];
            f29005IL1Iii = iArr;
            try {
                iArr[SHOW_TYPE.Invite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29005IL1Iii[SHOW_TYPE.Ask.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final /* synthetic */ void I11li1(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (this.f13468iiIIi11.getText().toString().isEmpty() || AbstractC3169il.I1I(view.getId()) || this.f13469ili11.isEmpty()) {
            return;
        }
        try {
            if (MainConstant.COPY.equals(((GetTaskCardContentResp.Origin) this.f13469ili11.get(i)).originCode)) {
                copy();
            }
            AbstractC3167ill.IL1Iii(this.f13470ill, ((GetTaskCardContentResp.Origin) this.f13469ili11.get(i)).originCode, this.f13468iiIIi11.getText().toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void LlLI1(SHOW_TYPE show_type) {
        if (show_type != this.f13476) {
            return;
        }
        int i = iILLL1.f29005IL1Iii[show_type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            this.f13465iI1iI.setVisibility(0);
            this.f28989I1.setVisibility(8);
            this.f13466iIl1il.setVisibility(8);
            this.f28991L1iI1.setVisibility(8);
            this.f29001lL.setVisibility(8);
            this.f29000l1Lll.setVisibility(8);
            this.f13457I1L11L.I1I(1);
            this.f13473li11.notifyDataSetChanged();
            this.f28997iI.setText(getResources().getString(R$string.ask_friends_missing_cards));
            this.f13464LlLiLL.setText(getResources().getString(R$string.friends_present_cards_by_invitation_code));
            if (TextUtils.isEmpty(this.f13461L11)) {
                this.f13471lIIiIlL.setVisibility(8);
                this.f28999ill1LI1l.setVisibility(0);
            } else {
                this.f13471lIIiIlL.setVisibility(0);
                this.f28999ill1LI1l.setVisibility(8);
                this.f13460I.setText(this.f13461L11);
            }
            if (this.f13458IIiI != null) {
                this.f13469ili11.clear();
                this.f13469ili11.addAll(this.f13458IIiI.originList);
                if (TextUtils.isEmpty(this.f13461L11)) {
                    this.f28999ill1LI1l.setVisibility(0);
                    this.f13471lIIiIlL.setVisibility(8);
                    this.f28998iIilII1.clear();
                    this.f28998iIilII1.addAll(this.f13458IIiI.lackCardNameList);
                    this.f28996i1.notifyDataSetChanged();
                } else {
                    this.f28999ill1LI1l.setVisibility(8);
                    this.f13471lIIiIlL.setVisibility(0);
                    this.f13460I.setText(this.f13461L11);
                }
                this.f13468iiIIi11.setText(this.f13458IIiI.getShareContent());
            } else {
                this.f13469ili11.clear();
                this.f13468iiIIi11.setText("");
            }
            this.f13475i11LL.notifyDataSetChanged();
            return;
        }
        this.f13465iI1iI.setVisibility(8);
        this.f13457I1L11L.I1I(0);
        this.f13473li11.notifyDataSetChanged();
        this.f28997iI.setText(getResources().getString(R$string.invite_friends_conpound_cards));
        this.f13464LlLiLL.setText(getResources().getString(R$string.friends_bind_invitation_code));
        if (this.f13463LlIl != null) {
            this.f13469ili11.clear();
            this.f13469ili11.addAll(this.f13463LlIl.originList);
            this.f13468iiIIi11.setText(this.f13463LlIl.getShareContent());
            List<String> list = this.f13463LlIl.methodCollection;
            if (list == null || list.size() <= 0) {
                this.f28989I1.setVisibility(8);
                this.f13466iIl1il.setVisibility(8);
                this.f28991L1iI1.setVisibility(8);
                this.f29001lL.setVisibility(8);
                this.f29000l1Lll.setVisibility(8);
            } else {
                this.f28989I1.setVisibility(0);
                this.f13466iIl1il.setVisibility(0);
                if (this.f13463LlIl.methodCollection.contains("signIn")) {
                    this.f28991L1iI1.setVisibility(0);
                    this.f28991L1iI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨i1丨1i
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f13673ill.m8711llL1ii(view);
                        }
                    });
                }
                if (this.f13463LlIl.methodCollection.contains("lottery")) {
                    this.f29001lL.setVisibility(0);
                    this.f29001lL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.L1iI1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f13491ill.m8710lIlii(view);
                        }
                    });
                }
                if (this.f13463LlIl.methodCollection.contains("readNovel")) {
                    this.f29000l1Lll.setVisibility(0);
                    this.f29000l1Lll.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.lL
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f13638ill.iIi1(view);
                        }
                    });
                }
                int size = this.f13463LlIl.methodCollection.size();
                if (size == 1 || size == 2 || size == 3) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f28995Liil1L1l.getLayoutParams();
                    layoutParams.width = ScreenUtils.dip2px(this.f13470ill, 35.0f);
                    this.f28995Liil1L1l.setLayoutParams(layoutParams);
                    this.f28994LiL1.setLayoutParams(layoutParams);
                } else {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f28995Liil1L1l.getLayoutParams();
                    layoutParams2.width = ScreenUtils.dip2px(this.f13470ill, 17.0f);
                    this.f28995Liil1L1l.setLayoutParams(layoutParams2);
                    this.f28994LiL1.setLayoutParams(layoutParams2);
                    this.f28994LiL1.setLayoutParams(layoutParams2);
                }
            }
        } else {
            this.f13469ili11.clear();
            this.f13468iiIIi11.setText("");
            this.f28989I1.setVisibility(8);
            this.f13466iIl1il.setVisibility(8);
            this.f28991L1iI1.setVisibility(8);
            this.f29001lL.setVisibility(8);
            this.f29000l1Lll.setVisibility(8);
        }
        this.f13475i11LL.notifyDataSetChanged();
    }

    public final void copy() {
        if (this.f13468iiIIi11.getText().toString().isEmpty()) {
            return;
        }
        dismiss();
        ((ClipboardManager) getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, this.f13468iiIIi11.getText().toString()));
        new IL1Iii.C0067IL1Iii(this.f13470ill).ILil(new CopyDialog(this.f13470ill)).show();
    }

    public void initData() {
        GetTaskCardContentReq getTaskCardContentReq = new GetTaskCardContentReq(1, this.f28993LLL);
        GetTaskCardContentReq getTaskCardContentReq2 = new GetTaskCardContentReq(2, this.f13461L11, this.f28993LLL);
        JavaToKotlinNet javaToKotlinNet = JavaToKotlinNet.INSTANCE;
        javaToKotlinNet.getTaskCardContent(getTaskCardContentReq, new IL());
        if (this.f13472lliiI1) {
            return;
        }
        javaToKotlinNet.getTaskCardContent(getTaskCardContentReq2, new lLi1LL());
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
    public void initListener() {
        this.f13459ILLIi.add(getResources().getString(R$string.invita_tab));
        if (!this.f13472lliiI1) {
            this.f13459ILLIi.add(getResources().getString(R$string.ask_for));
        }
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdjustMode(true);
        com.novelah.adapter.I1I i1i = new com.novelah.adapter.I1I(getContext(), this.f13459ILLIi, new IL1Iii());
        this.f13473li11 = i1i;
        commonNavigator.setAdapter(i1i);
        this.f13457I1L11L.setNavigator(commonNavigator);
        this.f13462LIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.I丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13483ill.iIlLiL(view);
            }
        });
        p251l.lLi1LL lli1ll = new p251l.lLi1LL(-16262, -5189);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f13470ill.getString(R$string.get_cards));
        spannableStringBuilder.setSpan(lli1ll, 0, spannableStringBuilder.length(), 33);
        this.f13467iILilI.setText(spannableStringBuilder);
        this.f28996i1 = new ILil(getContext(), R$layout.item_ask_card_word, this.f28998iIilII1);
        this.f28999ill1LI1l.setLayoutManager(new GridLayoutManager(getContext(), 5));
        this.f28999ill1LI1l.setAdapter(this.f28996i1);
        this.f28999ill1LI1l.addItemDecoration(new I1I());
        this.f13475i11LL = new ShareWithoutNameAdapter(this.f13469ili11, this.f13470ill, false);
        this.f28990I1IILIIL.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f28990I1IILIIL.setAdapter(this.f13475i11LL);
        this.f13475i11LL.setOnItemClickListener(new p025I.IiL() { // from class: com.novelah.widget.dialog.iiIIi丨11
            @Override // p025I.IiL
            public final void IL1Iii(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f29024IL1Iii.I11li1(baseQuickAdapter, view, i);
            }
        });
        LlLI1(this.f13476);
        this.f13474i11i.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.iI丨Li丨lI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13623ill.m8712lL(view);
            }
        });
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final /* synthetic */ void m8710lIlii(View view) {
        Activity activity = this.f13470ill;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, H5Activity.INSTANCE.getIntent(activity, AbstractC0675.ILil(MainConstant.APP_H5_LUCKY_WHEEL)));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final /* synthetic */ void m8711llL1ii(View view) {
        com.novelah.util.llliI.m8552IiL(this.f13470ill);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        LlIILI.IL1Iii.m2535lLi1LL(Color.parseColor("#E6000000"));
        super.onCreate();
        initView();
        initListener();
        initData();
        if (this.f13461L11 == null) {
            dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        LlIILI.IL1Iii.m2535lLi1LL(Color.parseColor("#9F000000"));
        super.onDismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13470ill;
        if (activity == null || activity.isDestroyed() || this.f13470ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void iIlLiL(View view) {
        dismiss();
    }

    public final /* synthetic */ void iIi1(View view) {
        dismiss();
        this.f13470ill.finish();
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.CHANG_TABLE_READNOVEL).I1I("");
    }

    public void initView() {
        this.f13462LIl = (ImageView) findViewById(R$id.iv_close_dialog);
        this.f13465iI1iI = (LinearLayout) findViewById(R$id.ll_ask_card);
        this.f13457I1L11L = (MagicIndicator) findViewById(R$id.magic_indicator);
        this.f28997iI = (TextView) findViewById(R$id.tv_title);
        this.f13464LlLiLL = (TextView) findViewById(R$id.tv_tips);
        this.f28990I1IILIIL = (RecyclerView) findViewById(R$id.rv_share_type);
        this.f13471lIIiIlL = (RelativeLayout) findViewById(R$id.layout_one_word);
        this.f28999ill1LI1l = (RecyclerView) findViewById(R$id.rv_card);
        this.f13460I = (TextView) findViewById(R$id.tv_word);
        this.f13468iiIIi11 = (TextView) findViewById(R$id.tv_share_content);
        this.f13474i11i = (LinearLayout) findViewById(R$id.ll_copy_value);
        this.f13467iILilI = (TextView) findViewById(R$id.tv_get_cards);
        this.f28989I1 = (TextView) findViewById(R$id.tv_more_method);
        this.f28991L1iI1 = (LinearLayout) findViewById(R$id.ll_sign);
        this.f29001lL = (LinearLayout) findViewById(R$id.ll_lucky_draw);
        this.f29000l1Lll = (LinearLayout) findViewById(2131362811);
        this.f13466iIl1il = (HorizontalScrollView) findViewById(R$id.hs_more_get);
        this.f28992LI11 = findViewById(R$id.v_temp_3);
        this.f28994LiL1 = findViewById(R$id.v_temp_2);
        this.f28995Liil1L1l = findViewById(R$id.v_temp_1);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final /* synthetic */ void m8712lL(View view) {
        copy();
    }

    public InviteAndAskCardDialog(Activity activity, SHOW_TYPE show_type, boolean z, String str) {
        super(activity);
        this.f13461L11 = "";
        this.f28993LLL = "";
        this.f13459ILLIi = new ArrayList();
        this.f28998iIilII1 = new ArrayList();
        this.f13469ili11 = new ArrayList();
        this.f13470ill = activity;
        this.f13476 = show_type;
        this.f13472lliiI1 = z;
        this.f28993LLL = str;
    }

    public InviteAndAskCardDialog(Activity activity, SHOW_TYPE show_type, String str, String str2) {
        super(activity);
        this.f13461L11 = "";
        this.f28993LLL = "";
        this.f13459ILLIi = new ArrayList();
        this.f28998iIilII1 = new ArrayList();
        this.f13469ili11 = new ArrayList();
        this.f13470ill = activity;
        this.f13476 = show_type;
        this.f13461L11 = str;
        this.f28993LLL = str2;
    }
}
