package com.bytedance.sdk.openadsdk.mediation.gq.gq;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK;
import com.bytedance.sdk.openadsdk.mediation.pFY.ax;
import com.bytedance.sdk.openadsdk.mediation.pFY.cHk;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb {
    private final Map<String, Integer> gb = new HashMap();
    private final Map<String, Integer> pFY = new HashMap();

    public void gb(String str, String str2, int i) {
        this.gb.put(str + "_" + str2, Integer.valueOf(i));
    }

    public void pFY(String str, String str2, int i) {
        this.pFY.put(str + "_" + str2, Integer.valueOf(i));
    }

    public int gb(String str, String str2) {
        Integer num = this.gb.get(str + "_" + str2);
        if (num != null) {
            return num.intValue();
        }
        return 1800000;
    }

    public int pFY(String str, String str2) {
        Integer num = this.pFY.get(str + "_" + str2);
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public int gb(jK jKVar, ax axVar, ax axVar2, String str) {
        if (jKVar == null || jKVar.gb == null) {
            return 4;
        }
        String strKf = axVar2 != null ? axVar2.kf() : "";
        String strBPf = jKVar.gb.BPf();
        String strLw = jKVar.gb.lw();
        PAGMBaseAd.AdIsReadyStatus adIsReadyStatusJtD = jKVar.gb.jtD();
        if (adIsReadyStatusJtD == PAGMBaseAd.AdIsReadyStatus.ADN_NO_READY_API) {
            if (jKVar.gb.kf()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-" + str + ": The advertisement has been show ---:" + strBPf + ", adslotid:" + strLw);
                return 7;
            }
            if (gb(strKf, jKVar.gb)) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-" + str + ": The advertisement has expired (M configuration) ---:" + strBPf + ", adslotid:" + strLw);
                return 2;
            }
            if (!gb(axVar, axVar2, jKVar.gb)) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-" + str + ": adslot does not meet ---:" + strBPf + ", adslotid:" + strLw);
                return 6;
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-" + str + ": successful reuse: ---" + strBPf + ", adslotid:" + strLw);
            return -1;
        }
        if (jKVar.gb.kf()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-" + str + ": The advertisement has been show ---:" + strBPf + ", adslotid:" + strLw);
            return 7;
        }
        if (adIsReadyStatusJtD == PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-" + str + ": isready is false ---:" + strBPf + ", adslotid:" + strLw);
            return 5;
        }
        if (!gb(axVar, axVar2, jKVar.gb)) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-" + str + ": adslot does not meet ---:" + strBPf + ", adslotid:" + strLw);
            return 6;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-" + str + ": successful reuse: ---" + strBPf + ", adslotid:" + strLw);
        return -1;
    }

    public final boolean gb(String str, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        if (axVar == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Advertising has been Destroy, deemed to expire ------");
            return true;
        }
        boolean z = SystemClock.elapsedRealtime() > axVar.YM() + ((long) gb(str, axVar.lw()));
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Use the expiration time of the configuration to judge ----------");
        return z;
    }

    public static boolean gb(ax axVar, ax axVar2, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3) {
        if (axVar != null && axVar2 != null) {
            if (axVar.rpe() != axVar2.rpe()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- orientation, a1: " + axVar.rpe() + ", a2: " + axVar2.rpe());
                return false;
            }
            cHk chkRct = axVar.Rct();
            cHk chkRct2 = axVar2.Rct();
            if (chkRct != null || chkRct2 != null) {
                if (chkRct != null && chkRct2 != null) {
                    if (chkRct.pFY() != chkRct2.pFY()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- isMuted, a1: " + chkRct.pFY() + ", a2: " + chkRct2.pFY());
                        return false;
                    }
                } else {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- options=null, a1: " + chkRct + ", a2: " + chkRct2);
                    return false;
                }
            }
            if (axVar.Is() != axVar2.Is()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- bannerSize, a1: " + axVar.Is() + ", a2: " + axVar2.Is());
                return false;
            }
            if (axVar.fw() != axVar2.fw()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- ImgWidth, a1: " + axVar.fw() + ", a2: " + axVar2.fw());
                return false;
            }
            if (axVar.BPf() != axVar2.BPf()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- ImgHeight, a1: " + axVar.BPf() + ", a2: " + axVar2.BPf());
                return false;
            }
            if (axVar3 != null && PAGMConst.ADN_NAME_PANGLE.equals(axVar3.BPf())) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-pangle compliance judgment enter");
                if (axVar3.cP() == 3 && axVar.Ofk() != axVar2.Ofk()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- pangle splashButtonType, a1: " + axVar.Ofk() + ", a2: " + axVar2.Ofk());
                    return false;
                }
                if (axVar.id() != axVar2.id()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- pangle downloadDialogType, a1: " + axVar.id() + ", a2: " + axVar2.id());
                    return false;
                }
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-pangle compatible judgment OK, adslot compatibility");
            }
            if (axVar.ED() != null && axVar2.ED() != null) {
                if (!axVar.ED().equals(axVar2.ED())) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- rewardName, a1: " + axVar.ED() + ", a2: " + axVar2.ED());
                    return false;
                }
            } else if (axVar.ED() != null || axVar2.ED() != null) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- rewardName=null, a1: " + axVar.ED() + ", a2: " + axVar2.ED());
                return false;
            }
            if (axVar.bwT() != axVar2.bwT()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- rewardAmount, a1: " + axVar.bwT() + ", a2: " + axVar2.bwT());
                return false;
            }
            if (axVar.lK() != null && axVar2.lK() != null) {
                if (!axVar.lK().equals(axVar2.lK())) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- reward, userId, a1: " + axVar.lK() + ", a2: " + axVar2.lK());
                    return false;
                }
            } else if (axVar.lK() != null || axVar2.lK() != null) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- reward, userId=null, a1: " + axVar.lK() + ", a2: " + axVar2.lK());
                return false;
            }
            if (axVar.lw() != null && axVar2.lw() != null) {
                if (gb(axVar.lw(), axVar2.lw())) {
                    return true;
                }
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- customData, a1: " + axVar.lw().toString() + ", a2: " + axVar2.lw().toString());
                return false;
            }
            if (axVar.lw() == null && axVar2.lw() == null) {
                return true;
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- customData=null, a1: " + axVar.lw() + ", a2: " + axVar2.lw());
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- adSlot = null, a1: " + axVar + ", a2: " + axVar2);
        return false;
    }

    public static boolean gb(Map<String, String> map, Map<String, String> map2) {
        if (map == null && map2 == null) {
            return true;
        }
        if (map == null || map2 == null || map.size() != map2.size()) {
            return false;
        }
        Set<String> setKeySet = map.keySet();
        if (setKeySet != null) {
            for (String str : setKeySet) {
                if (str != null) {
                    String str2 = map.get(str);
                    String str3 = map2.get(str);
                    if (str2 != null || str3 != null) {
                        if (!TextUtils.equals(str2, str3)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
