package p034Il;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import io.adjoe.sdk.R$id;
import io.adjoe.sdk.R$layout;
import io.adjoe.sdk.internal.p2;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: renamed from: I丨l.丨丨丨1丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C12181 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final C12181 f21982IL1Iii = new C12181();

    public static final void I1I(Context context, p2 viewRewardNotification) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewRewardNotification, "viewRewardNotification");
        C12181 c12181 = f21982IL1Iii;
        try {
            Bitmap bitmapILil = llliI.ILil(context, viewRewardNotification.f15989IL);
            Bitmap bitmapILil2 = llliI.ILil(context, context.getPackageName());
            if (bitmapILil != null && bitmapILil2 != null) {
                View viewInflate = LayoutInflater.from(context).inflate(R$layout.adjoe_sdk_reward_toast, (ViewGroup) null);
                try {
                    viewInflate.getBackground().setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_ATOP);
                } catch (Exception e) {
                    iIlL1.m1231il("Toaster", "Could not parse color #FFFFFF", e);
                }
                ImageView imageView = (ImageView) viewInflate.findViewById(R$id.publisher_icon_view);
                RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(context.getResources(), bitmapILil2);
                roundedBitmapDrawableCreate.setCircular(true);
                imageView.setImageDrawable(roundedBitmapDrawableCreate);
                ImageView imageView2 = (ImageView) viewInflate.findViewById(R$id.partner_icon_view);
                RoundedBitmapDrawable roundedBitmapDrawableCreate2 = RoundedBitmapDrawableFactory.create(context.getResources(), bitmapILil);
                roundedBitmapDrawableCreate2.setCircular(true);
                imageView2.setImageDrawable(roundedBitmapDrawableCreate2);
                TextView textView = (TextView) viewInflate.findViewById(R$id.reward_amount_view);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.getDefault(), "+%s", Arrays.copyOf(new Object[]{viewRewardNotification.f30653ILil}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                ((TextView) viewInflate.findViewById(R$id.currency_view)).setText(viewRewardNotification.f30652IL1Iii);
                c12181.ILil(context, viewInflate);
            }
        } catch (Exception e2) {
            iIlL1.m1230lLi1LL("Pokemon", e2);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final void m1247IL(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "$context");
        try {
            Toast toast = new Toast(context.getApplicationContext());
            toast.setView(view);
            toast.setGravity(49, 0, 0);
            toast.setDuration(1);
            toast.show();
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
    }

    public final void ILil(final Context context, final View view) {
        new Handler(context.getMainLooper()).post(new Runnable() { // from class: I丨l.丨l丨
            @Override // java.lang.Runnable
            public final void run() {
                C12181.m1247IL(context, view);
            }
        });
    }
}
