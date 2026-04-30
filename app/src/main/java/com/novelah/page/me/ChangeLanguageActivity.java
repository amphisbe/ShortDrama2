package com.novelah.page.me;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.llL1ii;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.IiL;
import com.example.mvvm.utils.MainConstant;
import com.example.mvvm.utils.iILLL1;
import com.novelah.net.response.LanguageBean;
import com.novelah.page.splash.SplashActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.LanguageChooseLayoutBinding;
import com.ruite.ad.utils.SPUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ChangeLanguageActivity extends BaseActivity<LanguageChooseLayoutBinding> {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public List f8918L11 = new ArrayList();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RecyclerView f8919ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LanguageChooseAdapter f8920;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onClick(android.view.View r15) {
            /*
                Method dump skipped, instruction units count: 610
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.me.ChangeLanguageActivity.IL1Iii.onClick(android.view.View):void");
        }
    }

    public class LanguageChooseAdapter extends RecyclerView.Adapter<ViewHolder> {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Context f8923ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public List f8924;

        public class ViewHolder extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: I1I, reason: collision with root package name */
            public ImageView f27890I1I;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public TextView f27891ILil;

            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
            public View f8925IL;

            public ViewHolder(View view) {
                super(view);
                this.f27891ILil = (TextView) view.findViewById(R$id.tv_language_choose_language);
                this.f27890I1I = (ImageView) view.findViewById(R$id.iv_language_choose_selsct);
                this.f8925IL = view.findViewById(R$id.view_language_choose_bottom_line);
            }
        }

        public LanguageChooseAdapter(Context context, List list) {
            this.f8923ill = context;
            this.f8924 = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public /* synthetic */ void m7708IL(int i, View view) {
            ((LanguageBean) this.f8924.get(i)).setChecked(1);
            for (int i2 = 0; i2 < this.f8924.size(); i2++) {
                if (i2 != i) {
                    ((LanguageBean) this.f8924.get(i2)).setChecked(0);
                }
            }
            notifyDataSetChanged();
        }

        public List I1I() {
            return this.f8924;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(ViewHolder viewHolder, final int i) {
            LanguageBean languageBean = (LanguageBean) this.f8924.get(i);
            viewHolder.f27891ILil.setText(languageBean.getIntro());
            if (languageBean.getChecked() == 1) {
                viewHolder.f27890I1I.setVisibility(0);
            } else {
                viewHolder.f27890I1I.setVisibility(4);
            }
            if (i == this.f8924.size() - 1) {
                viewHolder.f8925IL.setVisibility(4);
            } else {
                viewHolder.f8925IL.setVisibility(0);
            }
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.ILil
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8934ill.m7708IL(i, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List list = this.f8924;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new ViewHolder(LayoutInflater.from(this.f8923ill).inflate(R$layout.language_choose_item_layout, viewGroup, false));
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.language_choose_layout;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static Intent m7705ILl(Context context) {
        return new Intent(context, (Class<?>) ChangeLanguageActivity.class);
    }

    public final void LlLI1() {
        Intent intent = new Intent(this, (Class<?>) SplashActivity.class);
        intent.setFlags(268468224);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, intent);
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        LanguageBean languageBean;
        LanguageBean languageBean2;
        LanguageBean languageBean3;
        LanguageBean languageBean4;
        LanguageBean languageBean5;
        LanguageBean languageBean6;
        ChangeLanguageActivity changeLanguageActivity;
        byte b;
        LanguageBean languageBean7 = new LanguageBean(MainConstant.en_US, "English", 0);
        LanguageBean languageBean8 = new LanguageBean(MainConstant.id_ID, "Bahasa Indonesia", 0);
        LanguageBean languageBean9 = new LanguageBean(MainConstant.th_TH, "ภาษาไทย", 0);
        LanguageBean languageBean10 = new LanguageBean(MainConstant.vi_VN, "Tiếng Việt", 0);
        LanguageBean languageBean11 = new LanguageBean(MainConstant.es_ES, "Español", 0);
        LanguageBean languageBean12 = new LanguageBean(MainConstant.pt_PT, "Portugués", 0);
        LanguageBean languageBean13 = new LanguageBean(MainConstant.ja_JP, "日本語", 0);
        LanguageBean languageBean14 = new LanguageBean(MainConstant.ko_KR, "한국어", 0);
        LanguageBean languageBean15 = new LanguageBean(MainConstant.zh_CN, "简体中文", 0);
        LanguageBean languageBean16 = new LanguageBean(MainConstant.zh_TW, "繁体中文", 0);
        String string = !llL1ii.ILil(SPUtils.getString("language", "")) ? SPUtils.getString("language", "") : AppUtils.INSTANCE.getSystemLanguage();
        string.getClass();
        byte b2 = -1;
        switch (string.hashCode()) {
            case 96646644:
                if (string.equals(MainConstant.en_US)) {
                    b2 = 0;
                }
                break;
            case 96795103:
                if (string.equals(MainConstant.es_ES)) {
                    b2 = 1;
                }
                break;
            case 100042431:
                if (string.equals(MainConstant.id_ID)) {
                    b = 2;
                    b2 = b;
                }
                break;
            case 100876622:
                if (string.equals(MainConstant.ja_JP)) {
                    b = 3;
                    b2 = b;
                }
                break;
            case 102217250:
                if (string.equals(MainConstant.ko_KR)) {
                    b = 4;
                    b2 = b;
                }
                break;
            case 106983967:
                if (string.equals(MainConstant.pt_PT)) {
                    b = 5;
                    b2 = b;
                }
                break;
            case 110320671:
                if (string.equals(MainConstant.th_TH)) {
                    b = 6;
                    b2 = b;
                }
                break;
            case 112197572:
                if (string.equals(MainConstant.vi_VN)) {
                    b = 7;
                    b2 = b;
                }
                break;
            case 115861276:
                if (string.equals(MainConstant.zh_CN)) {
                    b = 8;
                    b2 = b;
                }
                break;
            case 115861812:
                if (string.equals(MainConstant.zh_TW)) {
                    b = 9;
                    b2 = b;
                }
                break;
        }
        switch (b2) {
            case 0:
                languageBean = languageBean11;
                languageBean2 = languageBean8;
                languageBean3 = languageBean13;
                languageBean4 = languageBean14;
                languageBean5 = languageBean12;
                languageBean6 = languageBean9;
                languageBean7.setChecked(1);
                changeLanguageActivity = this;
                break;
            case 1:
                languageBean = languageBean11;
                languageBean2 = languageBean8;
                languageBean3 = languageBean13;
                languageBean4 = languageBean14;
                languageBean5 = languageBean12;
                languageBean6 = languageBean9;
                languageBean.setChecked(1);
                changeLanguageActivity = this;
                break;
            case 2:
                languageBean2 = languageBean8;
                languageBean3 = languageBean13;
                languageBean4 = languageBean14;
                languageBean5 = languageBean12;
                languageBean6 = languageBean9;
                languageBean2.setChecked(1);
                changeLanguageActivity = this;
                languageBean = languageBean11;
                break;
            case 3:
                languageBean3 = languageBean13;
                languageBean4 = languageBean14;
                languageBean5 = languageBean12;
                languageBean6 = languageBean9;
                languageBean3.setChecked(1);
                changeLanguageActivity = this;
                languageBean = languageBean11;
                languageBean2 = languageBean8;
                break;
            case 4:
                languageBean4 = languageBean14;
                languageBean5 = languageBean12;
                languageBean6 = languageBean9;
                languageBean4.setChecked(1);
                changeLanguageActivity = this;
                languageBean = languageBean11;
                languageBean2 = languageBean8;
                languageBean3 = languageBean13;
                break;
            case 5:
                languageBean5 = languageBean12;
                languageBean6 = languageBean9;
                languageBean5.setChecked(1);
                changeLanguageActivity = this;
                languageBean = languageBean11;
                languageBean2 = languageBean8;
                languageBean3 = languageBean13;
                languageBean4 = languageBean14;
                break;
            case 6:
                languageBean6 = languageBean9;
                languageBean6.setChecked(1);
                changeLanguageActivity = this;
                languageBean = languageBean11;
                languageBean2 = languageBean8;
                languageBean3 = languageBean13;
                languageBean4 = languageBean14;
                languageBean5 = languageBean12;
                break;
            case 7:
                languageBean10.setChecked(1);
                changeLanguageActivity = this;
                languageBean = languageBean11;
                languageBean2 = languageBean8;
                languageBean3 = languageBean13;
                languageBean4 = languageBean14;
                languageBean5 = languageBean12;
                languageBean6 = languageBean9;
                break;
            case 8:
                languageBean15.setChecked(1);
                changeLanguageActivity = this;
                languageBean = languageBean11;
                languageBean2 = languageBean8;
                languageBean3 = languageBean13;
                languageBean4 = languageBean14;
                languageBean5 = languageBean12;
                languageBean6 = languageBean9;
                break;
            case 9:
                languageBean16.setChecked(1);
                changeLanguageActivity = this;
                languageBean = languageBean11;
                languageBean2 = languageBean8;
                languageBean3 = languageBean13;
                languageBean4 = languageBean14;
                languageBean5 = languageBean12;
                languageBean6 = languageBean9;
                break;
            default:
                languageBean7.setChecked(1);
                changeLanguageActivity = this;
                languageBean = languageBean11;
                languageBean2 = languageBean8;
                languageBean3 = languageBean13;
                languageBean4 = languageBean14;
                languageBean5 = languageBean12;
                languageBean6 = languageBean9;
                break;
        }
        changeLanguageActivity.f8918L11.add(languageBean7);
        changeLanguageActivity.f8918L11.add(languageBean2);
        changeLanguageActivity.f8918L11.add(languageBean6);
        changeLanguageActivity.f8918L11.add(languageBean10);
        changeLanguageActivity.f8918L11.add(languageBean);
        changeLanguageActivity.f8918L11.add(languageBean5);
        changeLanguageActivity.f8918L11.add(languageBean3);
        changeLanguageActivity.f8918L11.add(languageBean4);
        changeLanguageActivity.f8918L11.add(languageBean15);
        changeLanguageActivity.f8918L11.add(languageBean16);
        changeLanguageActivity.f8920 = changeLanguageActivity.new LanguageChooseAdapter(changeLanguageActivity, changeLanguageActivity.f8918L11);
        changeLanguageActivity.f8919ill.setLayoutManager(new LinearLayoutManager(changeLanguageActivity, 1, false));
        changeLanguageActivity.f8919ill.setAdapter(changeLanguageActivity.f8920);
    }

    public final /* synthetic */ void Lil(View view) {
        finish();
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(iILLL1.IL1Iii(context, IiL.I1I()));
    }

    public final void initTitle() {
        findViewById(R$id.title_iv_left_image).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8932ill.Lil(view);
            }
        });
        ((ImageView) findViewById(R$id.title_iv_left_image)).setImageResource(R$drawable.back);
        findViewById(R$id.title_iv_left_image).setVisibility(0);
        ((TextView) findViewById(R$id.title_tv_title)).setText(R$string.select_language);
        ((TextView) findViewById(R$id.title_tv_right_text)).setText("OK");
        ((TextView) findViewById(R$id.title_tv_right_text)).setTextSize(17.0f);
        ((TextView) findViewById(R$id.title_tv_right_text)).setTextColor(ContextCompat.getColor(this, 2131099875));
        ((TextView) findViewById(R$id.title_tv_right_text)).setVisibility(0);
        ((TextView) findViewById(R$id.title_tv_right_text)).setOnClickListener(new IL1Iii());
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        this.f8919ill = (RecyclerView) findViewById(R$id.language_choose_recycler);
        initTitle();
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }
}
