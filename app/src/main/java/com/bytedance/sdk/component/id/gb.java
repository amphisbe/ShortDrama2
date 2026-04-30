package com.bytedance.sdk.component.id;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.id;
import com.bytedance.sdk.component.utils.ixo;
import com.bytedance.sdk.component.utils.rpe;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gb extends ax implements rpe.gb {
    private String BPf;
    private View.OnTouchListener CJb;
    private volatile float Czi;
    private int Db;
    private long Is;
    private volatile float Ofk;
    private long Rct;
    private boolean YM;
    private float ZMn;
    private final int ax;
    private final Context cHk;
    private float fw;
    private final List<Integer> gq;
    private final int jK;
    private final int pFY;
    private float id = -1.0f;
    private float LQ = -1.0f;
    private final Handler kf = new rpe(id.gb().getLooper(), this);
    InterfaceC0223gb gb = new InterfaceC0223gb() { // from class: com.bytedance.sdk.component.id.gb.1
        @Override // com.bytedance.sdk.component.id.gb.InterfaceC0223gb
        public void gb() {
            if (gb.this.id == -1.0f && gb.this.LQ == -1.0f && gb.this.Rct == -1) {
                float unused = gb.this.id;
                float unused2 = gb.this.LQ;
                gb gbVar = gb.this;
                gbVar.id = gbVar.Czi;
                gb gbVar2 = gb.this;
                gbVar2.LQ = gbVar2.Ofk;
                gb gbVar3 = gb.this;
                gbVar3.Rct = gbVar3.Is;
                gb.this.YM = true;
            }
            float unused3 = gb.this.id;
            float unused4 = gb.this.LQ;
        }

        @Override // com.bytedance.sdk.component.id.gb.InterfaceC0223gb
        public void gb(int i) {
            gb.this.Db = i;
            gb.this.pFY();
        }
    };
    private int eo = -1;
    private final List<Integer> pn = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.id.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0223gb {
        void gb();

        void gb(int i);
    }

    public gb(Context context, int i, int i2, List<Integer> list, int i3) {
        this.cHk = context;
        if (i == -1) {
            this.pFY = ixo.gb(context);
        } else {
            this.pFY = ixo.gb(context, i);
        }
        this.ax = ixo.gb(context, i2);
        this.gq = list;
        this.jK = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY() {
        this.id = -1.0f;
        this.LQ = -1.0f;
        this.Rct = -1L;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        gb gbVar;
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.Is = SystemClock.elapsedRealtime();
        this.Czi = x;
        this.Ofk = y;
        if (action != 0) {
            if (action != 1) {
                gbVar = this;
            } else {
                gbVar = this;
                if (gbVar.gb(x, y, this.ZMn, this.fw, this.cHk)) {
                    int iGb = gb(gbVar.Czi, gbVar.Ofk, gbVar.Is);
                    boolean zContains = gbVar.pn.contains(Integer.valueOf(gbVar.Db));
                    gb(view, motionEvent, iGb, !zContains);
                    if (!zContains) {
                        gbVar.pn.add(Integer.valueOf(gbVar.Db));
                    }
                    if (iGb == 0) {
                        motionEvent.setAction(3);
                    }
                }
            }
        } else {
            gbVar = this;
            gbVar.ZMn = x;
            gbVar.fw = y;
        }
        View.OnTouchListener onTouchListener = gbVar.CJb;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.id.ax
    public void gb(View.OnTouchListener onTouchListener) {
        this.CJb = onTouchListener;
    }

    public InterfaceC0223gb gb() {
        return this.gb;
    }

    private void gb(View view, MotionEvent motionEvent, int i, boolean z) {
        String url;
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView != null) {
            try {
                url = webView.getUrl();
            } catch (Throwable unused) {
            }
        } else {
            url = "";
        }
        jSONObject.put("arbi_current_url", url);
        jSONObject.put("click_x", motionEvent.getX());
        jSONObject.put("click_y", motionEvent.getY());
        jSONObject.put("is_interceptor", i == 0 ? 1 : 0);
        jSONObject.put("is_first_click", z ? 1 : 0);
        jSONObject.put("click_timestamp", System.currentTimeMillis());
        jSONObject.put("arbi_interceptor_type", i);
        jSONObject.put("current_url_index", this.Db);
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = jSONObject;
        this.kf.sendMessageDelayed(messageObtain, 200L);
    }

    public void gb(String str) {
        this.BPf = str;
    }

    private int gb(float f, float f2, long j) {
        if (this.id == -1.0f && this.LQ == -1.0f && this.Rct == -1) {
            return 1;
        }
        if (!this.gq.contains(Integer.valueOf(this.Db))) {
            return 2;
        }
        if (j - this.Rct > this.jK) {
            pFY();
            return 3;
        }
        float fAbs = Math.abs(f - this.id);
        float fAbs2 = Math.abs(f2 - this.LQ);
        if (fAbs <= this.pFY / 2.0f && fAbs2 <= this.ax / 2.0f) {
            return 0;
        }
        pFY();
        return 4;
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        int i = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.YM ? 1 : 0);
                    this.YM = false;
                } catch (Throwable unused) {
                }
            }
            if (com.bytedance.sdk.component.id.gb.gb.gb().pFY() != null) {
                com.bytedance.sdk.component.id.gb.gb.gb().pFY().gb(this.BPf, "arbitrage_click_event", jSONObject);
            }
        }
    }
}
