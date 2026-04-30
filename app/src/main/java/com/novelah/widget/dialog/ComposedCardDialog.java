package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.lIiI;
import com.bumptech.glide.IiL;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.key.LiveDataConst;
import com.novelah.net.response.SynthesisCardResp;
import com.novelah.net.response.UserCard;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.lIlii;
import com.zhy.adapter.recyclerview.CommonAdapter;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p039L11.L111;
import p251l.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ComposedCardDialog extends CenterPopupView {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public List f13393I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public TextView f13394IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public CommonAdapter f13395ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f13396L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public RecyclerView f28980LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f13397LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public ImageView f13398iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13399ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f13400lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f13401li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public SynthesisCardResp f13402;

    public class IL1Iii extends CommonAdapter {
        public IL1Iii(Context context, int i, List list) {
            super(context, i, list);
        }

        public final /* synthetic */ void I1I(UserCard userCard, View view) {
            try {
                NovelDetailActivity.INSTANCE.open(ComposedCardDialog.this.getContext(), userCard.getNovelId());
            } catch (Exception unused) {
                lIiI.m4140il("小说id有问题");
            }
        }

        @Override // com.zhy.adapter.recyclerview.CommonAdapter
        public void convert(ViewHolder viewHolder, final UserCard userCard, int i) {
            if (userCard.getCardType() == 0) {
                viewHolder.m9284iILLL1(R$id.rl_collect_card_small_layout, false);
            } else if (userCard.getCardType() == 1) {
                viewHolder.m9284iILLL1(R$id.rl_collect_card_small_layout, true);
                viewHolder.Ilil(R$id.tv_word, userCard.getCardName());
                viewHolder.m9283IL(R$id.rl_collect_card_small_layout, new View.OnClickListener() { // from class: com.novelah.widget.dialog.I丨Ii
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f13484ill.I1I(userCard, view);
                    }
                });
                ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(((CommonAdapter) this).mContext).m4203ILl(userCard.getItemImage()).m14002ili(new p039L11.Ll1(), new L111(lIlii.m8547IL(((CommonAdapter) this).mContext, ComposedCardDialog.this.getContext().getResources().getDimensionPixelOffset(2131165406))))).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI((ImageView) viewHolder.getView(R$id.iv_book_cover));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8676IiL(View view) {
        this.f13401li11 = true;
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.ComposedCardDialogDismiss.name()).I1I(1);
        dismiss();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_card_compose_success;
    }

    public void initData() {
        this.f13397LlIl.setTypeface(Typeface.createFromAsset(this.f13399ill.getAssets(), "fonts/tahomabd.ttf"));
        this.f13397LlIl.setText(this.f13402.concatCardName);
        this.f13394IIiI.setText(this.f13402.cardCode);
        for (List<UserCard> list : this.f13402.userCardList) {
            int i = 0;
            if (list.size() > 5) {
                int size = list.size() % 5;
                while (i < 5 - size) {
                    list.add(new UserCard());
                    i++;
                }
            } else if (list.size() < 5) {
                int size2 = list.size();
                while (i < 5 - size2) {
                    list.add(new UserCard());
                    i++;
                }
            }
        }
        Iterator<List<UserCard>> it = this.f13402.userCardList.iterator();
        while (it.hasNext()) {
            Iterator<UserCard> it2 = it.next().iterator();
            while (it2.hasNext()) {
                this.f13393I1L11L.add(it2.next());
                if (this.f13393I1L11L.size() >= 25) {
                    break;
                }
            }
        }
        this.f13395ILLIi.notifyDataSetChanged();
    }

    public void initListener() {
        this.f13395ILLIi = new IL1Iii(getContext(), R$layout.item_collect_card_small_word, this.f13393I1L11L);
        this.f28980LLL.setLayoutManager(new GridLayoutManager(this.f13399ill, 5));
        this.f28980LLL.setAdapter(this.f13395ILLIi);
        this.f13398iI1iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.L丨1l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13512ill.m8677iILLL1(view);
            }
        });
        this.f13400lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨iI丨丨LLl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13675ill.m8676IiL(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        LlIILI.IL1Iii.m2535lLi1LL(Color.parseColor("#E6000000"));
        super.onCreate();
        initView();
        initListener();
        initData();
        SynthesisCardResp synthesisCardResp = this.f13402;
        if (synthesisCardResp == null || !"success".equals(synthesisCardResp.type)) {
            dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        LlIILI.IL1Iii.m2535lLi1LL(Color.parseColor("#9F000000"));
        super.onDismiss();
        if (this.f13401li11) {
            return;
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.ComposedCardDialogDismiss.name()).I1I(0);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13399ill;
        if (activity == null || activity.isDestroyed() || this.f13399ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public ComposedCardDialog(Activity activity, SynthesisCardResp synthesisCardResp) {
        super(activity);
        this.f13393I1L11L = new ArrayList();
        this.f13399ill = activity;
        this.f13402 = synthesisCardResp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public /* synthetic */ void m8677iILLL1(View view) {
        dismiss();
    }

    public void initView() {
        this.f13396L11 = (TextView) findViewById(R$id.tv_title);
        this.f13397LlIl = (TextView) findViewById(R$id.tv_compose_words);
        this.f13394IIiI = (TextView) findViewById(R$id.tv_card_id);
        this.f13400lliiI1 = (TextView) findViewById(R$id.tv_look);
        this.f28980LLL = (RecyclerView) findViewById(R$id.rv_words);
        this.f13398iI1iI = (ImageView) findViewById(R$id.redpacket_close);
        lLi1LL lli1ll = new lLi1LL(-16262, -5189);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f13399ill.getString(R$string.compound_successful));
        spannableStringBuilder.setSpan(lli1ll, 0, spannableStringBuilder.length(), 33);
        this.f13396L11.setText(spannableStringBuilder);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
    }
}
