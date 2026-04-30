package com.novelah.net.response;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class CountAllTaskCardResp implements Serializable {
    public List<CardPackage> list;

    public class CardPackage implements Serializable, MultiItemEntity {
        public String cardName;
        public int cardType;
        public int count;
        public String itemImage;
        public String taskId;

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return 0;
        }

        public CardPackage() {
        }
    }
}
