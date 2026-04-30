package com.novelah.page.login.facebook;

import android.net.Uri;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.tapjoy.TJAdUnitConstants;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILil f27883IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public GraphRequest.Callback f27884ILil = new C0641IL1Iii();

    /* JADX INFO: renamed from: com.novelah.page.login.facebook.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0641IL1Iii implements GraphRequest.Callback {
        public C0641IL1Iii() {
        }

        @Override // com.facebook.GraphRequest.Callback
        public void onCompleted(GraphResponse graphResponse) {
            com.novelah.page.login.facebook.ILil iLilM7703IL;
            try {
                JSONObject graphObject = graphResponse.getGraphObject();
                if (graphObject != null) {
                    iLilM7703IL = IL1Iii.this.m7703IL(graphObject);
                } else {
                    return;
                }
            } catch (JSONException unused) {
                iLilM7703IL = null;
            }
            IL1Iii.this.f27883IL1Iii.onCompleted(iLilM7703IL);
        }
    }

    public interface ILil {
        void onCompleted(com.novelah.page.login.facebook.ILil iLil);
    }

    public GraphRequest.Callback I1I() {
        return this.f27884ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final com.novelah.page.login.facebook.ILil m7703IL(JSONObject jSONObject) throws JSONException {
        Uri uri = Uri.parse(jSONObject.getJSONObject("picture").getJSONObject("data").getString("url"));
        String string = jSONObject.getString("name");
        String string2 = jSONObject.getString("id");
        String string3 = jSONObject.has("email") ? jSONObject.getString("email") : null;
        StringBuilder sb = new StringBuilder();
        JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray("data");
        sb.append("Permissions:\n");
        for (int i = 0; i < jSONArray.length(); i++) {
            sb.append(jSONArray.getJSONObject(i).get(TJAdUnitConstants.String.PERMISSION));
            sb.append(": ");
            sb.append(jSONArray.getJSONObject(i).get("status"));
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return new com.novelah.page.login.facebook.ILil(uri, string, string2, string3, sb.toString());
    }

    public IL1Iii(ILil iLil) {
        this.f27883IL1Iii = iLil;
    }
}
