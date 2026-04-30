package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.IiL;
import com.example.mvvm.utils.MainConstant;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.novelah.App;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.GetWapPageMenu;
import com.novelah.net.response.GetShareInfoResponse;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC0675;
import com.novelah.util.LIll;
import com.novelah.widget.dialog.ShareDialogListAdapter;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ShareDialogListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public I1IILIIL f13576IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Activity f13577L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f13578LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f13579ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Context f13580;

    public class GridSpanSizeLookup extends GridLayoutManager.SpanSizeLookup {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public GridLayoutManager f29019IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public RecyclerView.Adapter f29020ILil;

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            return 1;
        }

        public GridSpanSizeLookup(GridLayoutManager gridLayoutManager, RecyclerView.Adapter adapter) {
            this.f29019IL1Iii = gridLayoutManager;
            this.f29020ILil = adapter;
        }
    }

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f13581ill;

        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public IL1Iii(int i) {
            this.f13581ill = i;
        }

        public static /* synthetic */ void IL1Iii(List list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            MMKVUtils.INSTANCE.putString("GetWapPageMenuRequest", new com.google.gson.I1I().I11li1(list));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            String str2;
            String str3;
            String str4;
            byte b;
            try {
                try {
                    if (Integer.valueOf(ShareDialogListAdapter.this.f13578LlIl).intValue() < 0) {
                        FirebaseAnalytics firebaseAnalytics = App.fireBaseInstance;
                        App.Companion companion = App.INSTANCE;
                        StringBuilder sb = new StringBuilder();
                        str2 = MainConstant.SYSTEM;
                        try {
                            sb.append("invite_share_");
                            List list = ShareDialogListAdapter.this.f13579ill;
                            str = MainConstant.WECHAT;
                            sb.append(((GetShareInfoResponse) list.get(this.f13581ill)).getCode());
                            firebaseAnalytics.IL1Iii("Action", companion.getAnalyticsBundle(sb.toString()));
                        } catch (Exception unused) {
                            str = MainConstant.WECHAT;
                        }
                    } else {
                        str = MainConstant.WECHAT;
                        str2 = MainConstant.SYSTEM;
                        App.fireBaseInstance.IL1Iii("Action", App.INSTANCE.getAnalyticsBundle("article_share_" + ((GetShareInfoResponse) ShareDialogListAdapter.this.f13579ill.get(this.f13581ill)).getCode()));
                    }
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                str = MainConstant.WECHAT;
                str2 = MainConstant.SYSTEM;
            }
            String code = ((GetShareInfoResponse) ShareDialogListAdapter.this.f13579ill.get(this.f13581ill)).getCode();
            code.getClass();
            switch (code.hashCode()) {
                case -1803461041:
                    str3 = str2;
                    str4 = str;
                    if (code.equals(str3)) {
                        b = 0;
                    }
                    break;
                case -1707903162:
                    str4 = str;
                    b = code.equals(str4) ? (byte) 1 : (byte) -1;
                    str3 = str2;
                    break;
                case -1295823583:
                    if (code.equals(MainConstant.Telegram)) {
                        b = 2;
                        b = b;
                    }
                    str3 = str2;
                    str4 = str;
                    break;
                case -692829107:
                    if (code.equals(MainConstant.WECHATMOMENTS)) {
                        b = 3;
                        b = b;
                    }
                    str3 = str2;
                    str4 = str;
                    break;
                case 2106261:
                    if (code.equals(MainConstant.COPY)) {
                        b = 4;
                        b = b;
                    }
                    str3 = str2;
                    str4 = str;
                    break;
                case 2368532:
                    if (code.equals(MainConstant.Line)) {
                        b = 5;
                        b = b;
                    }
                    str3 = str2;
                    str4 = str;
                    break;
                case 67066748:
                    if (code.equals(MainConstant.EMAIL)) {
                        b = 6;
                        b = b;
                    }
                    str3 = str2;
                    str4 = str;
                    break;
                case 276692426:
                    if (code.equals(MainConstant.ARTICLEREPORT)) {
                        b = 7;
                        b = b;
                    }
                    str3 = str2;
                    str4 = str;
                    break;
                case 561774310:
                    if (code.equals(MainConstant.FACEBOOK)) {
                        b = 8;
                        b = b;
                    }
                    str3 = str2;
                    str4 = str;
                    break;
                case 567859955:
                    if (code.equals(MainConstant.MESSENGER)) {
                        b = 9;
                        b = b;
                    }
                    str3 = str2;
                    str4 = str;
                    break;
                case 748307027:
                    if (code.equals(MainConstant.TWITTER)) {
                        b = 10;
                        b = b;
                    }
                    str3 = str2;
                    str4 = str;
                    break;
                case 1999424946:
                    if (code.equals(MainConstant.WHATSAPP)) {
                        b = 11;
                        b = b;
                    }
                    str3 = str2;
                    str4 = str;
                    break;
                default:
                    str3 = str2;
                    str4 = str;
                    break;
            }
            switch (b) {
                case 0:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, str3, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                case 1:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, str4, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                case 2:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, MainConstant.Telegram, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                case 3:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, MainConstant.WECHATMOMENTS, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                case 4:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, MainConstant.COPY, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                case 5:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, MainConstant.Line, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                case 6:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, MainConstant.EMAIL, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                case 7:
                    String strILil = AbstractC0675.ILil(MainConstant.APP_H5_ARTICLE_REPORT_PAGE);
                    if (strILil == null || strILil.isEmpty()) {
                        JavaToKotlinNet.INSTANCE.getWapPageMenu(new GetWapPageMenu("2"), new J2KCallBackWithT() { // from class: com.novelah.widget.dialog.i丨LI
                            @Override // com.novelah.net.J2KCallBackWithT
                            public final void backT(Object obj) {
                                ShareDialogListAdapter.IL1Iii.IL1Iii((List) obj);
                            }
                        });
                    }
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(ShareDialogListAdapter.this.f13577L11, H5Activity.INSTANCE.getIntent(ShareDialogListAdapter.this.f13577L11, strILil + "lancode=" + IiL.ILil() + "&aid=" + ShareDialogListAdapter.this.f13578LlIl + "&type=1&module=inside_article&"));
                    if (ShareDialogListAdapter.this.f13576IIiI != null) {
                        ShareDialogListAdapter.this.f13576IIiI.ILil();
                    }
                    break;
                case 8:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, MainConstant.FACEBOOK, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                case 9:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, MainConstant.MESSENGER, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                case 10:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, MainConstant.TWITTER, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                case 11:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, MainConstant.WHATSAPP, ShareDialogListAdapter.this.f13577L11, false);
                    break;
                default:
                    LIll.m8528lLi1LL(ShareDialogListAdapter.this.f13578LlIl, ((GetShareInfoResponse) ShareDialogListAdapter.this.f13579ill.get(this.f13581ill)).getCode(), ShareDialogListAdapter.this.f13577L11, false);
                    break;
            }
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
    }

    public boolean Ilil() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 1;
    }

    public static class ViewHolder1 extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public TextView f29021I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ImageView f29022ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public LinearLayout f13583IL;

        public ViewHolder1(View view) {
            super(view);
            this.f29022ILil = (ImageView) view.findViewById(R$id.iv_share_dialog_item);
            this.f29021I1I = (TextView) view.findViewById(R$id.tv_share_dialog_item);
            this.f13583IL = (LinearLayout) view.findViewById(R$id.ll_shareitem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f13579ill.size();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m8766lLi1LL(I1IILIIL i1iiliil) {
        this.f13576IIiI = i1iiliil;
    }

    public ShareDialogListAdapter(Activity activity, List list, String str) {
        new ArrayList();
        this.f13577L11 = activity;
        this.f13579ill = list;
        this.f13578LlIl = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && (layoutManager instanceof GridLayoutManager)) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new GridSpanSizeLookup(gridLayoutManager, this));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewHolder1 viewHolder1;
        int itemViewType = getItemViewType(i);
        this.f13580 = viewHolder.itemView.getContext();
        if (itemViewType == 1) {
            viewHolder1 = (ViewHolder1) viewHolder;
            viewHolder1.f29021I1I.setText(((GetShareInfoResponse) this.f13579ill.get(i)).getName());
            String code = ((GetShareInfoResponse) this.f13579ill.get(i)).getCode();
            code.getClass();
            switch (code) {
                case "System":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.system_share);
                    break;
                case "Wechat":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.wechat_share);
                    break;
                case "articleCollectyes":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.icon_article_collect_yes);
                    break;
                case "articlereisrecommendno":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.icon_info_recommend_no);
                    break;
                case "Telegram":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.telegram_share);
                    break;
                case "articleCollectno":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.icon_article_collect_no);
                    break;
                case "WechatMoments":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.icon_wechatmoments);
                    break;
                case "Copy":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.copy_share);
                    break;
                case "Line":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.line_share);
                    break;
                case "Zalo":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.zalo_share);
                    break;
                case "Email":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.email_share);
                    break;
                case "articleReport":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.icon_article_report);
                    break;
                case "articlereisrecommendyes":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.icon_info_recommend_yes);
                    break;
                case "Facebook":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.facebook_share);
                    break;
                case "Messenger":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.messenger_share);
                    break;
                case "Twitter":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.twitter_share);
                    break;
                case "Whatsapp":
                    viewHolder1.f29022ILil.setImageResource(R$drawable.whatsapp_share);
                    break;
            }
            viewHolder1.f13583IL.setOnClickListener(new IL1Iii(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        this.f13580 = viewGroup.getContext();
        return new ViewHolder1(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.share_dialog_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        ViewGroup.LayoutParams layoutParams;
        super.onViewAttachedToWindow(viewHolder);
        if (Ilil() && (layoutParams = viewHolder.itemView.getLayoutParams()) != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            boolean z = true;
            if (viewHolder.getLayoutPosition() != 0 && viewHolder.getLayoutPosition() != getItemCount() - 1) {
                z = false;
            }
            layoutParams2.setFullSpan(z);
        }
    }
}
