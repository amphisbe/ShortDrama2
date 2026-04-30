package p105iL;

import android.os.Handler;
import android.os.Looper;
import com.thinkup.core.common.n.mo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Handler f30161IL1Iii = new Handler(Looper.getMainLooper());

    public interface I1I {
    }

    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f15472ill;

        public IL1Iii(String str, I1I i1i) {
            this.f15472ill = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            DatagramPacket datagramPacket = new DatagramPacket(new byte[0], 0, 0);
            try {
                DatagramSocket datagramSocket = new DatagramSocket();
                int i = 2;
                while (i < 255) {
                    datagramPacket.setAddress(InetAddress.getByName(this.f15472ill + String.valueOf(i)));
                    datagramSocket.send(datagramPacket);
                    i++;
                    if (i == 125) {
                        datagramSocket.close();
                        datagramSocket = new DatagramSocket();
                    }
                }
                datagramSocket.close();
                ILil.this.execCatForArp(null);
            } catch (SocketException e) {
                e.printStackTrace();
            } catch (UnknownHostException e2) {
                e2.printStackTrace();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: iL丨.ILil$ILil, reason: collision with other inner class name */
    public class RunnableC1054ILil implements Runnable {

        /* JADX INFO: renamed from: iL丨.ILil$ILil$IL1Iii */
        public class IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Map f15475ill;

            public IL1Iii(Map map) {
                this.f15475ill = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC1054ILil.this.getClass();
                throw null;
            }
        }

        public RunnableC1054ILil(I1I i1i) {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("cat proc/net/arp").getInputStream()));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        ILil.this.f30161IL1Iii.post(new IL1Iii(map));
                        return;
                    } else if (!line.contains("00:00:00:00:00:00") && !line.contains("IP")) {
                        String[] strArrSplit = line.split("\\s+");
                        map.put(strArrSplit[3], strArrSplit[0]);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public final String I1I() {
        String hostAddress = null;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (true) {
                    if (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (!(inetAddressNextElement instanceof Inet6Address) && !"127.0.0.1".equals(inetAddressNextElement.getHostAddress())) {
                            hostAddress = inetAddressNextElement.getHostAddress();
                            break;
                        }
                    }
                }
            }
            return hostAddress;
        } catch (SocketException e) {
            e.printStackTrace();
            return hostAddress;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void execCatForArp(I1I i1i) {
        new Thread(new RunnableC1054ILil(i1i)).start();
    }

    public void startScan(I1I i1i) {
        new ArrayList();
        new HashMap();
        String strI1I = I1I();
        new Thread(new IL1Iii(strI1I.substring(0, strI1I.lastIndexOf(mo.ono) + 1), i1i)).start();
    }
}
