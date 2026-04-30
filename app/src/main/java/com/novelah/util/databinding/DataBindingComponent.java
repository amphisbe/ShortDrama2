package com.novelah.util.databinding;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.TypedValue;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import com.novelah.util.databinding.DataBindingComponent;
import com.smartdigimkt.n8.g;
import com.tapjoy.TJAdUnitConstants;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@BindingMethods({@BindingMethod(attribute = "android:enabled", method = TJAdUnitConstants.String.ENABLED, type = View.class), @BindingMethod(attribute = "android:selected", method = "selected", type = View.class), @BindingMethod(attribute = "android:activated", method = "activated", type = View.class)})
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007J0\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0007J0\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0007J\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\rH\u0007J\u001a\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00162\b\b\u0001\u0010\u0015\u001a\u00020\rH\u0007J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u001a\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0007J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u001a\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0007J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\rH\u0007J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\rH\u0007J\u001a\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0007J\u001a\u0010 \u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0007J\u001a\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0007J\u001a\u0010$\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010&H\u0007J\u001a\u0010'\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010(\u001a\u00020\u0019H\u0007J\u001a\u0010)\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020\u0019H\u0007J$\u0010+\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010-H\u0007J3\u0010+\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010-2\b\u00101\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0002\u00103J3\u0010+\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u0001042\b\u00100\u001a\u0004\u0018\u00010-2\b\u00101\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0002\u00105J$\u00106\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u00107\u001a\u0002042\n\b\u0002\u00108\u001a\u0004\u0018\u00010-H\u0007J&\u00106\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u00010-2\n\b\u0002\u00108\u001a\u0004\u0018\u00010-H\u0007J$\u00109\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010:\u001a\u0002042\n\b\u0002\u00108\u001a\u0004\u0018\u00010-H\u0007J&\u00109\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010:\u001a\u0004\u0018\u00010-2\n\b\u0002\u00108\u001a\u0004\u0018\u00010-H\u0007J\u0018\u0010;\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u0019H\u0007J\u0018\u0010=\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\rH\u0007J\u0018\u0010=\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010,\u001a\u000204H\u0007J\u0018\u0010=\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020/H\u0007J\u0018\u0010=\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020>H\u0007J\u001a\u0010?\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010-H\u0007J\u0018\u0010B\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010C\u001a\u00020DH\u0007¨\u0006F"}, d2 = {"Lcom/novelah/util/databinding/DataBindingComponent;", "", "<init>", "()V", "setPaddingHorizontal", "", "v", "Landroid/view/View;", "start", "end", "setImageDrawable", "Landroid/widget/TextView;", "leftDrawable", "", "topDrawable", "rightDrawable", "bottomDrawable", "setImageDrawableRelative", "startDrawable", "endDrawable", "setBackgroundRes", "drawableId", "Landroid/widget/ImageView;", "setVisibleOrInvisible", "isVisible", "", "setVisibleOrGone", "setElevation", "dp", "Landroidx/cardview/widget/CardView;", "setEnabled", "enable", "setSelected", "selected", "setActivated", "activated", "setThrottleClickListener", "onClickListener", "Landroid/view/View$OnClickListener;", "hit", "throttle", "finishActivity", TJAdUnitConstants.String.ENABLED, "formatCNY", "number", "", "unit", "", "prefix", "roundingMode", "Ljava/math/RoundingMode;", "(Landroid/widget/TextView;Ljava/lang/Double;Ljava/lang/String;Ljava/math/RoundingMode;)V", "", "(Landroid/widget/TextView;Ljava/lang/Long;Ljava/lang/String;Ljava/math/RoundingMode;)V", "setDateFromMillis", "milli", "format", "setDateFromSecond", "second", "setDel", "isAdd", "setTextOfNumber", "", "setUrl", "Landroid/webkit/WebView;", "url", "setOnBindListener", "listener", "Lcom/novelah/util/databinding/DataBindingComponent$OnBindListener;", "OnBindListener", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataBindingComponent {

    @NotNull
    public static final DataBindingComponent INSTANCE = new DataBindingComponent();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/novelah/util/databinding/DataBindingComponent$OnBindListener;", "", "onBind", "", "v", "Landroid/view/View;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnBindListener {
        void onBind(@NotNull View v);
    }

    @BindingAdapter(requireAll = false, value = {"rmb", "rmbUnit"})
    @JvmStatic
    public static final void formatCNY(@NotNull TextView v, @Nullable String number, @Nullable String unit) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (number == null || number.length() == 0 || !StringsKt.contentEquals(v.getText(), number)) {
            return;
        }
        if (unit == null) {
            unit = "¥";
        }
        String str = String.format(number, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = unit + str;
        if (Intrinsics.areEqual(str2, v.getText().toString())) {
            return;
        }
        v.setText(str2);
    }

    @BindingAdapter(requireAll = false, value = {"dateMilli", "dateFormat"})
    @JvmStatic
    public static final void setDateFromMillis(@NotNull TextView v, long milli, @Nullable String format) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (milli < 0) {
            v.setText("");
            return;
        }
        if (format == null || StringsKt.isBlank(format)) {
            format = g.b;
        }
        String str = new SimpleDateFormat(format, Locale.CHINA).format(new Date(milli));
        if (StringsKt.contentEquals(v.getText(), str)) {
            return;
        }
        v.setText(str);
    }

    public static /* synthetic */ void setDateFromMillis$default(TextView textView, long j, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = g.b;
        }
        setDateFromMillis(textView, j, str);
    }

    @BindingAdapter(requireAll = false, value = {"dateSecond", "dateFormat"})
    @JvmStatic
    public static final void setDateFromSecond(@NotNull TextView v, long second, @Nullable String format) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (second < 0) {
            v.setText("");
            return;
        }
        if (format == null || StringsKt.isBlank(format)) {
            format = g.b;
        }
        String str = new SimpleDateFormat(format, Locale.CHINA).format(new Date(second * ((long) 1000)));
        if (StringsKt.contentEquals(v.getText(), str)) {
            return;
        }
        v.setText(str);
    }

    public static /* synthetic */ void setDateFromSecond$default(TextView textView, long j, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = g.b;
        }
        setDateFromSecond(textView, j, str);
    }

    @BindingAdapter({"android:elevation"})
    @JvmStatic
    public static final void setElevation(@NotNull View v, int dp) {
        Intrinsics.checkNotNullParameter(v, "v");
        ViewCompat.setElevation(v, TypedValue.applyDimension(1, dp, v.getResources().getDisplayMetrics()));
    }

    @BindingAdapter(requireAll = false, value = {"leftDrawable", "topDrawable", "rightDrawable", "bottomDrawable"})
    @JvmStatic
    public static final void setImageDrawable(@NotNull TextView v, int leftDrawable, int topDrawable, int rightDrawable, int bottomDrawable) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setCompoundDrawablesWithIntrinsicBounds(leftDrawable, topDrawable, rightDrawable, bottomDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPaddingHorizontal$lambda$0(View view, View view2, View view3) {
        view2.setPaddingRelative((view != null ? view.getWidth() : 0) + view2.getPaddingStart(), view2.getPaddingTop(), (view3 != null ? view3.getWidth() : 0) + view2.getPaddingEnd(), view2.getPaddingBottom());
    }

    @BindingAdapter({"android:text"})
    @JvmStatic
    public static final void setTextOfNumber(@NotNull TextView v, int number) {
        Intrinsics.checkNotNullParameter(v, "v");
        String strValueOf = String.valueOf(number);
        if (StringsKt.contentEquals(v.getText(), strValueOf)) {
            return;
        }
        v.setText(strValueOf);
    }

    @BindingAdapter({"gone"})
    @JvmStatic
    public static final void setVisibleOrGone(@NotNull View v, boolean isVisible) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setVisibility(isVisible ? 0 : 8);
    }

    @BindingAdapter({"invisible"})
    @JvmStatic
    public static final void setVisibleOrInvisible(@NotNull View v, boolean isVisible) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setVisibility(isVisible ? 0 : 4);
    }

    @BindingAdapter({"finish"})
    @JvmStatic
    public static final void finishActivity(@NotNull View v, boolean enabled) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (enabled) {
            final Activity activity = null;
            for (Context context = v.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                }
            }
            ThrottleClickListenerKt.throttleClick$default(v, 0L, null, new Function1() { // from class: Il1.l丨Li1LL
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DataBindingComponent.finishActivity$lambda$3(activity, (View) obj);
                }
            }, 3, null);
        }
    }

    public static /* synthetic */ void finishActivity$default(View view, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        finishActivity(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit finishActivity$lambda$3(Activity activity, View throttleClick) {
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        Intrinsics.checkNotNull(activity);
        activity.finishAfterTransition();
        return Unit.INSTANCE;
    }

    @BindingAdapter({"hit"})
    @JvmStatic
    public static final void hit(@NotNull View v, boolean throttle) {
        View view;
        Intrinsics.checkNotNullParameter(v, "v");
        Context context = v.getContext();
        while (context instanceof ContextWrapper) {
            if (context instanceof View.OnClickListener) {
                final View.OnClickListener onClickListener = context;
                if (throttle) {
                    view = v;
                    ThrottleClickListenerKt.throttleClick$default(view, 0L, null, new Function1() { // from class: Il1.iI丨LLL1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DataBindingComponent.hit$lambda$2(onClickListener, (View) obj);
                        }
                    }, 3, null);
                } else {
                    view = v;
                    view.setOnClickListener(onClickListener);
                }
            } else {
                view = v;
            }
            context = ((ContextWrapper) context).getBaseContext();
            v = view;
        }
    }

    public static /* synthetic */ void hit$default(View view, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        hit(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hit$lambda$2(View.OnClickListener onClickListener, View throttleClick) {
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        onClickListener.onClick(throttleClick);
        return Unit.INSTANCE;
    }

    @BindingAdapter({"activated"})
    @JvmStatic
    public static final void setActivated(@NotNull View v, @Nullable Object activated) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setActivated(activated != null);
    }

    @BindingAdapter({"android:background"})
    @JvmStatic
    public static final void setBackgroundRes(@NotNull View v, int drawableId) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (drawableId > -1) {
            v.setBackgroundResource(drawableId);
        } else {
            v.setBackground(null);
        }
    }

    @BindingAdapter({"del"})
    @JvmStatic
    public static final void setDel(@NotNull TextView v, boolean isAdd) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (isAdd) {
            v.getPaint().setFlags(17);
        }
    }

    @BindingAdapter({"android:enabled"})
    @JvmStatic
    public static final void setEnabled(@NotNull View v, @Nullable Object enable) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setEnabled(enable != null);
    }

    @BindingAdapter({"android:src"})
    @JvmStatic
    public static final void setImageDrawable(@NotNull ImageView v, @DrawableRes int drawableId) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (drawableId > -1) {
            v.setImageResource(drawableId);
        } else {
            v.setImageDrawable(null);
        }
    }

    @BindingAdapter(requireAll = false, value = {"startDrawable", "topDrawable", "endDrawable", "bottomDrawable"})
    @JvmStatic
    public static final void setImageDrawableRelative(@NotNull TextView v, int startDrawable, int topDrawable, int endDrawable, int bottomDrawable) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setCompoundDrawablesRelativeWithIntrinsicBounds(startDrawable, topDrawable, endDrawable, bottomDrawable);
    }

    @BindingAdapter({"onBind"})
    @JvmStatic
    public static final void setOnBindListener(@NotNull View v, @NotNull OnBindListener listener) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.onBind(v);
    }

    @BindingAdapter(requireAll = false, value = {"paddingStart", "paddingEnd"})
    @JvmStatic
    public static final void setPaddingHorizontal(@NotNull final View v, @Nullable final View start, @Nullable final View end) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.post(new Runnable() { // from class: Il1.I1I
            @Override // java.lang.Runnable
            public final void run() {
                DataBindingComponent.setPaddingHorizontal$lambda$0(start, v, end);
            }
        });
    }

    @BindingAdapter({"selected"})
    @JvmStatic
    public static final void setSelected(@NotNull View v, @Nullable Object selected) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setSelected(selected != null);
    }

    @BindingAdapter({"click"})
    @JvmStatic
    public static final void setThrottleClickListener(@NotNull View v, @Nullable final View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (onClickListener != null) {
            ThrottleClickListenerKt.throttleClick$default(v, 0L, null, new Function1() { // from class: Il1.I丨L
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DataBindingComponent.setThrottleClickListener$lambda$1(onClickListener, (View) obj);
                }
            }, 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setThrottleClickListener$lambda$1(View.OnClickListener onClickListener, View throttleClick) {
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        onClickListener.onClick(throttleClick);
        return Unit.INSTANCE;
    }

    @BindingAdapter({"url"})
    @JvmStatic
    public static final void setUrl(@NotNull WebView v, @Nullable String url) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (url == null || url.length() == 0) {
            return;
        }
        v.loadDataWithBaseURL(null, url, "text/html", "UTF-8", null);
    }

    @BindingAdapter({"gone"})
    @JvmStatic
    public static final void setVisibleOrGone(@NotNull View v, @Nullable Object isVisible) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setVisibility(isVisible != null ? 0 : 8);
    }

    @BindingAdapter({"invisible"})
    @JvmStatic
    public static final void setVisibleOrInvisible(@NotNull View v, @Nullable Object isVisible) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setVisibility(isVisible != null ? 0 : 4);
    }

    private DataBindingComponent() {
    }

    public static /* synthetic */ void setDateFromMillis$default(TextView textView, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = g.b;
        }
        setDateFromMillis(textView, str, str2);
    }

    public static /* synthetic */ void setDateFromSecond$default(TextView textView, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = g.b;
        }
        setDateFromSecond(textView, str, str2);
    }

    @BindingAdapter(requireAll = false, value = {"rmb", "rmbUnit", "roundingMode"})
    @JvmStatic
    public static final void formatCNY(@NotNull TextView v, @Nullable Double number, @Nullable String prefix, @Nullable RoundingMode roundingMode) {
        Intrinsics.checkNotNullParameter(v, "v");
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        if (roundingMode == null) {
            roundingMode = RoundingMode.UP;
        }
        numberFormat.setRoundingMode(roundingMode);
        if (prefix == null) {
            prefix = "¥";
        }
        String str = prefix + numberFormat.format(number != null ? number.doubleValue() : 0.0d);
        if (Intrinsics.areEqual(str, v.getText().toString())) {
            return;
        }
        v.setText(str);
    }

    @BindingAdapter({"android:elevation"})
    @JvmStatic
    public static final void setElevation(@NotNull CardView v, int dp) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setCardElevation(TypedValue.applyDimension(1, dp, v.getResources().getDisplayMetrics()));
    }

    @BindingAdapter({"android:text"})
    @JvmStatic
    public static final void setTextOfNumber(@NotNull TextView v, long number) {
        Intrinsics.checkNotNullParameter(v, "v");
        String strValueOf = String.valueOf(number);
        if (StringsKt.contentEquals(v.getText(), strValueOf)) {
            return;
        }
        v.setText(strValueOf);
    }

    @BindingAdapter({"android:text"})
    @JvmStatic
    public static final void setTextOfNumber(@NotNull TextView v, double number) {
        Intrinsics.checkNotNullParameter(v, "v");
        String strValueOf = String.valueOf(number);
        if (StringsKt.contentEquals(v.getText(), strValueOf)) {
            return;
        }
        v.setText(strValueOf);
    }

    @BindingAdapter(requireAll = false, value = {"dateMilli", "dateFormat"})
    @JvmStatic
    public static final void setDateFromMillis(@NotNull TextView v, @Nullable String milli, @Nullable String format) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(v, "v");
        if (format == null || StringsKt.isBlank(format)) {
            format = g.b;
        }
        if (milli == null || (longOrNull = StringsKt.toLongOrNull(milli)) == null) {
            return;
        }
        long jLongValue = longOrNull.longValue();
        if (jLongValue >= 0 && !StringsKt.isBlank(milli)) {
            String str = new SimpleDateFormat(format, Locale.CHINA).format(new Date(jLongValue));
            if (StringsKt.contentEquals(v.getText(), str)) {
                return;
            }
            v.setText(str);
            return;
        }
        v.setText("");
    }

    @BindingAdapter(requireAll = false, value = {"dateSecond", "dateFormat"})
    @JvmStatic
    public static final void setDateFromSecond(@NotNull TextView v, @Nullable String second, @Nullable String format) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(v, "v");
        if (format == null || StringsKt.isBlank(format)) {
            format = g.b;
        }
        if (second == null || (longOrNull = StringsKt.toLongOrNull(second)) == null) {
            return;
        }
        long jLongValue = longOrNull.longValue();
        if (jLongValue >= 0 && !StringsKt.isBlank(second)) {
            String str = new SimpleDateFormat(format, Locale.CHINA).format(new Date(jLongValue * ((long) 1000)));
            if (StringsKt.contentEquals(v.getText(), str)) {
                return;
            }
            v.setText(str);
            return;
        }
        v.setText("");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.text.Format, java.text.NumberFormat] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Double] */
    @BindingAdapter(requireAll = false, value = {"rmb", "rmbUnit", "roundingMode"})
    @JvmStatic
    public static final void formatCNY(@NotNull TextView v, @Nullable Long number, @Nullable String prefix, @Nullable RoundingMode roundingMode) {
        Intrinsics.checkNotNullParameter(v, "v");
        ?? numberFormat = NumberFormat.getInstance();
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        if (roundingMode == null) {
            roundingMode = RoundingMode.UP;
        }
        numberFormat.setRoundingMode(roundingMode);
        if (prefix == null) {
            prefix = "¥";
        }
        if (number == 0) {
            number = Double.valueOf(0.0d);
        }
        String str = prefix + numberFormat.format(number);
        if (Intrinsics.areEqual(str, v.getText().toString())) {
            return;
        }
        v.setText(str);
    }

    @BindingAdapter({"android:text"})
    @JvmStatic
    public static final void setTextOfNumber(@NotNull TextView v, float number) {
        Intrinsics.checkNotNullParameter(v, "v");
        String strValueOf = String.valueOf(number);
        if (StringsKt.contentEquals(v.getText(), strValueOf)) {
            return;
        }
        v.setText(strValueOf);
    }
}
