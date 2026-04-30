package com.example.mvvm.sp;

import com.example.mvvm.bean.UserBean;
import com.example.mvvm.sp.UserSpHelper;
import com.google.gson.I1I;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/example/mvvm/sp/UserSpHelper;", "Lcom/example/mvvm/sp/CommonSpHelper;", "", "filename", "<init>", "(Ljava/lang/String;)V", "", "isLogin", "()Z", "Lcom/example/mvvm/bean/UserBean;", "userBean", "", "saveUserInfo", "(Lcom/example/mvvm/bean/UserBean;)V", "getUserInfo", "()Lcom/example/mvvm/bean/UserBean;", "clearUserInfo", "()V", "Lcom/google/gson/I1I;", "gSON$delegate", "Lkotlin/Lazy;", "getGSON", "()Lcom/google/gson/I1I;", "gSON", "Companion", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserSpHelper extends CommonSpHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_USER_INFO = "user_info";

    /* JADX INFO: renamed from: gSON$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy gSON;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/example/mvvm/sp/UserSpHelper$Companion;", "", "<init>", "()V", "KEY_USER_INFO", "", "newHelper", "Lcom/example/mvvm/sp/UserSpHelper;", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final UserSpHelper newHelper() {
            return new UserSpHelper(null, 1, 0 == true ? 1 : 0);
        }
    }

    public UserSpHelper() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserSpHelper(@NotNull String filename) {
        super(filename);
        Intrinsics.checkNotNullParameter(filename, "filename");
        this.gSON = LazyKt.lazy(new Function0() { // from class: ill1LI1l.IL1Iii
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UserSpHelper.gSON_delegate$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final I1I gSON_delegate$lambda$0() {
        return new I1I();
    }

    private final I1I getGSON() {
        return (I1I) this.gSON.getValue();
    }

    public final void clearUserInfo() {
        removeOf(KEY_USER_INFO);
    }

    @Nullable
    public final UserBean getUserInfo() {
        String str = (String) getValue(KEY_USER_INFO, "");
        if (str.length() == 0) {
            return null;
        }
        return (UserBean) getGSON().m6853Ll1(str, UserBean.class);
    }

    public final boolean isLogin() {
        return ((CharSequence) getValue(KEY_USER_INFO, "")).length() > 0;
    }

    public final void saveUserInfo(@NotNull UserBean userBean) {
        Intrinsics.checkNotNullParameter(userBean, "userBean");
        setValue(KEY_USER_INFO, getGSON().I11li1(userBean));
    }

    public /* synthetic */ UserSpHelper(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "CustomSP" : str);
    }
}
