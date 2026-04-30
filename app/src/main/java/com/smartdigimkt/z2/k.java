package com.smartdigimkt.z2;

import android.content.res.Configuration;
import com.smartdigimkt.expressad.video.module.AnythinkContainerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class k extends d {
    private AnythinkContainerView Y;

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public boolean endCardShowing() {
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                return anythinkContainerView.endCardShowing();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.endCardShowing();
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public boolean miniCardLoaded() {
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                return anythinkContainerView.miniCardLoaded();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.miniCardLoaded();
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public boolean miniCardShowing() {
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                return anythinkContainerView.miniCardShowing();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.miniCardShowing();
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e, com.smartdigimkt.x2.h
    public void readyStatus(int i) {
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.readyStatus(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.readyStatus(i);
    }

    public k(AnythinkContainerView anythinkContainerView) {
        this.Y = anythinkContainerView;
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public void configurationChanged(int i, int i2, int i3) {
        super.configurationChanged(i, i2, i3);
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.configurationChanged(i, i2, i3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public void hideAlertWebview() {
        super.hideAlertWebview();
        AnythinkContainerView anythinkContainerView = this.Y;
        if (anythinkContainerView != null) {
            anythinkContainerView.hideAlertWebview();
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.h
    public void install(com.smartdigimkt.x.d dVar) {
        super.install(dVar);
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.install(dVar);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public void ivRewardAdsWithoutVideo(String str) {
        super.ivRewardAdsWithoutVideo(str);
        AnythinkContainerView anythinkContainerView = this.Y;
        if (anythinkContainerView != null) {
            anythinkContainerView.ivRewardAdsWithoutVideo(str);
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.h
    public void orientation(Configuration configuration) {
        super.orientation(configuration);
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.orientation(configuration);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.f
    public void preLoadData(com.smartdigimkt.y2.b bVar) {
        super.preLoadData(bVar);
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.preLoadData(bVar);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public void resizeMiniCard(int i, int i2, int i3) {
        super.resizeMiniCard(i, i2, i3);
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.resizeMiniCard(i, i2, i3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public boolean showAlertWebView() {
        super.showAlertWebView();
        AnythinkContainerView anythinkContainerView = this.Y;
        if (anythinkContainerView != null) {
            return anythinkContainerView.showAlertWebView();
        }
        return false;
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public void showEndcard(int i) {
        super.showEndcard(i);
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.showEndcard(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public void showMiniCard(int i, int i2, int i3, int i4, int i5) {
        super.showMiniCard(i, i2, i3, i4, i5);
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.showMiniCard(i, i2, i3, i4, i5);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public void showPlayableView() {
        super.showPlayableView();
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.showPlayableView();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.e
    public void showVideoClickView(int i) {
        super.showVideoClickView(i);
        AnythinkContainerView anythinkContainerView = this.Y;
        if (anythinkContainerView != null) {
            anythinkContainerView.showVideoClickView(i);
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.h
    public void toggleCloseBtn(int i) {
        super.toggleCloseBtn(i);
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.toggleCloseBtn(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.d, com.smartdigimkt.x2.h
    public void webviewshow() {
        super.webviewshow();
        try {
            AnythinkContainerView anythinkContainerView = this.Y;
            if (anythinkContainerView != null) {
                anythinkContainerView.webviewshow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
