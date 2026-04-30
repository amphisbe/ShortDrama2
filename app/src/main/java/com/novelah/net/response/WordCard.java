package com.novelah.net.response;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class WordCard implements Serializable, MultiItemEntity {
    public String cardCode;
    public String cardMode;
    public String cardName;
    public int cardStatus;
    public int cardType;
    public int giftStatus;
    public String giftTime;
    public String giftUserId;
    public String giftUserName;
    public long itemId;
    public String itemImage;
    public int itemType;
    public boolean mIsShowBack;
    public String taskCardId;
    public String taskId;
    public List<List<UserCard>> userCardList;

    public WordCard(int i) {
        this.cardType = i;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.cardType;
    }

    public WordCard(int i, String str) {
        this.cardType = i;
        this.cardName = str;
    }
}
