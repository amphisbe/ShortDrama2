package org.greenrobot.eclipse.core.runtime.content;

import java.util.EventObject;
import p074L1lI.iILLL1;
import p114iii.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface IContentTypeManager {

    public static final class ContentTypeChangeEvent extends EventObject {
        private static final long serialVersionUID = 1;
        private iILLL1 context;

        public ContentTypeChangeEvent(IL1Iii iL1Iii) {
            super(iL1Iii);
        }

        public ContentTypeChangeEvent(IL1Iii iL1Iii, iILLL1 iilll1) {
            super(iL1Iii);
            this.context = iilll1;
        }

        public IL1Iii getContentType() {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(((EventObject) this).source);
            return null;
        }

        public iILLL1 getContext() {
            return this.context;
        }
    }
}
