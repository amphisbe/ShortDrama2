package com.novelah.net.response;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class SignInListResponse implements Serializable {
    private static final long serialVersionUID = 1;
    public String balanceGold;
    public List<Banner> bannerItem;
    public int continuousCumulateDays;
    public String goldToday;
    public String signExplain;
    public String signGoldStr;
    public List<String> signIn;
    public List<String> signInList;
    public List<Type> signInNew;
    public int signInToday;
    public int tips;
    public String tomorrowReward;

    public class IL1Iii extends iiLIL.IL1Iii<List<SignInListResponse>> {
    }

    public class Type implements Serializable {
        public int day;
        public String type;

        public Type() {
        }
    }

    public static long getSerialVersionUID() {
        return 1L;
    }

    public static SignInListResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (SignInListResponse) new I1I().m6853Ll1(str, SignInListResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<SignInListResponse> getclazz2(String str) {
        if (str == null) {
            return null;
        }
        try {
            I1I i1i = new I1I();
            new ArrayList();
            return (List) i1i.m6856lIiI(str, new IL1Iii().getType());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Type getclazz3(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (Type) new I1I().m6853Ll1(str, Type.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public int getContinuousCumulateDays() {
        return this.continuousCumulateDays;
    }

    public String getGoldToday() {
        return this.goldToday;
    }

    public List<String> getSignInList() {
        return this.signInList;
    }

    public int getSignInToday() {
        return this.signInToday;
    }
}
