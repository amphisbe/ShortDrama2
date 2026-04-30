package com.bytedance.sdk.openadsdk.CJb;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk {
    private Context gb;
    private WeakReference<Ofk> pFY;
    private Map<String, gb> ax = new HashMap();
    private SensorEventListener gq = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            Ofk ofkGq;
            if (sensorEvent.sensor.getType() != 1 || (ofkGq = cHk.this.gq()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put("z", f3);
                ofkGq.gb("accelerometer_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener jK = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.12
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            Ofk ofkGq;
            if (sensorEvent.sensor.getType() != 4 || (ofkGq = cHk.this.gq()) == null) {
                return;
            }
            float degrees = (float) Math.toDegrees(sensorEvent.values[0]);
            float degrees2 = (float) Math.toDegrees(sensorEvent.values[1]);
            float degrees3 = (float) Math.toDegrees(sensorEvent.values[2]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", degrees);
                jSONObject.put("y", degrees2);
                jSONObject.put("z", degrees3);
                ofkGq.gb("gyro_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener cHk = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.23
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            Ofk ofkGq;
            if (sensorEvent.sensor.getType() != 10 || (ofkGq = cHk.this.gq()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put("z", f3);
                ofkGq.gb("accelerometer_grativityless_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener Czi = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.34
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float[] fArr2 = LQ.pFY;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr3 = sensorEvent.values;
                float[] fArr4 = LQ.ax;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
            float[] fArr5 = LQ.gq;
            SensorManager.getRotationMatrix(fArr5, null, LQ.pFY, LQ.ax);
            float[] fArr6 = LQ.jK;
            SensorManager.getOrientation(fArr5, fArr6);
            Ofk ofkGq = cHk.this.gq();
            if (ofkGq == null) {
                return;
            }
            float f = fArr6[0];
            float f2 = fArr6[1];
            float f3 = fArr6[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alpha", f);
                jSONObject.put("beta", f2);
                jSONObject.put("gamma", f3);
                ofkGq.gb("rotation_vector_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    public interface gb {
        JSONObject gb(JSONObject jSONObject) throws Throwable;
    }

    private void ax() {
        this.ax.put("adInfo", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.45
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                if (ofkGq == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectBPf = ofkGq.BPf();
                if (jSONObjectBPf != null) {
                    jSONObjectBPf.put("code", 1);
                    return jSONObjectBPf;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", -1);
                return jSONObject3;
            }
        });
        this.ax.put("appInfo", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.56
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = cHk.this.gb().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("supportList", jSONArray);
                Ofk ofkGq = cHk.this.gq();
                if (ofkGq != null) {
                    jSONObject2.put("deviceId", ofkGq.Czi());
                    jSONObject2.put("netType", ofkGq.YM());
                    jSONObject2.put("innerAppName", ofkGq.gq());
                    jSONObject2.put("appName", ofkGq.jK());
                    jSONObject2.put("appVersion", ofkGq.cHk());
                    Map<String, String> mapPFY = ofkGq.pFY();
                    for (String str : mapPFY.keySet()) {
                        jSONObject2.put(str, mapPFY.get(str));
                    }
                }
                return jSONObject2;
            }
        });
        this.ax.put("playableSDKInfo", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.62
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                jSONObject2.put("os", "android");
                return jSONObject2;
            }
        });
        this.ax.put("subscribe_app_ad", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.63
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.CJb.gb gbVarJK = cHk.this.jK();
                JSONObject jSONObject2 = new JSONObject();
                if (gbVarJK == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("download_app_ad", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.64
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.CJb.gb gbVarJK = cHk.this.jK();
                JSONObject jSONObject2 = new JSONObject();
                if (gbVarJK == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("isViewable", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.2
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                if (ofkGq == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("viewStatus", ofkGq.id());
                return jSONObject3;
            }
        });
        this.ax.put("getVolume", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.3
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                if (ofkGq == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("endcard_mute", ofkGq.Ofk());
                return jSONObject3;
            }
        });
        this.ax.put("getScreenSize", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.4
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                if (ofkGq == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectFw = ofkGq.fw();
                jSONObjectFw.put("code", 1);
                return jSONObjectFw;
            }
        });
        this.ax.put("start_accelerometer_observer", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.5
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        Czi.gb("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                LQ.gb(cHk.this.gb, cHk.this.gq, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("close_accelerometer_observer", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.6
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    LQ.gb(cHk.this.gb, cHk.this.gq);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    Czi.gb("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.ax.put("start_gyro_observer", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.7
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        Czi.gb("PlayableJsBridge", "invoke start_gyro_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                LQ.pFY(cHk.this.gb, cHk.this.jK, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("close_gyro_observer", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.8
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    LQ.gb(cHk.this.gb, cHk.this.jK);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    Czi.gb("PlayableJsBridge", "invoke close_gyro_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.ax.put("start_accelerometer_grativityless_observer", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.9
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        Czi.gb("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                LQ.ax(cHk.this.gb, cHk.this.cHk, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("close_accelerometer_grativityless_observer", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.10
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    LQ.gb(cHk.this.gb, cHk.this.cHk);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    Czi.gb("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.ax.put("start_rotation_vector_observer", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.11
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        Czi.gb("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                LQ.gq(cHk.this.gb, cHk.this.Czi, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("close_rotation_vector_observer", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.13
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    LQ.gb(cHk.this.gb, cHk.this.Czi);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    Czi.gb("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.ax.put("device_shake", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.14
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    LQ.gb(cHk.this.gb, 300L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    Czi.gb("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.ax.put("device_shake_short", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.15
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    LQ.gb(cHk.this.gb, 150L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    Czi.gb("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.ax.put("playable_style", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.16
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectAx = ofkGq.ax();
                jSONObjectAx.put("code", 1);
                return jSONObjectAx;
            }
        });
        this.ax.put("sendReward", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.17
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.eo();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playableInteractionTriggered", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.18
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.ED();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("webview_time_track", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.19
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                return new JSONObject();
            }
        });
        this.ax.put("playable_event", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.20
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null || jSONObject == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.pFY(jSONObject.optString("event", null), jSONObject.optJSONObject("params"));
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("reportAd", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.21
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("close", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.22
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("openAdLandPageLinks", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.24
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("get_viewport", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.25
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectCJb = ofkGq.CJb();
                jSONObjectCJb.put("code", 1);
                return jSONObjectCJb;
            }
        });
        this.ax.put("jssdk_load_finish", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.26
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.oD();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_material_render_result", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.27
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.id(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("detect_change_playable_click", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.28
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectLQ = ofkGq.LQ();
                jSONObjectLQ.put("code", 1);
                return jSONObjectLQ;
            }
        });
        this.ax.put("check_camera_permission", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.29
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectDb = ofkGq.Db();
                jSONObjectDb.put("code", 1);
                return jSONObjectDb;
            }
        });
        this.ax.put("check_external_storage", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.30
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectPn = ofkGq.pn();
                if (jSONObjectPn.isNull("result")) {
                    jSONObjectPn.put("code", -1);
                    return jSONObjectPn;
                }
                jSONObjectPn.put("code", 1);
                return jSONObjectPn;
            }
        });
        this.ax.put("playable_open_camera", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.31
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_pick_photo", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.32
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_download_media_in_photos", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.33
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.gb(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_preventTouchEvent", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.35
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.pFY(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_settings_info", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.36
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectKf = ofkGq.kf();
                jSONObjectKf.put("code", 1);
                return jSONObjectKf;
            }
        });
        this.ax.put("playable_load_main_scene", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.37
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.bwT();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_enter_section", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.38
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.gq(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_end", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.39
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.Wm();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_finish_play_playable", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.40
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.lw();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_transfrom_module_show", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.41
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.lK();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_transfrom_module_change_color", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.42
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.rpe();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_set_scroll_rect", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.43
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_click_area", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.44
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.jK(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_real_play_start", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.46
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_material_first_frame_show", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.47
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.ixo();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_stuck_check_pong", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.48
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.OR();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_material_adnormal_mask", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.49
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                ofkGq.cHk(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_long_press_panel", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.50
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_alpha_player_play", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.51
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_transfrom_module_highlight", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.52
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_send_click_event", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.53
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_query_media_permission_declare", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.54
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectCzi = ofkGq.Czi(jSONObject);
                jSONObjectCzi.put("code", 1);
                return jSONObjectCzi;
            }
        });
        this.ax.put("playable_query_media_permission_enable", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.55
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                Ofk ofkGq = cHk.this.gq();
                JSONObject jSONObject2 = new JSONObject();
                if (ofkGq == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectOfk = ofkGq.Ofk(jSONObject);
                jSONObjectOfk.put("code", 1);
                return jSONObjectOfk;
            }
        });
        this.ax.put("playable_apply_media_permission", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.57
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.CJb.gb gbVarJK = cHk.this.jK();
                JSONObject jSONObject2 = new JSONObject();
                if (gbVarJK == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_start_kws", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.58
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.CJb.gb gbVarJK = cHk.this.jK();
                JSONObject jSONObject2 = new JSONObject();
                if (gbVarJK == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_close_kws", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.59
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.CJb.gb gbVarJK = cHk.this.jK();
                JSONObject jSONObject2 = new JSONObject();
                if (gbVarJK == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_video_preload_task_add", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.60
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.CJb.gb gbVarJK = cHk.this.jK();
                JSONObject jSONObject2 = new JSONObject();
                if (gbVarJK == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.ax.put("playable_video_preload_task_cancel", new gb() { // from class: com.bytedance.sdk.openadsdk.CJb.cHk.61
            @Override // com.bytedance.sdk.openadsdk.CJb.cHk.gb
            public JSONObject gb(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.CJb.gb gbVarJK = cHk.this.jK();
                JSONObject jSONObject2 = new JSONObject();
                if (gbVarJK == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Ofk gq() {
        WeakReference<Ofk> weakReference = this.pFY;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.CJb.gb jK() {
        Ofk ofkGq = gq();
        if (ofkGq == null) {
            return null;
        }
        return ofkGq.ZMn();
    }

    public Set<String> gb() {
        return this.ax.keySet();
    }

    public void pFY() {
        LQ.gb(this.gb, this.gq);
        LQ.gb(this.gb, this.jK);
        LQ.gb(this.gb, this.cHk);
        LQ.gb(this.gb, this.Czi);
    }

    public cHk(Ofk ofk) {
        this.gb = ofk.gb();
        this.pFY = new WeakReference<>(ofk);
        ax();
    }

    public JSONObject gb(String str, JSONObject jSONObject) {
        try {
            gb gbVar = this.ax.get(str);
            if (gbVar == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            return gbVar.gb(jSONObject);
        } catch (Throwable th) {
            Czi.gb("PlayableJsBridge", "invoke error", th);
            return null;
        }
    }
}
