package com.lzx.starrysky.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR/\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR+\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR/\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\f\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R/\u0010 \u001a\u0004\u0018\u00010\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\f\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R/\u0010$\u001a\u0004\u0018\u00010\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\f\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012¨\u0006("}, d2 = {"Lcom/lzx/starrysky/utils/StarrySkyConstant;", "Lcom/lzx/starrysky/utils/KtPreferences;", "<init>", "()V", "<set-?>", "", "KEY_CACHE_SWITCH", "getKEY_CACHE_SWITCH", "()Z", "setKEY_CACHE_SWITCH", "(Z)V", "KEY_CACHE_SWITCH$delegate", "Lkotlin/properties/ReadWriteProperty;", "", "KEY_REPEAT_MODE", "getKEY_REPEAT_MODE", "()Ljava/lang/String;", "setKEY_REPEAT_MODE", "(Ljava/lang/String;)V", "KEY_REPEAT_MODE$delegate", "keyEffectSwitch", "getKeyEffectSwitch", "setKeyEffectSwitch", "keyEffectSwitch$delegate", "keySaveEffectConfig", "getKeySaveEffectConfig", "setKeySaveEffectConfig", "keySaveEffectConfig$delegate", "keyEqualizerSetting", "getKeyEqualizerSetting", "setKeyEqualizerSetting", "keyEqualizerSetting$delegate", "keyBassBoostSetting", "getKeyBassBoostSetting", "setKeyBassBoostSetting", "keyBassBoostSetting$delegate", "keyVirtualizerSetting", "getKeyVirtualizerSetting", "setKeyVirtualizerSetting", "keyVirtualizerSetting$delegate", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StarrySkyConstant extends KtPreferences {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(StarrySkyConstant.class, "KEY_CACHE_SWITCH", "getKEY_CACHE_SWITCH()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(StarrySkyConstant.class, "KEY_REPEAT_MODE", "getKEY_REPEAT_MODE()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(StarrySkyConstant.class, "keyEffectSwitch", "getKeyEffectSwitch()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(StarrySkyConstant.class, "keySaveEffectConfig", "getKeySaveEffectConfig()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(StarrySkyConstant.class, "keyEqualizerSetting", "getKeyEqualizerSetting()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(StarrySkyConstant.class, "keyBassBoostSetting", "getKeyBassBoostSetting()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(StarrySkyConstant.class, "keyVirtualizerSetting", "getKeyVirtualizerSetting()Ljava/lang/String;", 0))};

    @NotNull
    public static final StarrySkyConstant INSTANCE;

    /* JADX INFO: renamed from: KEY_CACHE_SWITCH$delegate, reason: from kotlin metadata */
    @NotNull
    private static final ReadWriteProperty KEY_CACHE_SWITCH;

    /* JADX INFO: renamed from: KEY_REPEAT_MODE$delegate, reason: from kotlin metadata */
    @NotNull
    private static final ReadWriteProperty KEY_REPEAT_MODE;

    /* JADX INFO: renamed from: keyBassBoostSetting$delegate, reason: from kotlin metadata */
    @NotNull
    private static final ReadWriteProperty keyBassBoostSetting;

    /* JADX INFO: renamed from: keyEffectSwitch$delegate, reason: from kotlin metadata */
    @NotNull
    private static final ReadWriteProperty keyEffectSwitch;

    /* JADX INFO: renamed from: keyEqualizerSetting$delegate, reason: from kotlin metadata */
    @NotNull
    private static final ReadWriteProperty keyEqualizerSetting;

    /* JADX INFO: renamed from: keySaveEffectConfig$delegate, reason: from kotlin metadata */
    @NotNull
    private static final ReadWriteProperty keySaveEffectConfig;

    /* JADX INFO: renamed from: keyVirtualizerSetting$delegate, reason: from kotlin metadata */
    @NotNull
    private static final ReadWriteProperty keyVirtualizerSetting;

    static {
        StarrySkyConstant starrySkyConstant = new StarrySkyConstant();
        INSTANCE = starrySkyConstant;
        KEY_CACHE_SWITCH = KtPreferences.booleanPref$default(starrySkyConstant, false, false, 3, null);
        KEY_REPEAT_MODE = KtPreferences.stringPref$default(starrySkyConstant, null, false, 3, null);
        keyEffectSwitch = KtPreferences.booleanPref$default(starrySkyConstant, false, false, 3, null);
        keySaveEffectConfig = KtPreferences.booleanPref$default(starrySkyConstant, false, false, 3, null);
        keyEqualizerSetting = KtPreferences.stringPref$default(starrySkyConstant, null, false, 3, null);
        keyBassBoostSetting = KtPreferences.stringPref$default(starrySkyConstant, null, false, 3, null);
        keyVirtualizerSetting = KtPreferences.stringPref$default(starrySkyConstant, null, false, 3, null);
    }

    public final boolean getKEY_CACHE_SWITCH() {
        return ((Boolean) KEY_CACHE_SWITCH.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    @Nullable
    public final String getKEY_REPEAT_MODE() {
        return (String) KEY_REPEAT_MODE.getValue(this, $$delegatedProperties[1]);
    }

    @Nullable
    public final String getKeyBassBoostSetting() {
        return (String) keyBassBoostSetting.getValue(this, $$delegatedProperties[5]);
    }

    public final boolean getKeyEffectSwitch() {
        return ((Boolean) keyEffectSwitch.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    @Nullable
    public final String getKeyEqualizerSetting() {
        return (String) keyEqualizerSetting.getValue(this, $$delegatedProperties[4]);
    }

    public final boolean getKeySaveEffectConfig() {
        return ((Boolean) keySaveEffectConfig.getValue(this, $$delegatedProperties[3])).booleanValue();
    }

    @Nullable
    public final String getKeyVirtualizerSetting() {
        return (String) keyVirtualizerSetting.getValue(this, $$delegatedProperties[6]);
    }

    public final void setKEY_CACHE_SWITCH(boolean z) {
        KEY_CACHE_SWITCH.setValue(this, $$delegatedProperties[0], Boolean.valueOf(z));
    }

    public final void setKEY_REPEAT_MODE(@Nullable String str) {
        KEY_REPEAT_MODE.setValue(this, $$delegatedProperties[1], str);
    }

    public final void setKeyBassBoostSetting(@Nullable String str) {
        keyBassBoostSetting.setValue(this, $$delegatedProperties[5], str);
    }

    public final void setKeyEffectSwitch(boolean z) {
        keyEffectSwitch.setValue(this, $$delegatedProperties[2], Boolean.valueOf(z));
    }

    public final void setKeyEqualizerSetting(@Nullable String str) {
        keyEqualizerSetting.setValue(this, $$delegatedProperties[4], str);
    }

    public final void setKeySaveEffectConfig(boolean z) {
        keySaveEffectConfig.setValue(this, $$delegatedProperties[3], Boolean.valueOf(z));
    }

    public final void setKeyVirtualizerSetting(@Nullable String str) {
        keyVirtualizerSetting.setValue(this, $$delegatedProperties[6], str);
    }

    private StarrySkyConstant() {
    }
}
