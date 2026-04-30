package com.novelah.page.read;

import android.graphics.Color;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\bJ\u0006\u0010\r\u001a\u00020\bJ\u0006\u0010\u000e\u001a\u00020\bJ\u0006\u0010\u000f\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\bJ\u0006\u0010\u0011\u001a\u00020\bJ\u0006\u0010\u0012\u001a\u00020\bJ\u0006\u0010\u0013\u001a\u00020\bJ\u0006\u0010\u0014\u001a\u00020\bJ\u0006\u0010\u0015\u001a\u00020\bJ\u0006\u0010\u0016\u001a\u00020\bJ\u0006\u0010\u0017\u001a\u00020\bJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\bJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\bJ\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005J\u0006\u0010!\u001a\u00020\u001fJ\u0006\u0010\"\u001a\u00020\u001fJ\u0006\u0010#\u001a\u00020\bJ\u000e\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\bJ\u0006\u0010&\u001a\u00020\bJ\u000e\u0010'\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\bJ\u0006\u0010(\u001a\u00020\bJ\u000e\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\bR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/novelah/page/read/ReadSettingUtil;", "", "<init>", "()V", "isDay", "", "Ljava/lang/Boolean;", "fontSize", "", "Ljava/lang/Integer;", "lineSpace", "textColorId", "bgColorId", "bgBalanceViewColorId", "getBalanceViewBgDrawable", "bgDrawableId", "endChangeDrawableId", "endChangeIconId", "endChangeTextColorId", "endDrawableId", "endLineColorId", "endMoreBookTextColorId", "endMoreBookIconId", "lineMultiplier", "indent", "", "intent", "paragraphSize", "", "textLetterSpacing", "setThemeStyle", "", "b", "setDayStyle", "setNightStyle", "getFontSize", "setFontSize", "size", "getLineSpace", "setLineSpace", "getBrightProgress", "setBrightProgress", "progress", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadSettingUtil {
    private static Integer fontSize;
    private static Boolean isDay;
    public static final ReadSettingUtil INSTANCE = new ReadSettingUtil();
    private static int lineSpace = 7;

    public final int intent() {
        return 2;
    }

    public final int lineMultiplier() {
        return 2;
    }

    public final float paragraphSize() {
        return 1.7f;
    }

    public final void setDayStyle() {
        setThemeStyle(true);
    }

    public final void setNightStyle() {
        setThemeStyle(false);
    }

    public final int textLetterSpacing() {
        return 0;
    }

    public final int getBrightProgress() {
        return MMKVUtils.INSTANCE.getInt(MainConstant.Setting_Bright_Progress, 0);
    }

    public final int getFontSize() {
        Integer numValueOf = Integer.valueOf(MMKVUtils.INSTANCE.getInt("font_size", 20));
        fontSize = numValueOf;
        Intrinsics.checkNotNull(numValueOf);
        return numValueOf.intValue();
    }

    public final int getLineSpace() {
        int i = MMKVUtils.INSTANCE.getInt(MainConstant.Setting_Line_Space, 7);
        lineSpace = i;
        return i;
    }

    public final String indent() {
        String strM7906IL = I11IIi.m7906IL(I11IIi.I1I(" "), 2);
        Intrinsics.checkNotNullExpressionValue(strM7906IL, "repeat(...)");
        return strM7906IL;
    }

    public final boolean isDay() {
        Boolean bool = isDay;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(MMKVUtils.INSTANCE.getBoolean(MainConstant.Setting_Day_Style, true));
        isDay = boolValueOf;
        Intrinsics.checkNotNull(boolValueOf);
        return boolValueOf.booleanValue();
    }

    public final void setBrightProgress(int progress) {
        MMKVUtils.INSTANCE.putInt(MainConstant.Setting_Bright_Progress, progress);
    }

    public final void setLineSpace(int size) {
        lineSpace = size;
        MMKVUtils.INSTANCE.putInt(MainConstant.Setting_Line_Space, size);
    }

    public final void setThemeStyle(boolean b) {
        MMKVUtils.INSTANCE.putBoolean(MainConstant.Setting_Day_Style, b);
        isDay = Boolean.valueOf(b);
    }

    private ReadSettingUtil() {
    }

    public final int bgBalanceViewColorId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return Color.parseColor("#f6f6f6");
                }
                return Color.parseColor("#E5F2E1");
            }
            return Color.parseColor("#FFF8E6");
        }
        return Color.parseColor("#222222");
    }

    public final int bgColorId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return Color.parseColor("#f6f6f6");
                }
                return Color.parseColor("#E5F2E1");
            }
            return Color.parseColor("#FFF8E6");
        }
        return Color.parseColor("#222222");
    }

    public final int bgDrawableId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return R$drawable.shape_11_bg;
                }
                return R$drawable.shape_11_green_bg;
            }
            return R$drawable.shape_11_yellow_bg;
        }
        return R$drawable.shape_11_night_bg;
    }

    public final int endChangeDrawableId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return R$drawable.shape_bottom_round_dialog_bg;
                }
                return R$drawable.shape_bottom_round_dialog_green_bg;
            }
            return R$drawable.shape_bottom_round_dialog_yellow_bg;
        }
        return R$drawable.shape_bottom_round_dialog_night_bg;
    }

    public final int endChangeIconId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return R$drawable.icon_book_refresh;
                }
                return R$drawable.icon_book_refresh_green;
            }
            return R$drawable.icon_book_refresh_yellow;
        }
        return R$drawable.icon_book_refresh_night;
    }

    public final int endChangeTextColorId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return Color.parseColor("#C87635");
                }
                return Color.parseColor("#525A4F");
            }
            return Color.parseColor("#C87635");
        }
        return Color.parseColor("#868179");
    }

    public final int endDrawableId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return R$drawable.icon_end;
                }
                return R$drawable.icon_end_green;
            }
            return R$drawable.icon_end_yellow;
        }
        return R$drawable.icon_end_night;
    }

    public final int endLineColorId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return Color.parseColor("#e9e5db");
                }
                return Color.parseColor("#D2E7CB");
            }
            return Color.parseColor("#EBE5D6");
        }
        return Color.parseColor("#333333");
    }

    public final int endMoreBookIconId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return R$drawable.ic_free_ad_more;
                }
                return R$drawable.icon_green_more;
            }
            return R$drawable.icon_yellow_more;
        }
        return R$drawable.ic_green_more_night;
    }

    public final int endMoreBookTextColorId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return Color.parseColor("#FF6C1C");
                }
                return Color.parseColor("#828776");
            }
            return Color.parseColor("#827356");
        }
        return Color.parseColor("#be4909");
    }

    public final int getBalanceViewBgDrawable() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return R$drawable.bg_balance_low;
                }
                return R$drawable.bg_balance_low_green;
            }
            return R$drawable.bg_balance_low_yellow;
        }
        return R$drawable.bg_balance_low_h;
    }

    public final void setFontSize(int size) {
        fontSize = Integer.valueOf(size);
        MMKVUtils.INSTANCE.putInt("font_size", size);
    }

    public final int textColorId() {
        if (isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i != 1) {
                if (i != 2) {
                    return Color.parseColor("#313031");
                }
                return Color.parseColor("#223212");
            }
            return Color.parseColor("#322B1B");
        }
        return Color.parseColor("#7f7f7f");
    }
}
