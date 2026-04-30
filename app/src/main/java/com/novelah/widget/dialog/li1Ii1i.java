package com.novelah.widget.dialog;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.net.response.GetShareInfoResponse;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.widget.tickseekbar.TickSeekBar;
import java.util.ArrayList;
import java.util.List;
import p197I.IL;

/* JADX INFO: renamed from: com.novelah.widget.dialog.丨li1Ii1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class li1Ii1i {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f29034I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public I1IILIIL f29035IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f29036ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f13678IL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f29037Ilil = 0;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List f13679lLi1LL = new ArrayList();

    /* JADX INFO: renamed from: com.novelah.widget.dialog.丨li1Ii1i$I1I */
    public class I1I implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f13680ill;

        public I1I(String str) {
            this.f13680ill = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (Integer.valueOf(this.f13680ill).intValue() < 0) {
                    App.fireBaseInstance.IL1Iii("Action", App.INSTANCE.getAnalyticsBundle("invite_share_cancel"));
                } else {
                    App.fireBaseInstance.IL1Iii("Action", App.INSTANCE.getAnalyticsBundle("article_share_cancel"));
                }
            } catch (Exception unused) {
            }
            li1Ii1i.this.f29035IL1Iii.ILil();
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.丨li1Ii1i$IL1Iii */
    public class IL1Iii implements p197I.I1I {
        @Override // p197I.I1I
        public void I1I(TickSeekBar tickSeekBar) {
        }

        @Override // p197I.I1I
        public void ILil(TickSeekBar tickSeekBar) {
        }

        public IL1Iii() {
        }

        @Override // p197I.I1I
        public void IL1Iii(IL il2) {
            int i = il2.f33051Ilil;
            li1Ii1i li1ii1i = li1Ii1i.this;
            if (li1ii1i.f29037Ilil == i) {
                return;
            }
            li1ii1i.f29037Ilil = i;
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.丨li1Ii1i$ILil */
    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            li1Ii1i.this.f29035IL1Iii.ILil();
        }
    }

    public void ILil(Activity activity, List list, String str, String str2) {
        List list2;
        TickSeekBar tickSeekBar;
        if (activity == null || activity.isDestroyed() || (list2 = this.f13679lLi1LL) == null) {
            return;
        }
        list2.clear();
        this.f13679lLi1LL.addAll(list);
        View viewInflate = LayoutInflater.from(activity).inflate(R$layout.sharedialog, (ViewGroup) null);
        if (this.f29036ILil) {
            ((LinearLayout) viewInflate.findViewById(R$id.ll_textsize_set)).setVisibility(0);
            if (this.f29034I1I) {
                this.f13679lLi1LL.add(new GetShareInfoResponse(MainConstant.ARTICLECOLLECTYES, activity.getString(R$string.saved)));
            } else {
                this.f13679lLi1LL.add(new GetShareInfoResponse(MainConstant.ARTICLECOLLECTNO, activity.getString(R$string.saved)));
            }
            this.f13679lLi1LL.add(new GetShareInfoResponse(MainConstant.ARTICLEREPORT, activity.getString(R$string.article_complain)));
            tickSeekBar = (TickSeekBar) viewInflate.findViewById(R$id.tsb_text_seting);
            String str3 = this.f13678IL;
            str3.getClass();
            switch (str3) {
                case "1":
                    tickSeekBar.setProgress(0.0f);
                    this.f29037Ilil = 0;
                    break;
                case "2":
                    tickSeekBar.setProgress(tickSeekBar.getMax() / 3.0f);
                    this.f29037Ilil = 1;
                    break;
                case "3":
                    tickSeekBar.setProgress((tickSeekBar.getMax() / 3.0f) * 2.0f);
                    this.f29037Ilil = 2;
                    break;
                case "4":
                    tickSeekBar.setProgress(tickSeekBar.getMax());
                    this.f29037Ilil = 3;
                    break;
            }
            tickSeekBar.setOnSeekChangeListener(new IL1Iii());
        } else {
            ((LinearLayout) viewInflate.findViewById(R$id.ll_textsize_set)).setVisibility(8);
        }
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.rec_share_dialog);
        recyclerView.setLayoutManager(new GridLayoutManager(activity, 4));
        ShareDialogListAdapter shareDialogListAdapter = new ShareDialogListAdapter(activity, this.f13679lLi1LL, str);
        recyclerView.setAdapter(shareDialogListAdapter);
        ((LinearLayout) viewInflate.findViewById(R$id.ll_close)).setOnClickListener(new ILil());
        ((TextView) viewInflate.findViewById(R$id.tv_cancle)).setOnClickListener(new I1I(str));
        I1IILIIL i1iiliil = new I1IILIIL(activity);
        this.f29035IL1Iii = i1iiliil;
        i1iiliil.m8701il(viewInflate);
        this.f29035IL1Iii.m8697IiL(true);
        this.f29035IL1Iii.ILL();
        shareDialogListAdapter.m8766lLi1LL(this.f29035IL1Iii);
    }
}
