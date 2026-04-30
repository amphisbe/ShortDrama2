package com.thinkup.core.api;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface TUGDPRConsentDismissListener {

    public static class ConsentDismissInfo {
        private int dismissType;
        private String infoMsg;

        public int getDismissType() {
            return this.dismissType;
        }

        public String getInfoMsg() {
            return this.infoMsg;
        }

        public String toString() {
            return "ConsentDismissInfo{infoMsg='" + this.infoMsg + "', dismissType=" + this.dismissType + AbstractJsonLexerKt.END_OBJ;
        }

        public ConsentDismissInfo(String str, int i) {
            this.infoMsg = str;
            this.dismissType = i;
        }
    }

    void onDismiss(ConsentDismissInfo consentDismissInfo);
}
