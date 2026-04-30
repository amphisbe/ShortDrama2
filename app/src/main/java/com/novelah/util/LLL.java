package com.novelah.util;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.widget.L1l;
import com.novelah.widget.l1IIi1;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class LLL {
    public static void I1I(Context context, TextView textView, String str, String str2) {
        textView.setClickable(true);
        textView.setHighlightColor(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Pattern.compile(str2).matcher(spannableString);
        while (matcher.find()) {
            spannableString.setSpan(new L1l(null, context, false), matcher.start(), matcher.end(), 33);
        }
        textView.setText(spannableString);
    }

    public static void IL1Iii(Activity activity, TextView textView, String str, String str2, View.OnClickListener onClickListener) {
        textView.setClickable(true);
        textView.setHighlightColor(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Pattern.compile(str2).matcher(spannableString);
        while (matcher.find()) {
            spannableString.setSpan(new com.novelah.widget.llI(onClickListener, activity, false, ReadSettingUtil.INSTANCE.isDay() ? 2131099875 : 2131099878), matcher.start(), matcher.end(), 33);
        }
        textView.setText(spannableString);
    }

    public static void ILil(Activity activity, TextView textView, String str, String str2, View.OnClickListener onClickListener) {
        textView.setClickable(true);
        textView.setHighlightColor(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Pattern.compile(str2).matcher(spannableString);
        while (matcher.find()) {
            spannableString.setSpan(new com.novelah.widget.llI(onClickListener, activity, false, ReadSettingUtil.INSTANCE.isDay() ? 2131099875 : 2131099878), matcher.start(), matcher.end(), 33);
        }
        textView.setText(spannableString);
    }

    public static void Ilil(Activity activity, TextView textView, String str, String str2, String str3, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        textView.setClickable(true);
        textView.setHighlightColor(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(str);
        Pattern patternCompile = Pattern.compile(str2);
        Pattern patternCompile2 = Pattern.compile(str3);
        Matcher matcher = patternCompile.matcher(spannableString);
        Matcher matcher2 = patternCompile2.matcher(spannableString);
        while (matcher.find()) {
            spannableString.setSpan(new l1IIi1(onClickListener, activity, true), matcher.start(), matcher.end(), 33);
        }
        while (matcher2.find()) {
            spannableString.setSpan(new l1IIi1(onClickListener2, activity, true), matcher2.start(), matcher2.end(), 33);
        }
        textView.setText(spannableString);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m8530IL(TextView textView, ClickableSpan clickableSpan, String str, String str2) {
        textView.setClickable(true);
        textView.setHighlightColor(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Pattern.compile(str2).matcher(spannableString);
        while (matcher.find()) {
            spannableString.setSpan(clickableSpan, matcher.start(), matcher.end(), 33);
        }
        textView.setText(spannableString);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m8531iILLL1(Activity activity, TextView textView, String str, String str2, int i, View.OnClickListener onClickListener) {
        textView.setClickable(true);
        textView.setHighlightColor(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Pattern.compile(str2).matcher(spannableString);
        while (matcher.find()) {
            spannableString.setSpan(new com.novelah.widget.llI(onClickListener, activity, true, i), matcher.start(), matcher.end(), 33);
        }
        textView.setText(spannableString);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m8532lLi1LL(Activity activity, TextView textView, String str, String str2, String str3, int i, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        textView.setClickable(true);
        textView.setHighlightColor(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(str);
        Pattern patternCompile = Pattern.compile(str2);
        Pattern patternCompile2 = Pattern.compile(str3);
        Matcher matcher = patternCompile.matcher(spannableString);
        Matcher matcher2 = patternCompile2.matcher(spannableString);
        while (matcher.find()) {
            spannableString.setSpan(new com.novelah.widget.llI(onClickListener, activity, true, i), matcher.start(), matcher.end(), 33);
        }
        while (matcher2.find()) {
            spannableString.setSpan(new com.novelah.widget.llI(onClickListener2, activity, true, i), matcher2.start(), matcher2.end(), 33);
        }
        textView.setText(spannableString);
    }
}
