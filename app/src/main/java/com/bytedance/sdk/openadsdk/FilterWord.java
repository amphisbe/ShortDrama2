package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class FilterWord {
    private boolean ax;
    private String gb;
    private List<FilterWord> gq;
    private String pFY;

    public FilterWord(String str, String str2) {
        this.gb = str;
        this.pFY = str2;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.gq == null) {
            this.gq = new ArrayList();
        }
        this.gq.add(filterWord);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof FilterWord)) {
            return false;
        }
        FilterWord filterWord = (FilterWord) obj;
        return filterWord.getId().equals(getId()) && filterWord.getName().equals(getName());
    }

    public String getId() {
        return this.gb;
    }

    public boolean getIsSelected() {
        return this.ax;
    }

    public String getName() {
        return this.pFY;
    }

    public List<FilterWord> getOptions() {
        return this.gq;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.gq;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.gb) || TextUtils.isEmpty(this.pFY)) ? false : true;
    }

    public void setId(String str) {
        this.gb = str;
    }

    public void setIsSelected(boolean z) {
        this.ax = z;
    }

    public void setName(String str) {
        this.pFY = str;
    }

    public FilterWord() {
    }
}
