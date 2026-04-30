package com.novelah.page.message;

import LlIILI.IL1Iii;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.bus.Bus;
import com.novelah.adapter.VP2Adapter;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.MessageDotRedReq;
import com.novelah.net.response.MessageDotRedResp;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityMessageNoticeLayoutBinding;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0010H\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/novelah/page/message/MessageAndNoticeActivity;", "Lcom/example/mvvm/base/BaseActivity;", "Lcom/novelah/storyon/databinding/ActivityMessageNoticeLayoutBinding;", "<init>", "()V", "messageDotRed", "", "getMessageDotRed", "()I", "setMessageDotRed", "(I)V", "noticeDotRed", "getNoticeDotRed", "setNoticeDotRed", "getLayoutRes", "initView", "", "initData", "onDestroy", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageAndNoticeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageAndNoticeActivity.kt\ncom/novelah/page/message/MessageAndNoticeActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,201:1\n10#2,2:202\n*S KotlinDebug\n*F\n+ 1 MessageAndNoticeActivity.kt\ncom/novelah/page/message/MessageAndNoticeActivity\n*L\n196#1:202,2\n*E\n"})
public final class MessageAndNoticeActivity extends BaseActivity<ActivityMessageNoticeLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String JUMPTYPE = "JUMPTYPE";
    public static final int JUMP_MESSAGE = 1;
    public static final int JUMP_NOTICE = 0;
    private int messageDotRed;
    private int noticeDotRed;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/novelah/page/message/MessageAndNoticeActivity$Companion;", "", "<init>", "()V", MessageAndNoticeActivity.JUMPTYPE, "", "JUMP_NOTICE", "", "JUMP_MESSAGE", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "jumpType", "getIntent", "Landroid/content/Intent;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        private Companion() {
        }

        public static /* synthetic */ Intent getIntent$default(Companion companion, Context context, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.getIntent(context, i);
        }

        public static /* synthetic */ void open$default(Companion companion, Context context, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            companion.open(context, i);
        }

        @NotNull
        public final Intent getIntent(@NotNull Context context, int jumpType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MessageAndNoticeActivity.class);
            intent.putExtra(MessageAndNoticeActivity.JUMPTYPE, jumpType);
            return intent;
        }

        public final void open(@NotNull Context context, int jumpType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MessageAndNoticeActivity.class);
            intent.putExtra(MessageAndNoticeActivity.JUMPTYPE, jumpType);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_message_notice_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(MessageAndNoticeActivity messageAndNoticeActivity, View view) {
        new IL1Iii.C0067IL1Iii(messageAndNoticeActivity).ILil(new CleanAllMessageDialog(messageAndNoticeActivity)).show();
    }

    public final int getMessageDotRed() {
        return this.messageDotRed;
    }

    public final int getNoticeDotRed() {
        return this.noticeDotRed;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String[]] */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new String[]{getResources().getString(R$string.notice), getResources().getString(R$string.message)};
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NoticeFragment());
        arrayList.add(new MessageFragment());
        getBinding().f10339IIiI.setAdapter(new VP2Adapter(this, arrayList));
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new MessageAndNoticeActivity$initView$navigatorAdapter$1(objectRef, this));
        getBinding().f10342ill.setNavigator(commonNavigator);
        getBinding().f10339IIiI.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.message.MessageAndNoticeActivity.initView.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                MessageAndNoticeActivity.this.getBinding().f10342ill.IL1Iii(state);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                MessageAndNoticeActivity.this.getBinding().f10342ill.ILil(position, positionOffset, positionOffsetPixels);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                if (position == 0) {
                    MessageAndNoticeActivity.this.getBinding().f10341LlIl.setVisibility(8);
                } else {
                    MessageAndNoticeActivity.this.getBinding().f10341LlIl.setVisibility(0);
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Message, String.class).I1I("");
                }
                MessageAndNoticeActivity.this.getBinding().f10342ill.I1I(position);
            }
        });
        getBinding().f10340L11.setImageResource(R$drawable.back);
        getBinding().f10340L11.setVisibility(0);
        getBinding().f10341LlIl.setVisibility(0);
        getBinding().f10341LlIl.setText(2131952033);
        getBinding().f10341LlIl.setTextColor(getResources().getColor(2131101250));
        getBinding().f10340L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.message.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8989ill.finish();
            }
        });
        getBinding().f10341LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.message.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MessageAndNoticeActivity.initView$lambda$1(this.f8992ill, view);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, String.class).I1I("");
        super.onDestroy();
    }

    public final void setMessageDotRed(int i) {
        this.messageDotRed = i;
    }

    public final void setNoticeDotRed(int i) {
        this.noticeDotRed = i;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        int intExtra = getIntent().getIntExtra(JUMPTYPE, 1);
        if (intExtra != 0) {
            if (intExtra == 1) {
                getBinding().f10339IIiI.setCurrentItem(1);
                getBinding().f10341LlIl.setVisibility(0);
            }
        } else {
            getBinding().f10339IIiI.setCurrentItem(0);
            getBinding().f10341LlIl.setVisibility(8);
        }
        JavaToKotlinNet.INSTANCE.messageDotRedReq(new MessageDotRedReq(), new J2KCallBackWithT<MessageDotRedResp>() { // from class: com.novelah.page.message.MessageAndNoticeActivity.initData.1
            @Override // com.novelah.net.J2KCallBackWithT
            public void backT(MessageDotRedResp any) {
                if (any == null) {
                    return;
                }
                MessageAndNoticeActivity.this.setMessageDotRed(any.messageDotRed);
                MessageAndNoticeActivity.this.setNoticeDotRed(any.noticeDotRed);
                MessageAndNoticeActivity.this.getBinding().f10342ill.getNavigator().Ilil();
            }
        });
    }
}
