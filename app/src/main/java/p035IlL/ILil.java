package p035IlL;

import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.util.oldSetting.Setting;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ILil {
    public static boolean IL1Iii() {
        return MMKVUtils.INSTANCE.containsKey(MainConstant.Setting_Day_Style);
    }

    public static void ILil() {
        if (IL1Iii()) {
            return;
        }
        Setting setting = (Setting) IL1Iii.ILil(MainConstant.FILE_NAME_SETTING);
        if (setting == null) {
            ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
            readSettingUtil.setDayStyle();
            readSettingUtil.setBrightProgress(0);
            readSettingUtil.setFontSize(MMKVUtils.INSTANCE.getInt("readSizeKey", 20));
            return;
        }
        ReadSettingUtil readSettingUtil2 = ReadSettingUtil.INSTANCE;
        readSettingUtil2.setThemeStyle(setting.dayStyle);
        List<Object> list = setting.readStyles;
        if (list != null && !list.isEmpty()) {
            IL1Iii.IL1Iii(setting.readStyles.get(0));
            throw null;
        }
        readSettingUtil2.setBrightProgress(0);
        readSettingUtil2.setFontSize(20);
    }
}
