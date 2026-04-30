package com.novelah.page.wordCollectTask.record;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.example.mvvm.base.BaseActivity;
import com.novelah.page.wordCollectTask.record.CardRecordFragment;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityCardRecordBinding;
import com.novelah.util.iI1iI;
import com.novelah.widget.dialog.BaseFragmentAdapter;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class CardRecordActivity extends BaseActivity<ActivityCardRecordBinding> {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public iI1iI f10115L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public BaseFragmentAdapter f28214LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public CardRecordNavigatorAdapter f10116LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f10117iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public MagicIndicator f10118ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ViewPager f10120;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public List f10114IIiI = new ArrayList();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public List f10119lliiI1 = new ArrayList();

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CardRecordActivity.this.finish();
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
        return R$layout.activity_card_record;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
    }

    public static Intent ILL(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) CardRecordActivity.class);
        intent.putExtra("taskId", str);
        return intent;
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
        List list = this.f10119lliiI1;
        CardRecordFragment.Companion companion = CardRecordFragment.INSTANCE;
        list.add(companion.newInstance(0, this.f10117iI1iI));
        this.f10119lliiI1.add(companion.newInstance(1, this.f10117iI1iI));
        BaseFragmentAdapter baseFragmentAdapter = new BaseFragmentAdapter(this.f10119lliiI1, getSupportFragmentManager());
        this.f28214LLL = baseFragmentAdapter;
        this.f10120.setAdapter(baseFragmentAdapter);
        this.f10118ill.canScrollHorizontally(1);
        CommonNavigator commonNavigator = new CommonNavigator(getApplicationContext());
        commonNavigator.setAdjustMode(true);
        CardRecordNavigatorAdapter cardRecordNavigatorAdapter = new CardRecordNavigatorAdapter(getApplicationContext(), this.f10114IIiI, this.f10120);
        this.f10116LlIl = cardRecordNavigatorAdapter;
        commonNavigator.setAdapter(cardRecordNavigatorAdapter);
        this.f10118ill.setNavigator(commonNavigator);
        i11lLl.I1I.IL1Iii(this.f10118ill, this.f10120);
        this.f28214LLL.notifyDataSetChanged();
    }

    private void initTitle() {
        iI1iI ii1ii = new iI1iI(this);
        this.f10115L11 = ii1ii;
        ii1ii.f13093IiL.setText(getResources().getString(R$string.card_record));
        this.f10115L11.f28887IL1Iii.setOnClickListener(new IL1Iii());
        this.f10115L11.f28887IL1Iii.setImageResource(R$drawable.back);
        this.f10115L11.f28887IL1Iii.setVisibility(0);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    private void m8429Ll1() {
        this.f10118ill = (MagicIndicator) findViewById(R$id.magic_indicator);
        this.f10120 = (ViewPager) findViewById(R$id.vp_comment);
        this.f10114IIiI.add(getResources().getString(R$string.received_card));
        this.f10114IIiI.add(getResources().getString(R$string.card_sent));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m8430lIiI(Context context, String str) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, ILL(context, str));
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        this.f10117iI1iI = getIntent().getStringExtra("taskId");
        m8429Ll1();
        initTitle();
        initListener();
        String str = this.f10117iI1iI;
        if (str != null && !str.isEmpty()) {
            return;
        }
        onDestroy();
    }
}
